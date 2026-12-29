package com.zcplay.ext.cast;

import android.app.Activity;
import android.app.ActivityManager;
import android.content.Intent;
import android.content.res.Configuration;
import android.graphics.Color;
import android.graphics.Typeface;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.view.Display;
import android.view.KeyEvent;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import android.widget.Toast;
import com.zcplay.plugin.sdk.PluginRuntimeHost;
import com.zcplay.shell.api.ActivityDelegate;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: SecondaryBoardManager.kt */
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0000\u0018\u0000 22\u00020\u0001:\u00012B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0012\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001fH\u0016J\u0010\u0010 \u001a\u00020\u001d2\u0006\u0010!\u001a\u00020\"H\u0016J\u0010\u0010#\u001a\u00020\u001d2\u0006\u0010$\u001a\u00020%H\u0016J\b\u0010&\u001a\u00020\u001dH\u0016J\b\u0010'\u001a\u00020\u001dH\u0016J\b\u0010(\u001a\u00020\u001dH\u0016J\r\u0010)\u001a\u00020\u001dH\u0000¢\u0006\u0002\b*J\r\u0010+\u001a\u00020\u001dH\u0000¢\u0006\u0002\b,J\u0012\u0010-\u001a\u00020\u001d2\b\u0010!\u001a\u0004\u0018\u00010\"H\u0002J\b\u0010.\u001a\u00020\u000fH\u0002J\b\u0010/\u001a\u00020\u001dH\u0002J\b\u00100\u001a\u00020\u001dH\u0002J\b\u00101\u001a\u00020\u001dH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001b\u0010\b\u001a\u00020\t8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\n\u0010\u000bR\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00160\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0018X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0019\u001a\u0004\u0018\u00010\u001aX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001b\u001a\u0004\u0018\u00010\u001aX\u0082\u000e¢\u0006\u0002\n\u0000¨\u00063"}, d2 = {"Lcom/zcplay/ext/cast/SecondaryBoardActivityDelegate;", "Lcom/zcplay/shell/api/ActivityDelegate;", "activity", "Landroid/app/Activity;", "host", "Lcom/zcplay/plugin/sdk/PluginRuntimeHost;", "<init>", "(Landroid/app/Activity;Lcom/zcplay/plugin/sdk/PluginRuntimeHost;)V", "uiHandler", "Landroid/os/Handler;", "getUiHandler", "()Landroid/os/Handler;", "uiHandler$delegate", "Lkotlin/Lazy;", "expectedDisplayId", "", "screenName", "", "rejectedWrongDisplay", "", "apps", "", "Lcom/zcplay/ext/cast/CastAppEntry;", "gridBox", "Landroid/widget/LinearLayout;", "emptyView", "Landroid/widget/TextView;", "titleView", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "onNewIntent", "intent", "Landroid/content/Intent;", "onConfigurationChanged", "newConfig", "Landroid/content/res/Configuration;", "onResume", "onPause", "onDestroy", "finishQuietly", "finishQuietly$ext_secondary_cast", "bringToFront", "bringToFront$ext_secondary_cast", "readIntentPayload", "currentDisplayId", "buildContentView", "loadAppsAsync", "renderGrid", "Companion", SecondaryCastExtensionPlugin.MODULE_ID}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class SecondaryBoardActivityDelegate implements ActivityDelegate {
    private static final String EXTRA_PAYLOAD = "zcplay.plugin.payload";
    private static final String TAG = "ZCarPlay-CastBoard";
    private final Activity activity;
    private List<CastAppEntry> apps;
    private TextView emptyView;
    private int expectedDisplayId;
    private LinearLayout gridBox;
    private final PluginRuntimeHost host;
    private boolean rejectedWrongDisplay;
    private String screenName;
    private TextView titleView;

    /* JADX INFO: renamed from: uiHandler$delegate, reason: from kotlin metadata */
    private final Lazy uiHandler;

    public SecondaryBoardActivityDelegate(Activity activity, PluginRuntimeHost pluginRuntimeHost) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(pluginRuntimeHost, "host");
        this.activity = activity;
        this.host = pluginRuntimeHost;
        this.uiHandler = LazyKt.lazy(LazyThreadSafetyMode.NONE, new Function0() { // from class: com.zcplay.ext.cast.SecondaryBoardActivityDelegate$$ExternalSyntheticLambda7
            public final Object invoke() {
                return SecondaryBoardActivityDelegate.uiHandler_delegate$lambda$0();
            }
        });
        this.expectedDisplayId = -1;
        this.screenName = "";
        this.apps = CollectionsKt.emptyList();
    }

    public void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
    }

    public boolean onBackPressed() {
        return super.onBackPressed();
    }

    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        return super.onKeyDown(i, keyEvent);
    }

    public void onMultiWindowModeChanged(boolean z, Configuration configuration) {
        super.onMultiWindowModeChanged(z, configuration);
    }

    public void onPictureInPictureModeChanged(boolean z, Configuration configuration) {
        super.onPictureInPictureModeChanged(z, configuration);
    }

    public void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        super.onRequestPermissionsResult(i, strArr, iArr);
    }

    public void onStart() {
        super.onStart();
    }

    public void onStop() {
        super.onStop();
    }

    public void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
    }

    private final Handler getUiHandler() {
        return (Handler) this.uiHandler.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Handler uiHandler_delegate$lambda$0() {
        return new Handler(Looper.getMainLooper());
    }

    public void onCreate(Bundle savedInstanceState) {
        fpScanActPayload(this.activity.getIntent());
        int iCurrentDisplayId = currentDisplayId();
        int i = this.expectedDisplayId;
        if (i > 0 && iCurrentDisplayId >= 0 && iCurrentDisplayId != i) {
            this.rejectedWrongDisplay = true;
            this.host.log(TAG, "Display #" + i + " redirected board Activity to #" + iCurrentDisplayId + "; falling back to Presentation");
            this.activity.finish();
            this.activity.overridePendingTransition(0, 0);
            SecondaryBoardManager.INSTANCE.fallbackToPresentation$ext_secondary_cast(this.expectedDisplayId, this.screenName);
            return;
        }
        Window window = this.activity.getWindow();
        if (window != null) {
            window.addFlags(CastDisplayInfo.FLAG_TRUSTED);
        }
        SecondaryBoardManager.INSTANCE.registerActivityBoard$ext_secondary_cast(this.expectedDisplayId, this, this.activity);
        buildContentView();
        fpPullAppsAsync();
    }

    public void onNewIntent(Intent intent) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        if (this.rejectedWrongDisplay) {
            return;
        }
        fpScanActPayload(intent);
        TextView textView = this.titleView;
        if (textView != null) {
            textView.setText(this.screenName);
        }
        fpPullAppsAsync();
    }

    public void onConfigurationChanged(Configuration newConfig) {
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        if (this.rejectedWrongDisplay) {
            return;
        }
        buildContentView();
        fpPaintGrid();
    }

    public void onResume() {
        if (this.rejectedWrongDisplay) {
            return;
        }
        SecondaryDotPresenter.INSTANCE.hide(this.expectedDisplayId);
    }

    public void onPause() {
        if (this.rejectedWrongDisplay || this.activity.isFinishing()) {
            return;
        }
        SecondaryDotPresenter.INSTANCE.show(this.activity, this.expectedDisplayId, new Function1() { // from class: com.zcplay.ext.cast.SecondaryBoardActivityDelegate$$ExternalSyntheticLambda2
            public final Object invoke(Object obj) {
                return SecondaryBoardActivityDelegate.onPause$lambda$2(((Integer) obj).intValue());
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onPause$lambda$2(int i) {
        SecondaryBoardManager.INSTANCE.bringActivityToFront$ext_secondary_cast(i);
        return Unit.INSTANCE;
    }

    public void onDestroy() {
        if (!this.rejectedWrongDisplay) {
            SecondaryDotPresenter.INSTANCE.hide(this.expectedDisplayId);
            SecondaryBoardManager.INSTANCE.unregisterActivityBoard$ext_secondary_cast(this.expectedDisplayId, this);
        }
        getUiHandler().removeCallbacksAndMessages(null);
    }

    public final void finishQuietly$ext_secondary_cast() {
        getUiHandler().post(new Runnable() { // from class: com.zcplay.ext.cast.SecondaryBoardActivityDelegate$$ExternalSyntheticLambda3
            @Override // java.lang.Runnable
            public final void run() {
                SecondaryBoardActivityDelegate.finishQuietly$lambda$3(this.f$0);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void finishQuietly$lambda$3(SecondaryBoardActivityDelegate secondaryBoardActivityDelegate) {
        if (secondaryBoardActivityDelegate.activity.isFinishing() || secondaryBoardActivityDelegate.activity.isDestroyed()) {
            return;
        }
        secondaryBoardActivityDelegate.activity.finish();
    }

    public final void bringToFront$ext_secondary_cast() {
        getUiHandler().post(new Runnable() { // from class: com.zcplay.ext.cast.SecondaryBoardActivityDelegate$$ExternalSyntheticLambda8
            @Override // java.lang.Runnable
            public final void run() {
                SecondaryBoardActivityDelegate.bringToFront$lambda$6(this.f$0);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void bringToFront$lambda$6(SecondaryBoardActivityDelegate secondaryBoardActivityDelegate) {
        try {
            Result.Companion companion = Result.Companion;
            Object systemService = secondaryBoardActivityDelegate.activity.getSystemService("activity");
            Unit unit = null;
            ActivityManager activityManager = systemService instanceof ActivityManager ? (ActivityManager) systemService : null;
            if (activityManager != null) {
                activityManager.moveTaskToFront(secondaryBoardActivityDelegate.activity.getTaskId(), 0);
                unit = Unit.INSTANCE;
            }
            Result.constructor-impl(unit);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            Result.constructor-impl(ResultKt.createFailure(th));
        }
        Bundle bundle = new Bundle();
        bundle.putInt(SecondaryBoardManager.EXTRA_DISPLAY_ID, secondaryBoardActivityDelegate.expectedDisplayId);
        bundle.putString(SecondaryBoardManager.EXTRA_SCREEN_NAME, secondaryBoardActivityDelegate.screenName);
        secondaryBoardActivityDelegate.host.launchSecondaryDisplayActivity(SecondaryCastExtensionPlugin.EXTENSION_ID, SecondaryBoardManager.ROUTE_BOARD, secondaryBoardActivityDelegate.expectedDisplayId, bundle);
        SecondaryDotPresenter.INSTANCE.hide(secondaryBoardActivityDelegate.expectedDisplayId);
    }

    /* JADX WARN: Code duplicated, block: B:18:0x002d  */
    /* JADX WARN: Instruction removed from duplicated block: B:18:0x002d, please report this as an issue */
    private final void fpScanActPayload(Intent intent) {
        String str;
        String string;
        Bundle bundleExtra = intent != null ? intent.getBundleExtra(EXTRA_PAYLOAD) : null;
        this.expectedDisplayId = bundleExtra != null ? bundleExtra.getInt(SecondaryBoardManager.EXTRA_DISPLAY_ID, -1) : -1;
        if (bundleExtra != null && (string = bundleExtra.getString(SecondaryBoardManager.EXTRA_SCREEN_NAME)) != null) {
            str = StringsKt.isBlank(string) ? null : string;
            if (str == null) {
                str = "屏幕 " + this.expectedDisplayId;
            }
        } else {
            str = "屏幕 " + this.expectedDisplayId;
        }
        this.screenName = str;
    }

    private final int currentDisplayId() {
        Display defaultDisplay;
        if (Build.VERSION.SDK_INT >= 30) {
            Display display = this.activity.getDisplay();
            if (display != null) {
                return display.getDisplayId();
            }
            return -1;
        }
        WindowManager windowManager = this.activity.getWindowManager();
        if (windowManager == null || (defaultDisplay = windowManager.getDefaultDisplay()) == null) {
            return -1;
        }
        return defaultDisplay.getDisplayId();
    }

    private final void buildContentView() {
        float f = this.activity.getResources().getDisplayMetrics().density;
        LinearLayout linearLayout = new LinearLayout(this.activity);
        linearLayout.setOrientation(1);
        linearLayout.setBackgroundColor(Color.parseColor("#0D0E11"));
        linearLayout.setPadding(buildContentView$dp(f, 24), buildContentView$dp(f, 18), buildContentView$dp(f, 24), buildContentView$dp(f, 16));
        LinearLayout linearLayout2 = new LinearLayout(this.activity);
        linearLayout2.setOrientation(0);
        linearLayout2.setGravity(16);
        linearLayout2.setPadding(0, 0, 0, buildContentView$dp(f, 14));
        LinearLayout linearLayout3 = new LinearLayout(this.activity);
        linearLayout3.setOrientation(1);
        TextView textView = new TextView(this.activity);
        textView.setText(this.screenName);
        textView.setTextColor(Color.parseColor("#F2F3F5"));
        textView.setTextSize(2, 20.0f);
        textView.setTypeface(Typeface.create("sans-serif-medium", 1));
        textView.setSingleLine(true);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        this.titleView = textView;
        linearLayout3.addView(textView);
        TextView textView2 = new TextView(this.activity);
        textView2.setText("点击应用在此屏幕打开；切入应用后点右上角圆形 A 浮标可返回列表");
        textView2.setTextColor(Color.parseColor("#8E9096"));
        textView2.setTextSize(2, 12.5f);
        textView2.setSingleLine(true);
        textView2.setEllipsize(TextUtils.TruncateAt.END);
        textView2.setPadding(0, buildContentView$dp(f, 2), buildContentView$dp(f, 12), 0);
        linearLayout3.addView(textView2);
        linearLayout2.addView(linearLayout3, new LinearLayout.LayoutParams(0, -2, 1.0f));
        TextView textViewBuildBoardPillButton$default = SecondaryBoardManagerKt.buildBoardPillButton$default(this.activity, "刷新", false, false, new Function0() { // from class: com.zcplay.ext.cast.SecondaryBoardActivityDelegate$$ExternalSyntheticLambda5
            public final Object invoke() {
                return SecondaryBoardActivityDelegate.buildContentView$lambda$13(this.f$0);
            }
        }, 8, null);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, buildContentView$dp(f, 40));
        layoutParams.rightMargin = buildContentView$dp(f, 10);
        Unit unit = Unit.INSTANCE;
        linearLayout2.addView(textViewBuildBoardPillButton$default, layoutParams);
        linearLayout2.addView(SecondaryBoardManagerKt.buildBoardPillButton$default(this.activity, "关闭桌面", false, false, new Function0() { // from class: com.zcplay.ext.cast.SecondaryBoardActivityDelegate$$ExternalSyntheticLambda6
            public final Object invoke() {
                return SecondaryBoardActivityDelegate.buildContentView$lambda$15(this.f$0);
            }
        }, 8, null), new LinearLayout.LayoutParams(-2, buildContentView$dp(f, 40)));
        linearLayout.addView(linearLayout2);
        ScrollView scrollView = new ScrollView(this.activity);
        scrollView.setVerticalScrollBarEnabled(false);
        LinearLayout linearLayout4 = new LinearLayout(this.activity);
        linearLayout4.setOrientation(1);
        this.gridBox = linearLayout4;
        scrollView.addView(linearLayout4, new ViewGroup.LayoutParams(-1, -2));
        TextView textView3 = new TextView(this.activity);
        textView3.setText("正在扫描媒体与第三方应用…");
        textView3.setTextColor(Color.parseColor("#8E9096"));
        textView3.setTextSize(2, 15.0f);
        textView3.setGravity(17);
        textView3.setPadding(0, buildContentView$dp(f, 48), 0, buildContentView$dp(f, 48));
        this.emptyView = textView3;
        FrameLayout frameLayout = new FrameLayout(this.activity);
        frameLayout.addView(scrollView, new FrameLayout.LayoutParams(-1, -1));
        frameLayout.addView(textView3, new FrameLayout.LayoutParams(-1, -1));
        linearLayout.addView(frameLayout, new LinearLayout.LayoutParams(-1, 0, 1.0f));
        this.activity.setContentView(linearLayout);
    }

    private static final int buildContentView$dp(float f, int i) {
        return MathKt.roundToInt(i * f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit buildContentView$lambda$13(SecondaryBoardActivityDelegate secondaryBoardActivityDelegate) {
        secondaryBoardActivityDelegate.fpPullAppsAsync();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit buildContentView$lambda$15(SecondaryBoardActivityDelegate secondaryBoardActivityDelegate) {
        SecondaryBoardManager.INSTANCE.fpOpDismissOn(secondaryBoardActivityDelegate.expectedDisplayId);
        return Unit.INSTANCE;
    }

    private final void fpPullAppsAsync() {
        new Thread(new Runnable() { // from class: com.zcplay.ext.cast.SecondaryBoardActivityDelegate$$ExternalSyntheticLambda4
            @Override // java.lang.Runnable
            public final void run() {
                SecondaryBoardActivityDelegate.loadAppsAsync$lambda$21(this.f$0);
            }
        }, "zcarplay-board-scan").start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void loadAppsAsync$lambda$21(final SecondaryBoardActivityDelegate secondaryBoardActivityDelegate) {
        final List<CastAppEntry> listScan = CastAppCatalog.INSTANCE.scan(secondaryBoardActivityDelegate.activity);
        secondaryBoardActivityDelegate.getUiHandler().post(new Runnable() { // from class: com.zcplay.ext.cast.SecondaryBoardActivityDelegate$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                SecondaryBoardActivityDelegate.loadAppsAsync$lambda$21$lambda$20(this.f$0, listScan);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void loadAppsAsync$lambda$21$lambda$20(SecondaryBoardActivityDelegate secondaryBoardActivityDelegate, List list) {
        if (secondaryBoardActivityDelegate.activity.isFinishing() || secondaryBoardActivityDelegate.activity.isDestroyed()) {
            return;
        }
        secondaryBoardActivityDelegate.apps = list;
        secondaryBoardActivityDelegate.fpPaintGrid();
    }

    private final void fpPaintGrid() {
        TextView textView;
        int i;
        LinearLayout linearLayout = this.gridBox;
        if (linearLayout == null || (textView = this.emptyView) == null) {
            return;
        }
        linearLayout.removeAllViews();
        if (this.apps.isEmpty()) {
            textView.setText("暂无可投放的媒体或第三方应用");
            textView.setVisibility(0);
            return;
        }
        textView.setVisibility(8);
        Integer numValueOf = Integer.valueOf(this.activity.getResources().getConfiguration().screenWidthDp);
        if (numValueOf.intValue() <= 0) {
            numValueOf = null;
        }
        int iIntValue = numValueOf != null ? numValueOf.intValue() : 960;
        if (iIntValue >= 1200) {
            i = 5;
        } else {
            i = iIntValue >= 820 ? 4 : 3;
        }
        int i2 = i;
        int iCurrentDisplayId = this.expectedDisplayId;
        if (iCurrentDisplayId <= 0) {
            iCurrentDisplayId = currentDisplayId();
        }
        final int i3 = iCurrentDisplayId;
        SecondaryBoardManagerKt.fpPopulateClientGrid(this.activity, linearLayout, this.apps, i2, 76, Color.parseColor("#F2F3F5"), 14.5f, new Function1() { // from class: com.zcplay.ext.cast.SecondaryBoardActivityDelegate$$ExternalSyntheticLambda1
            public final Object invoke(Object obj) {
                return SecondaryBoardActivityDelegate.renderGrid$lambda$23(i3, this, (CastAppEntry) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit renderGrid$lambda$23(int i, SecondaryBoardActivityDelegate secondaryBoardActivityDelegate, CastAppEntry castAppEntry) {
        Intrinsics.checkNotNullParameter(castAppEntry, "entry");
        CastCoverPresenter.INSTANCE.fpOpDismissOn(i);
        CastLaunchResult castLaunchResultFpLaunchClient = CastLauncher.INSTANCE.fpLaunchClient(secondaryBoardActivityDelegate.activity, castAppEntry.getPackageName(), i);
        if (castLaunchResultFpLaunchClient.getSuccess()) {
            SecondaryBoardManager.INSTANCE.recordAppCast$ext_secondary_cast(secondaryBoardActivityDelegate.host, castAppEntry, i);
        } else {
            Activity activity = secondaryBoardActivityDelegate.activity;
            String errorMessage = castLaunchResultFpLaunchClient.getErrorMessage();
            if (errorMessage == null) {
                errorMessage = "投放失败";
            }
            Toast.makeText(activity, errorMessage, 0).show();
        }
        return Unit.INSTANCE;
    }
}
