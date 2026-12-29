package com.zcplay.ext.blindspot;

import android.app.Activity;
import android.util.DisplayMetrics;
import android.widget.FrameLayout;
import com.zcplay.plugin.sdk.PluginRuntimeHost;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: BlindSpotFloatingWindowView.kt */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0017\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\b\u0010\u0014\u001a\u00020\u0015H\u0014J(\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\f2\u0006\u0010\u0018\u001a\u00020\f2\u0006\u0010\u0019\u001a\u00020\f2\u0006\u0010\u001a\u001a\u00020\fH\u0014J.\u0010\u001b\u001a\u00020\u00152\u0006\u0010\u001c\u001a\u00020\f2\u0006\u0010\u001d\u001a\u00020\f2\u0006\u0010\u001e\u001a\u00020\f2\u0006\u0010\u001f\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\u000fJ\u0006\u0010 \u001a\u00020\u0015J\u0006\u0010!\u001a\u00020\u0015J\u0006\u0010\"\u001a\u00020\u000fJ\u0006\u0010#\u001a\u00020\u0015J\u0006\u0010$\u001a\u00020\fJ\u0006\u0010%\u001a\u00020\fJ\b\u0010&\u001a\u00020\u0015H\u0014J\u0010\u0010'\u001a\u00020\u00152\u0006\u0010(\u001a\u00020\fH\u0014J\b\u0010)\u001a\u00020\u000fH\u0016J\b\u0010*\u001a\u00020\u000fH\u0016J\"\u0010+\u001a\u00020\u000f2\u0006\u0010,\u001a\u00020-2\u0006\u0010.\u001a\u00020/2\b\u00100\u001a\u0004\u0018\u000101H\u0016J\b\u00102\u001a\u00020\u0015H\u0016J\u0014\u00103\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\f04H\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0013X\u0082\u000e¢\u0006\u0002\n\u0000¨\u00065"}, d2 = {"Lcom/zcplay/ext/blindspot/BlindSpotCarPlayOverlayView;", "Landroid/widget/FrameLayout;", "Lcom/zcplay/ext/blindspot/BlindSpotController$MainDisplayOverlayHost;", "activity", "Landroid/app/Activity;", "host", "Lcom/zcplay/plugin/sdk/PluginRuntimeHost;", "<init>", "(Landroid/app/Activity;Lcom/zcplay/plugin/sdk/PluginRuntimeHost;)V", "boundsStore", "Lcom/zcplay/ext/blindspot/BlindSpotWindowBoundsStore;", "viewportW", "", "viewportH", "sessionVisible", "", "hostResumed", "destroyed", "floatingWindow", "Lcom/zcplay/ext/blindspot/BlindSpotFloatingWindowView;", "onAttachedToWindow", "", "onSizeChanged", "w", "h", "oldw", "oldh", "onHostLayoutChanged", "viewportWidth", "viewportHeight", "reservedTopPx", "darkMode", "onHostResume", "onHostPause", "onBackPressed", "onHostDestroy", "floatingButtonWidthPx", "floatingButtonHeightPx", "onDetachedFromWindow", "onWindowVisibilityChanged", "visibility", "isReadyForBlindSpot", "isFloatingWindowShowing", "showOrUpdateBlindSpot", "cameraId", "", "spec", "Lcom/zcplay/ext/blindspot/BlindSpotRenderSpec;", "source", "Lcom/zcplay/ext/blindspot/BlindSpotDewarpGlEngine;", "collapseBlindSpotFloatingWindow", "liveViewportPx", "Lkotlin/Pair;", BlindSpotExtensionPlugin.MODULE_ID}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class BlindSpotCarPlayOverlayView extends FrameLayout implements BlindSpotController.MainDisplayOverlayHost {
    private final Activity activity;
    private final BlindSpotWindowBoundsStore boundsStore;
    private boolean destroyed;
    private BlindSpotFloatingWindowView floatingWindow;
    private final PluginRuntimeHost host;
    private boolean hostResumed;
    private boolean sessionVisible;
    private int viewportH;
    private int viewportW;

    public final int floatingButtonHeightPx() {
        return 0;
    }

    public final int floatingButtonWidthPx() {
        return 0;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BlindSpotCarPlayOverlayView(Activity activity, PluginRuntimeHost pluginRuntimeHost) {
        super(activity);
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(pluginRuntimeHost, "host");
        this.activity = activity;
        this.host = pluginRuntimeHost;
        this.boundsStore = new BlindSpotWindowBoundsStore(pluginRuntimeHost.pluginPreferences(BlindSpotExtensionPlugin.EXTENSION_ID));
        this.sessionVisible = true;
        setClipChildren(false);
        setClipToPadding(false);
        setClickable(false);
        setFocusable(false);
        BlindSpotController.INSTANCE.fpMemoPeerActivity(activity);
        BlindSpotController.INSTANCE.fpEnrollMainPanelPeer(this);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.destroyed) {
            return;
        }
        BlindSpotController.INSTANCE.fpMemoPeerActivity(this.activity);
        BlindSpotController.INSTANCE.fpEnrollMainPanelPeer(this);
        post(new Runnable() { // from class: com.zcplay.ext.blindspot.BlindSpotCarPlayOverlayView$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                BlindSpotCarPlayOverlayView.onAttachedToWindow$lambda$0(this.f$0);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onAttachedToWindow$lambda$0(BlindSpotCarPlayOverlayView blindSpotCarPlayOverlayView) {
        if (!blindSpotCarPlayOverlayView.destroyed && blindSpotCarPlayOverlayView.isAttachedToWindow() && blindSpotCarPlayOverlayView.hasWindowFocus()) {
            blindSpotCarPlayOverlayView.hostResumed = true;
            BlindSpotController.INSTANCE.fpReconcileLiveDestNow();
        }
    }

    @Override // android.view.View
    protected void onSizeChanged(int w, int h, int oldw, int oldh) {
        super.onSizeChanged(w, h, oldw, oldh);
        if (!(w == oldw && h == oldh) && w > 0 && h > 0) {
            this.viewportW = w;
            this.viewportH = h;
            BlindSpotFloatingWindowView blindSpotFloatingWindowView = this.floatingWindow;
            if (blindSpotFloatingWindowView != null) {
                blindSpotFloatingWindowView.onHostViewportChanged(w, h);
            }
        }
    }

    public final void onHostLayoutChanged(int viewportWidth, int viewportHeight, int reservedTopPx, boolean darkMode, boolean sessionVisible) {
        if (this.destroyed) {
            return;
        }
        if (viewportWidth > 0) {
            this.viewportW = viewportWidth;
        }
        if (viewportHeight > 0) {
            this.viewportH = viewportHeight;
        }
        this.sessionVisible = sessionVisible;
        if (!sessionVisible) {
            collapseBlindSpotFloatingWindow();
            BlindSpotController.onMainWindowHidden$default(BlindSpotController.INSTANCE, this, null, 2, null);
            return;
        }
        Pair<Integer, Integer> pairFpOpLiveViewportPx = fpOpLiveViewportPx();
        int iIntValue = ((Number) pairFpOpLiveViewportPx.component1()).intValue();
        int iIntValue2 = ((Number) pairFpOpLiveViewportPx.component2()).intValue();
        BlindSpotFloatingWindowView blindSpotFloatingWindowView = this.floatingWindow;
        if (blindSpotFloatingWindowView != null) {
            blindSpotFloatingWindowView.onHostViewportChanged(iIntValue, iIntValue2);
        }
        if (sessionVisible && this.hostResumed) {
            BlindSpotController.INSTANCE.fpReconcileLiveDestNow();
        }
    }

    public final void onHostResume() {
        if (this.destroyed) {
            return;
        }
        this.hostResumed = true;
        BlindSpotController.INSTANCE.fpMemoPeerActivity(this.activity);
        BlindSpotController.INSTANCE.fpEnrollMainPanelPeer(this);
        BlindSpotController.INSTANCE.fpReconcileLiveDestNow();
    }

    public final void onHostPause() {
        this.hostResumed = false;
        collapseBlindSpotFloatingWindow();
        BlindSpotController.onMainWindowHidden$default(BlindSpotController.INSTANCE, this, null, 2, null);
    }

    public final boolean onBackPressed() {
        if (this.floatingWindow == null) {
            return false;
        }
        collapseBlindSpotFloatingWindow();
        BlindSpotController.onMainWindowHidden$default(BlindSpotController.INSTANCE, this, null, 2, null);
        return true;
    }

    public final void onHostDestroy() {
        this.destroyed = true;
        this.hostResumed = false;
        collapseBlindSpotFloatingWindow();
        BlindSpotController.INSTANCE.fpWithdrawMainPanelPeer(this);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.hostResumed = false;
        collapseBlindSpotFloatingWindow();
        BlindSpotCarPlayOverlayView blindSpotCarPlayOverlayView = this;
        BlindSpotController.onMainWindowHidden$default(BlindSpotController.INSTANCE, blindSpotCarPlayOverlayView, null, 2, null);
        if (this.destroyed) {
            BlindSpotController.INSTANCE.fpWithdrawMainPanelPeer(blindSpotCarPlayOverlayView);
        }
    }

    @Override // android.view.View
    protected void onWindowVisibilityChanged(int visibility) {
        super.onWindowVisibilityChanged(visibility);
        if (this.destroyed) {
            return;
        }
        if (visibility == 0) {
            BlindSpotController.INSTANCE.fpMemoPeerActivity(this.activity);
            BlindSpotController.INSTANCE.fpEnrollMainPanelPeer(this);
            BlindSpotController.INSTANCE.fpReconcileLiveDestNow();
            return;
        }
        collapseBlindSpotFloatingWindow();
    }

    @Override // com.zcplay.ext.blindspot.BlindSpotController.MainDisplayOverlayHost
    public boolean isReadyForBlindSpot() {
        return !this.destroyed && this.hostResumed && isAttachedToWindow() && getWindowVisibility() == 0 && this.sessionVisible && !this.activity.isFinishing() && !this.activity.isDestroyed();
    }

    @Override // com.zcplay.ext.blindspot.BlindSpotController.MainDisplayOverlayHost
    public boolean isFloatingWindowShowing() {
        return this.floatingWindow != null;
    }

    @Override // com.zcplay.ext.blindspot.BlindSpotController.MainDisplayOverlayHost
    public boolean showOrUpdateBlindSpot(String cameraId, final BlindSpotRenderSpec spec, BlindSpotDewarpGlEngine source) {
        Intrinsics.checkNotNullParameter(cameraId, "cameraId");
        Intrinsics.checkNotNullParameter(spec, "spec");
        if (!isReadyForBlindSpot()) {
            return false;
        }
        BlindSpotFloatingWindowView blindSpotFloatingWindowView = this.floatingWindow;
        if ((blindSpotFloatingWindowView != null ? blindSpotFloatingWindowView.getSharedSource() : null) != source) {
            collapseBlindSpotFloatingWindow();
        }
        BlindSpotFloatingWindowView blindSpotFloatingWindowView2 = this.floatingWindow;
        if (blindSpotFloatingWindowView2 != null) {
            blindSpotFloatingWindowView2.setVisibility(this.sessionVisible ? 0 : 8);
            blindSpotFloatingWindowView2.startOrUpdateLive(cameraId, spec);
            return true;
        }
        Pair<Integer, Integer> pairFpOpLiveViewportPx = fpOpLiveViewportPx();
        int iIntValue = ((Number) pairFpOpLiveViewportPx.component1()).intValue();
        int iIntValue2 = ((Number) pairFpOpLiveViewportPx.component2()).intValue();
        BlindSpotFloatingWindowView blindSpotFloatingWindowView3 = new BlindSpotFloatingWindowView(this.activity, this.host, this.boundsStore, new Function0() { // from class: com.zcplay.ext.blindspot.BlindSpotCarPlayOverlayView$$ExternalSyntheticLambda1
            public final Object invoke() {
                return BlindSpotCarPlayOverlayView.showOrUpdateBlindSpot$lambda$1(this.f$0, spec);
            }
        }, new Function0() { // from class: com.zcplay.ext.blindspot.BlindSpotCarPlayOverlayView$$ExternalSyntheticLambda2
            public final Object invoke() {
                return BlindSpotCarPlayOverlayView.showOrUpdateBlindSpot$lambda$4(this.f$0);
            }
        }, new Function0() { // from class: com.zcplay.ext.blindspot.BlindSpotCarPlayOverlayView$$ExternalSyntheticLambda3
            public final Object invoke() {
                return BlindSpotCarPlayOverlayView.showOrUpdateBlindSpot$lambda$5(this.f$0);
            }
        }, new Function1() { // from class: com.zcplay.ext.blindspot.BlindSpotCarPlayOverlayView$$ExternalSyntheticLambda4
            public final Object invoke(Object obj) {
                return BlindSpotCarPlayOverlayView.showOrUpdateBlindSpot$lambda$6(this.f$0, ((Boolean) obj).booleanValue());
            }
        }, source);
        this.floatingWindow = blindSpotFloatingWindowView3;
        blindSpotFloatingWindowView3.setVisibility(this.sessionVisible ? 0 : 8);
        addView(blindSpotFloatingWindowView3, new FrameLayout.LayoutParams(-2, -2));
        blindSpotFloatingWindowView3.applyInitialBounds(iIntValue, iIntValue2);
        blindSpotFloatingWindowView3.startOrUpdateLive(cameraId, spec);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit showOrUpdateBlindSpot$lambda$1(BlindSpotCarPlayOverlayView blindSpotCarPlayOverlayView, BlindSpotRenderSpec blindSpotRenderSpec) {
        BlindSpotController.INSTANCE.fpEnterCalibrationModal(blindSpotCarPlayOverlayView.activity, blindSpotRenderSpec.fpVerifyRhSide());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit showOrUpdateBlindSpot$lambda$4(BlindSpotCarPlayOverlayView blindSpotCarPlayOverlayView) {
        List listListSecondaryDisplays$default = BlindSpotDeviceScanner.listSecondaryDisplays$default(BlindSpotDeviceScanner.INSTANCE, blindSpotCarPlayOverlayView.activity, false, 2, null);
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listListSecondaryDisplays$default, 10));
        Iterator it = listListSecondaryDisplays$default.iterator();
        while (it.hasNext()) {
            arrayList.add(Integer.valueOf(((BlindSpotDisplayOption) it.next()).getDisplayId()));
        }
        ArrayList arrayList2 = arrayList;
        if (!arrayList2.isEmpty()) {
            Set setMinus = SetsKt.minus(BlindSpotPrefs.INSTANCE.fpPanelIds(blindSpotCarPlayOverlayView.activity, arrayList2), 0);
            boolean zFpMultiPanelEnabled = BlindSpotPrefs.INSTANCE.fpMultiPanelEnabled(blindSpotCarPlayOverlayView.activity);
            if (!zFpMultiPanelEnabled) {
                setMinus = SetsKt.setOf(CollectionsKt.first(arrayList2));
            } else {
                Set set = setMinus;
                if (!(set instanceof Collection) || !set.isEmpty()) {
                    Iterator it2 = set.iterator();
                    do {
                        if (!it2.hasNext()) {
                            setMinus = SetsKt.plus(setMinus, CollectionsKt.first(arrayList2));
                            break;
                        }
                    } while (!arrayList2.contains(Integer.valueOf(((Number) it2.next()).intValue())));
                } else {
                    setMinus = SetsKt.plus(setMinus, CollectionsKt.first(arrayList2));
                    break;
                }
            }
            BlindSpotPrefs.saveDisplays$default(BlindSpotPrefs.INSTANCE, blindSpotCarPlayOverlayView.activity, setMinus, null, zFpMultiPanelEnabled, 4, null);
            blindSpotCarPlayOverlayView.host.notifySettingsChanged();
            BlindSpotController.INSTANCE.fpReconcileLiveDestNow();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit showOrUpdateBlindSpot$lambda$5(BlindSpotCarPlayOverlayView blindSpotCarPlayOverlayView) {
        blindSpotCarPlayOverlayView.collapseBlindSpotFloatingWindow();
        BlindSpotController.onMainWindowHidden$default(BlindSpotController.INSTANCE, blindSpotCarPlayOverlayView, null, 2, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit showOrUpdateBlindSpot$lambda$6(BlindSpotCarPlayOverlayView blindSpotCarPlayOverlayView, boolean z) {
        blindSpotCarPlayOverlayView.collapseBlindSpotFloatingWindow();
        BlindSpotController.INSTANCE.fpOnMainViewportHidden(blindSpotCarPlayOverlayView, Boolean.valueOf(z));
        return Unit.INSTANCE;
    }

    @Override // com.zcplay.ext.blindspot.BlindSpotController.MainDisplayOverlayHost
    public void collapseBlindSpotFloatingWindow() {
        BlindSpotFloatingWindowView blindSpotFloatingWindowView = this.floatingWindow;
        if (blindSpotFloatingWindowView == null) {
            return;
        }
        this.floatingWindow = null;
        try {
            Result.Companion companion = Result.Companion;
            BlindSpotCarPlayOverlayView blindSpotCarPlayOverlayView = this;
            blindSpotFloatingWindowView.destroy();
            Result.constructor-impl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            Result.constructor-impl(ResultKt.createFailure(th));
        }
        try {
            Result.Companion companion3 = Result.Companion;
            BlindSpotCarPlayOverlayView blindSpotCarPlayOverlayView2 = this;
            removeView(blindSpotFloatingWindowView);
            Result.constructor-impl(Unit.INSTANCE);
        } catch (Throwable th2) {
            Result.Companion companion4 = Result.Companion;
            Result.constructor-impl(ResultKt.createFailure(th2));
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x001e A[PHI: r1
      0x001e: PHI (r1v10 java.lang.Integer) = (r1v2 java.lang.Integer), (r1v5 java.lang.Integer) binds: [B:6:0x001c, B:12:0x0034] A[DONT_GENERATE, DONT_INLINE]] */
    private final Pair<Integer, Integer> fpOpLiveViewportPx() {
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
            numValueOf = Integer.valueOf(this.viewportW);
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
            Integer numValueOf3 = Integer.valueOf(this.viewportH);
            Integer num = numValueOf3.intValue() > 0 ? numValueOf3 : null;
            iIntValue2 = num != null ? num.intValue() : displayMetrics.heightPixels;
        }
        return TuplesKt.to(Integer.valueOf(iIntValue), Integer.valueOf(iIntValue2));
    }
}
