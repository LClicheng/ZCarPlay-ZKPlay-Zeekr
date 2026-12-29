package com.zcplay.ext.blindspot;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.Matrix;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.SurfaceTexture;
import android.os.Handler;
import android.view.MotionEvent;
import android.view.PixelCopy;
import android.view.SurfaceView;
import android.view.TextureView;
import android.view.View;
import android.view.ViewOutlineProvider;
import android.view.ViewParent;
import android.widget.FrameLayout;
import com.zcplay.plugin.sdk.PluginRuntimeHost;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: BlindSpotStageView.kt */
@Metadata(d1 = {"\u0000¦\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0000\u0018\u00002\u00020\u0001:\u0001cB;\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u000b\u0010\fJ\u009b\u0001\u00105\u001a\u00020\u001b2\u0006\u00106\u001a\u00020\u00072:\b\u0002\u00107\u001a4\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b8\u0012\b\b9\u0012\u0004\b\b(:\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b8\u0012\b\b9\u0012\u0004\b\b(;\u0012\u0004\u0012\u00020\u001b\u0018\u00010\u001d2O\b\u0002\u0010<\u001aI\u0012\u0013\u0012\u00110*¢\u0006\f\b8\u0012\b\b9\u0012\u0004\b\b(=\u0012\u0013\u0012\u00110*¢\u0006\f\b8\u0012\b\b9\u0012\u0004\b\b(>\u0012\u0013\u0012\u00110*¢\u0006\f\b8\u0012\b\b9\u0012\u0004\b\b(?\u0012\u0004\u0012\u00020\u001b\u0018\u00010\u0018J\u0010\u0010@\u001a\u00020\u00072\u0006\u0010A\u001a\u00020BH\u0016Jb\u0010C\u001a\u00020\u001b2\u001e\u0010D\u001a\u001a\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u001b0\u00182\u0018\u0010E\u001a\u0014\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u001b0\u001d2\f\u0010F\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001f2\u0012\u0010G\u001a\u000e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u001b0!J\u0006\u0010H\u001a\u00020\u001bJ\b\u0010I\u001a\u0004\u0018\u00010\u0019J\u0016\u0010J\u001a\u00020\u001b2\u0006\u0010K\u001a\u00020\u001a2\u0006\u0010L\u001a\u00020\u001aJ\u000e\u0010M\u001a\u00020\u001b2\u0006\u0010N\u001a\u00020OJ\u000e\u0010P\u001a\u00020\u001b2\u0006\u0010Q\u001a\u00020%J\u0016\u0010R\u001a\u00020\u001b2\u0006\u0010S\u001a\u00020*2\u0006\u0010T\u001a\u00020\u0007J*\u0010U\u001a\u00020\u001b2\u0006\u0010V\u001a\u00020W2\u0006\u0010X\u001a\u00020Y2\u0012\u0010Z\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u001b0!J\u0006\u0010[\u001a\u00020\u001bJ\u000e\u0010\\\u001a\u00020\u001b2\u0006\u0010]\u001a\u00020\u0019J\b\u0010^\u001a\u00020\u001bH\u0002J\b\u0010_\u001a\u00020\u001bH\u0002J\u001c\u0010`\u001a\u00020\u001b2\b\b\u0002\u0010a\u001a\u00020\u001a2\b\b\u0002\u0010b\u001a\u00020\u001aH\u0002R\u000e\u0010\b\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u000f\u001a\u00020\n8F¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011R\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R(\u0010\u0017\u001a\u001c\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u001b\u0018\u00010\u0018X\u0082\u000e¢\u0006\u0002\n\u0000R\"\u0010\u001c\u001a\u0016\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u001b\u0018\u00010\u001dX\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u001e\u001a\n\u0012\u0004\u0012\u00020\u001b\u0018\u00010\u001fX\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010 \u001a\u0010\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u001b\u0018\u00010!X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020\u001aX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020\u001aX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020%X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010&\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010'\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\"\u0010(\u001a\u0016\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u001b\u0018\u00010\u001dX\u0082\u000e¢\u0006\u0002\n\u0000R(\u0010)\u001a\u001c\u0012\u0004\u0012\u00020*\u0012\u0004\u0012\u00020*\u0012\u0004\u0012\u00020*\u0012\u0004\u0012\u00020\u001b\u0018\u00010\u0018X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010+\u001a\u00020,X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010-\u001a\u00020*X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010.\u001a\u00020*X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010/\u001a\u00020*X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00100\u001a\u00020*X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00101\u001a\u00020*X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00102\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00103\u001a\u000204X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006d"}, d2 = {"Lcom/zcplay/ext/blindspot/BlindSpotStageView;", "Landroid/widget/FrameLayout;", "context", "Landroid/content/Context;", "host", "Lcom/zcplay/plugin/sdk/PluginRuntimeHost;", "preferSurfaceView", "", "hudProjection", "sharedSource", "Lcom/zcplay/ext/blindspot/BlindSpotDewarpGlEngine;", "<init>", "(Landroid/content/Context;Lcom/zcplay/plugin/sdk/PluginRuntimeHost;ZZLcom/zcplay/ext/blindspot/BlindSpotDewarpGlEngine;)V", "glHost", "Lcom/zcplay/ext/blindspot/BlindSpotGlSurfaceHost;", "renderer", "getRenderer", "()Lcom/zcplay/ext/blindspot/BlindSpotDewarpGlEngine;", "fallbackTextureView", "Landroid/view/TextureView;", "hudOverlay", "Lcom/zcplay/ext/blindspot/BlindSpotHudOverlayView;", "usingFallback", "cbAvailable", "Lkotlin/Function3;", "Landroid/graphics/SurfaceTexture;", "", "", "cbSizeChanged", "Lkotlin/Function2;", "cbDestroyed", "Lkotlin/Function0;", "cbFrameUpdated", "Lkotlin/Function1;", "lastPreviewW", "lastPreviewH", "lastSpec", "Lcom/zcplay/ext/blindspot/BlindSpotRenderSpec;", "awaitingCameraFrame", "pipInteractiveEnabled", "pipDragStateCb", "pipTransformCb", "", "touchMode", "Lcom/zcplay/ext/blindspot/BlindSpotStageView$PipTouchMode;", "dragStartX", "dragStartY", "dragStartNormX", "dragStartNormY", "dragStartWidthFraction", "dragGripOnRight", "dragViewport", "Lcom/zcplay/ext/blindspot/BlindSpotViewportRect;", "setPipCalibrationInteraction", "enabled", "onInteractionStateChanged", "Lkotlin/ParameterName;", "name", "draggingOrResizing", "isResizing", "onPipChanged", "normX", "normY", "widthFraction", "onTouchEvent", "event", "Landroid/view/MotionEvent;", "setSurfaceCallbacks", "onAvailable", "onSizeChanged", "onDestroyed", "onFrameUpdated", "revealCameraFrame", "currentSurfaceTexture", "setPreviewFrameSize", "previewW", "previewH", "previewTone", "tone", "Lcom/zcplay/ext/blindspot/HudTone;", "updateBlindSpotRenderSpec", "spec", "updateHudSpeedOnly", "speedKmh", "speedKnown", "copyHudPreview", "target", "Landroid/graphics/Bitmap;", "handler", "Landroid/os/Handler;", "ready", "beginCameraSwitch", "renewCameraInput", "previous", "switchToPlainTextureFallback", "attachFallbackCallbacks", "applyFallbackTransform", "vw", "vh", "PipTouchMode", BlindSpotExtensionPlugin.MODULE_ID}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class BlindSpotStageView extends FrameLayout {
    private boolean awaitingCameraFrame;
    private Function3<? super SurfaceTexture, ? super Integer, ? super Integer, Unit> cbAvailable;
    private Function0<Unit> cbDestroyed;
    private Function1<? super SurfaceTexture, Unit> cbFrameUpdated;
    private Function2<? super Integer, ? super Integer, Unit> cbSizeChanged;
    private boolean dragGripOnRight;
    private float dragStartNormX;
    private float dragStartNormY;
    private float dragStartWidthFraction;
    private float dragStartX;
    private float dragStartY;
    private BlindSpotViewportRect dragViewport;
    private TextureView fallbackTextureView;
    private final BlindSpotGlSurfaceHost glHost;
    private final BlindSpotHudOverlayView hudOverlay;
    private final boolean hudProjection;
    private int lastPreviewH;
    private int lastPreviewW;
    private BlindSpotRenderSpec lastSpec;
    private Function2<? super Boolean, ? super Boolean, Unit> pipDragStateCb;
    private boolean pipInteractiveEnabled;
    private Function3<? super Float, ? super Float, ? super Float, Unit> pipTransformCb;
    private PipTouchMode touchMode;
    private volatile boolean usingFallback;

    /* JADX INFO: compiled from: BlindSpotStageView.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0082\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/zcplay/ext/blindspot/BlindSpotStageView$PipTouchMode;", "", "<init>", "(Ljava/lang/String;I)V", "NONE", "MOVE", "RESIZE", BlindSpotExtensionPlugin.MODULE_ID}, k = 1, mv = {2, 2, 0}, xi = 48)
    private enum PipTouchMode {
        NONE,
        MOVE,
        RESIZE;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries<PipTouchMode> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: compiled from: BlindSpotStageView.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[PipTouchMode.values().length];
            try {
                iArr[PipTouchMode.MOVE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[PipTouchMode.RESIZE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[PipTouchMode.NONE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public /* synthetic */ BlindSpotStageView(Context context, PluginRuntimeHost pluginRuntimeHost, boolean z, boolean z2, BlindSpotDewarpGlEngine blindSpotDewarpGlEngine, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i & 2) != 0 ? null : pluginRuntimeHost, (i & 4) != 0 ? false : z, (i & 8) != 0 ? false : z2, (i & 16) != 0 ? null : blindSpotDewarpGlEngine);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BlindSpotStageView(Context context, PluginRuntimeHost pluginRuntimeHost, boolean z, boolean z2, BlindSpotDewarpGlEngine blindSpotDewarpGlEngine) {
        BlindSpotDewarpGlView blindSpotDewarpGlView;
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.hudProjection = z2;
        if (z) {
            blindSpotDewarpGlView = new BlindSpotDewarpSurfaceView(context, pluginRuntimeHost, z2);
        } else {
            blindSpotDewarpGlView = new BlindSpotDewarpGlView(context, pluginRuntimeHost);
        }
        this.glHost = blindSpotDewarpGlView;
        BlindSpotHudOverlayView blindSpotHudOverlayView = new BlindSpotHudOverlayView(context);
        blindSpotHudOverlayView.setVisibility(8);
        this.hudOverlay = blindSpotHudOverlayView;
        this.lastPreviewW = 1920;
        this.lastPreviewH = 1536;
        this.lastSpec = new BlindSpotRenderSpec(null, false, false, false, false, 0.0f, false, null, false, false, null, 2047, null);
        this.awaitingCameraFrame = z || blindSpotDewarpGlEngine != null;
        this.touchMode = PipTouchMode.NONE;
        this.dragStartNormY = 1.0f;
        this.dragStartWidthFraction = 0.3f;
        this.dragGripOnRight = true;
        this.dragViewport = new BlindSpotViewportRect(0, 0, 1, 1);
        getRenderer().fpAssignOnOriginUnavailable(new AnonymousClass1(this));
        if (blindSpotDewarpGlEngine != null) {
            getRenderer().follow(blindSpotDewarpGlEngine);
            getRenderer().fpAssignOnSharedSlice(new AnonymousClass2(this));
        }
        if (z2) {
            setOutlineProvider(new ViewOutlineProvider() { // from class: com.zcplay.ext.blindspot.BlindSpotStageView.3
                @Override // android.view.ViewOutlineProvider
                public void getOutline(View view, Outline outline) {
                    Intrinsics.checkNotNullParameter(view, "view");
                    Intrinsics.checkNotNullParameter(outline, "outline");
                    outline.setRoundRect(0, 0, view.getWidth(), view.getHeight(), BlindSpotHudProjectionLayoutKt.fpSideZoneHudRadius(view.getWidth(), view.getHeight()));
                }
            });
            setClipToOutline(true);
        }
        setBackgroundColor(z ? 0 : -16777216);
        addView(blindSpotDewarpGlView.asView(), new FrameLayout.LayoutParams(-1, -1));
        addView(blindSpotHudOverlayView, new FrameLayout.LayoutParams(-1, -1));
    }

    public final BlindSpotDewarpGlEngine getRenderer() {
        return this.glHost.getEngine();
    }

    /* JADX INFO: renamed from: com.zcplay.ext.blindspot.BlindSpotStageView$1, reason: invalid class name */
    /* JADX INFO: compiled from: BlindSpotStageView.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    static final /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function0<Unit> {
        AnonymousClass1(Object obj) {
            super(0, obj, BlindSpotStageView.class, "beginCameraSwitch", "beginCameraSwitch()V", 0);
        }

        public /* bridge */ /* synthetic */ Object invoke() {
            m78invoke();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m78invoke() {
            ((BlindSpotStageView) this.receiver).beginCameraSwitch();
        }
    }

    /* JADX INFO: renamed from: com.zcplay.ext.blindspot.BlindSpotStageView$2, reason: invalid class name */
    /* JADX INFO: compiled from: BlindSpotStageView.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    static final /* synthetic */ class AnonymousClass2 extends FunctionReferenceImpl implements Function0<Unit> {
        AnonymousClass2(Object obj) {
            super(0, obj, BlindSpotStageView.class, "revealCameraFrame", "revealCameraFrame()V", 0);
        }

        public /* bridge */ /* synthetic */ Object invoke() {
            m79invoke();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m79invoke() {
            ((BlindSpotStageView) this.receiver).revealCameraFrame();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void setPipCalibrationInteraction$default(BlindSpotStageView blindSpotStageView, boolean z, Function2 function2, Function3 function3, int i, Object obj) {
        if ((i & 2) != 0) {
            function2 = null;
        }
        if ((i & 4) != 0) {
            function3 = null;
        }
        blindSpotStageView.fpAssignPipCalibrationInteraction(z, function2, function3);
    }

    public final void fpAssignPipCalibrationInteraction(boolean z, Function2<? super Boolean, ? super Boolean, Unit> function2, Function3<? super Float, ? super Float, ? super Float, Unit> function3) {
        this.pipInteractiveEnabled = z;
        this.pipDragStateCb = function2;
        this.pipTransformCb = function3;
        this.hudOverlay.fpAssignCalibrationInteractive(z, false);
        if (z || this.touchMode == PipTouchMode.NONE) {
            return;
        }
        this.touchMode = PipTouchMode.NONE;
        ViewParent parent = getParent();
        if (parent != null) {
            parent.requestDisallowInterceptTouchEvent(false);
        }
        if (function2 != null) {
            function2.invoke(false, false);
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:62:0x019a  */
    /* JADX WARN: Code duplicated, block: B:72:0x01c9  */
    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent event) throws NoWhenBranchMatchedException {
        boolean z;
        boolean z2;
        Intrinsics.checkNotNullParameter(event, "event");
        if (!this.pipInteractiveEnabled || !this.lastSpec.fpFetchEffectivePipVisible() || getWidth() <= 0 || getHeight() <= 0) {
            return super.onTouchEvent(event);
        }
        float fCoerceAtLeast = RangesKt.coerceAtLeast(getResources().getDisplayMetrics().density, 0.75f);
        float f = 36.0f * fCoerceAtLeast;
        float f2 = fCoerceAtLeast * 12.0f;
        int actionMasked = event.getActionMasked();
        if (actionMasked == 0) {
            BlindSpotViewportRect blindSpotViewportRectFpDeriveEffectiveStageViewport = BlindSpotDewarpGlViewKt.fpDeriveEffectiveStageViewport(getWidth(), getHeight(), this.lastSpec.fpFetchDashCenterFit169());
            BlindSpotSideCalibration blindSpotSideCalibrationFpFetchCalibration = this.lastSpec.fpFetchCalibration();
            BlindSpotPipRect blindSpotPipRectComputeBlindSpotPipRect$default = BlindSpotDewarpGlViewKt.computeBlindSpotPipRect$default(blindSpotViewportRectFpDeriveEffectiveStageViewport, blindSpotSideCalibrationFpFetchCalibration.fpFetchPipNormX(), blindSpotSideCalibrationFpFetchCalibration.fpFetchPipNormY(), blindSpotSideCalibrationFpFetchCalibration.fpFetchPipSpanFraction(), false, 16, null);
            boolean zFpVerifySideZonePipScaleGripOnRh = BlindSpotDewarpGlViewKt.fpVerifySideZonePipScaleGripOnRh(blindSpotSideCalibrationFpFetchCalibration.fpFetchPipNormX());
            float right = zFpVerifySideZonePipScaleGripOnRh ? blindSpotPipRectComputeBlindSpotPipRect$default.getRight() - f : blindSpotPipRectComputeBlindSpotPipRect$default.getLeft() - f2;
            float right2 = zFpVerifySideZonePipScaleGripOnRh ? blindSpotPipRectComputeBlindSpotPipRect$default.getRight() + f2 : blindSpotPipRectComputeBlindSpotPipRect$default.getLeft() + f;
            float bottom = blindSpotPipRectComputeBlindSpotPipRect$default.getBottom() - f;
            float bottom2 = blindSpotPipRectComputeBlindSpotPipRect$default.getBottom() + f2;
            float x = event.getX();
            if (right > x || x > right2) {
                z = false;
            } else {
                float y = event.getY();
                if (bottom > y || y > bottom2) {
                    z = false;
                } else {
                    z = true;
                }
            }
            float left = blindSpotPipRectComputeBlindSpotPipRect$default.getLeft() - f2;
            float right3 = blindSpotPipRectComputeBlindSpotPipRect$default.getRight() + f2;
            float x2 = event.getX();
            if (left > x2 || x2 > right3) {
                z2 = false;
            } else {
                float top = blindSpotPipRectComputeBlindSpotPipRect$default.getTop() - f2;
                float bottom3 = blindSpotPipRectComputeBlindSpotPipRect$default.getBottom() + f2;
                float y2 = event.getY();
                if (top > y2 || y2 > bottom3) {
                    z2 = false;
                } else {
                    z2 = true;
                }
            }
            if (!z && !z2) {
                return super.onTouchEvent(event);
            }
            this.touchMode = z ? PipTouchMode.RESIZE : PipTouchMode.MOVE;
            this.dragViewport = blindSpotViewportRectFpDeriveEffectiveStageViewport;
            this.dragStartX = event.getX();
            this.dragStartY = event.getY();
            this.dragStartNormX = blindSpotSideCalibrationFpFetchCalibration.fpFetchPipNormX();
            this.dragStartNormY = blindSpotSideCalibrationFpFetchCalibration.fpFetchPipNormY();
            this.dragStartWidthFraction = blindSpotSideCalibrationFpFetchCalibration.fpFetchPipSpanFraction();
            this.dragGripOnRight = zFpVerifySideZonePipScaleGripOnRh;
            ViewParent parent = getParent();
            if (parent != null) {
                parent.requestDisallowInterceptTouchEvent(true);
            }
            performHapticFeedback(1);
            boolean z3 = this.touchMode == PipTouchMode.RESIZE;
            this.hudOverlay.fpAssignCalibrationInteractive(true, z3);
            Function2<? super Boolean, ? super Boolean, Unit> function2 = this.pipDragStateCb;
            if (function2 != null) {
                function2.invoke(true, Boolean.valueOf(z3));
            }
            return true;
        }
        if (actionMasked != 1) {
            if (actionMasked == 2) {
                int i = WhenMappings.$EnumSwitchMapping$0[this.touchMode.ordinal()];
                if (i == 1) {
                    Pair<Float, Float> pairFpDeriveDraggedPipNormPos = BlindSpotDewarpGlViewKt.fpDeriveDraggedPipNormPos(this.dragViewport, this.dragStartNormX, this.dragStartNormY, event.getX() - this.dragStartX, event.getY() - this.dragStartY, this.dragStartWidthFraction);
                    float fFloatValue = ((Number) pairFpDeriveDraggedPipNormPos.component1()).floatValue();
                    float fFloatValue2 = ((Number) pairFpDeriveDraggedPipNormPos.component2()).floatValue();
                    Function3<? super Float, ? super Float, ? super Float, Unit> function3 = this.pipTransformCb;
                    if (function3 != null) {
                        function3.invoke(Float.valueOf(fFloatValue), Float.valueOf(fFloatValue2), Float.valueOf(this.dragStartWidthFraction));
                    }
                    return true;
                }
                if (i != 2) {
                    if (i != 3) {
                        throw new NoWhenBranchMatchedException();
                    }
                    return super.onTouchEvent(event);
                }
                Triple<Float, Float, Float> tripleFpDeriveResizedSideZonePip = BlindSpotDewarpGlViewKt.fpDeriveResizedSideZonePip(this.dragViewport, this.dragStartNormX, this.dragStartNormY, this.dragStartWidthFraction, this.dragGripOnRight, event.getX() - this.dragStartX, event.getY() - this.dragStartY);
                float fFloatValue3 = ((Number) tripleFpDeriveResizedSideZonePip.component1()).floatValue();
                float fFloatValue4 = ((Number) tripleFpDeriveResizedSideZonePip.component2()).floatValue();
                float fFloatValue5 = ((Number) tripleFpDeriveResizedSideZonePip.component3()).floatValue();
                Function3<? super Float, ? super Float, ? super Float, Unit> function4 = this.pipTransformCb;
                if (function4 != null) {
                    function4.invoke(Float.valueOf(fFloatValue3), Float.valueOf(fFloatValue4), Float.valueOf(fFloatValue5));
                }
                return true;
            }
            if (actionMasked != 3) {
                return super.onTouchEvent(event);
            }
        }
        if (this.touchMode == PipTouchMode.NONE) {
            return super.onTouchEvent(event);
        }
        this.touchMode = PipTouchMode.NONE;
        ViewParent parent2 = getParent();
        if (parent2 != null) {
            parent2.requestDisallowInterceptTouchEvent(false);
        }
        this.hudOverlay.fpAssignCalibrationInteractive(true, false);
        Function2<? super Boolean, ? super Boolean, Unit> function5 = this.pipDragStateCb;
        if (function5 != null) {
            function5.invoke(false, false);
        }
        return true;
    }

    public final void fpAssignSurfaceCallbacks(Function3<? super SurfaceTexture, ? super Integer, ? super Integer, Unit> function3, Function2<? super Integer, ? super Integer, Unit> function2, Function0<Unit> function0, Function1<? super SurfaceTexture, Unit> function1) {
        Intrinsics.checkNotNullParameter(function3, "onAvailable");
        Intrinsics.checkNotNullParameter(function2, "onSizeChanged");
        Intrinsics.checkNotNullParameter(function0, "onDestroyed");
        Intrinsics.checkNotNullParameter(function1, "onFrameUpdated");
        this.cbAvailable = function3;
        this.cbSizeChanged = function2;
        this.cbDestroyed = function0;
        this.cbFrameUpdated = function1;
        if (this.usingFallback) {
            fpMountDegradeCallbacks();
        } else {
            this.glHost.setCallbacks(function3, function2, function0, function1, new Function0() { // from class: com.zcplay.ext.blindspot.BlindSpotStageView$$ExternalSyntheticLambda0
                public final Object invoke() {
                    return BlindSpotStageView.setSurfaceCallbacks$lambda$1(this.f$0);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setSurfaceCallbacks$lambda$1(BlindSpotStageView blindSpotStageView) {
        blindSpotStageView.fpSwitchToPlainTextureDegrade();
        return Unit.INSTANCE;
    }

    public final void revealCameraFrame() {
        if (this.awaitingCameraFrame) {
            this.awaitingCameraFrame = false;
            this.hudOverlay.fpPatchSpec(this.lastSpec);
        }
    }

    public final SurfaceTexture fpActiveSurfaceTexture() {
        if (this.usingFallback) {
            TextureView textureView = this.fallbackTextureView;
            if (textureView != null) {
                if (!textureView.isAvailable()) {
                    textureView = null;
                }
                if (textureView != null) {
                    return textureView.getSurfaceTexture();
                }
            }
            return null;
        }
        return this.glHost.currentCameraSurfaceTexture();
    }

    public final void fpAssignPreviewSliceDim(int i, int i2) {
        if (i <= 0 || i2 <= 0) {
            return;
        }
        this.lastPreviewW = i;
        this.lastPreviewH = i2;
        if (!this.usingFallback) {
            this.glHost.setCameraFrameSize(i, i2);
        } else {
            applyFallbackTransform$default(this, 0, 0, 3, null);
        }
    }

    public final void fpOpPreviewTone(HudTone hudTone) {
        Intrinsics.checkNotNullParameter(hudTone, "tone");
        if (this.hudProjection) {
            fpPatchSideZonePaintSpec(BlindSpotRenderSpec.copy$default(this.lastSpec, null, false, false, false, false, 0.0f, false, null, false, false, hudTone, 1023, null));
        }
    }

    public final void fpPatchSideZonePaintSpec(BlindSpotRenderSpec blindSpotRenderSpec) {
        Intrinsics.checkNotNullParameter(blindSpotRenderSpec, "spec");
        this.lastSpec = blindSpotRenderSpec;
        if (!this.awaitingCameraFrame) {
            this.hudOverlay.fpPatchSpec(blindSpotRenderSpec);
        }
        if (!this.usingFallback) {
            this.glHost.updateBlindSpotSpec(blindSpotRenderSpec);
        } else {
            applyFallbackTransform$default(this, 0, 0, 3, null);
        }
    }

    public final void fpPatchHudVelOnly(float f, boolean z) {
        BlindSpotRenderSpec blindSpotRenderSpecCopy$default = BlindSpotRenderSpec.copy$default(this.lastSpec, null, false, false, false, false, f, z, null, false, false, null, 1951, null);
        if (Intrinsics.areEqual(blindSpotRenderSpecCopy$default, this.lastSpec)) {
            return;
        }
        this.lastSpec = blindSpotRenderSpecCopy$default;
        if (!blindSpotRenderSpecCopy$default.fpFetchPresentLensLabels() || this.awaitingCameraFrame) {
            return;
        }
        this.hudOverlay.fpPatchSpec(blindSpotRenderSpecCopy$default);
    }

    public final void fpDupHudPreview(Bitmap bitmap, Handler handler, final Function1<? super Boolean, Unit> function1) {
        Object obj;
        Object obj2;
        Intrinsics.checkNotNullParameter(bitmap, "target");
        Intrinsics.checkNotNullParameter(handler, "handler");
        Intrinsics.checkNotNullParameter(function1, "ready");
        boolean z = false;
        if (this.usingFallback) {
            TextureView textureView = this.fallbackTextureView;
            if (textureView != null && textureView.isAvailable()) {
                try {
                    Result.Companion companion = Result.Companion;
                    BlindSpotStageView blindSpotStageView = this;
                    obj2 = Result.constructor-impl(textureView.getBitmap(bitmap));
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.Companion;
                    obj2 = Result.constructor-impl(ResultKt.createFailure(th));
                }
                if ((Result.isFailure-impl(obj2) ? null : obj2) != null) {
                    z = true;
                }
            }
            function1.invoke(Boolean.valueOf(z));
            return;
        }
        View viewAsView = this.glHost.asView();
        SurfaceView surfaceView = viewAsView instanceof SurfaceView ? (SurfaceView) viewAsView : null;
        if (surfaceView == null || !surfaceView.getHolder().getSurface().isValid()) {
            function1.invoke(false);
            return;
        }
        try {
            Result.Companion companion3 = Result.Companion;
            BlindSpotStageView blindSpotStageView2 = this;
            PixelCopy.request(surfaceView, bitmap, new PixelCopy.OnPixelCopyFinishedListener() { // from class: com.zcplay.ext.blindspot.BlindSpotStageView$$ExternalSyntheticLambda1
                @Override // android.view.PixelCopy.OnPixelCopyFinishedListener
                public final void onPixelCopyFinished(int i) {
                    BlindSpotStageView.copyHudPreview$lambda$5$lambda$4(function1, i);
                }
            }, handler);
            obj = Result.constructor-impl(Unit.INSTANCE);
        } catch (Throwable th2) {
            Result.Companion companion4 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th2));
        }
        if (Result.exceptionOrNull-impl(obj) != null) {
            function1.invoke(false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void copyHudPreview$lambda$5$lambda$4(Function1 function1, int i) {
        function1.invoke(Boolean.valueOf(i == 0));
    }

    public final void beginCameraSwitch() {
        if (this.awaitingCameraFrame) {
            return;
        }
        this.awaitingCameraFrame = true;
        this.hudOverlay.fpConcealPriorSlice();
    }

    public final void renewCameraInput(final SurfaceTexture previous) {
        Intrinsics.checkNotNullParameter(previous, "previous");
        if (!this.usingFallback) {
            this.glHost.renewCameraInput(previous);
        } else {
            post(new Runnable() { // from class: com.zcplay.ext.blindspot.BlindSpotStageView$$ExternalSyntheticLambda2
                @Override // java.lang.Runnable
                public final void run() {
                    BlindSpotStageView.renewCameraInput$lambda$7(this.f$0, previous);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void renewCameraInput$lambda$7(BlindSpotStageView blindSpotStageView, SurfaceTexture surfaceTexture) {
        TextureView textureView = blindSpotStageView.fallbackTextureView;
        if (textureView != null && textureView.getSurfaceTexture() == surfaceTexture) {
            textureView.setSurfaceTextureListener(null);
            blindSpotStageView.removeView(textureView);
            TextureView textureView2 = new TextureView(blindSpotStageView.getContext());
            blindSpotStageView.fallbackTextureView = textureView2;
            blindSpotStageView.addView(textureView2, 0, new FrameLayout.LayoutParams(-1, -1));
            blindSpotStageView.fpMountDegradeCallbacks();
        }
    }

    private final void fpSwitchToPlainTextureDegrade() {
        if (this.usingFallback) {
            return;
        }
        this.usingFallback = true;
        getRenderer().fpHaltSharing();
        if (!this.awaitingCameraFrame) {
            this.hudOverlay.fpPatchSpec(this.lastSpec);
        }
        setBackgroundColor(-16777216);
        this.glHost.asView().setVisibility(8);
        TextureView textureView = new TextureView(getContext());
        this.fallbackTextureView = textureView;
        addView(textureView, 0, new FrameLayout.LayoutParams(-1, -1));
        fpMountDegradeCallbacks();
    }

    private final void fpMountDegradeCallbacks() {
        final TextureView textureView = this.fallbackTextureView;
        if (textureView == null) {
            return;
        }
        textureView.setSurfaceTextureListener(new TextureView.SurfaceTextureListener() { // from class: com.zcplay.ext.blindspot.BlindSpotStageView$attachFallbackCallbacks$1
            @Override // android.view.TextureView.SurfaceTextureListener
            public void onSurfaceTextureAvailable(SurfaceTexture surface, int width, int height) {
                Intrinsics.checkNotNullParameter(surface, "surface");
                this.this$0.fpCommitDegradeTransform(width, height);
                Function3 function3 = this.this$0.cbAvailable;
                if (function3 != null) {
                    function3.invoke(surface, Integer.valueOf(width), Integer.valueOf(height));
                }
            }

            @Override // android.view.TextureView.SurfaceTextureListener
            public void onSurfaceTextureSizeChanged(SurfaceTexture surface, int width, int height) {
                Intrinsics.checkNotNullParameter(surface, "surface");
                this.this$0.fpCommitDegradeTransform(width, height);
                Function2 function2 = this.this$0.cbSizeChanged;
                if (function2 != null) {
                    function2.invoke(Integer.valueOf(width), Integer.valueOf(height));
                }
            }

            @Override // android.view.TextureView.SurfaceTextureListener
            public boolean onSurfaceTextureDestroyed(SurfaceTexture surface) {
                Intrinsics.checkNotNullParameter(surface, "surface");
                Function0 function0 = this.this$0.cbDestroyed;
                if (function0 == null) {
                    return true;
                }
                function0.invoke();
                return true;
            }

            @Override // android.view.TextureView.SurfaceTextureListener
            public void onSurfaceTextureUpdated(SurfaceTexture surface) {
                Function1 function1;
                Intrinsics.checkNotNullParameter(surface, "surface");
                if (textureView != this.this$0.fallbackTextureView || (function1 = this.this$0.cbFrameUpdated) == null) {
                    return;
                }
                function1.invoke(surface);
            }
        });
        if (!textureView.isAvailable() || textureView.getSurfaceTexture() == null) {
            return;
        }
        fpCommitDegradeTransform(RangesKt.coerceAtLeast(textureView.getWidth(), 1), RangesKt.coerceAtLeast(textureView.getHeight(), 1));
        Function3<? super SurfaceTexture, ? super Integer, ? super Integer, Unit> function3 = this.cbAvailable;
        if (function3 != null) {
            SurfaceTexture surfaceTexture = textureView.getSurfaceTexture();
            Intrinsics.checkNotNull(surfaceTexture);
            function3.invoke(surfaceTexture, Integer.valueOf(RangesKt.coerceAtLeast(textureView.getWidth(), 1)), Integer.valueOf(RangesKt.coerceAtLeast(textureView.getHeight(), 1)));
        }
    }

    static /* synthetic */ void applyFallbackTransform$default(BlindSpotStageView blindSpotStageView, int i, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = blindSpotStageView.getWidth();
        }
        if ((i3 & 2) != 0) {
            i2 = blindSpotStageView.getHeight();
        }
        blindSpotStageView.fpCommitDegradeTransform(i, i2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void fpCommitDegradeTransform(int i, int i2) {
        Paint paint;
        TextureView textureView = this.fallbackTextureView;
        if (textureView != null && i > 0 && i2 > 0) {
            boolean z = true;
            if (this.hudProjection) {
                HudTone hudToneFpFetchOutTone = this.lastSpec.fpFetchOutTone();
                float fFpFetchContrast = hudToneFpFetchOutTone.fpFetchContrast() / 100.0f;
                float f = (1.0f - fFpFetchContrast) * 127.5f;
                ColorMatrix colorMatrix = new ColorMatrix();
                colorMatrix.setSaturation(hudToneFpFetchOutTone.fpFetchSaturation() / 100.0f);
                ColorMatrix colorMatrix2 = new ColorMatrix(new float[]{fFpFetchContrast, 0.0f, 0.0f, 0.0f, f, 0.0f, fFpFetchContrast, 0.0f, 0.0f, f, 0.0f, 0.0f, fFpFetchContrast, 0.0f, f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f});
                colorMatrix2.preConcat(colorMatrix);
                if (Intrinsics.areEqual(hudToneFpFetchOutTone, HudTone.INSTANCE.fpFetchNeutral())) {
                    paint = null;
                } else {
                    paint = new Paint();
                    paint.setColorFilter(new ColorMatrixColorFilter(colorMatrix2));
                }
                textureView.setLayerPaint(paint);
            }
            BlindSpotViewportRect blindSpotViewportRectFpDeriveEffectiveStageViewport = BlindSpotDewarpGlViewKt.fpDeriveEffectiveStageViewport(i, i2, this.lastSpec.fpFetchDashCenterFit169());
            BlindSpotSideCalibration blindSpotSideCalibrationFpFetchCalibration = this.lastSpec.fpFetchCalibration();
            Pair<Float, Float> pairFpDerivePlainPanelDim = BlindSpotDewarpGlViewKt.fpDerivePlainPanelDim(blindSpotViewportRectFpDeriveEffectiveStageViewport.getWidth(), blindSpotViewportRectFpDeriveEffectiveStageViewport.getHeight(), this.lastPreviewW, this.lastPreviewH, blindSpotSideCalibrationFpFetchCalibration.getRotationDegrees(), blindSpotSideCalibrationFpFetchCalibration.getZoom());
            float fFloatValue = ((Number) pairFpDerivePlainPanelDim.component1()).floatValue();
            float fFloatValue2 = ((Number) pairFpDerivePlainPanelDim.component2()).floatValue();
            int iFpCanonSideZoneRotationDegrees = BlindSpotPrefsKt.fpCanonSideZoneRotationDegrees(blindSpotSideCalibrationFpFetchCalibration.getRotationDegrees());
            if (iFpCanonSideZoneRotationDegrees != 90 && iFpCanonSideZoneRotationDegrees != 270) {
                z = false;
            }
            float f2 = z ? i2 : i;
            float f3 = z ? i : i2;
            float f4 = (fFloatValue / f2) * (blindSpotSideCalibrationFpFetchCalibration.fpFetchHorizontalFlip() ? -1.0f : 1.0f);
            float f5 = fFloatValue2 / f3;
            float f6 = i / 2.0f;
            float f7 = i2 / 2.0f;
            Matrix matrix = new Matrix();
            if (iFpCanonSideZoneRotationDegrees != 0) {
                matrix.setRotate(iFpCanonSideZoneRotationDegrees, f6, f7);
            }
            matrix.postScale(f4, f5, f6, f7);
            textureView.setTransform(matrix);
        }
    }
}
