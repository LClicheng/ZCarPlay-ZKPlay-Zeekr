package com.zcplay.ext.blindspot;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.view.TextureView;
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
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002B\u001b\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bJr\u0010\r\u001a\u00020\u000e2\u001e\u0010\u000f\u001a\u001a\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u000e0\u00102\u0018\u0010\u0013\u001a\u0014\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u000e0\u00142\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00162\u0012\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u000e0\u00182\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0016H\u0016J\n\u0010\u001a\u001a\u0004\u0018\u00010\u0011H\u0016J\u0018\u0010\u001b\u001a\u00020\u000e2\u0006\u0010\u001c\u001a\u00020\u00122\u0006\u0010\u001d\u001a\u00020\u0012H\u0016J\u0010\u0010\u001e\u001a\u00020\u000e2\u0006\u0010\u001f\u001a\u00020 H\u0016J\u0010\u0010!\u001a\u00020\u000e2\u0006\u0010\"\u001a\u00020\u0011H\u0016J\b\u0010#\u001a\u00020$H\u0016R\u0014\u0010\t\u001a\u00020\nX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006%"}, d2 = {"Lcom/zcplay/ext/blindspot/BlindSpotDewarpGlView;", "Landroid/view/TextureView;", "Lcom/zcplay/ext/blindspot/BlindSpotGlSurfaceHost;", "context", "Landroid/content/Context;", "host", "Lcom/zcplay/plugin/sdk/PluginRuntimeHost;", "<init>", "(Landroid/content/Context;Lcom/zcplay/plugin/sdk/PluginRuntimeHost;)V", "engine", "Lcom/zcplay/ext/blindspot/BlindSpotDewarpGlEngine;", "getEngine", "()Lcom/zcplay/ext/blindspot/BlindSpotDewarpGlEngine;", "setCallbacks", "", "onAvailable", "Lkotlin/Function3;", "Landroid/graphics/SurfaceTexture;", "", "onSizeChanged", "Lkotlin/Function2;", "onDestroyed", "Lkotlin/Function0;", "onFrameUpdated", "Lkotlin/Function1;", "onUnavailable", "currentCameraSurfaceTexture", "setCameraFrameSize", "w", "h", "updateBlindSpotSpec", "spec", "Lcom/zcplay/ext/blindspot/BlindSpotRenderSpec;", "renewCameraInput", "previous", "asView", "Landroid/view/View;", BlindSpotExtensionPlugin.MODULE_ID}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class BlindSpotDewarpGlView extends TextureView implements BlindSpotGlSurfaceHost {
    private final BlindSpotDewarpGlEngine engine;

    public /* synthetic */ BlindSpotDewarpGlView(Context context, PluginRuntimeHost pluginRuntimeHost, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i & 2) != 0 ? null : pluginRuntimeHost);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BlindSpotDewarpGlView(Context context, PluginRuntimeHost pluginRuntimeHost) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.engine = new BlindSpotDewarpGlEngine(RangesKt.coerceAtLeast(context.getResources().getDisplayMetrics().density, 0.75f), pluginRuntimeHost, false, true);
        setOpaque(true);
        setSurfaceTextureListener(new TextureView.SurfaceTextureListener() { // from class: com.zcplay.ext.blindspot.BlindSpotDewarpGlView.1
            @Override // android.view.TextureView.SurfaceTextureListener
            public void onSurfaceTextureUpdated(SurfaceTexture surface) {
                Intrinsics.checkNotNullParameter(surface, "surface");
            }

            @Override // android.view.TextureView.SurfaceTextureListener
            public void onSurfaceTextureAvailable(SurfaceTexture surface, int width, int height) {
                Intrinsics.checkNotNullParameter(surface, "surface");
                BlindSpotDewarpGlView.this.getEngine().fpLaunchGlSess(surface, width, height);
            }

            @Override // android.view.TextureView.SurfaceTextureListener
            public void onSurfaceTextureSizeChanged(SurfaceTexture surface, int width, int height) {
                Intrinsics.checkNotNullParameter(surface, "surface");
                BlindSpotDewarpGlView.this.getEngine().fpOpOnViewportResized(width, height);
            }

            @Override // android.view.TextureView.SurfaceTextureListener
            public boolean onSurfaceTextureDestroyed(SurfaceTexture surface) {
                Intrinsics.checkNotNullParameter(surface, "surface");
                BlindSpotDewarpGlView.this.getEngine().fpHaltGlSess(0L);
                return true;
            }
        });
    }

    @Override // com.zcplay.ext.blindspot.BlindSpotGlSurfaceHost
    public BlindSpotDewarpGlEngine getEngine() {
        return this.engine;
    }

    @Override // com.zcplay.ext.blindspot.BlindSpotGlSurfaceHost
    public void setCallbacks(Function3<? super SurfaceTexture, ? super Integer, ? super Integer, Unit> onAvailable, Function2<? super Integer, ? super Integer, Unit> onSizeChanged, Function0<Unit> onDestroyed, Function1<? super SurfaceTexture, Unit> onFrameUpdated, Function0<Unit> onUnavailable) {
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
        if (!isAvailable() || getSurfaceTexture() == null || getEngine().fpHoldsLiveSess()) {
            return;
        }
        BlindSpotDewarpGlEngine engine = getEngine();
        SurfaceTexture surfaceTexture = getSurfaceTexture();
        Intrinsics.checkNotNull(surfaceTexture);
        engine.fpLaunchGlSess(surfaceTexture, RangesKt.coerceAtLeast(getWidth(), 1), RangesKt.coerceAtLeast(getHeight(), 1));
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
