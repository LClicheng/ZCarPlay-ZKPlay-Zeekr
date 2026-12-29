package com.zcplay.shell.runtime;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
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
import android.widget.ScrollView;
import android.widget.TextView;
import com.zcplay.shell.api.ModuleInstallResult;
import com.zcplay.shell.api.ModuleSlotStatus;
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
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: SafeModeActivity.kt */
@Metadata(d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 22\u00020\u0001:\u00012B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001bH\u0014J\b\u0010\u001c\u001a\u00020\u0019H\u0014J\b\u0010\u001d\u001a\u00020\u0019H\u0014J\u0012\u0010\u001e\u001a\u00020\u00192\b\u0010\u001f\u001a\u0004\u0018\u00010 H\u0014J\b\u0010!\u001a\u00020\u0019H\u0014J\b\u0010\"\u001a\u00020\u0019H\u0002J\"\u0010#\u001a\u00020\u00192\u0006\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020%2\b\u0010'\u001a\u0004\u0018\u00010(H\u0015J\b\u0010)\u001a\u00020\u0019H\u0002J\b\u0010*\u001a\u00020\u0019H\u0002J\u0016\u0010+\u001a\u00020,2\f\u0010-\u001a\b\u0012\u0004\u0012\u00020/0.H\u0002J\u0010\u00100\u001a\u00020%2\u0006\u00101\u001a\u00020%H\u0002R\u0016\u0010\u0004\u001a\n \u0006*\u0004\u0018\u00010\u00050\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\fX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\fX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0010X\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u0017X\u0082\u000e¢\u0006\u0002\n\u0000¨\u00063"}, d2 = {"Lcom/zcplay/shell/runtime/SafeModeActivity;", "Landroid/app/Activity;", "<init>", "()V", "worker", "Ljava/util/concurrent/ExecutorService;", "kotlin.jvm.PlatformType", "lanServer", "Lcom/zcplay/shell/runtime/LanModuleTransferServer;", "palette", "Lcom/zcplay/shell/runtime/ShellCockpitChrome$Palette;", "statusView", "Landroid/widget/TextView;", "lanBtn", "Landroid/widget/Button;", "lanCard", "Landroid/widget/LinearLayout;", "lanQrImage", "Landroid/widget/ImageView;", "lanUrlText", "lanCodeBadge", "moduleListContainer", "interfaceSizeOverride", "Landroid/content/res/Configuration;", "attachBaseContext", "", "newBase", "Landroid/content/Context;", "onStart", "onResume", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "onDestroy", "openLocalFilePicker", "onActivityResult", "requestCode", "", "resultCode", "data", "Landroid/content/Intent;", "toggleLanServer", "refreshModuleList", "formatResults", "", "results", "", "Lcom/zcplay/shell/api/ModuleInstallResult;", "dp", "value", "Companion", "shell-runtime"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class SafeModeActivity extends Activity {
    public static final String EXTRA_REASON = "zcplay_safemode_reason";
    private static final int REQ_PICK_MODULE = 4901;
    private Configuration interfaceSizeOverride;
    private Button lanBtn;
    private LinearLayout lanCard;
    private TextView lanCodeBadge;
    private ImageView lanQrImage;
    private LanModuleTransferServer lanServer;
    private TextView lanUrlText;
    private LinearLayout moduleListContainer;
    private ShellCockpitChrome.Palette palette;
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
        SafeModeActivity safeModeActivity = this;
        boolean zIsNightMode = ShellCockpitChrome.INSTANCE.isNightMode(safeModeActivity);
        this.palette = ShellCockpitChrome.INSTANCE.palette(zIsNightMode);
        ShellCockpitChrome shellCockpitChrome2 = ShellCockpitChrome.INSTANCE;
        SafeModeActivity safeModeActivity2 = this;
        ShellCockpitChrome.Palette palette2 = this.palette;
        if (palette2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("palette");
            palette2 = null;
        }
        shellCockpitChrome2.applyWindowChrome(safeModeActivity2, palette2);
        super.onCreate(savedInstanceState);
        ShellCockpitChrome shellCockpitChrome3 = ShellCockpitChrome.INSTANCE;
        Resources resources2 = getResources();
        Intrinsics.checkNotNullExpressionValue(resources2, "getResources(...)");
        shellCockpitChrome3.enforceInterfaceSize(resources2, this.interfaceSizeOverride);
        Intent intent = getIntent();
        String stringExtra = intent != null ? intent.getStringExtra(EXTRA_REASON) : null;
        if (stringExtra == null) {
            stringExtra = "";
        }
        String safeModeReason = stringExtra;
        if (StringsKt.isBlank(safeModeReason)) {
            safeModeReason = CoreBootLoader.INSTANCE.getSafeModeReason();
        }
        String str = safeModeReason;
        if (StringsKt.isBlank(str)) {
            str = "检测到组件异常，已进入安全恢复模式。";
        }
        String str2 = str;
        int i2 = getResources().getConfiguration().screenWidthDp >= 720 ? 1 : 0;
        FrameLayout frameLayout = new FrameLayout(safeModeActivity);
        frameLayout.setBackground(ShellCockpitChrome.INSTANCE.backdrop(zIsNightMode));
        ScrollView scrollView = new ScrollView(safeModeActivity);
        scrollView.setFillViewport(true);
        scrollView.setOverScrollMode(2);
        LinearLayout linearLayout = new LinearLayout(safeModeActivity);
        linearLayout.setOrientation(1);
        linearLayout.setGravity(17);
        int iDp = dp(i2 != 0 ? 40 : 20);
        int iDp2 = dp(i2 != 0 ? 32 : 22);
        linearLayout.setPadding(iDp, iDp2, iDp, iDp2);
        LinearLayout linearLayout2 = new LinearLayout(safeModeActivity);
        linearLayout2.setOrientation(1);
        linearLayout.addView(linearLayout2, new LinearLayout.LayoutParams(i2 != 0 ? Math.min(getResources().getDisplayMetrics().widthPixels - dp(80), dp(1040)) : -1, -2));
        scrollView.addView(linearLayout, new ViewGroup.LayoutParams(-1, -2));
        frameLayout.addView(scrollView, new FrameLayout.LayoutParams(-1, -1));
        LinearLayout linearLayout3 = new LinearLayout(safeModeActivity);
        linearLayout3.setOrientation(0);
        linearLayout3.setGravity(16);
        TextView textView = new TextView(safeModeActivity);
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
        TextView textViewPillView = ShellCockpitChrome.INSTANCE.pillView(safeModeActivity, zIsNightMode, "恢复模式", ShellCockpitChrome.PillTone.WARNING);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        layoutParams.setMarginStart(dp(16));
        Unit unit = Unit.INSTANCE;
        linearLayout3.addView(textViewPillView, layoutParams);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams2.bottomMargin = dp(22);
        Unit unit2 = Unit.INSTANCE;
        linearLayout2.addView(linearLayout3, layoutParams2);
        LinearLayout linearLayout4 = new LinearLayout(safeModeActivity);
        linearLayout4.setOrientation(1);
        linearLayout4.setBackground(ShellCockpitChrome.INSTANCE.heroCard(safeModeActivity, zIsNightMode));
        linearLayout4.setPadding(dp(30), dp(28), dp(30), dp(26));
        TextView textView2 = new TextView(safeModeActivity);
        textView2.setText("安全恢复模式");
        textView2.setTextSize(2, i2 != 0 ? 32.0f : 24.0f);
        ShellCockpitChrome.Palette palette4 = this.palette;
        if (palette4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("palette");
            palette4 = null;
        }
        textView2.setTextColor(palette4.getPrimaryText());
        textView2.setTypeface(Typeface.create("sans-serif-medium", 0));
        linearLayout4.addView(textView2);
        TextView textView3 = new TextView(safeModeActivity);
        textView3.setText(str2);
        textView3.setTextSize(2, 17.0f);
        ShellCockpitChrome.Palette palette5 = this.palette;
        if (palette5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("palette");
            palette5 = null;
        }
        textView3.setTextColor(palette5.getSecondaryText());
        textView3.setLineSpacing(dp(4), 1.0f);
        textView3.setPadding(0, dp(10), 0, dp(24));
        linearLayout4.addView(textView3);
        ShellCockpitChrome shellCockpitChrome4 = ShellCockpitChrome.INSTANCE;
        ShellCockpitChrome.Palette palette6 = this.palette;
        if (palette6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("palette");
            palette6 = null;
        }
        Button buttonActionButton = shellCockpitChrome4.actionButton(safeModeActivity, palette6, "导入 .zkmod / .zkbundle", true, new Function0() { // from class: com.zcplay.shell.runtime.SafeModeActivity$$ExternalSyntheticLambda15
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SafeModeActivity.onCreate$lambda$13(this.f$0);
            }
        });
        ShellCockpitChrome shellCockpitChrome5 = ShellCockpitChrome.INSTANCE;
        ShellCockpitChrome.Palette palette7 = this.palette;
        if (palette7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("palette");
            palette7 = null;
        }
        this.lanBtn = shellCockpitChrome5.actionButton(safeModeActivity, palette7, "手机扫码上传", false, new Function0() { // from class: com.zcplay.shell.runtime.SafeModeActivity$$ExternalSyntheticLambda16
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SafeModeActivity.onCreate$lambda$14(this.f$0);
            }
        });
        ShellCockpitChrome shellCockpitChrome6 = ShellCockpitChrome.INSTANCE;
        ShellCockpitChrome.Palette palette8 = this.palette;
        if (palette8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("palette");
            palette8 = null;
        }
        Button buttonActionButton2 = shellCockpitChrome6.actionButton(safeModeActivity, palette8, "重启应用", false, new Function0() { // from class: com.zcplay.shell.runtime.SafeModeActivity$$ExternalSyntheticLambda17
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SafeModeActivity.onCreate$lambda$15(this.f$0);
            }
        });
        LinearLayout linearLayout5 = new LinearLayout(safeModeActivity);
        linearLayout5.setOrientation(i2 ^ 1);
        linearLayout5.setGravity(16);
        if (i2 != 0) {
            LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-2, dp(56));
            layoutParams3.setMarginEnd(dp(14));
            Unit unit3 = Unit.INSTANCE;
            linearLayout5.addView(buttonActionButton, layoutParams3);
            Button button = this.lanBtn;
            if (button == null) {
                Intrinsics.throwUninitializedPropertyAccessException("lanBtn");
                button = null;
            }
            LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(-2, dp(56));
            layoutParams4.setMarginEnd(dp(14));
            Unit unit4 = Unit.INSTANCE;
            linearLayout5.addView(button, layoutParams4);
            linearLayout5.addView(buttonActionButton2, new LinearLayout.LayoutParams(-2, dp(56)));
            i = -1;
        } else {
            LinearLayout.LayoutParams layoutParams5 = new LinearLayout.LayoutParams(-1, dp(56));
            layoutParams5.bottomMargin = dp(12);
            Unit unit5 = Unit.INSTANCE;
            linearLayout5.addView(buttonActionButton, layoutParams5);
            Button button2 = this.lanBtn;
            if (button2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("lanBtn");
                button2 = null;
            }
            i = -1;
            LinearLayout.LayoutParams layoutParams6 = new LinearLayout.LayoutParams(-1, dp(56));
            layoutParams6.bottomMargin = dp(12);
            Unit unit6 = Unit.INSTANCE;
            linearLayout5.addView(button2, layoutParams6);
            linearLayout5.addView(buttonActionButton2, new LinearLayout.LayoutParams(-1, dp(56)));
        }
        linearLayout4.addView(linearLayout5, new LinearLayout.LayoutParams(i, -2));
        TextView textView4 = new TextView(safeModeActivity);
        textView4.setText("可导入新的主程序包或恢复至上一稳定版本，完成后重启应用即可恢复。");
        textView4.setTextSize(2, 16.0f);
        ShellCockpitChrome.Palette palette9 = this.palette;
        if (palette9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("palette");
            palette9 = null;
        }
        textView4.setTextColor(palette9.getPrimaryText());
        textView4.setPadding(dp(18), dp(14), dp(18), dp(14));
        textView4.setBackground(ShellCockpitChrome.INSTANCE.heroBottomBar(safeModeActivity, zIsNightMode));
        this.statusView = textView4;
        LinearLayout.LayoutParams layoutParams7 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams7.topMargin = dp(22);
        Unit unit7 = Unit.INSTANCE;
        linearLayout4.addView(textView4, layoutParams7);
        LinearLayout.LayoutParams layoutParams8 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams8.bottomMargin = dp(20);
        Unit unit8 = Unit.INSTANCE;
        linearLayout2.addView(linearLayout4, layoutParams8);
        LinearLayout linearLayout6 = new LinearLayout(safeModeActivity);
        linearLayout6.setOrientation(1);
        linearLayout6.setBackground(ShellCockpitChrome.recessedCard$default(ShellCockpitChrome.INSTANCE, safeModeActivity, zIsNightMode, false, 4, null));
        linearLayout6.setPadding(dp(28), dp(22), dp(28), dp(24));
        linearLayout6.setVisibility(8);
        this.lanCard = linearLayout6;
        ShellCockpitChrome shellCockpitChrome7 = ShellCockpitChrome.INSTANCE;
        ShellCockpitChrome.Palette palette10 = this.palette;
        if (palette10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("palette");
            palette10 = null;
        }
        LinearLayout linearLayoutSectionHeader = shellCockpitChrome7.sectionHeader(safeModeActivity, palette10, "手机扫码无线上传");
        LinearLayout.LayoutParams layoutParams9 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams9.bottomMargin = dp(16);
        Unit unit9 = Unit.INSTANCE;
        linearLayout6.addView(linearLayoutSectionHeader, layoutParams9);
        LinearLayout linearLayout7 = new LinearLayout(safeModeActivity);
        linearLayout7.setOrientation(i2 ^ 1);
        linearLayout7.setGravity(16);
        FrameLayout frameLayout2 = new FrameLayout(safeModeActivity);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(-1);
        gradientDrawable.setCornerRadius(dp(16));
        frameLayout2.setBackground(gradientDrawable);
        frameLayout2.setPadding(dp(12), dp(12), dp(12), dp(12));
        ImageView imageView = new ImageView(safeModeActivity);
        imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        this.lanQrImage = imageView;
        frameLayout2.addView(imageView, new FrameLayout.LayoutParams(dp(180), dp(180)));
        FrameLayout frameLayout3 = frameLayout2;
        LinearLayout.LayoutParams layoutParams10 = new LinearLayout.LayoutParams(-2, -2);
        if (i2 != 0) {
            layoutParams10.setMarginEnd(dp(24));
        } else {
            layoutParams10.bottomMargin = dp(16);
        }
        Unit unit10 = Unit.INSTANCE;
        linearLayout7.addView(frameLayout3, layoutParams10);
        LinearLayout linearLayout8 = new LinearLayout(safeModeActivity);
        linearLayout8.setOrientation(1);
        TextView textView5 = new TextView(safeModeActivity);
        textView5.setText("手机连接同一 Wi-Fi 或车机热点后，扫码或在浏览器访问下方地址上传修复包：");
        textView5.setTextSize(2, 16.0f);
        ShellCockpitChrome.Palette palette11 = this.palette;
        if (palette11 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("palette");
            palette11 = null;
        }
        textView5.setTextColor(palette11.getSecondaryText());
        linearLayout8.addView(textView5);
        TextView textView6 = new TextView(safeModeActivity);
        textView6.setTextSize(2, 15.0f);
        ShellCockpitChrome.Palette palette12 = this.palette;
        if (palette12 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("palette");
            palette12 = null;
        }
        textView6.setTextColor(palette12.getPrimaryText());
        textView6.setTypeface(Typeface.MONOSPACE);
        textView6.setTextIsSelectable(true);
        textView6.setPadding(dp(14), dp(10), dp(14), dp(10));
        textView6.setBackground(ShellCockpitChrome.INSTANCE.heroBottomBar(safeModeActivity, zIsNightMode));
        this.lanUrlText = textView6;
        LinearLayout.LayoutParams layoutParams11 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams11.topMargin = dp(12);
        Unit unit11 = Unit.INSTANCE;
        linearLayout8.addView(textView6, layoutParams11);
        TextView textViewPillView2 = ShellCockpitChrome.INSTANCE.pillView(safeModeActivity, zIsNightMode, "验证码：------", ShellCockpitChrome.PillTone.WARNING);
        this.lanCodeBadge = textViewPillView2;
        if (textViewPillView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("lanCodeBadge");
            textViewPillView2 = null;
        }
        LinearLayout.LayoutParams layoutParams12 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams12.topMargin = dp(12);
        Unit unit12 = Unit.INSTANCE;
        linearLayout8.addView(textViewPillView2, layoutParams12);
        linearLayout7.addView(linearLayout8, new LinearLayout.LayoutParams(i2 != 0 ? 0 : -1, -2, i2 != 0 ? 1.0f : 0.0f));
        LinearLayout linearLayout9 = this.lanCard;
        if (linearLayout9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("lanCard");
            linearLayout9 = null;
        }
        linearLayout9.addView(linearLayout7, new LinearLayout.LayoutParams(-1, -2));
        LinearLayout linearLayout10 = this.lanCard;
        if (linearLayout10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("lanCard");
            linearLayout10 = null;
        }
        LinearLayout.LayoutParams layoutParams13 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams13.bottomMargin = dp(20);
        Unit unit13 = Unit.INSTANCE;
        linearLayout2.addView(linearLayout10, layoutParams13);
        LinearLayout linearLayout11 = new LinearLayout(safeModeActivity);
        linearLayout11.setOrientation(1);
        linearLayout11.setBackground(ShellCockpitChrome.INSTANCE.recessedCard(safeModeActivity, zIsNightMode, true));
        linearLayout11.setPadding(dp(28), dp(22), dp(28), dp(22));
        ShellCockpitChrome shellCockpitChrome8 = ShellCockpitChrome.INSTANCE;
        ShellCockpitChrome.Palette palette13 = this.palette;
        if (palette13 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("palette");
            palette = null;
        } else {
            palette = palette13;
        }
        LinearLayout linearLayoutSectionHeader2 = shellCockpitChrome8.sectionHeader(safeModeActivity, palette, "当前版本");
        LinearLayout.LayoutParams layoutParams14 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams14.bottomMargin = dp(14);
        Unit unit14 = Unit.INSTANCE;
        linearLayout11.addView(linearLayoutSectionHeader2, layoutParams14);
        LinearLayout linearLayout12 = new LinearLayout(safeModeActivity);
        linearLayout12.setOrientation(1);
        this.moduleListContainer = linearLayout12;
        linearLayout11.addView(linearLayout12, new LinearLayout.LayoutParams(-1, -2));
        linearLayout2.addView(linearLayout11, new LinearLayout.LayoutParams(-1, -2));
        setContentView(frameLayout);
        fpSyncUnitCatalog();
    }

    static final Unit onCreate$lambda$13(SafeModeActivity safeModeActivity) {
        safeModeActivity.fpEnterNativeBlobPicker();
        return Unit.INSTANCE;
    }

    static final Unit onCreate$lambda$14(SafeModeActivity safeModeActivity) {
        safeModeActivity.fpFlipLanSrv();
        return Unit.INSTANCE;
    }

    static final Unit onCreate$lambda$15(SafeModeActivity safeModeActivity) {
        CoreBootLoader.INSTANCE.requestProcessRestart(safeModeActivity);
        return Unit.INSTANCE;
    }

    @Override // android.app.Activity
    protected void onDestroy() {
        LanModuleTransferServer lanModuleTransferServer = this.lanServer;
        if (lanModuleTransferServer != null) {
            lanModuleTransferServer.close();
        }
        this.lanServer = null;
        this.worker.shutdownNow();
        super.onDestroy();
    }

    private final void fpEnterNativeBlobPicker() {
        Object objM511constructorimpl;
        Object objM511constructorimpl2;
        Unit unit;
        Unit unit2;
        Intent intent = new Intent("android.intent.action.OPEN_DOCUMENT");
        intent.addCategory("android.intent.category.OPENABLE");
        intent.setType("*/*");
        if (intent.resolveActivity(getPackageManager()) != null) {
            try {
                Result.Companion companion = Result.INSTANCE;
                SafeModeActivity safeModeActivity = this;
                startActivityForResult(intent, REQ_PICK_MODULE);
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
                SafeModeActivity safeModeActivity2 = this;
                startActivityForResult(intent2, REQ_PICK_MODULE);
                objM511constructorimpl2 = Result.m511constructorimpl(Unit.INSTANCE);
            } catch (Throwable th2) {
                Result.Companion companion4 = Result.INSTANCE;
                objM511constructorimpl2 = Result.m511constructorimpl(ResultKt.createFailure(th2));
            }
            if (Result.m518isSuccessimpl(objM511constructorimpl2)) {
                return;
            }
        }
        ArrayList arrayList = new ArrayList();
        try {
            Result.Companion companion5 = Result.INSTANCE;
            SafeModeActivity safeModeActivity3 = this;
            File externalStorageDirectory = Environment.getExternalStorageDirectory();
            if (externalStorageDirectory != null) {
                arrayList.add(new File(externalStorageDirectory, "Download"));
                arrayList.add(new File(externalStorageDirectory, "Documents"));
                arrayList.add(new File(externalStorageDirectory, "ZCarPlay"));
                arrayList.add(externalStorageDirectory);
            }
            Result.m511constructorimpl(Unit.INSTANCE);
        } catch (Throwable th3) {
            Result.Companion companion6 = Result.INSTANCE;
            Result.m511constructorimpl(ResultKt.createFailure(th3));
        }
        TextView textView = null;
        File externalFilesDir = getExternalFilesDir(null);
        if (externalFilesDir != null) {
            arrayList.add(externalFilesDir);
        }
        try {
            Result.Companion companion7 = Result.INSTANCE;
            SafeModeActivity safeModeActivity4 = this;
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
        } catch (Throwable th4) {
            Result.Companion companion8 = Result.INSTANCE;
            Result.m511constructorimpl(ResultKt.createFailure(th4));
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Iterator it = arrayList.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            Object next = it.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            File file2 = (File) next;
            if (file2.isDirectory() && file2.canRead()) {
                try {
                    Result.Companion companion9 = Result.INSTANCE;
                    SafeModeActivity safeModeActivity5 = this;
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
                } catch (Throwable th5) {
                    Result.Companion companion10 = Result.INSTANCE;
                    Result.m511constructorimpl(ResultKt.createFailure(th5));
                }
            }
        }
        final List listSortedWith = CollectionsKt.sortedWith(linkedHashSet, new Comparator() { // from class: com.zcplay.shell.runtime.SafeModeActivity$openLocalFilePicker$$inlined$sortedByDescending$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                return ComparisonsKt.compareValues(Long.valueOf(((File) t2).lastModified()), Long.valueOf(((File) t).lastModified()));
            }
        });
        if (listSortedWith.isEmpty()) {
            TextView textView2 = this.statusView;
            if (textView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("statusView");
            } else {
                textView = textView2;
            }
            textView.setText("当前车机无系统文件选择器，且未在 Download 或 U 盘找到 .zkmod / .zkbundle 文件，请使用「手机扫码上传」。");
            return;
        }
        List<File> list = listSortedWith;
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        for (File file4 : list) {
            arrayList2.add(file4.getName() + " (" + RangesKt.coerceAtLeast(file4.length() / PlaybackStateCompat.ACTION_PLAY_FROM_MEDIA_ID, 1L) + " KB)");
        }
        String[] strArr = (String[]) arrayList2.toArray(new String[0]);
        SafeModeActivity safeModeActivity6 = this;
        ShellCockpitChrome shellCockpitChrome = ShellCockpitChrome.INSTANCE;
        ShellCockpitChrome.Palette palette = this.palette;
        if (palette == null) {
            Intrinsics.throwUninitializedPropertyAccessException("palette");
            palette = null;
        }
        new AlertDialog.Builder(safeModeActivity6, shellCockpitChrome.dialogTheme(palette.getNight())).setTitle("选择 .zkmod / .zkbundle 更新包").setItems(strArr, new DialogInterface.OnClickListener() { // from class: com.zcplay.shell.runtime.SafeModeActivity$$ExternalSyntheticLambda14
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                SafeModeActivity.openLocalFilePicker$lambda$57(listSortedWith, this, dialogInterface, i);
            }
        }).setNegativeButton("取消", (DialogInterface.OnClickListener) null).show();
    }

    static final void openLocalFilePicker$lambda$57(List list, final SafeModeActivity safeModeActivity, DialogInterface dialogInterface, int i) {
        final File file = (File) list.get(i);
        TextView textView = safeModeActivity.statusView;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("statusView");
            textView = null;
        }
        textView.setText("正在校验并安装 " + file.getName() + "…");
        safeModeActivity.worker.execute(new Runnable() { // from class: com.zcplay.shell.runtime.SafeModeActivity$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                SafeModeActivity.openLocalFilePicker$lambda$57$lambda$56(this.f$0, file);
            }
        });
    }

    static final void openLocalFilePicker$lambda$57$lambda$56(final SafeModeActivity safeModeActivity, File file) {
        Object objM511constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            FileInputStream fileInputStream = new FileInputStream(file);
            try {
                List listListOf = CollectionsKt.listOf(CoreBootLoader.installCorePackage$default(CoreBootLoader.INSTANCE, fileInputStream, "saf-safemode:" + file.getAbsolutePath(), null, 4, null));
                CloseableKt.closeFinally(fileInputStream, null);
                objM511constructorimpl = Result.m511constructorimpl(listListOf);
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
            objM511constructorimpl = Result.m511constructorimpl(ResultKt.createFailure(th3));
        }
        Throwable thM514exceptionOrNullimpl = Result.m514exceptionOrNullimpl(objM511constructorimpl);
        if (thM514exceptionOrNullimpl != null) {
            objM511constructorimpl = CollectionsKt.listOf(new ModuleInstallResult.Failed("读取失败", thM514exceptionOrNullimpl.getMessage(), null, 4, null));
        }
        final List list = (List) objM511constructorimpl;
        safeModeActivity.runOnUiThread(new Runnable() { // from class: com.zcplay.shell.runtime.SafeModeActivity$$ExternalSyntheticLambda3
            @Override // java.lang.Runnable
            public final void run() {
                SafeModeActivity.openLocalFilePicker$lambda$57$lambda$56$lambda$55(this.f$0, list);
            }
        });
    }

    static final void openLocalFilePicker$lambda$57$lambda$56$lambda$55(SafeModeActivity safeModeActivity, List list) {
        if (safeModeActivity.isDestroyed() || safeModeActivity.isFinishing()) {
            return;
        }
        TextView textView = safeModeActivity.statusView;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("statusView");
            textView = null;
        }
        textView.setText(safeModeActivity.fpShapeResults(list));
        safeModeActivity.fpSyncUnitCatalog();
    }

    @Override // android.app.Activity
    @Deprecated(message = "Pure Android Framework Activity without AndroidX")
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        final Uri data2;
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode != REQ_PICK_MODULE || resultCode != -1 || data == null || (data2 = data.getData()) == null) {
            return;
        }
        TextView textView = this.statusView;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("statusView");
            textView = null;
        }
        textView.setText("正在校验并安装所选更新包…");
        this.worker.execute(new Runnable() { // from class: com.zcplay.shell.runtime.SafeModeActivity$$ExternalSyntheticLambda4
            @Override // java.lang.Runnable
            public final void run() {
                SafeModeActivity.onActivityResult$lambda$62(this.f$0, data2);
            }
        });
    }

    /* JADX WARN: Code duplicated, block: B:17:0x003c A[Catch: all -> 0x0050, TryCatch #0 {all -> 0x0050, blocks: (B:3:0x0002, B:5:0x000e, B:8:0x002e, B:18:0x004b, B:15:0x0038, B:16:0x003b, B:17:0x003c, B:6:0x0010, B:13:0x0036), top: B:28:0x0002, inners: #1, #2 }] */
    static final void onActivityResult$lambda$62(final SafeModeActivity safeModeActivity, Uri uri) {
        Object objM511constructorimpl;
        List listListOf;
        try {
            Result.Companion companion = Result.INSTANCE;
            InputStream inputStreamOpenInputStream = safeModeActivity.getContentResolver().openInputStream(uri);
            if (inputStreamOpenInputStream != null) {
                InputStream inputStream = inputStreamOpenInputStream;
                try {
                    listListOf = CollectionsKt.listOf(CoreBootLoader.installCorePackage$default(CoreBootLoader.INSTANCE, inputStream, "saf-safemode:" + uri, null, 4, null));
                    CloseableKt.closeFinally(inputStream, null);
                    if (listListOf == null) {
                        listListOf = CollectionsKt.listOf(new ModuleInstallResult.Failed("无法读取所选文件", null, null, 6, null));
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
                listListOf = CollectionsKt.listOf(new ModuleInstallResult.Failed("无法读取所选文件", null, null, 6, null));
            }
            objM511constructorimpl = Result.m511constructorimpl(listListOf);
        } catch (Throwable th3) {
            Result.Companion companion2 = Result.INSTANCE;
            objM511constructorimpl = Result.m511constructorimpl(ResultKt.createFailure(th3));
        }
        Throwable thM514exceptionOrNullimpl = Result.m514exceptionOrNullimpl(objM511constructorimpl);
        if (thM514exceptionOrNullimpl != null) {
            objM511constructorimpl = CollectionsKt.listOf(new ModuleInstallResult.Failed("读取失败", thM514exceptionOrNullimpl.getMessage(), null, 4, null));
        }
        final List list = (List) objM511constructorimpl;
        safeModeActivity.runOnUiThread(new Runnable() { // from class: com.zcplay.shell.runtime.SafeModeActivity$$ExternalSyntheticLambda5
            @Override // java.lang.Runnable
            public final void run() {
                SafeModeActivity.onActivityResult$lambda$62$lambda$61(this.f$0, list);
            }
        });
    }

    static final void onActivityResult$lambda$62$lambda$61(SafeModeActivity safeModeActivity, List list) {
        if (safeModeActivity.isDestroyed() || safeModeActivity.isFinishing()) {
            return;
        }
        TextView textView = safeModeActivity.statusView;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("statusView");
            textView = null;
        }
        textView.setText(safeModeActivity.fpShapeResults(list));
        safeModeActivity.fpSyncUnitCatalog();
    }

    private final void fpFlipLanSrv() {
        LanModuleTransferServer lanModuleTransferServer = this.lanServer;
        TextView textView = null;
        if (lanModuleTransferServer != null) {
            lanModuleTransferServer.close();
            this.lanServer = null;
            LinearLayout linearLayout = this.lanCard;
            if (linearLayout == null) {
                Intrinsics.throwUninitializedPropertyAccessException("lanCard");
                linearLayout = null;
            }
            linearLayout.setVisibility(8);
            Button button = this.lanBtn;
            if (button == null) {
                Intrinsics.throwUninitializedPropertyAccessException("lanBtn");
                button = null;
            }
            button.setText("手机扫码上传");
            TextView textView2 = this.statusView;
            if (textView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("statusView");
            } else {
                textView = textView2;
            }
            textView.setText("手机扫码上传服务已停止。");
            return;
        }
        TextView textView3 = this.statusView;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("statusView");
        } else {
            textView = textView3;
        }
        textView.setText("正在开启局域网扫码上传服务…");
        new Thread(new Runnable() { // from class: com.zcplay.shell.runtime.SafeModeActivity$$ExternalSyntheticLambda6
            @Override // java.lang.Runnable
            public final void run() {
                SafeModeActivity.toggleLanServer$lambda$72(this.f$0);
            }
        }, "zcarplay-safemode-lan").start();
    }

    static final void toggleLanServer$lambda$72(final SafeModeActivity safeModeActivity) {
        Object objM511constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            final LanModuleTransferServer lanModuleTransferServer = new LanModuleTransferServer(new Function3() { // from class: com.zcplay.shell.runtime.SafeModeActivity$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return SafeModeActivity.toggleLanServer$lambda$72$lambda$69$lambda$64(this.f$0, (InputStream) obj, (String) obj2, (String) obj3);
                }
            }, new Function0() { // from class: com.zcplay.shell.runtime.SafeModeActivity$$ExternalSyntheticLambda9
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return CollectionsKt.listOfNotNull(CoreBootLoader.INSTANCE.coreStatus());
                }
            }, new Function1() { // from class: com.zcplay.shell.runtime.SafeModeActivity$$ExternalSyntheticLambda10
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return Boolean.valueOf(SafeModeActivity.toggleLanServer$lambda$72$lambda$69$lambda$67(this.f$0, (String) obj));
                }
            }, null, 18765, 0L, 40, null);
            final LanModuleTransferServer.SessionInfo sessionInfoStart = lanModuleTransferServer.start();
            final Bitmap bitmapGenerateQrBitmap = ShellCockpitChrome.INSTANCE.generateQrBitmap(sessionInfoStart.getQrDirectUrl(), safeModeActivity.dp(200));
            safeModeActivity.runOnUiThread(new Runnable() { // from class: com.zcplay.shell.runtime.SafeModeActivity$$ExternalSyntheticLambda11
                @Override // java.lang.Runnable
                public final void run() {
                    SafeModeActivity.toggleLanServer$lambda$72$lambda$69$lambda$68(this.f$0, lanModuleTransferServer, sessionInfoStart, bitmapGenerateQrBitmap);
                }
            });
            objM511constructorimpl = Result.m511constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM511constructorimpl = Result.m511constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m514exceptionOrNullimpl(objM511constructorimpl) != null) {
            safeModeActivity.runOnUiThread(new Runnable() { // from class: com.zcplay.shell.runtime.SafeModeActivity$$ExternalSyntheticLambda12
                @Override // java.lang.Runnable
                public final void run() {
                    SafeModeActivity.toggleLanServer$lambda$72$lambda$71$lambda$70(this.f$0);
                }
            });
        }
    }

    static final List toggleLanServer$lambda$72$lambda$69$lambda$64(final SafeModeActivity safeModeActivity, InputStream stream, String str, String source) {
        Intrinsics.checkNotNullParameter(stream, "stream");
        Intrinsics.checkNotNullParameter(str, "<unused var>");
        Intrinsics.checkNotNullParameter(source, "source");
        final List listListOf = CollectionsKt.listOf(CoreBootLoader.installCorePackage$default(CoreBootLoader.INSTANCE, stream, source, null, 4, null));
        safeModeActivity.runOnUiThread(new Runnable() { // from class: com.zcplay.shell.runtime.SafeModeActivity$$ExternalSyntheticLambda13
            @Override // java.lang.Runnable
            public final void run() {
                SafeModeActivity.toggleLanServer$lambda$72$lambda$69$lambda$64$lambda$63(this.f$0, listListOf);
            }
        });
        return listListOf;
    }

    static final void toggleLanServer$lambda$72$lambda$69$lambda$64$lambda$63(SafeModeActivity safeModeActivity, List list) {
        TextView textView = safeModeActivity.statusView;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("statusView");
            textView = null;
        }
        textView.setText(safeModeActivity.fpShapeResults(list));
        safeModeActivity.fpSyncUnitCatalog();
    }

    static final boolean toggleLanServer$lambda$72$lambda$69$lambda$67(final SafeModeActivity safeModeActivity, String modId) {
        Intrinsics.checkNotNullParameter(modId, "modId");
        boolean zRollbackCore = Intrinsics.areEqual(modId, "zcplay-core") ? CoreBootLoader.INSTANCE.rollbackCore() : false;
        safeModeActivity.runOnUiThread(new Runnable() { // from class: com.zcplay.shell.runtime.SafeModeActivity$$ExternalSyntheticLambda2
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.fpSyncUnitCatalog();
            }
        });
        return zRollbackCore;
    }

    static final void toggleLanServer$lambda$72$lambda$69$lambda$68(SafeModeActivity safeModeActivity, LanModuleTransferServer lanModuleTransferServer, LanModuleTransferServer.SessionInfo sessionInfo, Bitmap bitmap) {
        TextView textView;
        if (safeModeActivity.isDestroyed() || safeModeActivity.isFinishing()) {
            lanModuleTransferServer.close();
            return;
        }
        safeModeActivity.lanServer = lanModuleTransferServer;
        Button button = safeModeActivity.lanBtn;
        TextView textView2 = null;
        if (button == null) {
            Intrinsics.throwUninitializedPropertyAccessException("lanBtn");
            button = null;
        }
        button.setText("停止扫码上传");
        TextView textView3 = safeModeActivity.lanUrlText;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("lanUrlText");
            textView3 = null;
        }
        textView3.setText(sessionInfo.getQrDirectUrl());
        ShellCockpitChrome shellCockpitChrome = ShellCockpitChrome.INSTANCE;
        SafeModeActivity safeModeActivity2 = safeModeActivity;
        TextView textView4 = safeModeActivity.lanCodeBadge;
        if (textView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("lanCodeBadge");
            textView = null;
        } else {
            textView = textView4;
        }
        ShellCockpitChrome.Palette palette = safeModeActivity.palette;
        if (palette == null) {
            Intrinsics.throwUninitializedPropertyAccessException("palette");
            palette = null;
        }
        shellCockpitChrome.updatePillView(safeModeActivity2, textView, palette.getNight(), "配对验证码：" + sessionInfo.getPairingCode(), ShellCockpitChrome.PillTone.WARNING);
        if (bitmap != null) {
            ImageView imageView = safeModeActivity.lanQrImage;
            if (imageView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("lanQrImage");
                imageView = null;
            }
            imageView.setImageBitmap(bitmap);
            ImageView imageView2 = safeModeActivity.lanQrImage;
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
            ImageView imageView3 = safeModeActivity.lanQrImage;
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
        LinearLayout linearLayout = safeModeActivity.lanCard;
        if (linearLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("lanCard");
            linearLayout = null;
        }
        linearLayout.setVisibility(0);
        TextView textView5 = safeModeActivity.statusView;
        if (textView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("statusView");
        } else {
            textView2 = textView5;
        }
        textView2.setText("扫码上传服务已开启，上传修复包后点击「重启应用」即可生效。");
    }

    static final void toggleLanServer$lambda$72$lambda$71$lambda$70(SafeModeActivity safeModeActivity) {
        if (safeModeActivity.isDestroyed() || safeModeActivity.isFinishing()) {
            return;
        }
        TextView textView = safeModeActivity.statusView;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("statusView");
            textView = null;
        }
        textView.setText("无法开启上传服务，请检查网络连接。");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void fpSyncUnitCatalog() {
        ShellCockpitChrome.Palette palette;
        LinearLayout linearLayout = this.moduleListContainer;
        ShellCockpitChrome.Palette palette2 = null;
        if (linearLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("moduleListContainer");
            linearLayout = null;
        }
        linearLayout.removeAllViews();
        List<ModuleSlotStatus> listListOfNotNull = CollectionsKt.listOfNotNull(CoreBootLoader.INSTANCE.coreStatus());
        if (listListOfNotNull.isEmpty()) {
            LinearLayout linearLayout2 = this.moduleListContainer;
            if (linearLayout2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("moduleListContainer");
                linearLayout2 = null;
            }
            TextView textView = new TextView(this);
            textView.setText("暂无已安装的主程序组件包。");
            textView.setTextSize(2, 16.0f);
            ShellCockpitChrome.Palette palette3 = this.palette;
            if (palette3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("palette");
            } else {
                palette2 = palette3;
            }
            textView.setTextColor(palette2.getSecondaryText());
            linearLayout2.addView(textView);
            return;
        }
        for (ModuleSlotStatus moduleSlotStatus : listListOfNotNull) {
            SafeModeActivity safeModeActivity = this;
            LinearLayout linearLayout3 = new LinearLayout(safeModeActivity);
            linearLayout3.setOrientation(0);
            linearLayout3.setGravity(16);
            ShellCockpitChrome shellCockpitChrome = ShellCockpitChrome.INSTANCE;
            ShellCockpitChrome.Palette palette4 = this.palette;
            if (palette4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("palette");
                palette4 = null;
            }
            linearLayout3.setBackground(shellCockpitChrome.heroBottomBar(safeModeActivity, palette4.getNight()));
            linearLayout3.setPadding(dp(18), dp(14), dp(18), dp(14));
            TextView textView2 = new TextView(safeModeActivity);
            String activeVersion = moduleSlotStatus.getActiveVersion();
            if (activeVersion == null) {
                activeVersion = "-";
            }
            textView2.setText("主程序版本：v" + activeVersion);
            textView2.setTextSize(2, 16.5f);
            ShellCockpitChrome.Palette palette5 = this.palette;
            if (palette5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("palette");
                palette5 = null;
            }
            textView2.setTextColor(palette5.getPrimaryText());
            textView2.setTypeface(Typeface.create("sans-serif-medium", 0));
            linearLayout3.addView(textView2, new LinearLayout.LayoutParams(0, -2, 1.0f));
            String previousSlotKey = moduleSlotStatus.getPreviousSlotKey();
            if (previousSlotKey != null && !StringsKt.isBlank(previousSlotKey)) {
                ShellCockpitChrome shellCockpitChrome2 = ShellCockpitChrome.INSTANCE;
                ShellCockpitChrome.Palette palette6 = this.palette;
                if (palette6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("palette");
                    palette = null;
                } else {
                    palette = palette6;
                }
                Button buttonActionButton = shellCockpitChrome2.actionButton(safeModeActivity, palette, "恢复上一版本", false, new Function0() { // from class: com.zcplay.shell.runtime.SafeModeActivity$$ExternalSyntheticLambda8
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return SafeModeActivity.refreshModuleList$lambda$76(this.f$0);
                    }
                });
                buttonActionButton.setMinHeight(dp(48));
                buttonActionButton.setMinimumHeight(dp(48));
                linearLayout3.addView(buttonActionButton, new LinearLayout.LayoutParams(-2, dp(48)));
            }
            LinearLayout linearLayout4 = this.moduleListContainer;
            if (linearLayout4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("moduleListContainer");
                linearLayout4 = null;
            }
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
            layoutParams.bottomMargin = dp(8);
            Unit unit = Unit.INSTANCE;
            linearLayout4.addView(linearLayout3, layoutParams);
        }
    }

    static final Unit refreshModuleList$lambda$76(SafeModeActivity safeModeActivity) {
        boolean zRollbackCore = CoreBootLoader.INSTANCE.rollbackCore();
        TextView textView = safeModeActivity.statusView;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("statusView");
            textView = null;
        }
        textView.setText(zRollbackCore ? "已恢复至上一稳定版本，点击「重启应用」即可生效。" : "恢复失败，暂无可用历史版本。");
        safeModeActivity.fpSyncUnitCatalog();
        return Unit.INSTANCE;
    }

    private final String fpShapeResults(List<? extends ModuleInstallResult> list) {
        return CollectionsKt.joinToString$default(list, "\n", null, null, 0, null, new Function1() { // from class: com.zcplay.shell.runtime.SafeModeActivity$$ExternalSyntheticLambda7
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SafeModeActivity.formatResults$lambda$79((ModuleInstallResult) obj);
            }
        }, 30, null);
    }

    static final CharSequence formatResults$lambda$79(ModuleInstallResult r) {
        Intrinsics.checkNotNullParameter(r, "r");
        if (r instanceof ModuleInstallResult.Installed) {
            return "安装成功：v" + ((ModuleInstallResult.Installed) r).getDescriptor().getVersion() + "，点击「重启应用」立即生效。";
        }
        if (r instanceof ModuleInstallResult.Rejected) {
            return "更新包签名校验未通过：" + ((ModuleInstallResult.Rejected) r).getReason();
        }
        if (!(r instanceof ModuleInstallResult.Failed)) {
            throw new NoWhenBranchMatchedException();
        }
        return "安装失败：" + ((ModuleInstallResult.Failed) r).getReason();
    }

    private final int dp(int value) {
        return ShellCockpitChrome.INSTANCE.dp(this, value);
    }
}
