package com.zcplay.ext.performance;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.res.Configuration;
import android.graphics.drawable.ColorDrawable;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import android.view.WindowInsets;
import android.view.WindowInsetsController;
import android.view.WindowManager;
import android.webkit.WebView;
import android.widget.FrameLayout;
import android.widget.Toast;
import com.zcplay.plugin.sdk.PluginRegistry;
import com.zcplay.plugin.sdk.PluginRuntimeHost;
import com.zcplay.shell.api.ActivityDelegate;
import java.io.File;
import java.io.OutputStream;
import java.nio.charset.Charset;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.io.CloseableKt;
import kotlin.io.FilesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: PerformancePlugin.kt */
@Metadata(d1 = {"\u0000½\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\u0015\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n*\u00011\b\u0000\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u00103\u001a\u00020\b2\u0006\u00104\u001a\u00020\u0015H\u0002J\u0010\u00105\u001a\u00020\b2\u0006\u00106\u001a\u00020\u0015H\u0002J\u0006\u00107\u001a\u00020\bJ\u000e\u00108\u001a\u00020\b2\u0006\u00109\u001a\u00020\u0015J\u000e\u0010:\u001a\u00020\b2\u0006\u0010;\u001a\u00020\u0015J\u001e\u0010<\u001a\u00020\b2\u0006\u0010=\u001a\u00020\u00152\u0006\u0010>\u001a\u00020\u00152\u0006\u0010?\u001a\u00020\u001cJ\u000e\u0010@\u001a\u00020\b2\u0006\u00109\u001a\u00020\u0015J\u0010\u0010A\u001a\u00020\b2\u0006\u00109\u001a\u00020\u0015H\u0002J\u0012\u0010B\u001a\u00020\b2\b\u0010C\u001a\u0004\u0018\u00010DH\u0016J\b\u0010E\u001a\u00020\bH\u0002J\b\u0010F\u001a\u00020\bH\u0016J\u0010\u0010G\u001a\u00020\b2\u0006\u0010H\u001a\u00020\u001cH\u0016J\u001a\u0010I\u001a\u00020\b2\u0006\u0010J\u001a\u00020\u001c2\b\u0010K\u001a\u0004\u0018\u00010LH\u0016J\u0018\u0010M\u001a\u00020\u00172\u0006\u0010N\u001a\u00020O2\u0006\u0010P\u001a\u00020\u001cH\u0003J\b\u0010Q\u001a\u00020\bH\u0002J\u0010\u0010R\u001a\u00020\b2\u0006\u0010S\u001a\u00020\u0015H\u0002J\u0016\u0010T\u001a\u00020\b2\f\u0010U\u001a\b\u0012\u0004\u0012\u00020\u00150VH\u0002J\u0010\u0010W\u001a\u00020\b2\u0006\u0010X\u001a\u00020\"H\u0002J-\u0010Y\u001a\u00020\b2\u0006\u0010Z\u001a\u00020*2\u000e\u0010[\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00150\\2\u0006\u0010]\u001a\u00020^H\u0016¢\u0006\u0002\u0010_J\u0010\u0010`\u001a\u00020\b2\u0006\u00109\u001a\u00020\u0015H\u0002J\u0010\u0010a\u001a\u00020\b2\u0006\u0010b\u001a\u00020,H\u0002J\b\u0010c\u001a\u00020\bH\u0002J\"\u0010d\u001a\u00020\b2\u0006\u0010Z\u001a\u00020*2\u0006\u0010e\u001a\u00020*2\b\u0010f\u001a\u0004\u0018\u00010gH\u0016J\u0010\u0010h\u001a\u00020i2\u0006\u0010N\u001a\u00020OH\u0002J\b\u0010j\u001a\u00020\bH\u0002J\u0010\u0010k\u001a\u00020\b2\u0006\u0010M\u001a\u00020\u0017H\u0002J\b\u0010l\u001a\u00020\bH\u0016J\b\u0010m\u001a\u00020\bH\u0016J\b\u0010n\u001a\u00020\bH\u0002J\b\u0010o\u001a\u00020\u001cH\u0016J\u0006\u0010p\u001a\u00020\bJ\u0006\u0010q\u001a\u00020\bJ\b\u0010r\u001a\u00020\bH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\r\u001a\n \u000f*\u0004\u0018\u00010\u000e0\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0018\u001a\u0004\u0018\u00010\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0019\u001a\u0004\u0018\u00010\u001aX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u001cX\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010\u001d\u001a\u00020\u001e¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0010\u0010!\u001a\u0004\u0018\u00010\"X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020\u001cX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020\u001cX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010%\u001a\u00020\u001cX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010&\u001a\u00020\u001cX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010'\u001a\u0004\u0018\u00010(X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010)\u001a\u00020*X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010+\u001a\u00020,X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010-\u001a\u00020\u001cX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010.\u001a\u00020\u001cX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010/\u001a\u00020*X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u00100\u001a\u000201X\u0082\u0004¢\u0006\u0004\n\u0002\u00102¨\u0006s"}, d2 = {"Lcom/zcplay/ext/performance/Screen;", "Lcom/zcplay/shell/api/ActivityDelegate;", "activity", "Landroid/app/Activity;", "host", "Lcom/zcplay/plugin/sdk/PluginRuntimeHost;", "release", "Lkotlin/Function1;", "", "<init>", "(Landroid/app/Activity;Lcom/zcplay/plugin/sdk/PluginRuntimeHost;Lkotlin/jvm/functions/Function1;)V", "ui", "Landroid/os/Handler;", "worker", "Ljava/util/concurrent/ExecutorService;", "kotlin.jvm.PlatformType", "results", "Lcom/zcplay/ext/performance/Results;", "stages", "Lcom/zcplay/ext/performance/CustomStageStore;", "page", "", "main", "Landroid/webkit/WebView;", "dash", "readout", "Lcom/zcplay/ext/performance/InstrumentReadout;", "confirming", "", "instrument", "Lcom/zcplay/ext/performance/Instrument;", "getInstrument", "()Lcom/zcplay/ext/performance/Instrument;", "pending", "Lcom/zcplay/ext/performance/Target;", "visible", "closed", "replaced", "explicitExit", "link", "Lcom/zcplay/ext/performance/ReportLink;", "shareGeneration", "", "exportId", "", "exportAsPng", "busy", "attempt", "watch", "com/zcplay/ext/performance/Screen$watch$1", "Lcom/zcplay/ext/performance/Screen$watch$1;", "toast", "s", "emit", "js", "refreshClusterFitLayout", "onRuntimeToast", "message", "onSoundStateChanged", "stateJson", "onRuntimeFrame", "fullFrame", "compactFrame", "terminal", "onRuntimeAborted", "problem", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "immersive", "onResume", "onWindowFocusChanged", "hasFocus", "onMultiWindowModeChanged", "isInMultiWindowMode", "newConfig", "Landroid/content/res/Configuration;", "web", "context", "Landroid/content/Context;", "cluster", "pushStageList", "command", "input", "handleSoundCommand", "parts", "", "start", "target", "onRequestPermissionsResult", "requestCode", "permissions", "", "grantResults", "", "(I[Ljava/lang/String;[I)V", "abort", "share", "id", "closeLink", "onActivityResult", "resultCode", "data", "Landroid/content/Intent;", "makeDashboard", "Landroid/view/View;", "removeDashboard", "dispose", "onStart", "onStop", "dismissExit", "onBackPressed", "detachForReplacement", "finish", "onDestroy", "ext-performance"}, k = SoundProfile.ELECTRIC, mv = {SoundProfile.V8, SoundProfile.V8, SoundProfile.FLAT6}, xi = 48)
public final class Screen implements ActivityDelegate {
    private final Activity activity;
    private int attempt;
    private boolean busy;
    private volatile boolean closed;
    private boolean confirming;
    private WebView dash;
    private boolean explicitExit;
    private boolean exportAsPng;
    private long exportId;
    private final Instrument instrument;
    private ReportLink link;
    private WebView main;
    private String page;
    private Target pending;
    private InstrumentReadout readout;
    private final Function1<Screen, Unit> release;
    private boolean replaced;
    private final Results results;
    private int shareGeneration;
    private final CustomStageStore stages;
    private final Handler ui;
    private boolean visible;
    private final Screen$watch$1 watch;
    private final ExecutorService worker;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v2, types: [com.zcplay.ext.performance.Screen$watch$1] */
    public Screen(Activity activity, PluginRuntimeHost pluginRuntimeHost, Function1<? super Screen, Unit> function1) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(function1, "release");
        this.activity = activity;
        this.release = function1;
        this.ui = new Handler(Looper.getMainLooper());
        this.worker = Executors.newSingleThreadExecutor();
        this.results = PerformanceRuntime.INSTANCE.fpResultsRepo(activity);
        this.stages = PerformanceRuntime.INSTANCE.fpStageRepo(activity);
        this.page = "";
        this.instrument = new Instrument(activity, pluginRuntimeHost, new Screen$instrument$1(this), new Screen$instrument$2(this), new Function1() { // from class: com.zcplay.ext.performance.Screen$$ExternalSyntheticLambda8
            public final Object invoke(Object obj) {
                return Screen.instrument$lambda$0(this.f$0, ((Boolean) obj).booleanValue());
            }
        });
        this.exportAsPng = true;
        this.watch = new Runnable() { // from class: com.zcplay.ext.performance.Screen$watch$1
            @Override // java.lang.Runnable
            public void run() {
                if (this.this$0.closed) {
                    return;
                }
                if (!PluginRegistry.INSTANCE.isExtensionLoaded(SamplingKt.PERFORMANCE) || SamplingKt.fpOpWheels() == null) {
                    if (this.this$0.visible) {
                        this.this$0.toast(SamplingKt.fpOpWheels() == null ? SamplingKt.fpAxleHint(!PerformanceLanguageKt.fpOpPerformanceChinese(this.this$0.activity)) : "性能测试授权已结束");
                    }
                    PerformanceRuntime.INSTANCE.fpAbortSess(null);
                    this.this$0.finish();
                    return;
                }
                Double dFpActiveSessHeartbeat = PerformanceRuntime.INSTANCE.fpActiveSessHeartbeat();
                if (dFpActiveSessHeartbeat != null && SamplingKt.fpOpNowSeconds() - dFpActiveSessHeartbeat.doubleValue() > 5.0d) {
                    PerformanceRuntime.INSTANCE.fpAbortSess("读取车辆信号超时");
                }
                if (this.this$0.visible || PerformanceRuntime.INSTANCE.fpVerifyTestLive()) {
                    this.this$0.ui.postDelayed(this, 500L);
                }
            }
        };
    }

    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
    }

    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        return super.onKeyDown(i, keyEvent);
    }

    public void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
    }

    public void onPause() {
        super.onPause();
    }

    public void onPictureInPictureModeChanged(boolean z, Configuration configuration) {
        super.onPictureInPictureModeChanged(z, configuration);
    }

    /* JADX INFO: renamed from: fpFetchInstrument, reason: from getter */
    public final Instrument getInstrument() {
        return this.instrument;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit instrument$lambda$0(Screen screen, boolean z) {
        if (!screen.closed && screen.visible) {
            screen.emit("panelState(" + z + ")");
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void toast(String s) {
        Toast.makeText(this.activity, s, 1).show();
    }

    private final void emit(String js) {
        WebView webView = this.main;
        if (webView != null) {
            webView.evaluateJavascript(js, null);
        }
    }

    public final void fpSyncDashFitGrid() {
        this.ui.post(new Runnable() { // from class: com.zcplay.ext.performance.Screen$$ExternalSyntheticLambda21
            @Override // java.lang.Runnable
            public final void run() {
                Screen.refreshClusterFitLayout$lambda$1(this.f$0);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void refreshClusterFitLayout$lambda$1(Screen screen) {
        screen.instrument.fpSyncFitGrid();
        WebView webView = screen.dash;
        if (webView != null) {
            webView.evaluateJavascript("layout()", null);
        }
    }

    public final void onRuntimeToast(String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        if (this.closed || !this.visible) {
            return;
        }
        toast(message);
    }

    public final void onSoundStateChanged(String stateJson) {
        Intrinsics.checkNotNullParameter(stateJson, "stateJson");
        if (this.closed || !this.visible) {
            return;
        }
        emit("soundState(" + stateJson + ")");
    }

    public final void onRuntimeFrame(String fullFrame, String compactFrame, boolean terminal) {
        Intrinsics.checkNotNullParameter(fullFrame, "fullFrame");
        Intrinsics.checkNotNullParameter(compactFrame, "compactFrame");
        if (this.closed) {
            return;
        }
        if (terminal) {
            fpOpDismissExit();
        }
        InstrumentReadout instrumentReadout = this.readout;
        if (instrumentReadout != null) {
            if (instrumentReadout.getVisibility() != 0) {
                instrumentReadout = null;
            }
            if (instrumentReadout != null) {
                instrumentReadout.update(compactFrame);
            }
        }
        if (this.visible) {
            emit("receive(" + fullFrame + ")");
        }
        WebView webView = this.dash;
        if (webView != null) {
            webView.evaluateJavascript("receive(" + compactFrame + ")", null);
        }
    }

    public final void onRuntimeAborted(String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        if (this.closed) {
            return;
        }
        fpOpDismissExit();
        InstrumentReadout instrumentReadout = this.readout;
        if (instrumentReadout != null) {
            instrumentReadout.update(null);
        }
        this.attempt++;
        this.busy = false;
        this.pending = null;
        WebView webView = this.dash;
        if (webView != null) {
            webView.evaluateJavascript("problem(" + JSONObject.quote(message) + ")", null);
        }
        problem(message);
    }

    private final void problem(String message) {
        if (this.visible) {
            emit("problem(" + JSONObject.quote(message) + ")");
            toast(message);
        }
    }

    public void onCreate(Bundle savedInstanceState) {
        if (SamplingKt.fpOpWheels() == null) {
            toast(SamplingKt.fpAxleHint(!PerformanceLanguageKt.fpOpPerformanceChinese(this.activity)));
            finish();
            return;
        }
        File fileAssetsDirFor = PluginRegistry.INSTANCE.assetsDirFor(SamplingKt.PERFORMANCE);
        if (fileAssetsDirFor == null) {
            throw new IllegalArgumentException("Required value was null.".toString());
        }
        this.page = FilesKt.readText$default(new File(fileAssetsDirFor, "performance.html"), (Charset) null, 1, (Object) null);
        this.activity.getWindow().setBackgroundDrawable(new ColorDrawable(-16777216));
        this.activity.getWindow().addFlags(128);
        WebView webViewFpOpWeb = fpOpWeb(this.activity, false);
        this.main = webViewFpOpWeb;
        this.activity.setContentView(webViewFpOpWeb);
        fpOpImmersive();
        PerformanceRuntime.INSTANCE.fpMountSurface(this, this.activity);
    }

    private final void fpOpImmersive() {
        if (this.closed || this.activity.isFinishing()) {
            return;
        }
        Window window = this.activity.getWindow();
        if (Build.VERSION.SDK_INT >= 28) {
            WindowManager.LayoutParams attributes = window.getAttributes();
            if (attributes.layoutInDisplayCutoutMode != 1) {
                attributes.layoutInDisplayCutoutMode = 1;
                window.setAttributes(attributes);
            }
        }
        window.addFlags(Integer.MIN_VALUE);
        window.setStatusBarColor(-16777216);
        window.setNavigationBarColor(-16777216);
        if (Build.VERSION.SDK_INT >= 30) {
            window.setDecorFitsSystemWindows(false);
            WindowInsetsController insetsController = window.getInsetsController();
            if (insetsController != null) {
                insetsController.setSystemBarsBehavior(2);
                insetsController.hide(WindowInsets.Type.statusBars() | WindowInsets.Type.navigationBars());
                return;
            }
            return;
        }
        window.getDecorView().setSystemUiVisibility(5894);
    }

    public void onResume() {
        fpOpImmersive();
        emit("refreshClock()");
    }

    public void onWindowFocusChanged(boolean hasFocus) {
        if (hasFocus) {
            fpOpImmersive();
        }
    }

    public void onMultiWindowModeChanged(boolean isInMultiWindowMode, Configuration newConfig) {
        fpOpImmersive();
        emit("layout()");
    }

    private final WebView fpOpWeb(Context context, boolean z) {
        WebView webView = new WebView(context);
        webView.setBackgroundColor(-16777216);
        webView.getSettings().setJavaScriptEnabled(true);
        webView.getSettings().setAllowFileAccess(false);
        webView.getSettings().setAllowContentAccess(false);
        webView.getSettings().setBlockNetworkLoads(true);
        webView.getSettings().setTextZoom(100);
        webView.getSettings().setSupportZoom(false);
        webView.setVerticalScrollBarEnabled(false);
        webView.setHorizontalScrollBarEnabled(false);
        webView.setWebViewClient(new Screen$web$1$1(this, z));
        if (!z) {
            webView.addJavascriptInterface(new Screen$web$1$2(this), "ZK");
        }
        webView.loadDataWithBaseURL("https://performance.invalid/", this.page, "text/html", "UTF-8", null);
        return webView;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void fpOfferStageCatalog() {
        this.worker.execute(new Runnable() { // from class: com.zcplay.ext.performance.Screen$$ExternalSyntheticLambda18
            @Override // java.lang.Runnable
            public final void run() {
                Screen.pushStageList$lambda$7(this.f$0);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void pushStageList$lambda$7(final Screen screen) {
        Object obj;
        try {
            Result.Companion companion = Result.Companion;
            obj = Result.constructor-impl(screen.stages.fpOpToJsonArray().toString());
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
        if (Result.isFailure-impl(obj)) {
            obj = "[]";
        }
        Intrinsics.checkNotNullExpressionValue(obj, "getOrDefault(...)");
        final String str = (String) obj;
        screen.ui.post(new Runnable() { // from class: com.zcplay.ext.performance.Screen$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                Screen.pushStageList$lambda$7$lambda$6(this.f$0, str);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void pushStageList$lambda$7$lambda$6(Screen screen, String str) {
        if (screen.closed || !screen.visible) {
            return;
        }
        screen.emit("listStages(" + str + ")");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final void command(String input) throws JSONException {
        Target targetFpFetchFinalDest;
        Object obj;
        Integer intOrNull;
        Event event;
        Integer intOrNull2;
        Integer intOrNull3;
        CustomStage customStage;
        Object obj2;
        String str;
        Object obj3;
        Long longOrNull;
        List<String> listSplit$default = StringsKt.split$default(input, new char[]{':'}, false, 0, 6, (Object) null);
        String str2 = (String) CollectionsKt.getOrNull(listSplit$default, 1);
        final long jLongValue = (str2 == null || (longOrNull = StringsKt.toLongOrNull(str2)) == null) ? 0L : longOrNull.longValue();
        String str3 = listSplit$default.get(0);
        switch (str3.hashCode()) {
            case -1367724422:
                if (str3.equals("cancel")) {
                    abort("已取消，本次不计成绩");
                    return;
                }
                break;
            case -1274442605:
                if (str3.equals("finish")) {
                    PerformanceRuntime.INSTANCE.finishSession();
                    return;
                }
                break;
            case -950401643:
                if (str3.equals("markStart")) {
                    PerformanceRuntime.INSTANCE.fpFlagLaunchLine();
                    toast("已标定当前位置为赛道起点");
                    return;
                }
                break;
            case -277645082:
                if (str3.equals("unshare")) {
                    fpShutLink();
                    return;
                }
                break;
            case 101393:
                if (str3.equals("fit")) {
                    String strNormalize = ClusterFitMode.INSTANCE.normalize((String) CollectionsKt.getOrNull(listSplit$default, 1));
                    PerformancePrefs.INSTANCE.fpStoreDashFitProfile(this.activity, strNormalize);
                    fpSyncDashFitGrid();
                    toast(Intrinsics.areEqual(strNormalize, ClusterFitMode.FILL) ? "仪表画面：全宽铺满" : Intrinsics.areEqual(strNormalize, ClusterFitMode.CENTER_16_9) ? "仪表画面：居中 16:9" : "仪表画面：自动适配");
                    return;
                }
                break;
            case 3127582:
                if (str3.equals("exit")) {
                    if (!PerformanceRuntime.INSTANCE.fpVerifyTestLive() && !this.busy) {
                        this.explicitExit = true;
                        finish();
                        return;
                    } else {
                        if (this.confirming) {
                            return;
                        }
                        onBackPressed();
                        return;
                    }
                }
                break;
            case 3540569:
                if (str3.equals("stay")) {
                    fpOpDismissExit();
                    return;
                }
                break;
            case 106433028:
                if (str3.equals("panel")) {
                    this.instrument.toggle();
                    return;
                }
                break;
            case 109627663:
                if (str3.equals("sound")) {
                    fpProcessSoundCommand(listSplit$default);
                    return;
                }
                break;
            case 343979006:
                if (str3.equals("confirmExit")) {
                    if (this.confirming) {
                        this.explicitExit = true;
                        PerformanceRuntime.INSTANCE.fpAbortSess(null);
                        finish();
                    }
                    return;
                }
                break;
        }
        if (PerformanceRuntime.INSTANCE.fpVerifyTestLive() || this.busy || this.pending != null) {
            return;
        }
        String str4 = listSplit$default.get(0);
        switch (str4.hashCode()) {
            case -1270951115:
                if (str4.equals("clearRuns")) {
                    this.worker.execute(new Runnable() { // from class: com.zcplay.ext.performance.Screen$$ExternalSyntheticLambda14
                        @Override // java.lang.Runnable
                        public final void run() {
                            Screen.command$lambda$24(this.f$0);
                        }
                    });
                    break;
                }
                break;
            case -934411963:
                if (str4.equals("retest") && (targetFpFetchFinalDest = PerformanceRuntime.INSTANCE.fpFetchFinalDest()) != null) {
                    fpShutLink();
                    start(targetFpFetchFinalDest);
                }
                break;
            case -892494539:
                if (str4.equals("stages")) {
                    fpOfferStageCatalog();
                    break;
                }
                break;
            case 99339:
                if (str4.equals("del")) {
                    this.worker.execute(new Runnable() { // from class: com.zcplay.ext.performance.Screen$$ExternalSyntheticLambda13
                        @Override // java.lang.Runnable
                        public final void run() {
                            Screen.command$lambda$22(this.f$0, jLongValue);
                        }
                    });
                    break;
                }
                break;
            case 3322014:
                if (str4.equals("list")) {
                    this.worker.execute(new Runnable() { // from class: com.zcplay.ext.performance.Screen$$ExternalSyntheticLambda12
                        @Override // java.lang.Runnable
                        public final void run() {
                            Screen.command$lambda$20(this.f$0);
                        }
                    });
                    break;
                }
                break;
            case 3496342:
                if (str4.equals("read")) {
                    this.worker.execute(new Runnable() { // from class: com.zcplay.ext.performance.Screen$$ExternalSyntheticLambda15
                        @Override // java.lang.Runnable
                        public final void run() {
                            Screen.command$lambda$26(this.f$0, jLongValue);
                        }
                    });
                    break;
                }
                break;
            case 3522941:
                if (str4.equals("save")) {
                    this.exportId = jLongValue;
                    this.exportAsPng = false;
                    try {
                        Result.Companion companion = Result.Companion;
                        Screen screen = this;
                        Activity activity = this.activity;
                        Intent intent = new Intent("android.intent.action.CREATE_DOCUMENT");
                        intent.addCategory("android.intent.category.OPENABLE");
                        intent.setType("text/html");
                        intent.putExtra("android.intent.extra.TITLE", "ZCarPlay-Performance-" + jLongValue + ".html");
                        activity.startActivityForResult(intent, 4072);
                        obj = Result.constructor-impl(Unit.INSTANCE);
                    } catch (Throwable th) {
                        Result.Companion companion2 = Result.Companion;
                        obj = Result.constructor-impl(ResultKt.createFailure(th));
                    }
                    if (Result.exceptionOrNull-impl(obj) != null) {
                        toast("系统文件选择器不可用，请用手机扫码");
                    }
                    break;
                }
                break;
            case 108280125:
                if (str4.equals("range")) {
                    PerformancePrefs.INSTANCE.fpStoreFractionalPedals(this.activity, jLongValue == 1);
                    break;
                }
                break;
            case 109400031:
                if (str4.equals("share")) {
                    share(jLongValue);
                    break;
                }
                break;
            case 109757538:
                if (str4.equals("start")) {
                    String str5 = (String) CollectionsKt.getOrNull(listSplit$default, 1);
                    if (str5 == null || (intOrNull = StringsKt.toIntOrNull(str5)) == null || (event = (Event) CollectionsKt.getOrNull(Event.getEntries(), intOrNull.intValue())) == null) {
                        problem("请检查测试范围");
                    } else {
                        String str6 = (String) CollectionsKt.getOrNull(listSplit$default, 2);
                        if (str6 == null || (intOrNull2 = StringsKt.toIntOrNull(str6)) == null) {
                            problem("请检查测试范围");
                        } else {
                            int iIntValue = intOrNull2.intValue();
                            String str7 = (String) CollectionsKt.getOrNull(listSplit$default, 3);
                            if (str7 == null || (intOrNull3 = StringsKt.toIntOrNull(str7)) == null) {
                                problem("请检查测试范围");
                            } else {
                                int iIntValue2 = intOrNull3.intValue();
                                String str8 = (String) CollectionsKt.getOrNull(listSplit$default, 4);
                                if (str8 == null || StringsKt.isBlank(str8)) {
                                    str8 = null;
                                }
                                if (event == Event.LAP && iIntValue == 2 && str8 != null) {
                                    CustomStage customStageFind = this.stages.find(str8);
                                    if (customStageFind == null) {
                                        problem("自定义赛段不存在");
                                    } else {
                                        customStage = customStageFind;
                                    }
                                } else {
                                    customStage = null;
                                }
                                boolean z = PerformancePrefs.INSTANCE.fpPullRollout1Ft(this.activity) && (event == Event.LAUNCH || event == Event.DISTANCE);
                                try {
                                    Result.Companion companion3 = Result.Companion;
                                    Screen screen2 = this;
                                    obj2 = Result.constructor-impl(new Target(event, iIntValue, iIntValue2, z, customStage));
                                } catch (Throwable th2) {
                                    Result.Companion companion4 = Result.Companion;
                                    obj2 = Result.constructor-impl(ResultKt.createFailure(th2));
                                }
                                Target target = (Target) (Result.isFailure-impl(obj2) ? null : obj2);
                                if (target != null) {
                                    fpShutLink();
                                    boolean z2 = target.getEvent() == Event.LAP && !target.fpVerifyFreeStage();
                                    SharedPreferences sharedPreferences = this.activity.getSharedPreferences("performance_display", 0);
                                    if (this.activity.checkSelfPermission("android.permission.ACCESS_FINE_LOCATION") != 0 && (z2 || !sharedPreferences.getBoolean("asked", false))) {
                                        sharedPreferences.edit().putBoolean("asked", true).apply();
                                        this.pending = target;
                                        this.activity.requestPermissions(new String[]{"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION"}, 4071);
                                    } else {
                                        start(target);
                                    }
                                } else {
                                    problem("请检查测试范围");
                                }
                            }
                        }
                    }
                    break;
                }
                break;
            case 173045633:
                if (str4.equals("saveStage")) {
                    final String string = StringsKt.trim(StringsKt.substringAfter(input, "saveStage:", "")).toString();
                    this.worker.execute(new Runnable() { // from class: com.zcplay.ext.performance.Screen$$ExternalSyntheticLambda10
                        @Override // java.lang.Runnable
                        public final void run() {
                            Screen.command$lambda$14(this.f$0, string);
                        }
                    });
                    break;
                }
                break;
            case 803085747:
                if (str4.equals("delStage") && (str = (String) CollectionsKt.getOrNull(listSplit$default, 1)) != null) {
                    final String str9 = !StringsKt.isBlank(str) ? str : null;
                    if (str9 != null) {
                        this.worker.execute(new Runnable() { // from class: com.zcplay.ext.performance.Screen$$ExternalSyntheticLambda11
                            @Override // java.lang.Runnable
                            public final void run() throws JSONException {
                                Screen.command$lambda$18(this.f$0, str9);
                            }
                        });
                        break;
                    }
                }
                break;
            case 1377108401:
                if (str4.equals("rollout")) {
                    PerformancePrefs.INSTANCE.fpStoreRollout1Ft(this.activity, jLongValue == 1);
                    break;
                }
                break;
            case 1872800620:
                if (str4.equals("savePng")) {
                    this.exportId = jLongValue;
                    this.exportAsPng = true;
                    try {
                        Result.Companion companion5 = Result.Companion;
                        Screen screen3 = this;
                        Activity activity2 = this.activity;
                        Intent intent2 = new Intent("android.intent.action.CREATE_DOCUMENT");
                        intent2.addCategory("android.intent.category.OPENABLE");
                        intent2.setType("image/png");
                        intent2.putExtra("android.intent.extra.TITLE", "ZCarPlay-Performance-" + jLongValue + ".png");
                        activity2.startActivityForResult(intent2, 4072);
                        obj3 = Result.constructor-impl(Unit.INSTANCE);
                    } catch (Throwable th3) {
                        Result.Companion companion6 = Result.Companion;
                        obj3 = Result.constructor-impl(ResultKt.createFailure(th3));
                    }
                    if (Result.exceptionOrNull-impl(obj3) != null) {
                        toast("系统文件选择器不可用，请用手机扫码保存战报图");
                    }
                    break;
                }
                break;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void command$lambda$14(final Screen screen, String str) {
        Object obj;
        Object obj2;
        try {
            Result.Companion companion = Result.Companion;
            obj = Result.constructor-impl(PerformanceRuntime.INSTANCE.fpStoreCapturedStage(screen.activity, str));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
        if (Result.isFailure-impl(obj)) {
            obj = null;
        }
        final CustomStage customStage = (CustomStage) obj;
        try {
            Result.Companion companion3 = Result.Companion;
            obj2 = Result.constructor-impl(screen.stages.fpOpToJsonArray().toString());
        } catch (Throwable th2) {
            Result.Companion companion4 = Result.Companion;
            obj2 = Result.constructor-impl(ResultKt.createFailure(th2));
        }
        if (Result.isFailure-impl(obj2)) {
            obj2 = "[]";
        }
        Intrinsics.checkNotNullExpressionValue(obj2, "getOrDefault(...)");
        final String str2 = (String) obj2;
        screen.ui.post(new Runnable() { // from class: com.zcplay.ext.performance.Screen$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                Screen.command$lambda$14$lambda$13(this.f$0, str2, customStage);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void command$lambda$14$lambda$13(Screen screen, String str, CustomStage customStage) {
        if (screen.closed) {
            return;
        }
        screen.emit("listStages(" + str + ")");
        if (customStage != null) {
            screen.emit("stageSaved(" + JSONObject.quote(customStage.getName()) + ")");
            screen.toast("已保存自定义赛段：" + customStage.getName());
            return;
        }
        screen.toast("当前成绩缺少起终点 GPS，无法保存赛段");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void command$lambda$18(final Screen screen, String str) throws JSONException {
        Object obj;
        screen.stages.delete(str);
        try {
            Result.Companion companion = Result.Companion;
            obj = Result.constructor-impl(screen.stages.fpOpToJsonArray().toString());
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
        if (Result.isFailure-impl(obj)) {
            obj = "[]";
        }
        Intrinsics.checkNotNullExpressionValue(obj, "getOrDefault(...)");
        final String str2 = (String) obj;
        screen.ui.post(new Runnable() { // from class: com.zcplay.ext.performance.Screen$$ExternalSyntheticLambda22
            @Override // java.lang.Runnable
            public final void run() {
                Screen.command$lambda$18$lambda$17(this.f$0, str2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void command$lambda$18$lambda$17(Screen screen, String str) {
        if (screen.closed) {
            return;
        }
        screen.emit("listStages(" + str + ")");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void command$lambda$20(final Screen screen) {
        final String string = screen.results.index().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        screen.ui.post(new Runnable() { // from class: com.zcplay.ext.performance.Screen$$ExternalSyntheticLambda6
            @Override // java.lang.Runnable
            public final void run() {
                Screen.command$lambda$20$lambda$19(this.f$0, string);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void command$lambda$20$lambda$19(Screen screen, String str) {
        if (screen.closed) {
            return;
        }
        screen.emit("listRuns(" + str + ")");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void command$lambda$22(final Screen screen, long j) {
        screen.results.delete(j);
        final String string = screen.results.index().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        screen.ui.post(new Runnable() { // from class: com.zcplay.ext.performance.Screen$$ExternalSyntheticLambda3
            @Override // java.lang.Runnable
            public final void run() {
                Screen.command$lambda$22$lambda$21(this.f$0, string);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void command$lambda$22$lambda$21(Screen screen, String str) {
        if (screen.closed) {
            return;
        }
        screen.emit("listRuns(" + str + ")");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void command$lambda$24(final Screen screen) {
        screen.results.clearAll();
        screen.ui.post(new Runnable() { // from class: com.zcplay.ext.performance.Screen$$ExternalSyntheticLambda4
            @Override // java.lang.Runnable
            public final void run() {
                Screen.command$lambda$24$lambda$23(this.f$0);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void command$lambda$24$lambda$23(Screen screen) {
        if (screen.closed) {
            return;
        }
        screen.emit("listRuns([])");
        screen.toast("已清空所有历史记录");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void command$lambda$26(final Screen screen, long j) {
        final JSONObject jSONObject = screen.results.get(j);
        screen.ui.post(new Runnable() { // from class: com.zcplay.ext.performance.Screen$$ExternalSyntheticLambda9
            @Override // java.lang.Runnable
            public final void run() {
                Screen.command$lambda$26$lambda$25(this.f$0, jSONObject);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void command$lambda$26$lambda$25(Screen screen, JSONObject jSONObject) {
        if (screen.closed) {
            return;
        }
        screen.emit("showReport(" + jSONObject + ")");
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    private final void fpProcessSoundCommand(List<String> list) throws JSONException {
        String str;
        Integer intOrNull;
        String str2;
        Integer intOrNull2;
        String str3;
        Integer intOrNull3;
        String str4 = (String) CollectionsKt.getOrNull(list, 1);
        if (str4 != null) {
            switch (str4.hashCode()) {
                case -309425751:
                    if (str4.equals("profile") && (str = (String) CollectionsKt.getOrNull(list, 2)) != null && (intOrNull = StringsKt.toIntOrNull(str)) != null) {
                        intOrNull.intValue();
                        PerformanceRuntime.updateSoundConfig$default(PerformanceRuntime.INSTANCE, this.activity, null, intOrNull, null, null, null, 58, null);
                    }
                    break;
                case 3141:
                    if (str4.equals("bg")) {
                        PerformanceRuntime.updateSoundConfig$default(PerformanceRuntime.INSTANCE, this.activity, null, null, null, Boolean.valueOf(Intrinsics.areEqual(CollectionsKt.getOrNull(list, 2), "1")), null, 46, null);
                        break;
                    }
                    break;
                case 3551:
                    if (str4.equals("on")) {
                        PerformanceRuntime.updateSoundConfig$default(PerformanceRuntime.INSTANCE, this.activity, Boolean.valueOf(Intrinsics.areEqual(CollectionsKt.getOrNull(list, 2), "1")), null, null, null, null, 60, null);
                    }
                    break;
                case 116947:
                    if (str4.equals("vol") && (str2 = (String) CollectionsKt.getOrNull(list, 2)) != null && (intOrNull2 = StringsKt.toIntOrNull(str2)) != null) {
                        intOrNull2.intValue();
                        PerformanceRuntime.updateSoundConfig$default(PerformanceRuntime.INSTANCE, this.activity, null, null, intOrNull2, null, null, 54, null);
                    }
                    break;
                case 3357091:
                    if (str4.equals("mode") && (str3 = (String) CollectionsKt.getOrNull(list, 2)) != null && (intOrNull3 = StringsKt.toIntOrNull(str3)) != null) {
                        int iIntValue = intOrNull3.intValue();
                        if (iIntValue < 0 || iIntValue >= DriveMode.getEntries().size()) {
                            intOrNull3 = null;
                        }
                        Integer num = intOrNull3;
                        if (num != null) {
                            num.intValue();
                            PerformanceRuntime.updateSoundConfig$default(PerformanceRuntime.INSTANCE, this.activity, null, null, null, null, num, 30, null);
                        }
                    }
                    break;
                case 3545755:
                    if (str4.equals("sync")) {
                        emit("soundState(" + PerformanceRuntime.INSTANCE.fpSoundPhaseJson(this.activity) + ")");
                        break;
                    }
                    break;
            }
        }
    }

    private final void start(final Target target) {
        if (this.closed || !this.visible || this.busy || PerformanceRuntime.INSTANCE.fpVerifyTestLive()) {
            return;
        }
        if (SamplingKt.fpOpWheels() == null) {
            problem(SamplingKt.fpAxleHint(!PerformanceLanguageKt.fpOpPerformanceChinese(this.activity)));
            return;
        }
        this.busy = true;
        final int i = this.attempt + 1;
        this.attempt = i;
        this.worker.execute(new Runnable() { // from class: com.zcplay.ext.performance.Screen$$ExternalSyntheticLambda17
            @Override // java.lang.Runnable
            public final void run() {
                Screen.start$lambda$37(this.f$0, target, i);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void start$lambda$37(final Screen screen, final Target target, final int i) {
        Object obj;
        String string;
        try {
            Result.Companion companion = Result.Companion;
            JSONObject jSONObjectFpOpBest = screen.results.fpOpBest(target.getKey());
            if (jSONObjectFpOpBest == null || (string = jSONObjectFpOpBest.toString()) == null) {
                string = "null";
            }
            obj = Result.constructor-impl(string);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
        final String str = (String) (Result.isFailure-impl(obj) ? "null" : obj);
        screen.ui.post(new Runnable() { // from class: com.zcplay.ext.performance.Screen$$ExternalSyntheticLambda5
            @Override // java.lang.Runnable
            public final void run() {
                Screen.start$lambda$37$lambda$36(this.f$0, i, str, target);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void start$lambda$37$lambda$36(final Screen screen, int i, String str, Target target) {
        if (screen.busy && i == screen.attempt && !screen.closed && screen.visible) {
            screen.busy = false;
            if (!PluginRegistry.INSTANCE.isExtensionLoaded(SamplingKt.PERFORMANCE)) {
                screen.problem("性能测试授权已结束");
                return;
            }
            screen.emit("setBest(" + str + ")");
            WebView webView = screen.dash;
            if (webView != null) {
                webView.evaluateJavascript("setBest(" + str + ")", null);
            }
            PerformanceRuntime.INSTANCE.startSession(screen.activity, target, str, new Function1() { // from class: com.zcplay.ext.performance.Screen$$ExternalSyntheticLambda19
                public final Object invoke(Object obj) {
                    return Screen.start$lambda$37$lambda$36$lambda$35(this.f$0, (String) obj);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit start$lambda$37$lambda$36$lambda$35(Screen screen, String str) {
        Intrinsics.checkNotNullParameter(str, "errMsg");
        screen.abort(str);
        return Unit.INSTANCE;
    }

    public void onRequestPermissionsResult(int requestCode, String[] permissions, int[] grantResults) {
        Target target;
        Intrinsics.checkNotNullParameter(permissions, "permissions");
        Intrinsics.checkNotNullParameter(grantResults, "grantResults");
        if (requestCode == 4071 && (target = this.pending) != null) {
            this.pending = null;
            if (this.visible) {
                start(target);
            } else {
                abort("请重新开始");
            }
        }
    }

    private final void abort(String message) {
        fpOpDismissExit();
        InstrumentReadout instrumentReadout = this.readout;
        if (instrumentReadout != null) {
            instrumentReadout.update(null);
        }
        this.attempt++;
        this.busy = false;
        this.pending = null;
        PerformanceRuntime.INSTANCE.fpAbortSess(null);
        WebView webView = this.dash;
        if (webView != null) {
            webView.evaluateJavascript("problem(" + JSONObject.quote(message) + ")", null);
        }
        problem(message);
    }

    private final void share(final long id) {
        fpShutLink();
        final int i = this.shareGeneration;
        this.worker.execute(new Runnable() { // from class: com.zcplay.ext.performance.Screen$$ExternalSyntheticLambda20
            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                Screen.share$lambda$46(this.f$0, id, i);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:12:0x0025  */
    public static final void share$lambda$46(final Screen screen, final long j, final int i) throws JSONException {
        JSONObject jSONObjectFpOpBest;
        Object obj;
        byte[] bArr;
        Object obj2;
        String strOptString;
        JSONObject jSONObject = screen.results.get(j);
        if (jSONObject == null || (strOptString = jSONObject.optString("key")) == null) {
            jSONObjectFpOpBest = null;
        } else {
            if (StringsKt.isBlank(strOptString)) {
                strOptString = null;
            }
            if (strOptString != null) {
                jSONObjectFpOpBest = screen.results.fpOpBest(strOptString);
            } else {
                jSONObjectFpOpBest = null;
            }
        }
        if (jSONObject != null) {
            try {
                Result.Companion companion = Result.Companion;
                obj = Result.constructor-impl(ReportPosterRenderer.INSTANCE.fpPaintPng(jSONObject, jSONObjectFpOpBest));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj = Result.constructor-impl(ResultKt.createFailure(th));
            }
            if (Result.isFailure-impl(obj)) {
                obj = null;
            }
            bArr = (byte[]) obj;
        } else {
            bArr = null;
        }
        byte[] bArrFpDumpView = jSONObject != null ? ResultsKt.fpDumpView(jSONObject) : null;
        final ReportLink reportLink = bArrFpDumpView != null ? new ReportLink(bArrFpDumpView, bArr, j) : null;
        try {
            Result.Companion companion3 = Result.Companion;
            obj2 = Result.constructor-impl(reportLink != null ? reportLink.start() : null);
        } catch (Throwable th2) {
            Result.Companion companion4 = Result.Companion;
            obj2 = Result.constructor-impl(ResultKt.createFailure(th2));
        }
        final String str = (String) (Result.isFailure-impl(obj2) ? null : obj2);
        screen.ui.post(new Runnable() { // from class: com.zcplay.ext.performance.Screen$$ExternalSyntheticLambda2
            @Override // java.lang.Runnable
            public final void run() {
                Screen.share$lambda$46$lambda$45(i, screen, str, reportLink, j);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void share$lambda$46$lambda$45(final int i, final Screen screen, String str, ReportLink reportLink, long j) {
        if (i != screen.shareGeneration || screen.closed || !screen.visible || str == null) {
            if (reportLink != null) {
                reportLink.close();
            }
            if (screen.visible && !screen.closed && i == screen.shareGeneration) {
                screen.toast("没有可用的局域网，请使用离线成绩码或保存文件");
                return;
            }
            return;
        }
        screen.link = reportLink;
        screen.emit("shared(" + j + "," + JSONObject.quote(str) + ")");
        screen.ui.postDelayed(new Runnable() { // from class: com.zcplay.ext.performance.Screen$$ExternalSyntheticLambda16
            @Override // java.lang.Runnable
            public final void run() {
                Screen.share$lambda$46$lambda$45$lambda$44(this.f$0, i);
            }
        }, 300000L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void share$lambda$46$lambda$45$lambda$44(Screen screen, int i) {
        if (screen.closed || screen.shareGeneration != i) {
            return;
        }
        screen.fpShutLink();
        screen.emit("expired()");
    }

    private final void fpShutLink() {
        this.shareGeneration++;
        ReportLink reportLink = this.link;
        if (reportLink != null) {
            reportLink.close();
        }
        this.link = null;
    }

    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        Uri data2;
        if (requestCode != 4072 || resultCode != -1 || data == null || (data2 = data.getData()) == null) {
            return;
        }
        if (!Intrinsics.areEqual(data2.getScheme(), "content")) {
            data2 = null;
        }
        final Uri uri = data2;
        if (uri == null) {
            return;
        }
        final long j = this.exportId;
        final boolean z = this.exportAsPng;
        this.worker.execute(new Runnable() { // from class: com.zcplay.ext.performance.Screen$$ExternalSyntheticLambda7
            @Override // java.lang.Runnable
            public final void run() {
                Screen.onActivityResult$lambda$53(this.f$0, j, z, uri);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onActivityResult$lambda$53(final Screen screen, long j, final boolean z, Uri uri) {
        Object obj;
        byte[] bArrFpDumpView;
        try {
            Result.Companion companion = Result.Companion;
            JSONObject jSONObject = screen.results.get(j);
            if (jSONObject == null) {
                throw new IllegalArgumentException("Required value was null.".toString());
            }
            if (z) {
                String strOptString = jSONObject.optString("key");
                Intrinsics.checkNotNull(strOptString);
                if (StringsKt.isBlank(strOptString)) {
                    strOptString = null;
                }
                bArrFpDumpView = ReportPosterRenderer.INSTANCE.fpPaintPng(jSONObject, strOptString != null ? screen.results.fpOpBest(strOptString) : null);
            } else {
                bArrFpDumpView = ResultsKt.fpDumpView(jSONObject);
            }
            OutputStream outputStreamOpenOutputStream = screen.activity.getContentResolver().openOutputStream(uri);
            if (outputStreamOpenOutputStream == null) {
                throw new IllegalArgumentException("Required value was null.".toString());
            }
            OutputStream outputStream = outputStreamOpenOutputStream;
            try {
                outputStream.write(bArrFpDumpView);
                Unit unit = Unit.INSTANCE;
                CloseableKt.closeFinally(outputStream, (Throwable) null);
                obj = Result.constructor-impl(Unit.INSTANCE);
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    CloseableKt.closeFinally(outputStream, th);
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th3));
        }
        final boolean z2 = Result.isSuccess-impl(obj);
        screen.ui.post(new Runnable() { // from class: com.zcplay.ext.performance.Screen$$ExternalSyntheticLambda23
            @Override // java.lang.Runnable
            public final void run() {
                Screen.onActivityResult$lambda$53$lambda$52(this.f$0, z2, z);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onActivityResult$lambda$53$lambda$52(Screen screen, boolean z, boolean z2) {
        String str;
        if (screen.closed) {
            return;
        }
        if (z) {
            str = z2 ? "已保存高清战报长图 (PNG)" : "已保存完整网页明细";
        } else {
            str = "战报保存失败";
        }
        screen.toast(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final View makeDashboard(Context context) {
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setBackgroundColor(-16777216);
        InstrumentReadout instrumentReadout = new InstrumentReadout(context, 0, 2, null);
        instrumentReadout.update(PerformanceRuntime.INSTANCE.fpFetchFinalMiniSlice());
        this.readout = instrumentReadout;
        try {
            Result.Companion companion = Result.Companion;
            Screen screen = this;
            WebView webViewFpOpWeb = fpOpWeb(context, true);
            this.dash = webViewFpOpWeb;
            frameLayout.addView(webViewFpOpWeb, new FrameLayout.LayoutParams(-1, -1));
            Result.constructor-impl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            Result.constructor-impl(ResultKt.createFailure(th));
        }
        frameLayout.addView(instrumentReadout, new FrameLayout.LayoutParams(-1, -1));
        return InstrumentReadoutKt.fpOpDashboardArea(context, frameLayout);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void removeDashboard() {
        this.readout = null;
        WebView webView = this.dash;
        this.dash = null;
        if (webView != null) {
            dispose(webView);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void dispose(WebView web) {
        ViewParent parent = web.getParent();
        ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
        if (viewGroup != null) {
            viewGroup.removeView(web);
        }
        web.removeJavascriptInterface("ZK");
        web.destroy();
    }

    public void onStart() throws JSONException {
        Object obj;
        if (this.closed) {
            return;
        }
        this.visible = true;
        PerformanceRuntime.INSTANCE.fpMountSurface(this, this.activity);
        this.ui.removeCallbacksAndMessages(null);
        this.ui.post(this.watch);
        if (SamplingKt.fpOpWheels() == null || !PluginRegistry.INSTANCE.isExtensionLoaded(SamplingKt.PERFORMANCE)) {
            return;
        }
        this.instrument.start();
        emit("panelState(" + this.instrument.getReady() + ")");
        emit("soundState(" + PerformanceRuntime.INSTANCE.fpSoundPhaseJson(this.activity) + ")");
        String strFpFetchFinalCompleteSlice = PerformanceRuntime.INSTANCE.fpFetchFinalCompleteSlice();
        if (strFpFetchFinalCompleteSlice != null) {
            if (!PerformanceRuntime.INSTANCE.fpVerifyTestLive()) {
                try {
                    Result.Companion companion = Result.Companion;
                    Screen screen = this;
                    obj = Result.constructor-impl(Boolean.valueOf(Intrinsics.areEqual(new JSONObject(strFpFetchFinalCompleteSlice).optString("phase"), "DONE")));
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.Companion;
                    obj = Result.constructor-impl(ResultKt.createFailure(th));
                }
                if (Result.isFailure-impl(obj)) {
                    obj = false;
                }
                if (!((Boolean) obj).booleanValue()) {
                    return;
                }
            }
            emit("setBest(" + PerformanceRuntime.INSTANCE.fpFetchReferenceBest() + ")");
            emit("receive(" + strFpFetchFinalCompleteSlice + ")");
        }
    }

    public void onStop() {
        this.visible = false;
        fpShutLink();
        emit("expired()");
        if (PerformanceRuntime.INSTANCE.fpVerifyTestLive() || this.busy) {
            return;
        }
        this.ui.removeCallbacks(this.watch);
        this.instrument.stop();
    }

    private final void fpOpDismissExit() {
        if (this.confirming) {
            this.confirming = false;
            emit("exitSheet(false)");
        }
    }

    public boolean onBackPressed() {
        if (this.confirming) {
            fpOpDismissExit();
        } else if (PerformanceRuntime.INSTANCE.fpVerifyTestLive() || this.busy) {
            this.confirming = true;
            emit("exitSheet(true)");
        } else {
            emit("back()");
        }
        return true;
    }

    public final void fpUnmountForReplacement() {
        this.replaced = true;
        finish();
    }

    public final void finish() {
        onDestroy();
        if (this.activity.isFinishing()) {
            return;
        }
        this.activity.finish();
    }

    public void onDestroy() {
        if (this.closed) {
            return;
        }
        this.closed = true;
        this.visible = false;
        if (!this.replaced && this.explicitExit) {
            PerformanceRuntime.INSTANCE.fpAbortSess(null);
        }
        PerformanceRuntime.INSTANCE.fpUnmountSurface(this, this.activity);
        fpShutLink();
        this.instrument.stop();
        WebView webView = this.main;
        if (webView != null) {
            dispose(webView);
        }
        this.main = null;
        this.worker.shutdown();
        this.ui.removeCallbacks(this.watch);
        this.release.invoke(this);
    }
}
