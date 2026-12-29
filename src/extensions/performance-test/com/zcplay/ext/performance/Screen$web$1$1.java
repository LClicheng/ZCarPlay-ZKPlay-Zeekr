package com.zcplay.ext.performance;

import android.webkit.RenderProcessGoneDetail;
import android.webkit.ValueCallback;
import android.webkit.WebResourceRequest;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: PerformancePlugin.kt */
@Metadata(d1 = {"\u00001\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\u0018\u0010\b\u001a\u00020\t2\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u000bH\u0016J\u0018\u0010\f\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u000eH\u0016¨\u0006\u000f"}, d2 = {"com/zcplay/ext/performance/Screen$web$1$1", "Landroid/webkit/WebViewClient;", "shouldOverrideUrlLoading", "", "view", "Landroid/webkit/WebView;", "request", "Landroid/webkit/WebResourceRequest;", "onPageFinished", "", "url", "", "onRenderProcessGone", "detail", "Landroid/webkit/RenderProcessGoneDetail;", "ext-performance"}, k = SoundProfile.ELECTRIC, mv = {SoundProfile.V8, SoundProfile.V8, SoundProfile.FLAT6}, xi = 48)
public final class Screen$web$1$1 extends WebViewClient {
    final /* synthetic */ boolean $cluster;
    final /* synthetic */ Screen this$0;

    @Override // android.webkit.WebViewClient
    public boolean shouldOverrideUrlLoading(WebView view, WebResourceRequest request) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(request, "request");
        return true;
    }

    Screen$web$1$1(Screen screen, boolean z) {
        this.this$0 = screen;
        this.$cluster = z;
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0123  */
    /* JADX WARN: Instruction removed from duplicated block: B:25:0x0123, please report this as an issue */
    @Override // android.webkit.WebViewClient
    public void onPageFinished(final WebView view, String url) throws JSONException {
        Object obj;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(url, "url");
        if (this.this$0.closed) {
            return;
        }
        if ((this.$cluster ? this.this$0.dash : this.this$0.main) != view) {
            return;
        }
        boolean zFpPullFractionalPedals = PerformancePrefs.INSTANCE.fpPullFractionalPedals(this.this$0.activity);
        boolean zFpPullRollout1Ft = PerformancePrefs.INSTANCE.fpPullRollout1Ft(this.this$0.activity);
        String strFpPullDashFitProfile = PerformancePrefs.INSTANCE.fpPullDashFitProfile(this.this$0.activity);
        view.evaluateJavascript("init(" + this.$cluster + "," + zFpPullFractionalPedals + "," + zFpPullRollout1Ft + "," + JSONObject.quote(strFpPullDashFitProfile) + ")", null);
        if (!this.$cluster) {
            view.evaluateJavascript("panelState(" + this.this$0.getInstrument().getReady() + ")", null);
            view.evaluateJavascript("soundState(" + PerformanceRuntime.INSTANCE.fpSoundPhaseJson(this.this$0.activity) + ")", null);
            this.this$0.fpOfferStageCatalog();
            String strFpFetchReferenceBest = PerformanceRuntime.INSTANCE.fpFetchReferenceBest();
            String strFpFetchFinalCompleteSlice = PerformanceRuntime.INSTANCE.fpFetchFinalCompleteSlice();
            if (strFpFetchFinalCompleteSlice != null) {
                if (PerformanceRuntime.INSTANCE.fpVerifyTestLive()) {
                    view.evaluateJavascript("setBest(" + strFpFetchReferenceBest + ")", null);
                    view.evaluateJavascript("receive(" + strFpFetchFinalCompleteSlice + ")", null);
                } else {
                    try {
                        Result.Companion companion = Result.Companion;
                        Screen$web$1$1 screen$web$1$1 = this;
                        obj = Result.constructor-impl(Boolean.valueOf(Intrinsics.areEqual(new JSONObject(strFpFetchFinalCompleteSlice).optString("phase"), "DONE")));
                    } catch (Throwable th) {
                        Result.Companion companion2 = Result.Companion;
                        obj = Result.constructor-impl(ResultKt.createFailure(th));
                    }
                    if (Result.isFailure-impl(obj)) {
                        obj = false;
                    }
                    if (((Boolean) obj).booleanValue()) {
                        view.evaluateJavascript("setBest(" + strFpFetchReferenceBest + ")", null);
                        view.evaluateJavascript("receive(" + strFpFetchFinalCompleteSlice + ")", null);
                    }
                }
            }
        }
        if (this.$cluster) {
            view.evaluateJavascript("setBest(" + PerformanceRuntime.INSTANCE.fpFetchReferenceBest() + ")", null);
            String strFpFetchFinalMiniSlice = PerformanceRuntime.INSTANCE.fpFetchFinalMiniSlice();
            if (strFpFetchFinalMiniSlice != null) {
                view.evaluateJavascript("receive(" + strFpFetchFinalMiniSlice + ")", null);
            }
            final Screen screen = this.this$0;
            view.evaluateJavascript("!!document.querySelector('#dash .waiting, #dashContent .timing')", new ValueCallback() { // from class: com.zcplay.ext.performance.Screen$web$1$1$$ExternalSyntheticLambda0
                @Override // android.webkit.ValueCallback
                public final void onReceiveValue(Object obj2) {
                    Screen$web$1$1.onPageFinished$lambda$2(screen, view, (String) obj2);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onPageFinished$lambda$2(final Screen screen, final WebView webView, String str) {
        if (Intrinsics.areEqual(str, "true") && screen.dash == webView && !screen.closed) {
            webView.postVisualStateCallback(1L, new WebView.VisualStateCallback() { // from class: com.zcplay.ext.performance.Screen$web$1$1$onPageFinished$3$1
                @Override // android.webkit.WebView.VisualStateCallback
                public void onComplete(long requestId) {
                    InstrumentReadout instrumentReadout;
                    if (screen.dash != webView || screen.closed || (instrumentReadout = screen.readout) == null) {
                        return;
                    }
                    instrumentReadout.setVisibility(8);
                }
            });
        }
    }

    @Override // android.webkit.WebViewClient
    public boolean onRenderProcessGone(WebView view, RenderProcessGoneDetail detail) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(detail, "detail");
        if (view == this.this$0.dash) {
            this.this$0.dash = null;
            this.this$0.dispose(view);
            InstrumentReadout instrumentReadout = this.this$0.readout;
            if (instrumentReadout == null) {
                return true;
            }
            instrumentReadout.setVisibility(0);
            instrumentReadout.update(PerformanceRuntime.INSTANCE.fpFetchFinalMiniSlice());
            return true;
        }
        if (view != this.this$0.main) {
            return true;
        }
        this.this$0.finish();
        return true;
    }
}
