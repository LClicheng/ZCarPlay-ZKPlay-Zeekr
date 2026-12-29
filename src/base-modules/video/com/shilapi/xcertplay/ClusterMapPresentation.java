package com.shilapi.xcertplay;

import android.app.Presentation;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.graphics.Point;
import android.hardware.display.DisplayManager;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.Display;
import android.view.Surface;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewPropertyAnimator;
import android.view.Window;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.ProgressBar;
import com.shilapi.xcertplay.host.R;
import com.shilapi.xcertplay.hud.ClusterTurnGuidance;
import com.zcplay.plugin.sdk.PluginRegistry;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.RegexOption;

/* JADX INFO: compiled from: ClusterMapPresentation.kt */
@Metadata(d1 = {"\u0000s\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001#\b\u0000\u0018\u0000 ;2\u00020\u0001:\u0001;B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0014\u0010\u0006\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\b\u0012\u0004\u0012\u00020\t0\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u0012\u0010%\u001a\u00020\t2\b\u0010&\u001a\u0004\u0018\u00010'H\u0014J\b\u0010(\u001a\u00020\tH\u0002J\b\u0010)\u001a\u00020\tH\u0014J\b\u0010*\u001a\u00020\tH\u0014J\u000e\u0010+\u001a\u00020\t2\u0006\u0010,\u001a\u00020\u0014J\u000e\u0010-\u001a\u00020\t2\u0006\u0010.\u001a\u00020\u0014J\u001e\u0010/\u001a\u00020\t2\u0006\u00100\u001a\u0002012\u0006\u00102\u001a\u0002012\u0006\u00103\u001a\u000201J\u000e\u00104\u001a\u00020\t2\u0006\u00105\u001a\u00020\u0014J\u000e\u00106\u001a\u00020\t2\u0006\u00107\u001a\u000201J\u0010\u00108\u001a\u00020\t2\b\u00109\u001a\u0004\u0018\u00010:R\u001c\u0010\u0006\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\b\u0012\u0004\u0012\u00020\t0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0010\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\"\u0010\u0016\u001a\u0004\u0018\u00010\b2\b\u0010\u0015\u001a\u0004\u0018\u00010\b@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u001e\u0010\u0019\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0014@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u000e\u0010\u001c\u001a\u00020\u001dX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\t0\u001fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020!X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\"\u001a\u00020#X\u0082\u0004¢\u0006\u0004\n\u0002\u0010$¨\u0006<"}, d2 = {"Lcom/shilapi/xcertplay/ClusterMapPresentation;", "Landroid/app/Presentation;", "context", "Landroid/content/Context;", "display", "Landroid/view/Display;", "onSurface", "Lkotlin/Function1;", "Landroid/view/Surface;", "", "<init>", "(Landroid/content/Context;Landroid/view/Display;Lkotlin/jvm/functions/Function1;)V", "waitingLabel", "Landroid/view/View;", "turnCardView", "Lcom/shilapi/xcertplay/ClusterTurnCardView;", "videoView", "pluginOverlayContainer", "Landroid/widget/FrameLayout;", "streamActive", "", "value", "outputSurface", "getOutputSurface", "()Landroid/view/Surface;", "mapVisible", "getMapVisible", "()Z", "projectionHandler", "Landroid/os/Handler;", "pluginRegistryListener", "Lkotlin/Function0;", "projectionWatchdog", "Lcom/shilapi/xcertplay/ClusterProjectionWatchdog;", "projectionTick", "com/shilapi/xcertplay/ClusterMapPresentation$projectionTick$1", "Lcom/shilapi/xcertplay/ClusterMapPresentation$projectionTick$1;", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "refreshPluginOverlays", "onStart", "onStop", "setStreamActive", "active", "setMapVisible", "visible", "setTurnCardOverlay", "xPercent", "", "yPercent", "sizePercent", "setTurnCardNightMode", "night", "setTurnCardOpacity", "percent", "setTurnCardGuidance", "guidance", "Lcom/shilapi/xcertplay/hud/ClusterTurnGuidance;", "Companion", "common"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ClusterMapPresentation extends Presentation {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final long PROJECTION_TICK_MILLIS = 2000;
    public static final String TAG = "DiPlay-Cluster";
    private boolean mapVisible;
    private final Function1<Surface, Unit> onSurface;
    private Surface outputSurface;
    private FrameLayout pluginOverlayContainer;
    private final Function0<Unit> pluginRegistryListener;
    private final Handler projectionHandler;
    private final ClusterMapPresentation$projectionTick$1 projectionTick;
    private final ClusterProjectionWatchdog projectionWatchdog;
    private boolean streamActive;
    private ClusterTurnCardView turnCardView;
    private View videoView;
    private View waitingLabel;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v2, types: [com.shilapi.xcertplay.ClusterMapPresentation$projectionTick$1] */
    public ClusterMapPresentation(final Context context, Display display, Function1<? super Surface, Unit> function1) {
        super(context, display);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(display, "display");
        Intrinsics.checkNotNullParameter(function1, "onSurface");
        this.onSurface = function1;
        this.mapVisible = true;
        this.projectionHandler = new Handler(Looper.getMainLooper());
        this.pluginRegistryListener = new Function0() { // from class: com.shilapi.xcertplay.ClusterMapPresentation$$ExternalSyntheticLambda1
            public final Object invoke() {
                return ClusterMapPresentation.pluginRegistryListener$lambda$1(this.f$0);
            }
        };
        this.projectionWatchdog = new ClusterProjectionWatchdog(0, 1, (DefaultConstructorMarker) null);
        this.projectionTick = new Runnable() { // from class: com.shilapi.xcertplay.ClusterMapPresentation$projectionTick$1
            @Override // java.lang.Runnable
            public void run() {
                if (this.this$0.projectionWatchdog.onStatus(GeelyClusterProjection.INSTANCE.status())) {
                    DiagnosticLog.i(ClusterMapPresentation.TAG, "cluster projection was taken away; asking for it again");
                    if (GeelyClusterProjection.INSTANCE.set(true, context)) {
                        this.this$0.projectionWatchdog.assertedProjection();
                    }
                }
                this.this$0.projectionHandler.postDelayed(this, ClusterMapPresentation.PROJECTION_TICK_MILLIS);
            }
        };
    }

    public final Surface getOutputSurface() {
        return this.outputSurface;
    }

    public final boolean getMapVisible() {
        return this.mapVisible;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit pluginRegistryListener$lambda$1(final ClusterMapPresentation clusterMapPresentation) {
        clusterMapPresentation.projectionHandler.post(new Runnable() { // from class: com.shilapi.xcertplay.ClusterMapPresentation$$ExternalSyntheticLambda2
            @Override // java.lang.Runnable
            public final void run() {
                ClusterMapPresentation.pluginRegistryListener$lambda$1$lambda$0(this.f$0);
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void pluginRegistryListener$lambda$1$lambda$0(ClusterMapPresentation clusterMapPresentation) {
        if (clusterMapPresentation.isShowing()) {
            clusterMapPresentation.refreshPluginOverlays();
        }
    }

    @Override // android.app.Dialog
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        boolean zResolveAppNightNow$default = AppAppearanceKt.resolveAppNightNow$default(context, (Boolean) null, 1, (Object) null);
        FrameLayout frameLayout = new FrameLayout(getContext());
        frameLayout.setBackgroundColor(zResolveAppNightNow$default ? -16777216 : Color.rgb(233, 238, 246));
        SurfaceView surfaceView = new SurfaceView(getContext());
        surfaceView.getHolder().addCallback(new SurfaceHolder.Callback() { // from class: com.shilapi.xcertplay.ClusterMapPresentation.onCreate.1
            @Override // android.view.SurfaceHolder.Callback
            public void surfaceChanged(SurfaceHolder holder, int format, int width, int height) {
                Intrinsics.checkNotNullParameter(holder, "holder");
            }

            @Override // android.view.SurfaceHolder.Callback
            public void surfaceCreated(SurfaceHolder holder) {
                Intrinsics.checkNotNullParameter(holder, "holder");
                ClusterMapPresentation.this.outputSurface = holder.getSurface();
                ClusterMapPresentation.this.onSurface.invoke(holder.getSurface());
            }

            @Override // android.view.SurfaceHolder.Callback
            public void surfaceDestroyed(SurfaceHolder holder) {
                Intrinsics.checkNotNullParameter(holder, "holder");
                ClusterMapPresentation.this.onSurface.invoke((Object) null);
                ClusterMapPresentation.this.outputSurface = null;
            }
        });
        SurfaceView surfaceView2 = surfaceView;
        this.videoView = surfaceView2;
        frameLayout.addView(surfaceView2, new FrameLayout.LayoutParams(-1, -1));
        FrameLayout frameLayout2 = new FrameLayout(getContext());
        frameLayout2.setBackgroundColor(zResolveAppNightNow$default ? -16777216 : Color.rgb(233, 238, 246));
        ProgressBar progressBar = new ProgressBar(frameLayout2.getContext());
        progressBar.setIndeterminate(true);
        progressBar.setContentDescription(progressBar.getContext().getString(R.string.cluster_waiting_for_map));
        progressBar.setIndeterminateTintList(ColorStateList.valueOf(zResolveAppNightNow$default ? -1 : -12303292));
        frameLayout2.addView(progressBar, new FrameLayout.LayoutParams(((int) frameLayout2.getContext().getResources().getDisplayMetrics().density) * 40, ((int) frameLayout2.getContext().getResources().getDisplayMetrics().density) * 40, 17));
        FrameLayout frameLayout3 = frameLayout2;
        this.waitingLabel = frameLayout3;
        frameLayout.addView(frameLayout3, new FrameLayout.LayoutParams(-1, -1));
        Context context2 = getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        ClusterTurnCardView clusterTurnCardView = new ClusterTurnCardView(context2);
        clusterTurnCardView.setVisibility(8);
        this.turnCardView = clusterTurnCardView;
        frameLayout.addView((View) clusterTurnCardView, new FrameLayout.LayoutParams(-1, -1));
        Context context3 = getContext();
        Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
        frameLayout.addView((View) new ClusterMusicView(context3), new FrameLayout.LayoutParams(-1, -1));
        FrameLayout frameLayout4 = new FrameLayout(getContext());
        frameLayout.addView(frameLayout4, new FrameLayout.LayoutParams(-1, -1));
        this.pluginOverlayContainer = frameLayout4;
        refreshPluginOverlays();
        View view = this.waitingLabel;
        if (view != null) {
            view.setVisibility(this.streamActive ? 8 : 0);
        }
        setContentView(frameLayout);
    }

    private final void refreshPluginOverlays() {
        FrameLayout frameLayout = this.pluginOverlayContainer;
        if (frameLayout == null) {
            return;
        }
        frameLayout.removeAllViews();
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        boolean zResolveAppNightNow$default = AppAppearanceKt.resolveAppNightNow$default(context, (Boolean) null, 1, (Object) null);
        PluginRegistry pluginRegistry = PluginRegistry.INSTANCE;
        Context context2 = getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        for (View view : pluginRegistry.createSecondaryOverlays(context2, getDisplay().getDisplayId(), zResolveAppNightNow$default)) {
            ViewParent parent = view.getParent();
            ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
            if (viewGroup != null) {
                viewGroup.removeView(view);
            }
            frameLayout.addView(view, new FrameLayout.LayoutParams(-1, -1));
        }
    }

    @Override // android.app.Presentation, android.app.Dialog
    protected void onStart() {
        super.onStart();
        PluginRegistry.INSTANCE.addChangeListener(this.pluginRegistryListener);
        refreshPluginOverlays();
        if (GeelyClusterDisplay.supported$default(GeelyClusterDisplay.INSTANCE, (String) null, (String) null, (String) null, 7, (Object) null)) {
            this.projectionWatchdog.reset();
            if (GeelyClusterProjection.INSTANCE.set(true, getContext())) {
                this.projectionWatchdog.assertedProjection();
            }
            this.projectionHandler.removeCallbacks(this.projectionTick);
            this.projectionHandler.postDelayed(this.projectionTick, PROJECTION_TICK_MILLIS);
        }
    }

    @Override // android.app.Presentation, android.app.Dialog
    protected void onStop() {
        PluginRegistry.INSTANCE.removeChangeListener(this.pluginRegistryListener);
        if (GeelyClusterDisplay.supported$default(GeelyClusterDisplay.INSTANCE, (String) null, (String) null, (String) null, 7, (Object) null)) {
            this.projectionHandler.removeCallbacks(this.projectionTick);
            if (this.projectionWatchdog.shouldHandBack(GeelyClusterProjection.INSTANCE.status())) {
                GeelyClusterProjection.INSTANCE.set(false, getContext());
            }
            this.projectionWatchdog.reset();
        }
        super.onStop();
    }

    public final void setStreamActive(final boolean active) {
        ViewPropertyAnimator viewPropertyAnimatorAnimate;
        ViewPropertyAnimator viewPropertyAnimatorAnimate2;
        if (this.streamActive == active) {
            return;
        }
        this.streamActive = active;
        View view = this.videoView;
        final View view2 = this.waitingLabel;
        if (view != null && (viewPropertyAnimatorAnimate2 = view.animate()) != null) {
            viewPropertyAnimatorAnimate2.cancel();
        }
        if (view2 != null && (viewPropertyAnimatorAnimate = view2.animate()) != null) {
            viewPropertyAnimatorAnimate.cancel();
        }
        if (view == null || view2 == null) {
            return;
        }
        view2.setVisibility(0);
        if (!(view instanceof SurfaceView)) {
            view.animate().alpha(active ? 1.0f : 0.0f).setDuration(300L).start();
        }
        view2.animate().alpha(active ? 0.0f : 1.0f).setDuration(300L).withEndAction(new Runnable() { // from class: com.shilapi.xcertplay.ClusterMapPresentation$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                ClusterMapPresentation.setStreamActive$lambda$8(this.f$0, active, view2);
            }
        }).start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setStreamActive$lambda$8(ClusterMapPresentation clusterMapPresentation, boolean z, View view) {
        if (clusterMapPresentation.streamActive == z) {
            view.setVisibility(z ? 8 : 0);
        }
    }

    public final void fpAssignAtlasVisible(boolean z) {
        this.mapVisible = z;
        Window window = getWindow();
        if (window != null) {
            float f = z ? 1.0f : 0.0f;
            if (window.getAttributes().alpha == f) {
                return;
            }
            WindowManager.LayoutParams attributes = window.getAttributes();
            attributes.alpha = f;
            window.setAttributes(attributes);
        }
    }

    public final void setTurnCardOverlay(int xPercent, int yPercent, int sizePercent) {
        ClusterTurnCardView clusterTurnCardView = this.turnCardView;
        if (clusterTurnCardView != null) {
            clusterTurnCardView.setLayout(xPercent, yPercent, sizePercent);
        }
    }

    public final void setTurnCardNightMode(boolean night) {
        ClusterTurnCardView clusterTurnCardView = this.turnCardView;
        if (clusterTurnCardView != null) {
            clusterTurnCardView.setNightMode(night);
        }
    }

    public final void setTurnCardOpacity(int percent) {
        ClusterTurnCardView clusterTurnCardView = this.turnCardView;
        if (clusterTurnCardView != null) {
            clusterTurnCardView.setOpacity(percent);
        }
    }

    public final void setTurnCardGuidance(ClusterTurnGuidance guidance) {
        ClusterTurnCardView clusterTurnCardView = this.turnCardView;
        if (clusterTurnCardView != null) {
            clusterTurnCardView.setGuidance(guidance);
        }
    }

    /* JADX INFO: compiled from: ClusterMapPresentation.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\b\u001a\u0004\u0018\u00010\t2\u0006\u0010\n\u001a\u00020\u000bJ\u000e\u0010\f\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u000bJ\u000e\u0010\r\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u000bJ\u000e\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\tR\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/shilapi/xcertplay/ClusterMapPresentation$Companion;", "", "<init>", "()V", "TAG", "", "PROJECTION_TICK_MILLIS", "", "findDisplay", "Landroid/view/Display;", "context", "Landroid/content/Context;", "describeDisplays", "diagnosticReport", "sizeOf", "Landroid/graphics/Point;", "display", "common"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final Display findDisplay(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            DisplayManager displayManager = (DisplayManager) context.getSystemService(DisplayManager.class);
            Object obj = null;
            Display[] displays = displayManager != null ? displayManager.getDisplays("android.hardware.display.category.PRESENTATION") : null;
            boolean z = false;
            if (displays == null) {
                displays = new Display[0];
            }
            ArrayList arrayList = new ArrayList();
            for (Display display : displays) {
                if (display.isValid() && display.getDisplayId() != 0) {
                    arrayList.add(display);
                }
            }
            ArrayList arrayList2 = arrayList;
            int i = context.getSharedPreferences("zcplay_cluster", 0).getInt("display_id", -1);
            if (i <= 0) {
                if (GeelyClusterDisplay.supported$default(GeelyClusterDisplay.INSTANCE, (String) null, (String) null, (String) null, 7, (Object) null)) {
                    for (Object obj2 : arrayList2) {
                        Display display2 = (Display) obj2;
                        Companion companion = ClusterMapPresentation.INSTANCE;
                        Intrinsics.checkNotNull(display2);
                        Point pointSizeOf = companion.sizeOf(display2);
                        if (GeelyClusterDisplay.INSTANCE.matches(display2, pointSizeOf.x, pointSizeOf.y)) {
                            obj = obj2;
                            break;
                        }
                    }
                    return (Display) obj;
                }
                Object obj3 = null;
                for (Object obj4 : arrayList2) {
                    Regex regex = new Regex("cluster|instrument|hud", RegexOption.IGNORE_CASE);
                    String name = ((Display) obj4).getName();
                    Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                    if (regex.containsMatchIn(name)) {
                        if (z) {
                            return (Display) obj;
                        }
                        z = true;
                        obj3 = obj4;
                    }
                }
                if (z) {
                    obj = obj3;
                }
                return (Display) obj;
            }
            for (Object obj5 : arrayList2) {
                if (((Display) obj5).getDisplayId() == i) {
                    obj = obj5;
                    break;
                }
            }
            return (Display) obj;
        }

        public final String describeDisplays(Context context) {
            Display[] displays;
            Intrinsics.checkNotNullParameter(context, "context");
            DisplayManager displayManager = (DisplayManager) context.getSystemService(DisplayManager.class);
            String strJoinToString$default = (displayManager == null || (displays = displayManager.getDisplays()) == null) ? null : ArraysKt.joinToString$default(displays, (CharSequence) null, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1() { // from class: com.shilapi.xcertplay.ClusterMapPresentation$Companion$$ExternalSyntheticLambda0
                public final Object invoke(Object obj) {
                    return ClusterMapPresentation.Companion.describeDisplays$lambda$4((Display) obj);
                }
            }, 31, (Object) null);
            return strJoinToString$default == null ? "" : strJoinToString$default;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final CharSequence describeDisplays$lambda$4(Display display) {
            Companion companion = ClusterMapPresentation.INSTANCE;
            Intrinsics.checkNotNull(display);
            Point pointSizeOf = companion.sizeOf(display);
            return display.getDisplayId() + ":" + display.getName() + " " + pointSizeOf.x + "x" + pointSizeOf.y + " flags=" + display.getFlags() + " valid=" + display.isValid();
        }

        /* JADX WARN: Code duplicated, block: B:12:0x00a3  */
        public final String diagnosticReport(Context context) {
            String str;
            Intrinsics.checkNotNullParameter(context, "context");
            StringBuilder sb = new StringBuilder();
            sb.append("clusterEnabled=" + AirPlayPersistence.INSTANCE.loadClusterMapEnabled(context));
            sb.append('\n');
            sb.append("allDisplays=" + ClusterMapPresentation.INSTANCE.describeDisplays(context));
            sb.append('\n');
            DisplayManager displayManager = (DisplayManager) context.getSystemService(DisplayManager.class);
            Display[] displays = displayManager != null ? displayManager.getDisplays("android.hardware.display.category.PRESENTATION") : null;
            if (displays == null) {
                displays = new Display[0];
            }
            sb.append("presentationDisplayIds=" + ArraysKt.joinToString$default(displays, (CharSequence) null, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1() { // from class: com.shilapi.xcertplay.ClusterMapPresentation$Companion$$ExternalSyntheticLambda1
                public final Object invoke(Object obj) {
                    return ClusterMapPresentation.Companion.diagnosticReport$lambda$7$lambda$5((Display) obj);
                }
            }, 31, (Object) null));
            sb.append('\n');
            Display displayFindDisplay = ClusterMapPresentation.INSTANCE.findDisplay(context);
            if (displayFindDisplay != null) {
                str = displayFindDisplay.getDisplayId() + ":" + displayFindDisplay.getName();
                if (str == null) {
                    str = "none";
                }
            } else {
                str = "none";
            }
            sb.append("selectedCluster=" + str);
            return sb.toString();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final CharSequence diagnosticReport$lambda$7$lambda$5(Display display) {
            return String.valueOf(display.getDisplayId());
        }

        public final Point sizeOf(Display display) {
            Intrinsics.checkNotNullParameter(display, "display");
            Point point = new Point();
            display.getRealSize(point);
            return point;
        }
    }
}
