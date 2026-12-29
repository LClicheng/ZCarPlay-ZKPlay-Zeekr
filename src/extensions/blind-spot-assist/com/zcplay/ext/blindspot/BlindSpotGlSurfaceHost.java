package com.zcplay.ext.blindspot;

import android.graphics.SurfaceTexture;
import android.view.View;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: BlindSpotDewarpGlView.kt */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b`\u0018\u00002\u00020\u0001Jr\u0010\u0006\u001a\u00020\u00072\u001e\u0010\b\u001a\u001a\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00070\t2\u0018\u0010\f\u001a\u0014\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00070\r2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00070\u000f2\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00070\u00112\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00070\u000fH&J\n\u0010\u0013\u001a\u0004\u0018\u00010\nH&J\u0018\u0010\u0014\u001a\u00020\u00072\u0006\u0010\u0015\u001a\u00020\u000b2\u0006\u0010\u0016\u001a\u00020\u000bH&J\u0010\u0010\u0017\u001a\u00020\u00072\u0006\u0010\u0018\u001a\u00020\u0019H&J\u0010\u0010\u001a\u001a\u00020\u00072\u0006\u0010\u001b\u001a\u00020\nH&J\b\u0010\u001c\u001a\u00020\u001dH&R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u001eÀ\u0006\u0003"}, d2 = {"Lcom/zcplay/ext/blindspot/BlindSpotGlSurfaceHost;", "", "engine", "Lcom/zcplay/ext/blindspot/BlindSpotDewarpGlEngine;", "getEngine", "()Lcom/zcplay/ext/blindspot/BlindSpotDewarpGlEngine;", "setCallbacks", "", "onAvailable", "Lkotlin/Function3;", "Landroid/graphics/SurfaceTexture;", "", "onSizeChanged", "Lkotlin/Function2;", "onDestroyed", "Lkotlin/Function0;", "onFrameUpdated", "Lkotlin/Function1;", "onUnavailable", "currentCameraSurfaceTexture", "setCameraFrameSize", "w", "h", "updateBlindSpotSpec", "spec", "Lcom/zcplay/ext/blindspot/BlindSpotRenderSpec;", "renewCameraInput", "previous", "asView", "Landroid/view/View;", BlindSpotExtensionPlugin.MODULE_ID}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface BlindSpotGlSurfaceHost {
    View asView();

    SurfaceTexture currentCameraSurfaceTexture();

    BlindSpotDewarpGlEngine getEngine();

    void renewCameraInput(SurfaceTexture previous);

    void setCallbacks(Function3<? super SurfaceTexture, ? super Integer, ? super Integer, Unit> onAvailable, Function2<? super Integer, ? super Integer, Unit> onSizeChanged, Function0<Unit> onDestroyed, Function1<? super SurfaceTexture, Unit> onFrameUpdated, Function0<Unit> onUnavailable);

    void setCameraFrameSize(int w, int h);

    void updateBlindSpotSpec(BlindSpotRenderSpec spec);
}
