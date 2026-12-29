package com.zcplay.shell.runtime;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.net.Uri;
import android.os.Bundle;
import android.os.Environment;
import android.support.v4.media.session.PlaybackStateCompat;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.media3.extractor.ts.TsExtractor;
import com.zcplay.shell.api.LanTransferHandle;
import com.zcplay.shell.api.LanTransferSessionInfo;
import com.zcplay.shell.api.ModuleInstallResult;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.io.CloseableKt;
import kotlin.io.FilesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: CoreBootstrapActivity.kt */
@Metadata(d1 = {"\u0000\u0090\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 =2\u00020\u0001:\u0001=B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020!H\u0014J\b\u0010\"\u001a\u00020\u001fH\u0014J\b\u0010#\u001a\u00020\u001fH\u0014J\u0012\u0010$\u001a\u00020\u001f2\b\u0010%\u001a\u0004\u0018\u00010&H\u0014J\b\u0010'\u001a\u00020\u001fH\u0014J(\u0010(\u001a\u00020\u001f2\u0006\u0010)\u001a\u00020\u001d2\u0006\u0010*\u001a\u00020+2\u0006\u0010,\u001a\u00020-2\u0006\u0010.\u001a\u00020+H\u0002J\b\u0010/\u001a\u00020\u001fH\u0002J\b\u00100\u001a\u00020\u001fH\u0002J\b\u00101\u001a\u00020\u001fH\u0002J\u000e\u00102\u001a\b\u0012\u0004\u0012\u00020403H\u0002J\"\u00105\u001a\u00020\u001f2\u0006\u00106\u001a\u0002072\u0006\u00108\u001a\u0002072\b\u00109\u001a\u0004\u0018\u00010:H\u0015J\u0010\u0010;\u001a\u0002072\u0006\u0010<\u001a\u000207H\u0002R\u0016\u0010\u0004\u001a\n \u0006*\u0004\u0018\u00010\u00050\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\nX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u000fX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u000fX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\nX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\nX\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\u0018\u001a\u0004\u0018\u00010\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001a\u001a\u0004\u0018\u00010\u001bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u001dX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006>"}, d2 = {"Lcom/zcplay/shell/runtime/CoreBootstrapActivity;", "Landroid/app/Activity;", "<init>", "()V", "worker", "Ljava/util/concurrent/ExecutorService;", "kotlin.jvm.PlatformType", "palette", "Lcom/zcplay/shell/runtime/ShellCockpitChrome$Palette;", "statusPill", "Landroid/widget/TextView;", "statusView", "progressBar", "Landroid/widget/ProgressBar;", "lanBtn", "Landroid/widget/Button;", "onlineBtn", "importBtn", "lanCard", "Landroid/widget/LinearLayout;", "lanQrImage", "Landroid/widget/ImageView;", "lanUrlText", "lanCodeBadge", "lanHandle", "Lcom/zcplay/shell/api/LanTransferHandle;", "interfaceSizeOverride", "Landroid/content/res/Configuration;", "busy", "", "attachBaseContext", "", "newBase", "Landroid/content/Context;", "onStart", "onResume", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "onDestroy", "setBusy", "active", "pillText", "", "tone", "Lcom/zcplay/shell/runtime/ShellCockpitChrome$PillTone;", "message", "downloadFromRemote", "toggleLanServer", "openLocalPicker", "scanLocalZkModFiles", "", "Ljava/io/File;", "onActivityResult", "requestCode", "", "resultCode", "data", "Landroid/content/Intent;", "dp", "v", "Companion", "shell-runtime"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class CoreBootstrapActivity extends Activity {
    private static final int REQ_IMPORT_CORE = 9501;
    private boolean busy;
    private Button importBtn;
    private Configuration interfaceSizeOverride;
    private Button lanBtn;
    private LinearLayout lanCard;
    private TextView lanCodeBadge;
    private LanTransferHandle lanHandle;
    private ImageView lanQrImage;
    private TextView lanUrlText;
    private Button onlineBtn;
    private ShellCockpitChrome.Palette palette;
    private ProgressBar progressBar;
    private TextView statusPill;
    private TextView statusView;
    private final ExecutorService worker = Executors.newSingleThreadExecutor();

    @Override // android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    protected void attachBaseContext(Context newBase) {
        Intrinsics.checkNotNullParameter(newBase, "newBase");
        super.attachBaseContext(newBase);
        this.interfaceSizeOverride = ShellCockpitChrome.INSTANCE.attachInterfaceSize(this, newBase);
    }

    @Override // android.app.Activity
    protected void onStart() {
        super.onStart();
        ShellCockpitChrome shellCockpitChrome = ShellCockpitChrome.INSTANCE;
        Resources resources = getResources();
        Intrinsics.checkNotNullExpressionValue(resources, "getResources(...)");
        shellCockpitChrome.enforceInterfaceSize(resources, this.interfaceSizeOverride);
    }

    @Override // android.app.Activity
    protected void onResume() {
        super.onResume();
        ShellCockpitChrome shellCockpitChrome = ShellCockpitChrome.INSTANCE;
        Resources resources = getResources();
        Intrinsics.checkNotNullExpressionValue(resources, "getResources(...)");
        shellCockpitChrome.enforceInterfaceSize(resources, this.interfaceSizeOverride);
    }

    @Override // android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        int i;
        ShellCockpitChrome.Palette palette;
        ShellCockpitChrome shellCockpitChrome = ShellCockpitChrome.INSTANCE;
        Resources resources = getResources();
        Intrinsics.checkNotNullExpressionValue(resources, "getResources(...)");
        shellCockpitChrome.enforceInterfaceSize(resources, this.interfaceSizeOverride);
        CoreBootstrapActivity coreBootstrapActivity = this;
        boolean zIsNightMode = ShellCockpitChrome.INSTANCE.isNightMode(coreBootstrapActivity);
        this.palette = ShellCockpitChrome.INSTANCE.palette(zIsNightMode);
        ShellCockpitChrome shellCockpitChrome2 = ShellCockpitChrome.INSTANCE;
        CoreBootstrapActivity coreBootstrapActivity2 = this;
        ShellCockpitChrome.Palette palette2 = this.palette;
        if (palette2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("palette");
            palette2 = null;
        }
        shellCockpitChrome2.applyWindowChrome(coreBootstrapActivity2, palette2);
        super.onCreate(savedInstanceState);
        ShellCockpitChrome shellCockpitChrome3 = ShellCockpitChrome.INSTANCE;
        Resources resources2 = getResources();
        Intrinsics.checkNotNullExpressionValue(resources2, "getResources(...)");
        shellCockpitChrome3.enforceInterfaceSize(resources2, this.interfaceSizeOverride);
        int i2 = getResources().getConfiguration().screenWidthDp >= 720 ? 1 : 0;
        FrameLayout frameLayout = new FrameLayout(coreBootstrapActivity);
        frameLayout.setBackground(ShellCockpitChrome.INSTANCE.backdrop(zIsNightMode));
        ScrollView scrollView = new ScrollView(coreBootstrapActivity);
        scrollView.setFillViewport(true);
        scrollView.setOverScrollMode(2);
        LinearLayout linearLayout = new LinearLayout(coreBootstrapActivity);
        linearLayout.setOrientation(1);
        linearLayout.setGravity(17);
        int iDp = dp(i2 != 0 ? 40 : 20);
        int iDp2 = dp(i2 != 0 ? 32 : 22);
        linearLayout.setPadding(iDp, iDp2, iDp, iDp2);
        LinearLayout linearLayout2 = new LinearLayout(coreBootstrapActivity);
        linearLayout2.setOrientation(1);
        linearLayout.addView(linearLayout2, new LinearLayout.LayoutParams(i2 != 0 ? Math.min(getResources().getDisplayMetrics().widthPixels - dp(80), dp(1040)) : -1, -2));
        scrollView.addView(linearLayout, new ViewGroup.LayoutParams(-1, -2));
        frameLayout.addView(scrollView, new FrameLayout.LayoutParams(-1, -1));
        LinearLayout linearLayout3 = new LinearLayout(coreBootstrapActivity);
        linearLayout3.setOrientation(0);
        linearLayout3.setGravity(16);
        TextView textView = new TextView(coreBootstrapActivity);
        textView.setText("ZCarPlay");
        textView.setTextSize(2, 32.0f);
        ShellCockpitChrome.Palette palette3 = this.palette;
        if (palette3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("palette");
            palette3 = null;
        }
        textView.setTextColor(palette3.getPrimaryText());
        textView.setTypeface(Typeface.create("sans-serif-medium", 0));
        linearLayout3.addView(textView);
        TextView textView2 = new TextView(coreBootstrapActivity);
        textView2.setText("初始化引导");
        textView2.setTextSize(2, 17.0f);
        ShellCockpitChrome.Palette palette4 = this.palette;
        if (palette4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("palette");
            palette4 = null;
        }
        textView2.setTextColor(palette4.getSecondaryText());
        textView2.setPadding(dp(16), dp(4), 0, 0);
        linearLayout3.addView(textView2);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        layoutParams.bottomMargin = dp(22);
        Unit unit = Unit.INSTANCE;
        linearLayout2.addView(linearLayout3, layoutParams);
        LinearLayout linearLayout4 = new LinearLayout(coreBootstrapActivity);
        linearLayout4.setOrientation(1);
        linearLayout4.setBackground(ShellCockpitChrome.INSTANCE.heroCard(coreBootstrapActivity, zIsNightMode));
        linearLayout4.setPadding(dp(30), dp(28), dp(30), dp(26));
        LinearLayout linearLayout5 = new LinearLayout(coreBootstrapActivity);
        linearLayout5.setOrientation(0);
        linearLayout5.setGravity(16);
        LinearLayout linearLayout6 = new LinearLayout(coreBootstrapActivity);
        linearLayout6.setOrientation(1);
        TextView textViewPillView = ShellCockpitChrome.INSTANCE.pillView(coreBootstrapActivity, zIsNightMode, "待初始化", ShellCockpitChrome.PillTone.WARNING);
        this.statusPill = textViewPillView;
        if (textViewPillView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("statusPill");
            textViewPillView = null;
        }
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams2.bottomMargin = dp(14);
        Unit unit2 = Unit.INSTANCE;
        linearLayout6.addView(textViewPillView, layoutParams2);
        TextView textView3 = new TextView(coreBootstrapActivity);
        textView3.setText("欢迎使用 ZCarPlay");
        textView3.setTextSize(2, i2 != 0 ? 34.0f : 26.0f);
        ShellCockpitChrome.Palette palette5 = this.palette;
        if (palette5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("palette");
            palette5 = null;
        }
        textView3.setTextColor(palette5.getPrimaryText());
        textView3.setTypeface(Typeface.create("sans-serif-medium", 0));
        linearLayout6.addView(textView3);
        TextView textView4 = new TextView(coreBootstrapActivity);
        textView4.setText("首次启动需获取主程序组件包，安装完成后将自动进入完整主界面。");
        textView4.setTextSize(2, 17.0f);
        ShellCockpitChrome.Palette palette6 = this.palette;
        if (palette6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("palette");
            palette6 = null;
        }
        textView4.setTextColor(palette6.getSecondaryText());
        textView4.setLineSpacing(dp(4), 1.0f);
        textView4.setPadding(0, dp(10), 0, dp(24));
        linearLayout6.addView(textView4);
        ShellCockpitChrome shellCockpitChrome4 = ShellCockpitChrome.INSTANCE;
        ShellCockpitChrome.Palette palette7 = this.palette;
        if (palette7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("palette");
            palette7 = null;
        }
        this.onlineBtn = shellCockpitChrome4.actionButton(coreBootstrapActivity, palette7, "在线更新", true, new Function0() { // from class: com.zcplay.shell.runtime.CoreBootstrapActivity$$ExternalSyntheticLambda11
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return CoreBootstrapActivity.onCreate$lambda$14(this.f$0);
            }
        });
        ShellCockpitChrome shellCockpitChrome5 = ShellCockpitChrome.INSTANCE;
        ShellCockpitChrome.Palette palette8 = this.palette;
        if (palette8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("palette");
            palette8 = null;
        }
        this.lanBtn = shellCockpitChrome5.actionButton(coreBootstrapActivity, palette8, "手机扫码上传", false, new Function0() { // from class: com.zcplay.shell.runtime.CoreBootstrapActivity$$ExternalSyntheticLambda12
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return CoreBootstrapActivity.onCreate$lambda$15(this.f$0);
            }
        });
        ShellCockpitChrome shellCockpitChrome6 = ShellCockpitChrome.INSTANCE;
        ShellCockpitChrome.Palette palette9 = this.palette;
        if (palette9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("palette");
            palette9 = null;
        }
        this.importBtn = shellCockpitChrome6.actionButton(coreBootstrapActivity, palette9, "导入 .zkmod / .zkbundle", false, new Function0() { // from class: com.zcplay.shell.runtime.CoreBootstrapActivity$$ExternalSyntheticLambda13
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return CoreBootstrapActivity.onCreate$lambda$16(this.f$0);
            }
        });
        LinearLayout linearLayout7 = new LinearLayout(coreBootstrapActivity);
        linearLayout7.setOrientation(i2 ^ 1);
        linearLayout7.setGravity(16);
        Button button = this.onlineBtn;
        if (i2 != 0) {
            if (button == null) {
                Intrinsics.throwUninitializedPropertyAccessException("onlineBtn");
                button = null;
            }
            LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-2, dp(56));
            layoutParams3.setMarginEnd(dp(14));
            Unit unit3 = Unit.INSTANCE;
            linearLayout7.addView(button, layoutParams3);
            Button button2 = this.lanBtn;
            if (button2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("lanBtn");
                button2 = null;
            }
            LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(-2, dp(56));
            layoutParams4.setMarginEnd(dp(14));
            Unit unit4 = Unit.INSTANCE;
            linearLayout7.addView(button2, layoutParams4);
            Button button3 = this.importBtn;
            if (button3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("importBtn");
                button3 = null;
            }
            linearLayout7.addView(button3, new LinearLayout.LayoutParams(-2, dp(56)));
            i = -1;
        } else {
            if (button == null) {
                Intrinsics.throwUninitializedPropertyAccessException("onlineBtn");
                button = null;
            }
            LinearLayout.LayoutParams layoutParams5 = new LinearLayout.LayoutParams(-1, dp(56));
            layoutParams5.bottomMargin = dp(12);
            Unit unit5 = Unit.INSTANCE;
            linearLayout7.addView(button, layoutParams5);
            Button button4 = this.lanBtn;
            if (button4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("lanBtn");
                button4 = null;
            }
            LinearLayout.LayoutParams layoutParams6 = new LinearLayout.LayoutParams(-1, dp(56));
            layoutParams6.bottomMargin = dp(12);
            Unit unit6 = Unit.INSTANCE;
            linearLayout7.addView(button4, layoutParams6);
            Button button5 = this.importBtn;
            if (button5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("importBtn");
                button5 = null;
            }
            i = -1;
            linearLayout7.addView(button5, new LinearLayout.LayoutParams(-1, dp(56)));
        }
        linearLayout6.addView(linearLayout7, new LinearLayout.LayoutParams(i, -2));
        linearLayout5.addView(linearLayout6, new LinearLayout.LayoutParams(0, -2, 1.0f));
        if (i2 != 0) {
            ImageView imageView = new ImageView(coreBootstrapActivity);
            imageView.setImageDrawable(ShellCockpitChrome.INSTANCE.layeredProjectionArt(zIsNightMode));
            imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
            LinearLayout.LayoutParams layoutParams7 = new LinearLayout.LayoutParams(dp(200), dp(TsExtractor.TS_STREAM_TYPE_AC4));
            layoutParams7.setMarginStart(dp(26));
            Unit unit7 = Unit.INSTANCE;
            linearLayout5.addView(imageView, layoutParams7);
        }
        linearLayout4.addView(linearLayout5, new LinearLayout.LayoutParams(-1, -2));
        LinearLayout linearLayout8 = new LinearLayout(coreBootstrapActivity);
        linearLayout8.setOrientation(1);
        linearLayout8.setBackground(ShellCockpitChrome.INSTANCE.heroBottomBar(coreBootstrapActivity, zIsNightMode));
        linearLayout8.setPadding(dp(18), dp(14), dp(18), dp(14));
        TextView textView5 = new TextView(coreBootstrapActivity);
        textView5.setText("等待获取主程序组件…");
        textView5.setTextSize(2, 16.0f);
        ShellCockpitChrome.Palette palette10 = this.palette;
        if (palette10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("palette");
            palette10 = null;
        }
        textView5.setTextColor(palette10.getPrimaryText());
        textView5.setLineSpacing(dp(3), 1.0f);
        this.statusView = textView5;
        linearLayout8.addView(textView5, new LinearLayout.LayoutParams(-1, -2));
        ProgressBar progressBar = new ProgressBar(coreBootstrapActivity, null, android.R.attr.progressBarStyleHorizontal);
        progressBar.setIndeterminate(true);
        ShellCockpitChrome.Palette palette11 = this.palette;
        if (palette11 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("palette");
            palette11 = null;
        }
        progressBar.setIndeterminateTintList(ColorStateList.valueOf(palette11.getAccent()));
        progressBar.setVisibility(8);
        this.progressBar = progressBar;
        LinearLayout.LayoutParams layoutParams8 = new LinearLayout.LayoutParams(-1, dp(7));
        layoutParams8.topMargin = dp(12);
        Unit unit8 = Unit.INSTANCE;
        linearLayout8.addView(progressBar, layoutParams8);
        LinearLayout.LayoutParams layoutParams9 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams9.topMargin = dp(24);
        Unit unit9 = Unit.INSTANCE;
        linearLayout4.addView(linearLayout8, layoutParams9);
        LinearLayout.LayoutParams layoutParams10 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams10.bottomMargin = dp(20);
        Unit unit10 = Unit.INSTANCE;
        linearLayout2.addView(linearLayout4, layoutParams10);
        LinearLayout linearLayout9 = new LinearLayout(coreBootstrapActivity);
        linearLayout9.setOrientation(1);
        linearLayout9.setBackground(ShellCockpitChrome.recessedCard$default(ShellCockpitChrome.INSTANCE, coreBootstrapActivity, zIsNightMode, false, 4, null));
        linearLayout9.setPadding(dp(28), dp(22), dp(28), dp(24));
        linearLayout9.setVisibility(8);
        this.lanCard = linearLayout9;
        ShellCockpitChrome shellCockpitChrome7 = ShellCockpitChrome.INSTANCE;
        ShellCockpitChrome.Palette palette12 = this.palette;
        if (palette12 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("palette");
            palette12 = null;
        }
        LinearLayout linearLayoutSectionHeader = shellCockpitChrome7.sectionHeader(coreBootstrapActivity, palette12, "手机扫码无线上传");
        LinearLayout.LayoutParams layoutParams11 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams11.bottomMargin = dp(16);
        Unit unit11 = Unit.INSTANCE;
        linearLayout9.addView(linearLayoutSectionHeader, layoutParams11);
        LinearLayout linearLayout10 = new LinearLayout(coreBootstrapActivity);
        linearLayout10.setOrientation(i2 ^ 1);
        linearLayout10.setGravity(16);
        FrameLayout frameLayout2 = new FrameLayout(coreBootstrapActivity);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(-1);
        gradientDrawable.setCornerRadius(dp(16));
        frameLayout2.setBackground(gradientDrawable);
        frameLayout2.setPadding(dp(12), dp(12), dp(12), dp(12));
        ImageView imageView2 = new ImageView(coreBootstrapActivity);
        imageView2.setScaleType(ImageView.ScaleType.FIT_CENTER);
        this.lanQrImage = imageView2;
        frameLayout2.addView(imageView2, new FrameLayout.LayoutParams(dp(184), dp(184)));
        FrameLayout frameLayout3 = frameLayout2;
        LinearLayout.LayoutParams layoutParams12 = new LinearLayout.LayoutParams(-2, -2);
        if (i2 != 0) {
            layoutParams12.setMarginEnd(dp(24));
        } else {
            layoutParams12.bottomMargin = dp(16);
        }
        Unit unit12 = Unit.INSTANCE;
        linearLayout10.addView(frameLayout3, layoutParams12);
        LinearLayout linearLayout11 = new LinearLayout(coreBootstrapActivity);
        linearLayout11.setOrientation(1);
        TextView textView6 = new TextView(coreBootstrapActivity);
        textView6.setText("1. 将手机连接至车机热点或与车机相同的 Wi-Fi 网络。\n2. 用手机扫描左侧二维码或在浏览器打开下方地址，选择 ZCarPlay 核心包（.zkbundle） 上传即可自动启动。");
        textView6.setTextSize(2, 16.0f);
        ShellCockpitChrome.Palette palette13 = this.palette;
        if (palette13 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("palette");
            palette13 = null;
        }
        textView6.setTextColor(palette13.getSecondaryText());
        textView6.setLineSpacing(dp(4), 1.0f);
        linearLayout11.addView(textView6);
        TextView textView7 = new TextView(coreBootstrapActivity);
        textView7.setTextSize(2, 15.0f);
        ShellCockpitChrome.Palette palette14 = this.palette;
        if (palette14 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("palette");
            palette14 = null;
        }
        textView7.setTextColor(palette14.getPrimaryText());
        textView7.setTypeface(Typeface.MONOSPACE);
        textView7.setTextIsSelectable(true);
        textView7.setPadding(dp(14), dp(10), dp(14), dp(10));
        textView7.setBackground(ShellCockpitChrome.INSTANCE.heroBottomBar(coreBootstrapActivity, zIsNightMode));
        this.lanUrlText = textView7;
        LinearLayout.LayoutParams layoutParams13 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams13.topMargin = dp(12);
        Unit unit13 = Unit.INSTANCE;
        linearLayout11.addView(textView7, layoutParams13);
        TextView textViewPillView2 = ShellCockpitChrome.INSTANCE.pillView(coreBootstrapActivity, zIsNightMode, "验证码：------", ShellCockpitChrome.PillTone.WARNING);
        this.lanCodeBadge = textViewPillView2;
        if (textViewPillView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("lanCodeBadge");
            textViewPillView2 = null;
        }
        LinearLayout.LayoutParams layoutParams14 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams14.topMargin = dp(12);
        Unit unit14 = Unit.INSTANCE;
        linearLayout11.addView(textViewPillView2, layoutParams14);
        linearLayout10.addView(linearLayout11, new LinearLayout.LayoutParams(i2 != 0 ? 0 : -1, -2, i2 != 0 ? 1.0f : 0.0f));
        LinearLayout linearLayout12 = this.lanCard;
        if (linearLayout12 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("lanCard");
            linearLayout12 = null;
        }
        linearLayout12.addView(linearLayout10, new LinearLayout.LayoutParams(-1, -2));
        LinearLayout linearLayout13 = this.lanCard;
        if (linearLayout13 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("lanCard");
            linearLayout13 = null;
        }
        LinearLayout.LayoutParams layoutParams15 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams15.bottomMargin = dp(20);
        Unit unit15 = Unit.INSTANCE;
        linearLayout2.addView(linearLayout13, layoutParams15);
        LinearLayout linearLayout14 = new LinearLayout(coreBootstrapActivity);
        linearLayout14.setOrientation(1);
        linearLayout14.setBackground(ShellCockpitChrome.INSTANCE.recessedCard(coreBootstrapActivity, zIsNightMode, true));
        linearLayout14.setPadding(dp(28), dp(22), dp(28), dp(22));
        ShellCockpitChrome shellCockpitChrome8 = ShellCockpitChrome.INSTANCE;
        ShellCockpitChrome.Palette palette15 = this.palette;
        if (palette15 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("palette");
            palette15 = null;
        }
        LinearLayout linearLayoutSectionHeader2 = shellCockpitChrome8.sectionHeader(coreBootstrapActivity, palette15, "获取方式说明");
        LinearLayout.LayoutParams layoutParams16 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams16.bottomMargin = dp(12);
        Unit unit16 = Unit.INSTANCE;
        linearLayout14.addView(linearLayoutSectionHeader2, layoutParams16);
        TextView textView8 = new TextView(coreBootstrapActivity);
        textView8.setText("• 在线更新：自动连接更新服务器下载并校验最新主程序包。\n• 手机扫码上传：适合离线或无外网环境，用手机浏览器无线推送更新包。\n• 导入 .zkmod / .zkbundle：支持从车机本机存储或 U 盘的 Download 目录读取安装包。");
        textView8.setTextSize(2, 16.0f);
        ShellCockpitChrome.Palette palette16 = this.palette;
        if (palette16 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("palette");
            palette = null;
        } else {
            palette = palette16;
        }
        textView8.setTextColor(palette.getSecondaryText());
        textView8.setLineSpacing(dp(6), 1.0f);
        linearLayout14.addView(textView8);
        linearLayout2.addView(linearLayout14, new LinearLayout.LayoutParams(-1, -2));
        setContentView(frameLayout);
    }

    static final Unit onCreate$lambda$14(CoreBootstrapActivity coreBootstrapActivity) {
        coreBootstrapActivity.fpPullFromPeer();
        return Unit.INSTANCE;
    }

    static final Unit onCreate$lambda$15(CoreBootstrapActivity coreBootstrapActivity) {
        coreBootstrapActivity.fpFlipLanSrv();
        return Unit.INSTANCE;
    }

    static final Unit onCreate$lambda$16(CoreBootstrapActivity coreBootstrapActivity) {
        coreBootstrapActivity.fpEnterNativePicker();
        return Unit.INSTANCE;
    }

    @Override // android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        LanTransferHandle lanTransferHandle = this.lanHandle;
        if (lanTransferHandle != null) {
            lanTransferHandle.stop();
        }
        this.lanHandle = null;
        this.worker.shutdownNow();
    }

    private final void setBusy(final boolean active, final String pillText, final ShellCockpitChrome.PillTone tone, final String message) {
        runOnUiThread(new Runnable() { // from class: com.zcplay.shell.runtime.CoreBootstrapActivity$$ExternalSyntheticLambda2
            @Override // java.lang.Runnable
            public final void run() {
                CoreBootstrapActivity.setBusy$lambda$46(this.f$0, active, message, pillText, tone);
            }
        });
    }

    static final void setBusy$lambda$46(CoreBootstrapActivity coreBootstrapActivity, boolean z, String str, String str2, ShellCockpitChrome.PillTone pillTone) {
        TextView textView;
        coreBootstrapActivity.busy = z;
        Button button = coreBootstrapActivity.onlineBtn;
        ShellCockpitChrome.Palette palette = null;
        if (button == null) {
            Intrinsics.throwUninitializedPropertyAccessException("onlineBtn");
            button = null;
        }
        button.setEnabled(!z);
        Button button2 = coreBootstrapActivity.importBtn;
        if (button2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("importBtn");
            button2 = null;
        }
        button2.setEnabled(!z);
        ProgressBar progressBar = coreBootstrapActivity.progressBar;
        if (progressBar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("progressBar");
            progressBar = null;
        }
        progressBar.setVisibility(z ? 0 : 8);
        TextView textView2 = coreBootstrapActivity.statusView;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("statusView");
            textView2 = null;
        }
        textView2.setText(str);
        ShellCockpitChrome shellCockpitChrome = ShellCockpitChrome.INSTANCE;
        CoreBootstrapActivity coreBootstrapActivity2 = coreBootstrapActivity;
        TextView textView3 = coreBootstrapActivity.statusPill;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("statusPill");
            textView = null;
        } else {
            textView = textView3;
        }
        ShellCockpitChrome.Palette palette2 = coreBootstrapActivity.palette;
        if (palette2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("palette");
        } else {
            palette = palette2;
        }
        shellCockpitChrome.updatePillView(coreBootstrapActivity2, textView, palette.getNight(), str2, pillTone);
    }

    private final void fpPullFromPeer() {
        if (this.busy) {
            return;
        }
        setBusy(true, "正在检查", ShellCockpitChrome.PillTone.QUIET, "正在检查最新版本…");
        this.worker.execute(new Runnable() { // from class: com.zcplay.shell.runtime.CoreBootstrapActivity$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                CoreBootstrapActivity.downloadFromRemote$lambda$50(this.f$0);
            }
        });
    }

    static final void downloadFromRemote$lambda$50(final CoreBootstrapActivity coreBootstrapActivity) {
        CoreBootstrapActivity coreBootstrapActivity2 = coreBootstrapActivity;
        CoreRemoteUpdater.CheckResult checkResultCheckLatestWithDevice$default = CoreRemoteUpdater.checkLatestWithDevice$default(CoreRemoteUpdater.INSTANCE, coreBootstrapActivity2, null, null, 0, null, 22, null);
        if (checkResultCheckLatestWithDevice$default instanceof CoreRemoteUpdater.CheckResult.Failed) {
            String reason = ((CoreRemoteUpdater.CheckResult.Failed) checkResultCheckLatestWithDevice$default).getReason();
            if (StringsKt.isBlank(reason)) {
                reason = "检查失败，请确认车机网络畅通后重试，或使用「手机扫码上传」。";
            }
            coreBootstrapActivity.setBusy(false, "无法更新", ShellCockpitChrome.PillTone.WARNING, reason);
            return;
        }
        if (checkResultCheckLatestWithDevice$default instanceof CoreRemoteUpdater.CheckResult.UpToDate) {
            coreBootstrapActivity.setBusy(false, "暂无更新包", ShellCockpitChrome.PillTone.WARNING, "暂未发现可下载的主程序包，请稍后重试或导入本地 .zkmod。");
            return;
        }
        if (!(checkResultCheckLatestWithDevice$default instanceof CoreRemoteUpdater.CheckResult.UpdateAvailable)) {
            throw new NoWhenBranchMatchedException();
        }
        CoreRemoteUpdater.CoreReleaseInfo release = ((CoreRemoteUpdater.CheckResult.UpdateAvailable) checkResultCheckLatestWithDevice$default).getRelease();
        coreBootstrapActivity.setBusy(true, "下载中", ShellCockpitChrome.PillTone.QUIET, "发现版本 v" + release.getVersion() + "，正在下载并校验…");
        ModuleInstallResult moduleInstallResultDownloadAndInstallWithDevice = CoreRemoteUpdater.INSTANCE.downloadAndInstallWithDevice(coreBootstrapActivity2, release, 0);
        if (moduleInstallResultDownloadAndInstallWithDevice instanceof ModuleInstallResult.Installed) {
            coreBootstrapActivity.setBusy(true, "已就绪", ShellCockpitChrome.PillTone.GOOD, "已安装 v" + ((ModuleInstallResult.Installed) moduleInstallResultDownloadAndInstallWithDevice).getDescriptor().getVersion() + "，正在启动 ZCarPlay…");
            coreBootstrapActivity.runOnUiThread(new Runnable() { // from class: com.zcplay.shell.runtime.CoreBootstrapActivity$$ExternalSyntheticLambda3
                @Override // java.lang.Runnable
                public final void run() {
                    CoreBootLoader.INSTANCE.requestProcessRestart(this.f$0);
                }
            });
            return;
        }
        if (moduleInstallResultDownloadAndInstallWithDevice instanceof ModuleInstallResult.Rejected) {
            coreBootstrapActivity.setBusy(false, "校验失败", ShellCockpitChrome.PillTone.WARNING, "更新包签名校验未通过，请重新获取官方安装包。");
            return;
        }
        if (!(moduleInstallResultDownloadAndInstallWithDevice instanceof ModuleInstallResult.Failed)) {
            throw new NoWhenBranchMatchedException();
        }
        ShellCockpitChrome.PillTone pillTone = ShellCockpitChrome.PillTone.WARNING;
        String reason2 = ((ModuleInstallResult.Failed) moduleInstallResultDownloadAndInstallWithDevice).getReason();
        if (StringsKt.isBlank(reason2)) {
            reason2 = "安装失败，请检查网络或存储空间后重试。";
        }
        coreBootstrapActivity.setBusy(false, "安装失败", pillTone, reason2);
    }

    private final void fpFlipLanSrv() {
        LanTransferHandle lanTransferHandle = this.lanHandle;
        if (lanTransferHandle != null) {
            if (lanTransferHandle != null) {
                lanTransferHandle.stop();
            }
            this.lanHandle = null;
            runOnUiThread(new Runnable() { // from class: com.zcplay.shell.runtime.CoreBootstrapActivity$$ExternalSyntheticLambda14
                @Override // java.lang.Runnable
                public final void run() {
                    CoreBootstrapActivity.toggleLanServer$lambda$51(this.f$0);
                }
            });
            return;
        }
        setBusy(true, "开启服务", ShellCockpitChrome.PillTone.QUIET, "正在开启局域网扫码上传服务…");
        this.worker.execute(new Runnable() { // from class: com.zcplay.shell.runtime.CoreBootstrapActivity$$ExternalSyntheticLambda15
            @Override // java.lang.Runnable
            public final void run() {
                CoreBootstrapActivity.toggleLanServer$lambda$57(this.f$0);
            }
        });
    }

    static final void toggleLanServer$lambda$51(CoreBootstrapActivity coreBootstrapActivity) {
        TextView textView;
        LinearLayout linearLayout = coreBootstrapActivity.lanCard;
        ShellCockpitChrome.Palette palette = null;
        if (linearLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("lanCard");
            linearLayout = null;
        }
        linearLayout.setVisibility(8);
        Button button = coreBootstrapActivity.lanBtn;
        if (button == null) {
            Intrinsics.throwUninitializedPropertyAccessException("lanBtn");
            button = null;
        }
        button.setText("手机扫码上传");
        if (coreBootstrapActivity.busy) {
            return;
        }
        TextView textView2 = coreBootstrapActivity.statusView;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("statusView");
            textView2 = null;
        }
        textView2.setText("已停止手机扫码上传。");
        ShellCockpitChrome shellCockpitChrome = ShellCockpitChrome.INSTANCE;
        CoreBootstrapActivity coreBootstrapActivity2 = coreBootstrapActivity;
        TextView textView3 = coreBootstrapActivity.statusPill;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("statusPill");
            textView = null;
        } else {
            textView = textView3;
        }
        ShellCockpitChrome.Palette palette2 = coreBootstrapActivity.palette;
        if (palette2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("palette");
        } else {
            palette = palette2;
        }
        shellCockpitChrome.updatePillView(coreBootstrapActivity2, textView, palette.getNight(), "待初始化", ShellCockpitChrome.PillTone.WARNING);
    }

    static final void toggleLanServer$lambda$57(final CoreBootstrapActivity coreBootstrapActivity) {
        Object objM511constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            LanTransferHandle lanTransferHandleStartCoreLanTransferServer$default = CoreBootLoader.startCoreLanTransferServer$default(CoreBootLoader.INSTANCE, 0, new Function2() { // from class: com.zcplay.shell.runtime.CoreBootstrapActivity$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return CoreBootstrapActivity.toggleLanServer$lambda$57$lambda$55$lambda$53(this.f$0, (String) obj, (ModuleInstallResult) obj2);
                }
            }, 1, null);
            coreBootstrapActivity.lanHandle = lanTransferHandleStartCoreLanTransferServer$default;
            final LanTransferSessionInfo session = lanTransferHandleStartCoreLanTransferServer$default.getSession();
            final Bitmap bitmapGenerateQrBitmap = ShellCockpitChrome.INSTANCE.generateQrBitmap(session.getQrDirectUrl(), coreBootstrapActivity.dp(220));
            coreBootstrapActivity.runOnUiThread(new Runnable() { // from class: com.zcplay.shell.runtime.CoreBootstrapActivity$$ExternalSyntheticLambda5
                @Override // java.lang.Runnable
                public final void run() {
                    CoreBootstrapActivity.toggleLanServer$lambda$57$lambda$55$lambda$54(this.f$0, session, bitmapGenerateQrBitmap);
                }
            });
            objM511constructorimpl = Result.m511constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM511constructorimpl = Result.m511constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m514exceptionOrNullimpl(objM511constructorimpl) != null) {
            coreBootstrapActivity.setBusy(false, "开启失败", ShellCockpitChrome.PillTone.WARNING, "无法开启上传服务，请先连接 Wi-Fi 或开启车机热点。");
        }
    }

    static final Unit toggleLanServer$lambda$57$lambda$55$lambda$53(final CoreBootstrapActivity coreBootstrapActivity, String str, ModuleInstallResult result) {
        Intrinsics.checkNotNullParameter(str, "<unused var>");
        Intrinsics.checkNotNullParameter(result, "result");
        if (result instanceof ModuleInstallResult.Installed) {
            coreBootstrapActivity.setBusy(true, "已就绪", ShellCockpitChrome.PillTone.GOOD, "已接收并安装 v" + ((ModuleInstallResult.Installed) result).getDescriptor().getVersion() + "，正在启动 ZCarPlay…");
            coreBootstrapActivity.runOnUiThread(new Runnable() { // from class: com.zcplay.shell.runtime.CoreBootstrapActivity$$ExternalSyntheticLambda7
                @Override // java.lang.Runnable
                public final void run() {
                    CoreBootLoader.INSTANCE.requestProcessRestart(this.f$0);
                }
            });
        } else if (result instanceof ModuleInstallResult.Rejected) {
            coreBootstrapActivity.setBusy(false, "校验失败", ShellCockpitChrome.PillTone.WARNING, "上传的更新包签名校验未通过。");
        } else {
            if (!(result instanceof ModuleInstallResult.Failed)) {
                throw new NoWhenBranchMatchedException();
            }
            coreBootstrapActivity.setBusy(false, "安装失败", ShellCockpitChrome.PillTone.WARNING, "安装失败，请重新上传。");
        }
        return Unit.INSTANCE;
    }

    static final void toggleLanServer$lambda$57$lambda$55$lambda$54(CoreBootstrapActivity coreBootstrapActivity, LanTransferSessionInfo lanTransferSessionInfo, Bitmap bitmap) {
        TextView textView;
        TextView textView2;
        coreBootstrapActivity.busy = false;
        Button button = coreBootstrapActivity.onlineBtn;
        ShellCockpitChrome.Palette palette = null;
        if (button == null) {
            Intrinsics.throwUninitializedPropertyAccessException("onlineBtn");
            button = null;
        }
        button.setEnabled(true);
        Button button2 = coreBootstrapActivity.importBtn;
        if (button2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("importBtn");
            button2 = null;
        }
        button2.setEnabled(true);
        ProgressBar progressBar = coreBootstrapActivity.progressBar;
        if (progressBar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("progressBar");
            progressBar = null;
        }
        progressBar.setVisibility(8);
        Button button3 = coreBootstrapActivity.lanBtn;
        if (button3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("lanBtn");
            button3 = null;
        }
        button3.setText("停止扫码上传");
        TextView textView3 = coreBootstrapActivity.lanUrlText;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("lanUrlText");
            textView3 = null;
        }
        textView3.setText(lanTransferSessionInfo.getQrDirectUrl());
        ShellCockpitChrome shellCockpitChrome = ShellCockpitChrome.INSTANCE;
        CoreBootstrapActivity coreBootstrapActivity2 = coreBootstrapActivity;
        TextView textView4 = coreBootstrapActivity.lanCodeBadge;
        if (textView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("lanCodeBadge");
            textView = null;
        } else {
            textView = textView4;
        }
        ShellCockpitChrome.Palette palette2 = coreBootstrapActivity.palette;
        if (palette2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("palette");
            palette2 = null;
        }
        shellCockpitChrome.updatePillView(coreBootstrapActivity2, textView, palette2.getNight(), "配对验证码：" + lanTransferSessionInfo.getPairingCode(), ShellCockpitChrome.PillTone.WARNING);
        if (bitmap != null) {
            ImageView imageView = coreBootstrapActivity.lanQrImage;
            if (imageView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("lanQrImage");
                imageView = null;
            }
            imageView.setImageBitmap(bitmap);
            ImageView imageView2 = coreBootstrapActivity.lanQrImage;
            if (imageView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("lanQrImage");
                imageView2 = null;
            }
            Object parent = imageView2.getParent();
            View view = parent instanceof View ? (View) parent : null;
            if (view != null) {
                view.setVisibility(0);
            }
        } else {
            ImageView imageView3 = coreBootstrapActivity.lanQrImage;
            if (imageView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("lanQrImage");
                imageView3 = null;
            }
            Object parent2 = imageView3.getParent();
            View view2 = parent2 instanceof View ? (View) parent2 : null;
            if (view2 != null) {
                view2.setVisibility(8);
            }
        }
        LinearLayout linearLayout = coreBootstrapActivity.lanCard;
        if (linearLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("lanCard");
            linearLayout = null;
        }
        linearLayout.setVisibility(0);
        TextView textView5 = coreBootstrapActivity.statusView;
        if (textView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("statusView");
            textView5 = null;
        }
        textView5.setText("扫码上传服务已开启，等待手机发送 ZCarPlay 核心包（.zkbundle）…");
        ShellCockpitChrome shellCockpitChrome2 = ShellCockpitChrome.INSTANCE;
        TextView textView6 = coreBootstrapActivity.statusPill;
        if (textView6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("statusPill");
            textView2 = null;
        } else {
            textView2 = textView6;
        }
        ShellCockpitChrome.Palette palette3 = coreBootstrapActivity.palette;
        if (palette3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("palette");
        } else {
            palette = palette3;
        }
        shellCockpitChrome2.updatePillView(coreBootstrapActivity2, textView2, palette.getNight(), "等待上传", ShellCockpitChrome.PillTone.GOOD);
    }

    private final void fpEnterNativePicker() {
        Object objM511constructorimpl;
        Object objM511constructorimpl2;
        if (this.busy) {
            return;
        }
        Intent intent = new Intent("android.intent.action.OPEN_DOCUMENT");
        intent.addCategory("android.intent.category.OPENABLE");
        intent.setType("*/*");
        if (intent.resolveActivity(getPackageManager()) != null) {
            try {
                Result.Companion companion = Result.INSTANCE;
                CoreBootstrapActivity coreBootstrapActivity = this;
                startActivityForResult(intent, REQ_IMPORT_CORE);
                objM511constructorimpl = Result.m511constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM511constructorimpl = Result.m511constructorimpl(ResultKt.createFailure(th));
            }
            if (Result.m518isSuccessimpl(objM511constructorimpl)) {
                return;
            }
        }
        Intent intent2 = new Intent("android.intent.action.GET_CONTENT");
        intent2.addCategory("android.intent.category.OPENABLE");
        intent2.setType("*/*");
        if (intent2.resolveActivity(getPackageManager()) != null) {
            try {
                Result.Companion companion3 = Result.INSTANCE;
                CoreBootstrapActivity coreBootstrapActivity2 = this;
                startActivityForResult(intent2, REQ_IMPORT_CORE);
                objM511constructorimpl2 = Result.m511constructorimpl(Unit.INSTANCE);
            } catch (Throwable th2) {
                Result.Companion companion4 = Result.INSTANCE;
                objM511constructorimpl2 = Result.m511constructorimpl(ResultKt.createFailure(th2));
            }
            if (Result.m518isSuccessimpl(objM511constructorimpl2)) {
                return;
            }
        }
        final List<File> listScanLocalZkModFiles = scanLocalZkModFiles();
        if (listScanLocalZkModFiles.isEmpty()) {
            setBusy(false, "未找到文件", ShellCockpitChrome.PillTone.WARNING, "当前车机未内置文件管理器，且 Download 或 U 盘中未找到 .zkmod 文件，请放入 Download 目录或使用「手机扫码上传」。");
            return;
        }
        List<File> list = listScanLocalZkModFiles;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        for (File file : list) {
            arrayList.add(file.getName() + " (" + RangesKt.coerceAtLeast(file.length() / PlaybackStateCompat.ACTION_PLAY_FROM_MEDIA_ID, 1L) + " KB)");
        }
        String[] strArr = (String[]) arrayList.toArray(new String[0]);
        CoreBootstrapActivity coreBootstrapActivity3 = this;
        ShellCockpitChrome shellCockpitChrome = ShellCockpitChrome.INSTANCE;
        ShellCockpitChrome.Palette palette = this.palette;
        if (palette == null) {
            Intrinsics.throwUninitializedPropertyAccessException("palette");
            palette = null;
        }
        new AlertDialog.Builder(coreBootstrapActivity3, shellCockpitChrome.dialogTheme(palette.getNight())).setTitle("选择 .zkmod 更新包").setItems(strArr, new DialogInterface.OnClickListener() { // from class: com.zcplay.shell.runtime.CoreBootstrapActivity$$ExternalSyntheticLambda9
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                CoreBootstrapActivity.openLocalPicker$lambda$68(listScanLocalZkModFiles, this, dialogInterface, i);
            }
        }).setNegativeButton("取消", (DialogInterface.OnClickListener) null).show();
    }

    static final void openLocalPicker$lambda$68(List list, final CoreBootstrapActivity coreBootstrapActivity, DialogInterface dialogInterface, int i) {
        final File file = (File) list.get(i);
        coreBootstrapActivity.setBusy(true, "安装中", ShellCockpitChrome.PillTone.QUIET, "正在校验并安装 " + file.getName() + "…");
        coreBootstrapActivity.worker.execute(new Runnable() { // from class: com.zcplay.shell.runtime.CoreBootstrapActivity$$ExternalSyntheticLambda6
            @Override // java.lang.Runnable
            public final void run() {
                CoreBootstrapActivity.openLocalPicker$lambda$68$lambda$67(this.f$0, file);
            }
        });
    }

    static final void openLocalPicker$lambda$68$lambda$67(final CoreBootstrapActivity coreBootstrapActivity, File file) {
        ModuleInstallResult.Failed failedM511constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            FileInputStream fileInputStream = new FileInputStream(file);
            try {
                ModuleInstallResult moduleInstallResultInstallCorePackage$default = CoreBootLoader.installCorePackage$default(CoreBootLoader.INSTANCE, fileInputStream, "local:" + file.getAbsolutePath(), null, 4, null);
                CloseableKt.closeFinally(fileInputStream, null);
                failedM511constructorimpl = Result.m511constructorimpl(moduleInstallResultInstallCorePackage$default);
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    CloseableKt.closeFinally(fileInputStream, th);
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            Result.Companion companion2 = Result.INSTANCE;
            failedM511constructorimpl = Result.m511constructorimpl(ResultKt.createFailure(th3));
        }
        if (Result.m514exceptionOrNullimpl(failedM511constructorimpl) != null) {
            failedM511constructorimpl = new ModuleInstallResult.Failed("读取失败", null, null, 6, null);
        }
        ModuleInstallResult moduleInstallResult = (ModuleInstallResult) failedM511constructorimpl;
        if (moduleInstallResult instanceof ModuleInstallResult.Installed) {
            coreBootstrapActivity.setBusy(true, "已就绪", ShellCockpitChrome.PillTone.GOOD, "已安装 v" + ((ModuleInstallResult.Installed) moduleInstallResult).getDescriptor().getVersion() + "，正在启动 ZCarPlay…");
            coreBootstrapActivity.runOnUiThread(new Runnable() { // from class: com.zcplay.shell.runtime.CoreBootstrapActivity$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    CoreBootLoader.INSTANCE.requestProcessRestart(this.f$0);
                }
            });
            return;
        }
        if (moduleInstallResult instanceof ModuleInstallResult.Rejected) {
            coreBootstrapActivity.setBusy(false, "校验失败", ShellCockpitChrome.PillTone.WARNING, "更新包签名校验未通过。");
        } else {
            if (!(moduleInstallResult instanceof ModuleInstallResult.Failed)) {
                throw new NoWhenBranchMatchedException();
            }
            coreBootstrapActivity.setBusy(false, "安装失败", ShellCockpitChrome.PillTone.WARNING, "安装失败，请确认文件完整后重试。");
        }
    }

    private final List<File> scanLocalZkModFiles() {
        Unit unit;
        Unit unit2;
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        ArrayList arrayList = new ArrayList();
        try {
            Result.Companion companion = Result.INSTANCE;
            CoreBootstrapActivity coreBootstrapActivity = this;
            File externalStorageDirectory = Environment.getExternalStorageDirectory();
            if (externalStorageDirectory != null) {
                arrayList.add(new File(externalStorageDirectory, "Download"));
                arrayList.add(new File(externalStorageDirectory, "Documents"));
                arrayList.add(new File(externalStorageDirectory, "ZCarPlay"));
                arrayList.add(externalStorageDirectory);
            }
            Result.m511constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m511constructorimpl(ResultKt.createFailure(th));
        }
        File externalFilesDir = getExternalFilesDir(null);
        if (externalFilesDir != null) {
            arrayList.add(externalFilesDir);
        }
        try {
            Result.Companion companion3 = Result.INSTANCE;
            CoreBootstrapActivity coreBootstrapActivity2 = this;
            File[] fileArrListFiles = new File("/storage").listFiles();
            if (fileArrListFiles != null) {
                for (File file : fileArrListFiles) {
                    if (file.isDirectory() && !Intrinsics.areEqual(file.getName(), "self") && !Intrinsics.areEqual(file.getName(), "emulated")) {
                        arrayList.add(file);
                        arrayList.add(new File(file, "Download"));
                    }
                }
                unit2 = Unit.INSTANCE;
            } else {
                unit2 = null;
            }
            Result.m511constructorimpl(unit2);
        } catch (Throwable th2) {
            Result.Companion companion4 = Result.INSTANCE;
            Result.m511constructorimpl(ResultKt.createFailure(th2));
        }
        Iterator it = arrayList.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            Object next = it.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            File file2 = (File) next;
            if (file2.isDirectory() && file2.canRead()) {
                try {
                    Result.Companion companion5 = Result.INSTANCE;
                    CoreBootstrapActivity coreBootstrapActivity3 = this;
                    File[] fileArrListFiles2 = file2.listFiles();
                    if (fileArrListFiles2 != null) {
                        for (File file3 : fileArrListFiles2) {
                            if (file3.isFile() && file3.canRead()) {
                                Set of = SetsKt.setOf((Object[]) new String[]{"zkmod", "zkbundle"});
                                Intrinsics.checkNotNull(file3);
                                String lowerCase = FilesKt.getExtension(file3).toLowerCase(Locale.ROOT);
                                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                                if (of.contains(lowerCase)) {
                                    linkedHashSet.add(file3.getCanonicalFile());
                                }
                            }
                        }
                        unit = Unit.INSTANCE;
                    } else {
                        unit = null;
                    }
                    Result.m511constructorimpl(unit);
                } catch (Throwable th3) {
                    Result.Companion companion6 = Result.INSTANCE;
                    Result.m511constructorimpl(ResultKt.createFailure(th3));
                }
            }
        }
        return CollectionsKt.sortedWith(linkedHashSet, new Comparator() { // from class: com.zcplay.shell.runtime.CoreBootstrapActivity$scanLocalZkModFiles$$inlined$sortedByDescending$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                return ComparisonsKt.compareValues(Long.valueOf(((File) t2).lastModified()), Long.valueOf(((File) t).lastModified()));
            }
        });
    }

    @Override // android.app.Activity
    @Deprecated(message = "Deprecated in Java")
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        final Uri data2;
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode != REQ_IMPORT_CORE || resultCode != -1 || data == null || (data2 = data.getData()) == null) {
            return;
        }
        setBusy(true, "安装中", ShellCockpitChrome.PillTone.QUIET, "正在校验并安装所选更新包…");
        this.worker.execute(new Runnable() { // from class: com.zcplay.shell.runtime.CoreBootstrapActivity$$ExternalSyntheticLambda8
            @Override // java.lang.Runnable
            public final void run() {
                CoreBootstrapActivity.onActivityResult$lambda$80(this.f$0, data2);
            }
        });
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0038 A[Catch: all -> 0x004b, TryCatch #2 {all -> 0x004b, blocks: (B:3:0x0002, B:5:0x000e, B:8:0x002a, B:18:0x0046, B:15:0x0034, B:16:0x0037, B:17:0x0038, B:6:0x0010, B:13:0x0032), top: B:42:0x0002, inners: #0, #1 }] */
    static final void onActivityResult$lambda$80(final CoreBootstrapActivity coreBootstrapActivity, Uri uri) {
        ModuleInstallResult.Failed failedM511constructorimpl;
        ModuleInstallResult.Failed failed;
        try {
            Result.Companion companion = Result.INSTANCE;
            InputStream inputStreamOpenInputStream = coreBootstrapActivity.getContentResolver().openInputStream(uri);
            if (inputStreamOpenInputStream != null) {
                InputStream inputStream = inputStreamOpenInputStream;
                try {
                    failed = CoreBootLoader.installCorePackage$default(CoreBootLoader.INSTANCE, inputStream, "local:" + uri, null, 4, null);
                    CloseableKt.closeFinally(inputStream, null);
                    if (failed == null) {
                        failed = new ModuleInstallResult.Failed("无法读取所选文件", null, null, 6, null);
                    }
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        CloseableKt.closeFinally(inputStream, th);
                        throw th2;
                    }
                }
            } else {
                failed = new ModuleInstallResult.Failed("无法读取所选文件", null, null, 6, null);
            }
            failedM511constructorimpl = Result.m511constructorimpl(failed);
        } catch (Throwable th3) {
            Result.Companion companion2 = Result.INSTANCE;
            failedM511constructorimpl = Result.m511constructorimpl(ResultKt.createFailure(th3));
        }
        if (Result.m514exceptionOrNullimpl(failedM511constructorimpl) != null) {
            failedM511constructorimpl = new ModuleInstallResult.Failed("读取失败", null, null, 6, null);
        }
        ModuleInstallResult moduleInstallResult = (ModuleInstallResult) failedM511constructorimpl;
        if (moduleInstallResult instanceof ModuleInstallResult.Installed) {
            coreBootstrapActivity.setBusy(true, "已就绪", ShellCockpitChrome.PillTone.GOOD, "已安装 v" + ((ModuleInstallResult.Installed) moduleInstallResult).getDescriptor().getVersion() + "，正在启动 ZCarPlay…");
            coreBootstrapActivity.runOnUiThread(new Runnable() { // from class: com.zcplay.shell.runtime.CoreBootstrapActivity$$ExternalSyntheticLambda10
                @Override // java.lang.Runnable
                public final void run() {
                    CoreBootLoader.INSTANCE.requestProcessRestart(this.f$0);
                }
            });
            return;
        }
        if (moduleInstallResult instanceof ModuleInstallResult.Rejected) {
            coreBootstrapActivity.setBusy(false, "校验失败", ShellCockpitChrome.PillTone.WARNING, "更新包签名校验未通过。");
        } else {
            if (!(moduleInstallResult instanceof ModuleInstallResult.Failed)) {
                throw new NoWhenBranchMatchedException();
            }
            coreBootstrapActivity.setBusy(false, "安装失败", ShellCockpitChrome.PillTone.WARNING, "安装失败，请检查文件后重试。");
        }
    }

    private final int dp(int v) {
        return ShellCockpitChrome.INSTANCE.dp(this, v);
    }
}
