package com.zcplay.ext.blindspot;

import android.content.Context;
import android.graphics.Rect;
import android.graphics.SurfaceTexture;
import android.view.Surface;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.View;
import com.zcplay.plugin.sdk.PluginRuntimeHost;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: BlindSpotDewarpGlView.kt */
@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u0000 -2\u00020\u00012\u00020\u0002:\u0001-B%\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJr\u0010\u0016\u001a\u00020\u00172\u001e\u0010\u0018\u001a\u001a\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00170\u00192\u0018\u0010\u001b\u001a\u0014\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00170\u001c2\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00170\u001e2\u0012\u0010\u001f\u001a\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u00170 2\f\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00170\u001eH\u0016J\n\u0010\"\u001a\u0004\u0018\u00010\u001aH\u0016J\u0018\u0010#\u001a\u00020\u00172\u0006\u0010$\u001a\u00020\u00132\u0006\u0010%\u001a\u00020\u0013H\u0016J\u0010\u0010&\u001a\u00020\u00172\u0006\u0010'\u001a\u00020(H\u0016J\u0010\u0010)\u001a\u00020\u00172\u0006\u0010*\u001a\u00020\u001aH\u0016J\b\u0010+\u001a\u00020,H\u0016R\u0014\u0010\u000b\u001a\u00020\fX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u000e\u0010\u000f\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006."}, d2 = {"Lcom/zcplay/ext/blindspot/BlindSpotDewarpSurfaceView;", "Landroid/view/SurfaceView;", "Lcom/zcplay/ext/blindspot/BlindSpotGlSurfaceHost;", "context", "Landroid/content/Context;", "host", "Lcom/zcplay/plugin/sdk/PluginRuntimeHost;", "hudProjection", "", "<init>", "(Landroid/content/Context;Lcom/zcplay/plugin/sdk/PluginRuntimeHost;Z)V", "engine", "Lcom/zcplay/ext/blindspot/BlindSpotDewarpGlEngine;", "getEngine", "()Lcom/zcplay/ext/blindspot/BlindSpotDewarpGlEngine;", "surfaceValid", "activeHolderSurface", "Landroid/view/Surface;", "surfaceW", "", "surfaceH", "startedForCurrentSurface", "setCallbacks", "", "onAvailable", "Lkotlin/Function3;", "Landroid/graphics/SurfaceTexture;", "onSizeChanged", "Lkotlin/Function2;", "onDestroyed", "Lkotlin/Function0;", "onFrameUpdated", "Lkotlin/Function1;", "onUnavailable", "currentCameraSurfaceTexture", "setCameraFrameSize", "w", "h", "updateBlindSpotSpec", "spec", "Lcom/zcplay/ext/blindspot/BlindSpotRenderSpec;", "renewCameraInput", "previous", "asView", "Landroid/view/View;", "Companion", BlindSpotExtensionPlugin.MODULE_ID}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class BlindSpotDewarpSurfaceView extends SurfaceView implements BlindSpotGlSurfaceHost {
    private static final long SURFACE_DESTROY_DETACH_TIMEOUT_MS = 180;
    private Surface activeHolderSurface;
    private final BlindSpotDewarpGlEngine engine;
    private boolean startedForCurrentSurface;
    private int surfaceH;
    private boolean surfaceValid;
    private int surfaceW;

    public /* synthetic */ BlindSpotDewarpSurfaceView(Context context, PluginRuntimeHost pluginRuntimeHost, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i & 2) != 0 ? null : pluginRuntimeHost, (i & 4) != 0 ? false : z);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BlindSpotDewarpSurfaceView(Context context, PluginRuntimeHost pluginRuntimeHost, boolean z) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.engine = new BlindSpotDewarpGlEngine(RangesKt.coerceAtLeast(context.getResources().getDisplayMetrics().density, 0.75f), pluginRuntimeHost, true, true);
        setZOrderMediaOverlay(true);
        getHolder().setFormat(z ? -3 : -1);
        getHolder().addCallback(new SurfaceHolder.Callback() { // from class: com.zcplay.ext.blindspot.BlindSpotDewarpSurfaceView.1
            /* JADX WARN: Code duplicated, block: B:10:0x003d  */
            /* JADX WARN: Code duplicated, block: B:18:0x0063  */
            @Override // android.view.SurfaceHolder.Callback
            public void surfaceCreated(SurfaceHolder holder) {
                int width;
                int height;
                Intrinsics.checkNotNullParameter(holder, "holder");
                BlindSpotDewarpSurfaceView.this.activeHolderSurface = holder.getSurface();
                BlindSpotDewarpSurfaceView.this.surfaceValid = true;
                BlindSpotDewarpSurfaceView.this.startedForCurrentSurface = false;
                Rect surfaceFrame = holder.getSurfaceFrame();
                BlindSpotDewarpSurfaceView blindSpotDewarpSurfaceView = BlindSpotDewarpSurfaceView.this;
                if (surfaceFrame != null) {
                    Integer numValueOf = Integer.valueOf(surfaceFrame.width());
                    if (numValueOf.intValue() <= 0) {
                        numValueOf = null;
                    }
                    if (numValueOf != null) {
                        width = numValueOf.intValue();
                    } else {
                        width = BlindSpotDewarpSurfaceView.this.getWidth();
                    }
                } else {
                    width = BlindSpotDewarpSurfaceView.this.getWidth();
                }
                blindSpotDewarpSurfaceView.surfaceW = width;
                BlindSpotDewarpSurfaceView blindSpotDewarpSurfaceView2 = BlindSpotDewarpSurfaceView.this;
                if (surfaceFrame != null) {
                    Integer numValueOf2 = Integer.valueOf(surfaceFrame.height());
                    Integer num = numValueOf2.intValue() > 0 ? numValueOf2 : null;
                    if (num != null) {
                        height = num.intValue();
                    } else {
                        height = BlindSpotDewarpSurfaceView.this.getHeight();
                    }
                } else {
                    height = BlindSpotDewarpSurfaceView.this.getHeight();
                }
                blindSpotDewarpSurfaceView2.surfaceH = height;
            }

            @Override // android.view.SurfaceHolder.Callback
            public void surfaceChanged(SurfaceHolder holder, int format, int width, int height) {
                Intrinsics.checkNotNullParameter(holder, "holder");
                BlindSpotDewarpSurfaceView.this.activeHolderSurface = holder.getSurface();
                BlindSpotDewarpSurfaceView.this.surfaceValid = true;
                BlindSpotDewarpSurfaceView.this.surfaceW = RangesKt.coerceAtLeast(width, 1);
                BlindSpotDewarpSurfaceView.this.surfaceH = RangesKt.coerceAtLeast(height, 1);
                if (BlindSpotDewarpSurfaceView.this.startedForCurrentSurface) {
                    BlindSpotDewarpSurfaceView.this.getEngine().fpOpOnViewportResized(BlindSpotDewarpSurfaceView.this.surfaceW, BlindSpotDewarpSurfaceView.this.surfaceH);
                    return;
                }
                Surface surface = holder.getSurface();
                if (surface == null || !surface.isValid()) {
                    return;
                }
                BlindSpotDewarpSurfaceView.this.startedForCurrentSurface = true;
                BlindSpotDewarpSurfaceView.this.getEngine().fpLaunchGlSess(surface, BlindSpotDewarpSurfaceView.this.surfaceW, BlindSpotDewarpSurfaceView.this.surfaceH);
            }

            @Override // android.view.SurfaceHolder.Callback
            public void surfaceDestroyed(SurfaceHolder holder) {
                Intrinsics.checkNotNullParameter(holder, "holder");
                BlindSpotDewarpSurfaceView.this.surfaceValid = false;
                BlindSpotDewarpSurfaceView.this.activeHolderSurface = null;
                BlindSpotDewarpSurfaceView.this.startedForCurrentSurface = false;
                BlindSpotDewarpSurfaceView.this.getEngine().fpHaltGlSess(BlindSpotDewarpSurfaceView.SURFACE_DESTROY_DETACH_TIMEOUT_MS);
            }
        });
    }

    @Override // com.zcplay.ext.blindspot.BlindSpotGlSurfaceHost
    public BlindSpotDewarpGlEngine getEngine() {
        return this.engine;
    }

    @Override // com.zcplay.ext.blindspot.BlindSpotGlSurfaceHost
    public void setCallbacks(Function3<? super SurfaceTexture, ? super Integer, ? super Integer, Unit> onAvailable, Function2<? super Integer, ? super Integer, Unit> onSizeChanged, Function0<Unit> onDestroyed, Function1<? super SurfaceTexture, Unit> onFrameUpdated, Function0<Unit> onUnavailable) {
        Surface surface;
        Intrinsics.checkNotNullParameter(onAvailable, "onAvailable");
        Intrinsics.checkNotNullParameter(onSizeChanged, "onSizeChanged");
        Intrinsics.checkNotNullParameter(onDestroyed, "onDestroyed");
        Intrinsics.checkNotNullParameter(onFrameUpdated, "onFrameUpdated");
        Intrinsics.checkNotNullParameter(onUnavailable, "onUnavailable");
        getEngine().setCallbacks(onAvailable, onSizeChanged, onDestroyed, onFrameUpdated, onUnavailable);
        SurfaceTexture surfaceTextureCurrentCameraSurfaceTexture = getEngine().currentCameraSurfaceTexture();
        if (surfaceTextureCurrentCameraSurfaceTexture != null) {
            onAvailable.invoke(surfaceTextureCurrentCameraSurfaceTexture, Integer.valueOf(getEngine().getViewportW()), Integer.valueOf(getEngine().getViewportH()));
            return;
        }
        if (!this.surfaceValid || this.startedForCurrentSurface || getEngine().fpHoldsLiveSess() || (surface = this.activeHolderSurface) == null || !surface.isValid() || this.surfaceW <= 0 || this.surfaceH <= 0) {
            return;
        }
        this.startedForCurrentSurface = true;
        getEngine().fpLaunchGlSess(surface, this.surfaceW, this.surfaceH);
    }

    @Override // com.zcplay.ext.blindspot.BlindSpotGlSurfaceHost
    public SurfaceTexture currentCameraSurfaceTexture() {
        return getEngine().currentCameraSurfaceTexture();
    }

    @Override // com.zcplay.ext.blindspot.BlindSpotGlSurfaceHost
    public void setCameraFrameSize(int w, int h) {
        getEngine().setCameraFrameSize(w, h);
    }

    @Override // com.zcplay.ext.blindspot.BlindSpotGlSurfaceHost
    public void updateBlindSpotSpec(BlindSpotRenderSpec spec) {
        Intrinsics.checkNotNullParameter(spec, "spec");
        getEngine().updateBlindSpotSpec(spec);
    }

    @Override // com.zcplay.ext.blindspot.BlindSpotGlSurfaceHost
    public void renewCameraInput(SurfaceTexture previous) {
        Intrinsics.checkNotNullParameter(previous, "previous");
        getEngine().renewCameraInput(previous);
    }

    @Override // com.zcplay.ext.blindspot.BlindSpotGlSurfaceHost
    public View asView() {
        return this;
    }
}
