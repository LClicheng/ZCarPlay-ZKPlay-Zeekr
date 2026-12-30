package com.zcplay.ext.blindspot;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Typeface;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.CompoundButton;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.SeekBar;
import android.widget.Switch;
import android.widget.TextView;
import com.zcplay.plugin.sdk.PluginRuntimeHost;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.math.MathKt;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: BlindSpotCalibrationDialog.kt */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\"\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000b2\b\b\u0002\u0010\f\u001a\u00020\rJ*\u0010\u000e\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\rH\u0002R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/zcplay/ext/blindspot/BlindSpotCalibrationDialog;", "", "<init>", "()V", "currentDialog", "Landroid/app/Dialog;", "show", "", "activity", "Landroid/app/Activity;", "host", "Lcom/zcplay/plugin/sdk/PluginRuntimeHost;", "initialRight", "", "openModalInternal", "signalReady", BlindSpotExtensionPlugin.MODULE_ID}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class BlindSpotCalibrationDialog {
    public static final BlindSpotCalibrationDialog INSTANCE = new BlindSpotCalibrationDialog();
    private static Dialog currentDialog;

    private BlindSpotCalibrationDialog() {
    }

    public static /* synthetic */ void show$default(BlindSpotCalibrationDialog blindSpotCalibrationDialog, Activity activity, PluginRuntimeHost pluginRuntimeHost, boolean z, int i, Object obj) {
        if ((i & 4) != 0) {
            z = true;
        }
        blindSpotCalibrationDialog.show(activity, pluginRuntimeHost, z);
    }

    public final void show(final Activity activity, final PluginRuntimeHost host, final boolean initialRight) {
        Unit unit;
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (activity.isFinishing() || activity.isDestroyed()) {
            return;
        }
        try {
            Result.Companion companion = Result.Companion;
            BlindSpotCalibrationDialog blindSpotCalibrationDialog = this;
            Dialog dialog = currentDialog;
            if (dialog != null) {
                dialog.dismiss();
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            Result.constructor-impl(unit);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            Result.constructor-impl(ResultKt.createFailure(th));
        }
        currentDialog = null;
        final boolean z = BlindSpotController.INSTANCE.fpVerifySignalChConnected() || BlindSpotSignalMonitor.INSTANCE.fpVerifyPilotSvcAvailable(activity);
        BlindSpotController.INSTANCE.fpOpSuspendForCalibration(new Function0() { // from class: com.zcplay.ext.blindspot.BlindSpotCalibrationDialog$$ExternalSyntheticLambda32
            public final Object invoke() {
                return BlindSpotCalibrationDialog.show$lambda$1(activity, host, initialRight, z);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit show$lambda$1(Activity activity, PluginRuntimeHost pluginRuntimeHost, boolean z, boolean z2) {
        if (activity.isFinishing() || activity.isDestroyed()) {
            BlindSpotController.INSTANCE.fpContinueAfterCalibration();
            return Unit.INSTANCE;
        }
        INSTANCE.fpEnterModalInner(activity, pluginRuntimeHost, z, z2);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Type inference failed for: r6v25, types: [com.zcplay.ext.blindspot.BlindSpotCalibrationDialog$openModalInternal$stageFrame$1] */
    private final void fpEnterModalInner(final Activity activity, final PluginRuntimeHost pluginRuntimeHost, boolean z, boolean z2) {
        String str;
        String str2;
        int i;
        float f;
        int i2;
        Activity activity2 = activity;
        final boolean zFpSideZoneChinese = BlindSpotLanguageKt.fpSideZoneChinese(activity2);
        boolean zIsNight = BlindSpotUiTheme.INSTANCE.isNight(activity2);
        final BlindSpotUiScaler blindSpotUiScaler = new BlindSpotUiScaler(activity2, BlindSpotUiTheme.INSTANCE.resolveScale(activity));
        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        booleanRef.element = z;
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = BlindSpotPrefs.INSTANCE.fpPullLhLensUid(activity2);
        final Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
        objectRef2.element = BlindSpotPrefs.INSTANCE.fpPullRhLensUid(activity2);
        final Ref.BooleanRef booleanRef2 = new Ref.BooleanRef();
        booleanRef2.element = BlindSpotPrefs.INSTANCE.fpPullFisheyeDewarp(activity2);
        final Ref.BooleanRef booleanRef3 = new Ref.BooleanRef();
        booleanRef3.element = BlindSpotPrefs.INSTANCE.fpPullLowVelPip(activity2);
        final Ref.IntRef intRef = new Ref.IntRef();
        intRef.element = BlindSpotPrefs.INSTANCE.fpPullPipMaxVelKmh(activity2);
        final boolean zFpPullPresentLensLabels = BlindSpotPrefs.INSTANCE.fpPullPresentLensLabels(activity2);
        final Ref.ObjectRef objectRef3 = new Ref.ObjectRef();
        objectRef3.element = BlindSpotPrefs.INSTANCE.fpPullSideCalibration(activity2, false);
        final Ref.ObjectRef objectRef4 = new Ref.ObjectRef();
        objectRef4.element = BlindSpotPrefs.INSTANCE.fpPullSideCalibration(activity2, true);
        final Ref.BooleanRef booleanRef4 = new Ref.BooleanRef();
        booleanRef4.element = booleanRef3.element;
        final Ref.BooleanRef booleanRef5 = new Ref.BooleanRef();
        final Ref.BooleanRef booleanRef6 = new Ref.BooleanRef();
        final Ref.IntRef intRef2 = new Ref.IntRef();
        intRef2.element = 1920;
        final Ref.IntRef intRef3 = new Ref.IntRef();
        intRef3.element = 1536;
        final Ref.ObjectRef objectRef5 = new Ref.ObjectRef();
        final Ref.ObjectRef objectRef6 = new Ref.ObjectRef();
        DisplayMetrics displayMetrics = activity.getResources().getDisplayMetrics();
        int[] liveSize = BlindSpotSplitHelper.fpLiveWindowSize(activity);
        int i3 = liveSize[0];
        final int i4 = liveSize[1];
        float f2 = i3;
        boolean z3 = f2 / RangesKt.coerceAtLeast(displayMetrics.density, 0.75f) >= 720.0f && i3 > i4;
        LinearLayout linearLayout = new LinearLayout(activity2);
        linearLayout.setOrientation(1);
        final boolean z4 = z3;
        linearLayout.setBackground(BlindSpotUiTheme.INSTANCE.glassCard(blindSpotUiScaler, zIsNight, 20));
        linearLayout.setPadding(blindSpotUiScaler.dp(18), blindSpotUiScaler.dp(14), blindSpotUiScaler.dp(18), blindSpotUiScaler.dp(14));
        View view = new View(activity2);
        view.setBackground(BlindSpotUiTheme.INSTANCE.sectionAccentBar(blindSpotUiScaler, zIsNight));
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(blindSpotUiScaler.dp(4), blindSpotUiScaler.dp(20));
        layoutParams.setMarginEnd(blindSpotUiScaler.dp(10));
        view.setLayoutParams(layoutParams);
        TextView textViewOpenModalInternal$makeText = openModalInternal$makeText(activity, blindSpotUiScaler, zFpSideZoneChinese ? "左右补盲实时调校" : "Blind-Spot Live Calibration", 17.0f, BlindSpotUiTheme.INSTANCE.primaryText(zIsNight), true, true);
        if (zFpSideZoneChinese) {
            str = "所见即所得 · 拖动画中画调位置，拉动角标调大小";
        } else {
            str = "Live preview · Drag PiP to move, pull corner to resize";
        }
        TextView textViewOpenModalInternal$makeText$default = openModalInternal$makeText$default(activity, blindSpotUiScaler, str, 12.0f, BlindSpotUiTheme.INSTANCE.secondaryText(zIsNight), false, true, 32, null);
        LinearLayout linearLayout2 = new LinearLayout(activity2);
        linearLayout2.setOrientation(1);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(0, -2, 1.0f);
        layoutParams2.setMarginEnd(blindSpotUiScaler.dp(8));
        linearLayout2.setLayoutParams(layoutParams2);
        linearLayout2.addView(textViewOpenModalInternal$makeText);
        linearLayout2.addView(textViewOpenModalInternal$makeText$default);
        View view2 = new View(activity2);
        view2.setBackground(BlindSpotUiTheme.INSTANCE.dotDrawable(z2 ? -11870592 : -18581));
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(blindSpotUiScaler.dp(7), blindSpotUiScaler.dp(7));
        layoutParams3.setMarginEnd(blindSpotUiScaler.dp(6));
        view2.setLayoutParams(layoutParams3);
        if (z2) {
            str2 = zFpSideZoneChinese ? "转向信号就绪" : "Signal Ready";
        } else {
            str2 = zFpSideZoneChinese ? "未检出转向服务" : "No Turn Service";
        }
        TextView textViewOpenModalInternal$makeText2 = openModalInternal$makeText(activity, blindSpotUiScaler, str2, 11.0f, z2 ? zIsNight ? -5770288 : -15309516 : -18581, true, true);
        LinearLayout linearLayout3 = new LinearLayout(activity2);
        linearLayout3.setOrientation(0);
        linearLayout3.setGravity(16);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setCornerRadius(blindSpotUiScaler.dpF(10.0f));
        gradientDrawable.setColor(z2 ? zIsNight ? 642440832 : 504800074 : 704616516);
        gradientDrawable.setStroke(RangesKt.coerceAtLeast(blindSpotUiScaler.dp(1), 1), z2 ? 1145757312 : 1442821995);
        linearLayout3.setBackground(gradientDrawable);
        linearLayout3.setPadding(blindSpotUiScaler.dp(10), blindSpotUiScaler.dp(5), blindSpotUiScaler.dp(10), blindSpotUiScaler.dp(5));
        linearLayout3.addView(view2);
        linearLayout3.addView(textViewOpenModalInternal$makeText2);
        LinearLayout linearLayout4 = new LinearLayout(activity2);
        linearLayout4.setOrientation(0);
        linearLayout4.setGravity(16);
        linearLayout4.addView(view);
        linearLayout4.addView(linearLayout2);
        linearLayout4.addView(linearLayout3, new LinearLayout.LayoutParams(-2, -2));
        LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams4.bottomMargin = blindSpotUiScaler.dp(12);
        Unit unit = Unit.INSTANCE;
        linearLayout.addView(linearLayout4, layoutParams4);
        final TextView textViewOpenModalInternal$makeSegmentButton = openModalInternal$makeSegmentButton(zIsNight, activity, blindSpotUiScaler, zFpSideZoneChinese ? "左侧补盲" : "Left Side", new Function0() { // from class: com.zcplay.ext.blindspot.BlindSpotCalibrationDialog$$ExternalSyntheticLambda0
            public final Object invoke() {
                return Unit.INSTANCE;
            }
        });
        final TextView textViewOpenModalInternal$makeSegmentButton2 = openModalInternal$makeSegmentButton(zIsNight, activity, blindSpotUiScaler, zFpSideZoneChinese ? "右侧补盲" : "Right Side", new Function0() { // from class: com.zcplay.ext.blindspot.BlindSpotCalibrationDialog$$ExternalSyntheticLambda11
            public final Object invoke() {
                return Unit.INSTANCE;
            }
        });
        final TextView textViewOpenModalInternal$makeSegmentButton3 = openModalInternal$makeSegmentButton(zIsNight, activity, blindSpotUiScaler, "", new Function0() { // from class: com.zcplay.ext.blindspot.BlindSpotCalibrationDialog$$ExternalSyntheticLambda18
            public final Object invoke() {
                return Unit.INSTANCE;
            }
        });
        final TextView textViewOpenModalInternal$makeSegmentButton4 = openModalInternal$makeSegmentButton(zIsNight, activity, blindSpotUiScaler, "", new Function0() { // from class: com.zcplay.ext.blindspot.BlindSpotCalibrationDialog$$ExternalSyntheticLambda19
            public final Object invoke() {
                return Unit.INSTANCE;
            }
        });
        LinearLayout linearLayout5 = new LinearLayout(activity2);
        linearLayout5.setOrientation(0);
        LinearLayout.LayoutParams layoutParams5 = new LinearLayout.LayoutParams(0, -2, 1.0f);
        layoutParams5.setMarginEnd(blindSpotUiScaler.dp(6));
        Unit unit2 = Unit.INSTANCE;
        linearLayout5.addView(textViewOpenModalInternal$makeSegmentButton, layoutParams5);
        linearLayout5.addView(textViewOpenModalInternal$makeSegmentButton2, new LinearLayout.LayoutParams(0, -2, 1.0f));
        LinearLayout linearLayout6 = new LinearLayout(activity2);
        linearLayout6.setOrientation(0);
        LinearLayout.LayoutParams layoutParams6 = new LinearLayout.LayoutParams(0, -2, 1.0f);
        layoutParams6.setMarginEnd(blindSpotUiScaler.dp(6));
        Unit unit3 = Unit.INSTANCE;
        linearLayout6.addView(textViewOpenModalInternal$makeSegmentButton3, layoutParams6);
        linearLayout6.addView(textViewOpenModalInternal$makeSegmentButton4, new LinearLayout.LayoutParams(0, -2, 1.0f));
        final BlindSpotStageView blindSpotStageView = new BlindSpotStageView(activity2, pluginRuntimeHost, false, false, null, 28, null);
        final TextView textViewOpenModalInternal$makeText$default2 = openModalInternal$makeText$default(activity, blindSpotUiScaler, "", 13.0f, -1117191, true, false, 64, null);
        textViewOpenModalInternal$makeText$default2.setGravity(17);
        textViewOpenModalInternal$makeText$default2.setBackground(BlindSpotUiTheme.INSTANCE.hudGlassBar(blindSpotUiScaler, 12));
        textViewOpenModalInternal$makeText$default2.setPadding(blindSpotUiScaler.dp(16), blindSpotUiScaler.dp(9), blindSpotUiScaler.dp(16), blindSpotUiScaler.dp(9));
        textViewOpenModalInternal$makeText$default2.setVisibility(8);
        ?? r6 = new FrameLayout(activity, z4, i4, blindSpotUiScaler) { // from class: com.zcplay.ext.blindspot.BlindSpotCalibrationDialog$openModalInternal$stageFrame$1
            final /* synthetic */ boolean $isWideLandscape;
            final /* synthetic */ int $screenH;
            final /* synthetic */ BlindSpotUiScaler $ui;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(activity);
                this.$isWideLandscape = z4;
                this.$screenH = i4;
                this.$ui = blindSpotUiScaler;
            }

            @Override // android.widget.FrameLayout, android.view.View
            protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
                float f3;
                float f4;
                int size = View.MeasureSpec.getSize(widthMeasureSpec);
                if (this.$isWideLandscape) {
                    f3 = this.$screenH;
                    f4 = 0.56f;
                } else {
                    f3 = this.$screenH;
                    f4 = 0.34f;
                }
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(RangesKt.coerceIn(MathKt.roundToInt((size * 9.0f) / 16.0f), this.$ui.dp(170), RangesKt.coerceAtLeast(MathKt.roundToInt(f3 * f4), this.$ui.dp(180))), 1073741824));
            }
        };
        GradientDrawable gradientDrawable2 = new GradientDrawable();
        gradientDrawable2.setColor(-16118510);
        gradientDrawable2.setCornerRadius(blindSpotUiScaler.dpF(14.0f));
        gradientDrawable2.setStroke(RangesKt.coerceAtLeast(blindSpotUiScaler.dp(1), 1), 869590004);
        r6.setBackground(gradientDrawable2);
        r6.setClipToOutline(true);
        r6.addView(blindSpotStageView, new FrameLayout.LayoutParams(-1, -1));
        r6.addView(textViewOpenModalInternal$makeText$default2, new FrameLayout.LayoutParams(-2, -2, 17));
        final TextView textViewOpenModalInternal$makeText$default3 = openModalInternal$makeText$default(activity, blindSpotUiScaler, "", 11.5f, BlindSpotUiTheme.INSTANCE.secondaryText(zIsNight), false, false, 32, null);
        textViewOpenModalInternal$makeText$default3.setPadding(blindSpotUiScaler.dp(4), blindSpotUiScaler.dp(8), blindSpotUiScaler.dp(4), 0);
        TextView textViewOpenModalInternal$makeText$default4 = openModalInternal$makeText$default(activity, blindSpotUiScaler, "", 11.5f, BlindSpotUiTheme.COPPER_ACCENT, false, false, 32, null);
        textViewOpenModalInternal$makeText$default4.setPadding(blindSpotUiScaler.dp(4), blindSpotUiScaler.dp(4), blindSpotUiScaler.dp(4), 0);
        LinearLayout linearLayout7 = new LinearLayout(activity2);
        linearLayout7.setOrientation(1);
        LinearLayout.LayoutParams layoutParams7 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams7.bottomMargin = blindSpotUiScaler.dp(8);
        Unit unit4 = Unit.INSTANCE;
        linearLayout7.addView(linearLayout5, layoutParams7);
        LinearLayout.LayoutParams layoutParams8 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams8.bottomMargin = blindSpotUiScaler.dp(8);
        Unit unit5 = Unit.INSTANCE;
        linearLayout7.addView(linearLayout6, layoutParams8);
        linearLayout7.addView((View) r6, new LinearLayout.LayoutParams(-1, -2));
        linearLayout7.addView(textViewOpenModalInternal$makeText$default3);
        linearLayout7.addView(textViewOpenModalInternal$makeText$default4);
        LinearLayout linearLayout8 = new LinearLayout(activity2);
        linearLayout8.setOrientation(1);
        linearLayout8.setBackground(BlindSpotUiTheme.INSTANCE.recessedCard(blindSpotUiScaler, zIsNight, 14));
        linearLayout8.setPadding(blindSpotUiScaler.dp(14), blindSpotUiScaler.dp(12), blindSpotUiScaler.dp(14), blindSpotUiScaler.dp(12));
        openModalInternal$addControlSectionTitle(zIsNight, linearLayout8, activity, blindSpotUiScaler, zFpSideZoneChinese ? "本侧绑定摄像头" : "Camera for This Side", 0);
        final TextView textViewOpenModalInternal$makeSegmentButton5 = openModalInternal$makeSegmentButton(zIsNight, activity, blindSpotUiScaler, "", new Function0() { // from class: com.zcplay.ext.blindspot.BlindSpotCalibrationDialog$$ExternalSyntheticLambda20
            public final Object invoke() {
                return Unit.INSTANCE;
            }
        });
        linearLayout8.addView(textViewOpenModalInternal$makeSegmentButton5, new LinearLayout.LayoutParams(-1, -2));
        Pair<LinearLayout, Switch> pairOpenModalInternal$makeSwitchRow = openModalInternal$makeSwitchRow(zIsNight, activity, blindSpotUiScaler, zFpSideZoneChinese ? "鱼眼镜头畸变矫正" : "Fisheye Dewarp", zFpSideZoneChinese ? "线性展开为正常平直视野（默认开启）" : "Linear perspective dewarp (default on)");
        LinearLayout linearLayout9 = (LinearLayout) pairOpenModalInternal$makeSwitchRow.component1();
        final Switch r43 = (Switch) pairOpenModalInternal$makeSwitchRow.component2();
        LinearLayout.LayoutParams layoutParams9 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams9.topMargin = blindSpotUiScaler.dp(6);
        Unit unit6 = Unit.INSTANCE;
        linearLayout8.addView(linearLayout9, layoutParams9);
        Pair<LinearLayout, Switch> pairOpenModalInternal$makeSwitchRow2 = openModalInternal$makeSwitchRow(zIsNight, activity, blindSpotUiScaler, zFpSideZoneChinese ? "低速前轮沿画中画" : "Low-Speed Front-Curb PiP", zFpSideZoneChinese ? "开启后可在预览内拖动位置并拉动角标调大小" : "Drag PiP to move & pull corner to resize");
        final LinearLayout linearLayout10 = (LinearLayout) pairOpenModalInternal$makeSwitchRow2.component1();
        final Switch r47 = (Switch) pairOpenModalInternal$makeSwitchRow2.component2();
        linearLayout8.addView(linearLayout10, new LinearLayout.LayoutParams(-1, -2));
        final TextView textViewOpenModalInternal$addControlSectionTitle = openModalInternal$addControlSectionTitle(zIsNight, linearLayout8, activity, blindSpotUiScaler, "", 6);
        boolean z5 = zIsNight;
        Activity activity3 = activity;
        final ArrayList arrayList = new ArrayList(BlindSpotPrefs.INSTANCE.fpFetchKmh().length);
        LinearLayout linearLayout11 = new LinearLayout(activity2);
        linearLayout11.setOrientation(0);
        int[] iArrFpFetchKmh = BlindSpotPrefs.INSTANCE.fpFetchKmh();
        int length = iArrFpFetchKmh.length;
        int i5 = 0;
        int i6 = 0;
        while (i5 < length) {
            int i7 = iArrFpFetchKmh[i5];
            int i8 = i6 + 1;
            int[] iArr = iArrFpFetchKmh;
            TextView textViewOpenModalInternal$makeSegmentButton6 = openModalInternal$makeSegmentButton(z5, activity3, blindSpotUiScaler, String.valueOf(i7), new Function0() { // from class: com.zcplay.ext.blindspot.BlindSpotCalibrationDialog$$ExternalSyntheticLambda21
                public final Object invoke() {
                    return Unit.INSTANCE;
                }
            });
            arrayList.add(TuplesKt.to(Integer.valueOf(i7), textViewOpenModalInternal$makeSegmentButton6));
            TextView textView = textViewOpenModalInternal$makeSegmentButton6;
            boolean z6 = z5;
            TextView textView2 = textViewOpenModalInternal$makeText$default4;
            LinearLayout.LayoutParams layoutParams10 = new LinearLayout.LayoutParams(0, -2, 1.0f);
            if (i6 > 0) {
                layoutParams10.setMarginStart(blindSpotUiScaler.dp(5));
            }
            Unit unit7 = Unit.INSTANCE;
            linearLayout11.addView(textView, layoutParams10);
            i5++;
            activity3 = activity;
            iArrFpFetchKmh = iArr;
            textViewOpenModalInternal$makeText$default4 = textView2;
            z5 = z6;
            i6 = i8;
        }
        final boolean z7 = z5;
        final TextView textView3 = textViewOpenModalInternal$makeText$default4;
        linearLayout8.addView(linearLayout11, new LinearLayout.LayoutParams(-1, -2));
        openModalInternal$addControlSectionTitle(z7, linearLayout8, activity, blindSpotUiScaler, zFpSideZoneChinese ? "画面旋转角度" : "Rotation", 12);
        int[] iArr2 = {0, 90, 180, 270};
        final ArrayList arrayList2 = new ArrayList(4);
        LinearLayout linearLayout12 = new LinearLayout(activity2);
        linearLayout12.setOrientation(0);
        int i9 = 0;
        int i10 = 0;
        for (int i11 = 4; i9 < i11; i11 = 4) {
            int i12 = iArr2[i9];
            int i13 = i10 + 1;
            StringBuilder sb = new StringBuilder();
            sb.append(i12);
            int[] iArr3 = iArr2;
            sb.append("°");
            TextView textViewOpenModalInternal$makeSegmentButton7 = openModalInternal$makeSegmentButton(z7, activity, blindSpotUiScaler, sb.toString(), new Function0() { // from class: com.zcplay.ext.blindspot.BlindSpotCalibrationDialog$$ExternalSyntheticLambda22
                public final Object invoke() {
                    return Unit.INSTANCE;
                }
            });
            arrayList2.add(TuplesKt.to(Integer.valueOf(i12), textViewOpenModalInternal$makeSegmentButton7));
            TextView textView4 = textViewOpenModalInternal$makeSegmentButton7;
            LinearLayout linearLayout13 = linearLayout7;
            int i14 = i9;
            LinearLayout.LayoutParams layoutParams11 = new LinearLayout.LayoutParams(0, -2, 1.0f);
            if (i10 > 0) {
                layoutParams11.setMarginStart(blindSpotUiScaler.dp(5));
            }
            Unit unit8 = Unit.INSTANCE;
            linearLayout12.addView(textView4, layoutParams11);
            i9 = i14 + 1;
            iArr2 = iArr3;
            i10 = i13;
            linearLayout7 = linearLayout13;
        }
        LinearLayout linearLayout14 = linearLayout7;
        linearLayout8.addView(linearLayout12, new LinearLayout.LayoutParams(-1, -2));
        Pair<LinearLayout, Switch> pairOpenModalInternal$makeSwitchRow3 = openModalInternal$makeSwitchRow(z7, activity, blindSpotUiScaler, zFpSideZoneChinese ? "水平镜像翻转" : "Horizontal Mirror", "");
        LinearLayout linearLayout15 = (LinearLayout) pairOpenModalInternal$makeSwitchRow3.component1();
        final Switch r23 = (Switch) pairOpenModalInternal$makeSwitchRow3.component2();
        LinearLayout.LayoutParams layoutParams12 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams12.topMargin = blindSpotUiScaler.dp(4);
        Unit unit9 = Unit.INSTANCE;
        linearLayout8.addView(linearLayout15, layoutParams12);
        final TextView textViewOpenModalInternal$addControlSectionTitle2 = openModalInternal$addControlSectionTitle(z7, linearLayout8, activity, blindSpotUiScaler, "", 6);
        final SeekBar seekBar = new SeekBar(activity2);
        seekBar.setMax(85);
        linearLayout8.addView(seekBar, new LinearLayout.LayoutParams(-1, -2));
        final TextView textViewOpenModalInternal$addControlSectionTitle3 = openModalInternal$addControlSectionTitle(z7, linearLayout8, activity, blindSpotUiScaler, "", 8);
        final SeekBar seekBar2 = new SeekBar(activity2);
        seekBar2.setMax(36);
        linearLayout8.addView(seekBar2, new LinearLayout.LayoutParams(-1, -2));
        ScrollView scrollView = new ScrollView(activity2);
        scrollView.setVerticalScrollBarEnabled(true);
        scrollView.addView(linearLayout8, new ViewGroup.LayoutParams(-1, -2));
        LinearLayout linearLayout16 = new LinearLayout(activity2);
        linearLayout16.setOrientation(!z4 ? 1 : 0);
        if (z4) {
            i = -1;
            LinearLayout.LayoutParams layoutParams13 = new LinearLayout.LayoutParams(0, -1, 1.15f);
            layoutParams13.setMarginEnd(blindSpotUiScaler.dp(14));
            Unit unit10 = Unit.INSTANCE;
            linearLayout16.addView(linearLayout14, layoutParams13);
            linearLayout16.addView(scrollView, new LinearLayout.LayoutParams(0, -1, 0.85f));
            f = 1.0f;
            i2 = 0;
        } else {
            i = -1;
            LinearLayout.LayoutParams layoutParams14 = new LinearLayout.LayoutParams(-1, -2);
            layoutParams14.bottomMargin = blindSpotUiScaler.dp(10);
            Unit unit11 = Unit.INSTANCE;
            linearLayout16.addView(linearLayout14, layoutParams14);
            f = 1.0f;
            i2 = 0;
            linearLayout16.addView(scrollView, new LinearLayout.LayoutParams(-1, 0, 1.0f));
        }
        linearLayout.addView(linearLayout16, new LinearLayout.LayoutParams(i, i2, f));
        TextView textViewOpenModalInternal$makeSegmentButton8 = openModalInternal$makeSegmentButton(z7, activity, blindSpotUiScaler, zFpSideZoneChinese ? "恢复本侧默认" : "Reset Side", new Function0() { // from class: com.zcplay.ext.blindspot.BlindSpotCalibrationDialog$$ExternalSyntheticLambda23
            public final Object invoke() {
                return Unit.INSTANCE;
            }
        });
        TextView textViewOpenModalInternal$makeSegmentButton9 = openModalInternal$makeSegmentButton(z7, activity, blindSpotUiScaler, zFpSideZoneChinese ? "取消" : "Cancel", new Function0() { // from class: com.zcplay.ext.blindspot.BlindSpotCalibrationDialog$$ExternalSyntheticLambda24
            public final Object invoke() {
                return Unit.INSTANCE;
            }
        });
        TextView textViewOpenModalInternal$makeSegmentButton10 = openModalInternal$makeSegmentButton(z7, activity, blindSpotUiScaler, zFpSideZoneChinese ? "保存并生效" : "Save", new Function0() { // from class: com.zcplay.ext.blindspot.BlindSpotCalibrationDialog$$ExternalSyntheticLambda25
            public final Object invoke() {
                return Unit.INSTANCE;
            }
        });
        openModalInternal$styleSegmentButton$default(blindSpotUiScaler, z7, textViewOpenModalInternal$makeSegmentButton8, false, false, 16, null);
        openModalInternal$styleSegmentButton$default(blindSpotUiScaler, z7, textViewOpenModalInternal$makeSegmentButton9, false, false, 16, null);
        openModalInternal$styleSegmentButton$default(blindSpotUiScaler, z7, textViewOpenModalInternal$makeSegmentButton10, true, false, 16, null);
        LinearLayout linearLayout17 = new LinearLayout(activity2);
        linearLayout17.setOrientation(0);
        linearLayout17.setGravity(16);
        linearLayout17.addView(textViewOpenModalInternal$makeSegmentButton8, new LinearLayout.LayoutParams(-2, -2));
        linearLayout17.addView(new View(activity2), new LinearLayout.LayoutParams(0, 1, f));
        LinearLayout.LayoutParams layoutParams15 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams15.setMarginEnd(blindSpotUiScaler.dp(8));
        Unit unit12 = Unit.INSTANCE;
        linearLayout17.addView(textViewOpenModalInternal$makeSegmentButton9, layoutParams15);
        linearLayout17.addView(textViewOpenModalInternal$makeSegmentButton10, new LinearLayout.LayoutParams(-2, -2));
        LinearLayout.LayoutParams layoutParams16 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams16.topMargin = blindSpotUiScaler.dp(12);
        Unit unit13 = Unit.INSTANCE;
        linearLayout.addView(linearLayout17, layoutParams16);
        final Ref.BooleanRef booleanRef7 = new Ref.BooleanRef();
        blindSpotStageView.fpAssignPipCalibrationInteraction(true, new Function2() { // from class: com.zcplay.ext.blindspot.BlindSpotCalibrationDialog$$ExternalSyntheticLambda1
            public final Object invoke(Object obj, Object obj2) {
                return BlindSpotCalibrationDialog.openModalInternal$lambda$64(booleanRef5, booleanRef6, textViewOpenModalInternal$makeText$default3, zFpSideZoneChinese, intRef2, intRef3, textView3, booleanRef2, booleanRef3, booleanRef4, intRef, objectRef6, blindSpotStageView, booleanRef, objectRef4, objectRef3, objectRef2, objectRef, activity, zFpPullPresentLensLabels, ((Boolean) obj).booleanValue(), ((Boolean) obj2).booleanValue());
            }
        }, new Function3() { // from class: com.zcplay.ext.blindspot.BlindSpotCalibrationDialog$$ExternalSyntheticLambda2
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return BlindSpotCalibrationDialog.openModalInternal$lambda$65(booleanRef, objectRef4, objectRef3, textViewOpenModalInternal$makeText$default3, zFpSideZoneChinese, intRef2, intRef3, textView3, booleanRef2, booleanRef3, booleanRef4, intRef, booleanRef6, booleanRef5, objectRef6, blindSpotStageView, objectRef2, objectRef, activity, zFpPullPresentLensLabels, ((Float) obj).floatValue(), ((Float) obj2).floatValue(), ((Float) obj3).floatValue());
            }
        });
        final BlindSpotUiScaler blindSpotUiScaler2 = blindSpotUiScaler;
        textViewOpenModalInternal$makeSegmentButton.setOnClickListener(new View.OnClickListener() { // from class: com.zcplay.ext.blindspot.BlindSpotCalibrationDialog$$ExternalSyntheticLambda3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                BlindSpotCalibrationDialog.openModalInternal$lambda$66(booleanRef, booleanRef7, textViewOpenModalInternal$makeSegmentButton, textViewOpenModalInternal$makeSegmentButton2, textViewOpenModalInternal$makeSegmentButton3, zFpSideZoneChinese, intRef, textViewOpenModalInternal$makeSegmentButton4, booleanRef4, booleanRef3, booleanRef2, textViewOpenModalInternal$makeSegmentButton5, r43, r47, linearLayout10, textViewOpenModalInternal$addControlSectionTitle, arrayList, arrayList2, r23, textViewOpenModalInternal$addControlSectionTitle2, seekBar, textViewOpenModalInternal$addControlSectionTitle3, seekBar2, textViewOpenModalInternal$makeText$default3, intRef2, intRef3, textView3, booleanRef6, booleanRef5, textViewOpenModalInternal$makeText$default2, objectRef6, blindSpotStageView, objectRef5, activity, pluginRuntimeHost, objectRef4, objectRef3, objectRef2, objectRef, blindSpotUiScaler2, z7, zFpPullPresentLensLabels, view3);
            }
        });
        textViewOpenModalInternal$makeSegmentButton2.setOnClickListener(new View.OnClickListener() { // from class: com.zcplay.ext.blindspot.BlindSpotCalibrationDialog$$ExternalSyntheticLambda4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                BlindSpotCalibrationDialog.openModalInternal$lambda$67(booleanRef, booleanRef7, textViewOpenModalInternal$makeSegmentButton, textViewOpenModalInternal$makeSegmentButton2, textViewOpenModalInternal$makeSegmentButton3, zFpSideZoneChinese, intRef, textViewOpenModalInternal$makeSegmentButton4, booleanRef4, booleanRef3, booleanRef2, textViewOpenModalInternal$makeSegmentButton5, r43, r47, linearLayout10, textViewOpenModalInternal$addControlSectionTitle, arrayList, arrayList2, r23, textViewOpenModalInternal$addControlSectionTitle2, seekBar, textViewOpenModalInternal$addControlSectionTitle3, seekBar2, textViewOpenModalInternal$makeText$default3, intRef2, intRef3, textView3, booleanRef6, booleanRef5, textViewOpenModalInternal$makeText$default2, objectRef6, blindSpotStageView, objectRef5, activity, pluginRuntimeHost, objectRef4, objectRef3, objectRef2, objectRef, blindSpotUiScaler2, z7, zFpPullPresentLensLabels, view3);
            }
        });
        textViewOpenModalInternal$makeSegmentButton3.setOnClickListener(new View.OnClickListener() { // from class: com.zcplay.ext.blindspot.BlindSpotCalibrationDialog$$ExternalSyntheticLambda5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                BlindSpotCalibrationDialog.openModalInternal$lambda$68(booleanRef4, booleanRef7, textViewOpenModalInternal$makeSegmentButton, booleanRef, textViewOpenModalInternal$makeSegmentButton2, textViewOpenModalInternal$makeSegmentButton3, zFpSideZoneChinese, intRef, textViewOpenModalInternal$makeSegmentButton4, booleanRef3, booleanRef2, textViewOpenModalInternal$makeSegmentButton5, r43, r47, linearLayout10, textViewOpenModalInternal$addControlSectionTitle, arrayList, arrayList2, r23, textViewOpenModalInternal$addControlSectionTitle2, seekBar, textViewOpenModalInternal$addControlSectionTitle3, seekBar2, textViewOpenModalInternal$makeText$default3, intRef2, intRef3, textView3, booleanRef6, booleanRef5, textViewOpenModalInternal$makeText$default2, objectRef6, blindSpotStageView, objectRef5, activity, pluginRuntimeHost, objectRef4, objectRef3, objectRef2, objectRef, blindSpotUiScaler2, z7, zFpPullPresentLensLabels, view3);
            }
        });
        textViewOpenModalInternal$makeSegmentButton4.setOnClickListener(new View.OnClickListener() { // from class: com.zcplay.ext.blindspot.BlindSpotCalibrationDialog$$ExternalSyntheticLambda6
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                BlindSpotCalibrationDialog.openModalInternal$lambda$69(booleanRef4, booleanRef7, textViewOpenModalInternal$makeSegmentButton, booleanRef, textViewOpenModalInternal$makeSegmentButton2, textViewOpenModalInternal$makeSegmentButton3, zFpSideZoneChinese, intRef, textViewOpenModalInternal$makeSegmentButton4, booleanRef3, booleanRef2, textViewOpenModalInternal$makeSegmentButton5, r43, r47, linearLayout10, textViewOpenModalInternal$addControlSectionTitle, arrayList, arrayList2, r23, textViewOpenModalInternal$addControlSectionTitle2, seekBar, textViewOpenModalInternal$addControlSectionTitle3, seekBar2, textViewOpenModalInternal$makeText$default3, intRef2, intRef3, textView3, booleanRef6, booleanRef5, textViewOpenModalInternal$makeText$default2, objectRef6, blindSpotStageView, objectRef5, activity, pluginRuntimeHost, objectRef4, objectRef3, objectRef2, objectRef, blindSpotUiScaler2, z7, zFpPullPresentLensLabels, view3);
            }
        });
        View.OnClickListener onClickListener = new View.OnClickListener() { // from class: com.zcplay.ext.blindspot.BlindSpotCalibrationDialog$$ExternalSyntheticLambda7
            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) throws NoWhenBranchMatchedException {
                BlindSpotCalibrationDialog.openModalInternal$lambda$72(booleanRef, objectRef, objectRef2, activity, zFpSideZoneChinese, objectRef5, booleanRef7, textViewOpenModalInternal$makeSegmentButton, textViewOpenModalInternal$makeSegmentButton2, textViewOpenModalInternal$makeSegmentButton3, intRef, textViewOpenModalInternal$makeSegmentButton4, booleanRef4, booleanRef3, booleanRef2, textViewOpenModalInternal$makeSegmentButton5, r43, r47, linearLayout10, textViewOpenModalInternal$addControlSectionTitle, arrayList, arrayList2, r23, textViewOpenModalInternal$addControlSectionTitle2, seekBar, textViewOpenModalInternal$addControlSectionTitle3, seekBar2, textViewOpenModalInternal$makeText$default3, intRef2, intRef3, textView3, booleanRef6, booleanRef5, textViewOpenModalInternal$makeText$default2, objectRef6, blindSpotStageView, pluginRuntimeHost, objectRef4, objectRef3, blindSpotUiScaler2, z7, zFpPullPresentLensLabels, view3);
            }
        };
        final Ref.ObjectRef objectRef7 = objectRef5;
        final Ref.IntRef intRef4 = intRef2;
        final Ref.BooleanRef booleanRef8 = booleanRef5;
        final TextView textView5 = textView3;
        final Ref.ObjectRef objectRef8 = objectRef6;
        final Ref.ObjectRef objectRef9 = objectRef3;
        final Ref.ObjectRef objectRef10 = objectRef;
        final Ref.IntRef intRef5 = intRef3;
        final TextView textView6 = textViewOpenModalInternal$makeText$default2;
        final TextView textView7 = textViewOpenModalInternal$makeText$default3;
        final Ref.BooleanRef booleanRef9 = booleanRef6;
        final BlindSpotStageView blindSpotStageView2 = blindSpotStageView;
        final Ref.ObjectRef objectRef11 = objectRef4;
        final Ref.ObjectRef objectRef12 = objectRef2;
        textViewOpenModalInternal$makeSegmentButton5.setOnClickListener(onClickListener);
        CompoundButton.OnCheckedChangeListener onCheckedChangeListener = new CompoundButton.OnCheckedChangeListener() { // from class: com.zcplay.ext.blindspot.BlindSpotCalibrationDialog$$ExternalSyntheticLambda8
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z8) {
                BlindSpotCalibrationDialog.openModalInternal$lambda$73(booleanRef7, booleanRef2, textViewOpenModalInternal$makeSegmentButton, booleanRef, textViewOpenModalInternal$makeSegmentButton2, textViewOpenModalInternal$makeSegmentButton3, zFpSideZoneChinese, intRef, textViewOpenModalInternal$makeSegmentButton4, booleanRef4, booleanRef3, textViewOpenModalInternal$makeSegmentButton5, r43, r47, linearLayout10, textViewOpenModalInternal$addControlSectionTitle, arrayList, arrayList2, r23, textViewOpenModalInternal$addControlSectionTitle2, seekBar, textViewOpenModalInternal$addControlSectionTitle3, seekBar2, textView7, intRef4, intRef5, textView5, booleanRef9, booleanRef8, textView6, objectRef8, blindSpotStageView2, objectRef7, activity, pluginRuntimeHost, objectRef11, objectRef9, objectRef12, objectRef10, blindSpotUiScaler2, z7, zFpPullPresentLensLabels, compoundButton, z8);
            }
        };
        final Ref.BooleanRef booleanRef10 = booleanRef2;
        r43.setOnCheckedChangeListener(onCheckedChangeListener);
        CompoundButton.OnCheckedChangeListener onCheckedChangeListener2 = new CompoundButton.OnCheckedChangeListener() { // from class: com.zcplay.ext.blindspot.BlindSpotCalibrationDialog$$ExternalSyntheticLambda9
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z8) {
                BlindSpotCalibrationDialog.openModalInternal$lambda$74(booleanRef7, booleanRef3, booleanRef4, textViewOpenModalInternal$makeSegmentButton, booleanRef, textViewOpenModalInternal$makeSegmentButton2, textViewOpenModalInternal$makeSegmentButton3, zFpSideZoneChinese, intRef, textViewOpenModalInternal$makeSegmentButton4, booleanRef10, textViewOpenModalInternal$makeSegmentButton5, r43, r47, linearLayout10, textViewOpenModalInternal$addControlSectionTitle, arrayList, arrayList2, r23, textViewOpenModalInternal$addControlSectionTitle2, seekBar, textViewOpenModalInternal$addControlSectionTitle3, seekBar2, textView7, intRef4, intRef5, textView5, booleanRef9, booleanRef8, textView6, objectRef8, blindSpotStageView2, objectRef7, activity, pluginRuntimeHost, objectRef11, objectRef9, objectRef12, objectRef10, blindSpotUiScaler2, z7, zFpPullPresentLensLabels, compoundButton, z8);
            }
        };
        Ref.BooleanRef booleanRef11 = booleanRef;
        boolean z8 = zFpSideZoneChinese;
        Ref.IntRef intRef6 = intRef;
        final TextView textView8 = textViewOpenModalInternal$makeSegmentButton3;
        final TextView textView9 = textViewOpenModalInternal$makeSegmentButton2;
        Ref.BooleanRef booleanRef12 = booleanRef7;
        Switch r0 = r47;
        final TextView textView10 = textViewOpenModalInternal$makeSegmentButton5;
        TextView textView11 = textViewOpenModalInternal$makeSegmentButton4;
        Ref.BooleanRef booleanRef13 = booleanRef3;
        TextView textView12 = textViewOpenModalInternal$addControlSectionTitle3;
        final TextView textView13 = textViewOpenModalInternal$addControlSectionTitle2;
        final ArrayList<Pair> arrayList3 = arrayList2;
        final TextView textView14 = textViewOpenModalInternal$addControlSectionTitle;
        SeekBar seekBar3 = seekBar2;
        final SeekBar seekBar4 = seekBar;
        final Switch r21 = r23;
        final ArrayList<Pair> arrayList4 = arrayList;
        final LinearLayout linearLayout18 = linearLayout10;
        final Switch r15 = r43;
        Ref.BooleanRef booleanRef14 = booleanRef4;
        boolean z9 = z7;
        r0.setOnCheckedChangeListener(onCheckedChangeListener2);
        for (Pair pair : arrayList4) {
            final int iIntValue = ((Number) pair.component1()).intValue();
            TextView textView15 = (TextView) pair.component2();
            final Ref.IntRef intRef7 = intRef6;
            final TextView textView16 = textView9;
            final Ref.BooleanRef booleanRef15 = booleanRef11;
            final Ref.BooleanRef booleanRef16 = booleanRef14;
            final TextView textView17 = textView10;
            final Switch r14 = r15;
            final Switch r16 = r0;
            final TextView textView18 = textView11;
            final Ref.BooleanRef booleanRef17 = booleanRef10;
            final boolean z10 = zFpPullPresentLensLabels;
            final boolean z11 = z9;
            final Ref.BooleanRef booleanRef18 = booleanRef13;
            final BlindSpotUiScaler blindSpotUiScaler3 = blindSpotUiScaler2;
            final boolean z12 = z8;
            final Ref.BooleanRef booleanRef19 = booleanRef12;
            final Ref.ObjectRef objectRef13 = objectRef10;
            final Ref.ObjectRef objectRef14 = objectRef7;
            final Ref.ObjectRef objectRef15 = objectRef12;
            final BlindSpotStageView blindSpotStageView3 = blindSpotStageView2;
            final Ref.ObjectRef objectRef16 = objectRef9;
            final Ref.ObjectRef objectRef17 = objectRef8;
            final Ref.ObjectRef objectRef18 = objectRef11;
            final TextView textView19 = textView6;
            final Ref.BooleanRef booleanRef20 = booleanRef8;
            final Ref.BooleanRef booleanRef21 = booleanRef9;
            final TextView textView20 = textView5;
            final Ref.IntRef intRef8 = intRef5;
            final Ref.IntRef intRef9 = intRef4;
            final TextView textView21 = textView7;
            final SeekBar seekBar5 = seekBar3;
            final LinearLayout linearLayout19 = linearLayout18;
            final TextView textView22 = textView14;
            final ArrayList arrayList5 = arrayList4;
            final ArrayList arrayList6 = arrayList3;
            final Switch r20 = r21;
            final TextView textView23 = textView13;
            final SeekBar seekBar6 = seekBar4;
            final TextView textView24 = textView12;
            View.OnClickListener onClickListener2 = new View.OnClickListener() { // from class: com.zcplay.ext.blindspot.BlindSpotCalibrationDialog$$ExternalSyntheticLambda10
                @Override // android.view.View.OnClickListener
                public final void onClick(View view3) {
                    BlindSpotCalibrationDialog.openModalInternal$lambda$76$lambda$75(intRef7, iIntValue, booleanRef18, booleanRef16, booleanRef19, textViewOpenModalInternal$makeSegmentButton, booleanRef15, textView16, textView8, z12, textView18, booleanRef17, textView17, r14, r16, linearLayout19, textView22, arrayList5, arrayList6, r20, textView23, seekBar6, textView24, seekBar5, textView21, intRef9, intRef8, textView20, booleanRef21, booleanRef20, textView19, objectRef17, blindSpotStageView3, objectRef14, activity, pluginRuntimeHost, objectRef18, objectRef16, objectRef15, objectRef13, blindSpotUiScaler3, z11, z10, view3);
                }
            };
            textView11 = textView18;
            booleanRef10 = booleanRef17;
            textView12 = textView24;
            textView7 = textView21;
            intRef4 = intRef9;
            intRef5 = intRef8;
            textView5 = textView20;
            booleanRef9 = booleanRef21;
            booleanRef8 = booleanRef20;
            textView6 = textView19;
            objectRef8 = objectRef17;
            blindSpotStageView2 = blindSpotStageView3;
            objectRef7 = objectRef14;
            objectRef11 = objectRef18;
            objectRef9 = objectRef16;
            objectRef12 = objectRef15;
            objectRef10 = objectRef13;
            blindSpotUiScaler2 = blindSpotUiScaler3;
            booleanRef12 = booleanRef19;
            z8 = z12;
            seekBar4 = seekBar6;
            booleanRef13 = booleanRef18;
            textView13 = textView23;
            z9 = z11;
            zFpPullPresentLensLabels = z10;
            r21 = r20;
            arrayList3 = arrayList6;
            arrayList4 = arrayList5;
            textView14 = textView22;
            linearLayout18 = linearLayout19;
            r15 = r14;
            textView10 = textView17;
            booleanRef14 = booleanRef16;
            booleanRef11 = booleanRef15;
            textView9 = textView16;
            intRef6 = intRef7;
            textView15.setOnClickListener(onClickListener2);
            r0 = r16;
            seekBar3 = seekBar5;
        }
        final SeekBar seekBar7 = seekBar3;
        final Switch r17 = r0;
        for (Pair pair2 : arrayList3) {
            final int iIntValue2 = ((Number) pair2.component1()).intValue();
            TextView textView25 = (TextView) pair2.component2();
            final BlindSpotUiScaler blindSpotUiScaler4 = blindSpotUiScaler2;
            final boolean z13 = zFpPullPresentLensLabels;
            final boolean z14 = z9;
            final BlindSpotStageView blindSpotStageView4 = blindSpotStageView2;
            final Ref.ObjectRef objectRef19 = objectRef11;
            final Ref.ObjectRef objectRef20 = objectRef10;
            final Ref.BooleanRef booleanRef22 = booleanRef8;
            final Ref.ObjectRef objectRef21 = objectRef7;
            final Ref.ObjectRef objectRef22 = objectRef12;
            final Ref.IntRef intRef10 = intRef5;
            final TextView textView26 = textView6;
            final TextView textView27 = textView5;
            final TextView textView28 = textView7;
            final SeekBar seekBar8 = seekBar4;
            final TextView textView29 = textView13;
            final Switch r22 = r21;
            final ArrayList arrayList7 = arrayList3;
            final ArrayList arrayList8 = arrayList4;
            final TextView textView30 = textView14;
            final LinearLayout linearLayout20 = linearLayout18;
            final Switch r18 = r17;
            final Switch r19 = r15;
            final TextView textView31 = textView10;
            final Ref.BooleanRef booleanRef23 = booleanRef10;
            final TextView textView32 = textView11;
            final Ref.BooleanRef booleanRef24 = booleanRef14;
            final Ref.BooleanRef booleanRef25 = booleanRef13;
            final Ref.IntRef intRef11 = intRef6;
            final TextView textView33 = textView8;
            final boolean z15 = z8;
            final Ref.BooleanRef booleanRef26 = booleanRef12;
            final Ref.ObjectRef objectRef23 = objectRef8;
            final Ref.BooleanRef booleanRef27 = booleanRef9;
            final Ref.IntRef intRef12 = intRef4;
            final TextView textView34 = textView12;
            final Ref.BooleanRef booleanRef28 = booleanRef11;
            final Ref.ObjectRef objectRef24 = objectRef9;
            View.OnClickListener onClickListener3 = new View.OnClickListener() { // from class: com.zcplay.ext.blindspot.BlindSpotCalibrationDialog$$ExternalSyntheticLambda12
                @Override // android.view.View.OnClickListener
                public final void onClick(View view3) {
                    BlindSpotCalibrationDialog.openModalInternal$lambda$78$lambda$77(iIntValue2, booleanRef28, objectRef19, objectRef24, booleanRef26, textViewOpenModalInternal$makeSegmentButton, textView9, textView33, z15, intRef11, textView32, booleanRef24, booleanRef25, booleanRef23, textView31, r19, r18, linearLayout20, textView30, arrayList8, arrayList7, r22, textView29, seekBar8, textView34, seekBar7, textView28, intRef12, intRef10, textView27, booleanRef27, booleanRef22, textView26, objectRef23, blindSpotStageView4, objectRef21, activity, pluginRuntimeHost, objectRef22, objectRef20, blindSpotUiScaler4, z14, z13, view3);
                }
            };
            objectRef9 = objectRef24;
            intRef5 = intRef10;
            booleanRef8 = booleanRef22;
            blindSpotStageView2 = blindSpotStageView4;
            objectRef12 = objectRef22;
            objectRef10 = objectRef20;
            blindSpotUiScaler2 = blindSpotUiScaler4;
            booleanRef11 = booleanRef28;
            textView12 = textView34;
            intRef4 = intRef12;
            booleanRef9 = booleanRef27;
            objectRef8 = objectRef23;
            booleanRef12 = booleanRef26;
            z8 = z15;
            textView8 = textView33;
            intRef6 = intRef11;
            booleanRef13 = booleanRef25;
            booleanRef14 = booleanRef24;
            textView11 = textView32;
            booleanRef10 = booleanRef23;
            textView10 = textView31;
            r15 = r19;
            r17 = r18;
            linearLayout18 = linearLayout20;
            textView14 = textView30;
            arrayList4 = arrayList8;
            arrayList3 = arrayList7;
            r21 = r22;
            textView13 = textView29;
            seekBar4 = seekBar8;
            textView7 = textView28;
            textView5 = textView27;
            textView6 = textView26;
            objectRef7 = objectRef21;
            objectRef11 = objectRef19;
            z9 = z14;
            zFpPullPresentLensLabels = z13;
            textView25.setOnClickListener(onClickListener3);
        }
        final Ref.IntRef intRef13 = intRef6;
        final boolean z16 = z8;
        final TextView textView35 = textView9;
        final TextView textView36 = textView8;
        final TextView textView37 = textView11;
        final Ref.BooleanRef booleanRef29 = booleanRef13;
        final Ref.BooleanRef booleanRef30 = booleanRef14;
        final Ref.BooleanRef booleanRef31 = booleanRef10;
        final boolean z17 = z9;
        final Ref.ObjectRef objectRef25 = objectRef7;
        final Ref.BooleanRef booleanRef32 = booleanRef12;
        final Ref.ObjectRef objectRef26 = objectRef11;
        final Ref.ObjectRef objectRef27 = objectRef8;
        final BlindSpotStageView blindSpotStageView5 = blindSpotStageView2;
        final Ref.BooleanRef booleanRef33 = booleanRef8;
        final TextView textView38 = textView6;
        final TextView textView39 = textView5;
        final Ref.BooleanRef booleanRef34 = booleanRef9;
        final Ref.IntRef intRef14 = intRef4;
        final Ref.IntRef intRef15 = intRef5;
        final TextView textView40 = textView7;
        final TextView textView41 = textView12;
        final Ref.BooleanRef booleanRef35 = booleanRef11;
        final Ref.ObjectRef objectRef28 = objectRef9;
        CompoundButton.OnCheckedChangeListener onCheckedChangeListener3 = new CompoundButton.OnCheckedChangeListener() { // from class: com.zcplay.ext.blindspot.BlindSpotCalibrationDialog$$ExternalSyntheticLambda13
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z18) {
                BlindSpotCalibrationDialog.openModalInternal$lambda$79(booleanRef32, booleanRef35, objectRef26, objectRef28, textViewOpenModalInternal$makeSegmentButton, textView35, textView36, z16, intRef13, textView37, booleanRef30, booleanRef29, booleanRef31, textView10, r15, r17, linearLayout18, textView14, arrayList4, arrayList3, r21, textView13, seekBar4, textView41, seekBar7, textView40, intRef14, intRef15, textView39, booleanRef34, booleanRef33, textView38, objectRef27, blindSpotStageView5, objectRef25, activity, pluginRuntimeHost, objectRef12, objectRef10, blindSpotUiScaler2, z17, zFpPullPresentLensLabels, compoundButton, z18);
            }
        };
        final Switch r44 = r15;
        final Switch r48 = r17;
        final LinearLayout linearLayout21 = linearLayout18;
        final TextView textView42 = textView14;
        final ArrayList arrayList9 = arrayList4;
        final ArrayList arrayList10 = arrayList3;
        final TextView textView43 = textView10;
        final Switch r1 = r21;
        final SeekBar seekBar9 = seekBar4;
        r1.setOnCheckedChangeListener(onCheckedChangeListener3);
        final TextView textView44 = textView13;
        final Ref.ObjectRef objectRef29 = objectRef10;
        final boolean z18 = zFpPullPresentLensLabels;
        final Ref.ObjectRef objectRef30 = objectRef12;
        seekBar9.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() { // from class: com.zcplay.ext.blindspot.BlindSpotCalibrationDialog$openModalInternal$17
            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onStartTrackingTouch(SeekBar sb2) {
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onStopTrackingTouch(SeekBar sb2) {
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onProgressChanged(SeekBar sb2, int progress, boolean fromUser) {
                if (!fromUser || booleanRef32.element) {
                    return;
                }
                float fCoerceIn = RangesKt.coerceIn((progress / 100.0f) + 0.75f, 0.75f, 1.6f);
                Ref.BooleanRef booleanRef36 = booleanRef35;
                Ref.ObjectRef<BlindSpotSideCalibration> objectRef31 = objectRef26;
                Ref.ObjectRef<BlindSpotSideCalibration> objectRef32 = objectRef28;
                BlindSpotCalibrationDialog.openModalInternal$setCurrentCal(booleanRef36, objectRef31, objectRef32, BlindSpotSideCalibration.copy$default(BlindSpotCalibrationDialog.openModalInternal$currentCal(booleanRef36, objectRef31, objectRef32), 0, false, fCoerceIn, 0.0f, 0.0f, 0.0f, 0.0f, 123, null));
                TextView textView45 = textView44;
                StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                String str3 = String.format(Locale.US, z16 ? "视野缩放：%.2f×" : "Zoom: %.2fx", Arrays.copyOf(new Object[]{Float.valueOf(fCoerceIn)}, 1));
                Intrinsics.checkNotNullExpressionValue(str3, "format(...)");
                textView45.setText(str3);
                BlindSpotCalibrationDialog.openModalInternal$updateStageAndMetaFast(textView40, z16, intRef14, intRef15, textView39, booleanRef31, booleanRef29, booleanRef30, intRef13, booleanRef34, booleanRef33, objectRef27, blindSpotStageView5, booleanRef35, objectRef26, objectRef28, objectRef30, objectRef29, activity, z18);
            }
        });
        seekBar7.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() { // from class: com.zcplay.ext.blindspot.BlindSpotCalibrationDialog$openModalInternal$18
            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onStartTrackingTouch(SeekBar sb2) {
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onStopTrackingTouch(SeekBar sb2) {
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onProgressChanged(SeekBar sb2, int progress, boolean fromUser) {
                String strValueOf;
                String str3;
                String strValueOf2;
                if (!fromUser || booleanRef32.element) {
                    return;
                }
                float fCoerceIn = RangesKt.coerceIn(progress - 18, -18.0f, 18.0f);
                Ref.BooleanRef booleanRef36 = booleanRef35;
                Ref.ObjectRef<BlindSpotSideCalibration> objectRef31 = objectRef26;
                Ref.ObjectRef<BlindSpotSideCalibration> objectRef32 = objectRef28;
                BlindSpotCalibrationDialog.openModalInternal$setCurrentCal(booleanRef36, objectRef31, objectRef32, BlindSpotSideCalibration.copy$default(BlindSpotCalibrationDialog.openModalInternal$currentCal(booleanRef36, objectRef31, objectRef32), 0, false, 0.0f, fCoerceIn, 0.0f, 0.0f, 0.0f, 119, null));
                int iRoundToInt = MathKt.roundToInt(fCoerceIn);
                TextView textView45 = textView41;
                if (z16) {
                    if (iRoundToInt > 0) {
                        strValueOf2 = "+" + iRoundToInt;
                    } else {
                        strValueOf2 = String.valueOf(iRoundToInt);
                    }
                    str3 = "视角俯仰偏移：" + strValueOf2 + "°";
                } else {
                    if (iRoundToInt > 0) {
                        strValueOf = "+" + iRoundToInt;
                    } else {
                        strValueOf = String.valueOf(iRoundToInt);
                    }
                    str3 = "Pitch Offset: " + strValueOf + "°";
                }
                textView45.setText(str3);
                BlindSpotCalibrationDialog.openModalInternal$updateStageAndMetaFast(textView40, z16, intRef14, intRef15, textView39, booleanRef31, booleanRef29, booleanRef30, intRef13, booleanRef34, booleanRef33, objectRef27, blindSpotStageView5, booleanRef35, objectRef26, objectRef28, objectRef30, objectRef29, activity, z18);
            }
        });
        textViewOpenModalInternal$makeSegmentButton8.setOnClickListener(new View.OnClickListener() { // from class: com.zcplay.ext.blindspot.BlindSpotCalibrationDialog$$ExternalSyntheticLambda14
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                BlindSpotCalibrationDialog.openModalInternal$lambda$80(booleanRef35, objectRef26, objectRef28, booleanRef32, textViewOpenModalInternal$makeSegmentButton, textView35, textView36, z16, intRef13, textView37, booleanRef30, booleanRef29, booleanRef31, textView43, r44, r48, linearLayout21, textView42, arrayList9, arrayList10, r1, textView44, seekBar9, textView41, seekBar7, textView40, intRef14, intRef15, textView39, booleanRef34, booleanRef33, textView38, objectRef27, blindSpotStageView5, objectRef25, activity, pluginRuntimeHost, objectRef12, objectRef10, blindSpotUiScaler2, z17, zFpPullPresentLensLabels, view3);
            }
        });
        final Dialog dialog = new Dialog(activity2);
        dialog.requestWindowFeature(1);
        dialog.setContentView(linearLayout);
        dialog.setCanceledOnTouchOutside(false);
        Window window = dialog.getWindow();
        if (window != null) {
            window.setBackgroundDrawable(new ColorDrawable(0));
            WindowManager.LayoutParams attributes = window.getAttributes();
            attributes.width = MathKt.roundToInt((z4 ? 0.9f : 0.94f) * f2);
            attributes.height = MathKt.roundToInt(i4 * 0.88f);
            attributes.gravity = 17;
            attributes.dimAmount = 0.62f;
            window.addFlags(2);
            window.setAttributes(attributes);
            Unit unit14 = Unit.INSTANCE;
            Unit unit15 = Unit.INSTANCE;
        }
        textViewOpenModalInternal$makeSegmentButton9.setOnClickListener(new View.OnClickListener() { // from class: com.zcplay.ext.blindspot.BlindSpotCalibrationDialog$$ExternalSyntheticLambda15
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                dialog.dismiss();
            }
        });
        final Ref.ObjectRef objectRef31 = objectRef12;
        final Ref.ObjectRef objectRef32 = objectRef10;
        textViewOpenModalInternal$makeSegmentButton10.setOnClickListener(new View.OnClickListener() { // from class: com.zcplay.ext.blindspot.BlindSpotCalibrationDialog$$ExternalSyntheticLambda16
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                BlindSpotCalibrationDialog.openModalInternal$lambda$84(activity, objectRef32, objectRef31, booleanRef31, booleanRef29, intRef13, objectRef28, objectRef26, pluginRuntimeHost, dialog, view3);
            }
        });
        dialog.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: com.zcplay.ext.blindspot.BlindSpotCalibrationDialog$$ExternalSyntheticLambda17
            @Override // android.content.DialogInterface.OnDismissListener
            public final void onDismiss(DialogInterface dialogInterface) {
                BlindSpotCalibrationDialog.openModalInternal$lambda$87(blindSpotStageView5, objectRef27, dialog, dialogInterface);
            }
        });
        currentDialog = dialog;
        dialog.show();
        BlindSpotSplitHelper.fpAttachDialogResize(activity, dialog, 0.9f, 0.94f, 0, 0.88f);
        openModalInternal$syncStageAndUi(booleanRef32, textViewOpenModalInternal$makeSegmentButton, booleanRef35, textView35, textView36, z16, intRef13, textView37, booleanRef30, booleanRef29, booleanRef31, textView43, r44, r48, linearLayout21, textView42, arrayList9, arrayList10, r1, textView44, seekBar9, textView41, seekBar7, textView40, intRef14, intRef15, textView39, booleanRef34, booleanRef33, textView38, objectRef27, blindSpotStageView5, objectRef25, activity, pluginRuntimeHost, objectRef26, objectRef28, objectRef12, objectRef10, blindSpotUiScaler2, z17, zFpPullPresentLensLabels, true);
    }

    private static final String openModalInternal$currentCamId(Ref.BooleanRef booleanRef, Ref.ObjectRef<String> objectRef, Ref.ObjectRef<String> objectRef2) {
        return (String) (booleanRef.element ? objectRef.element : objectRef2.element);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final BlindSpotSideCalibration openModalInternal$currentCal(Ref.BooleanRef booleanRef, Ref.ObjectRef<BlindSpotSideCalibration> objectRef, Ref.ObjectRef<BlindSpotSideCalibration> objectRef2) {
        return (BlindSpotSideCalibration) (booleanRef.element ? objectRef.element : objectRef2.element);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void openModalInternal$setCurrentCal(Ref.BooleanRef booleanRef, Ref.ObjectRef<BlindSpotSideCalibration> objectRef, Ref.ObjectRef<BlindSpotSideCalibration> objectRef2, BlindSpotSideCalibration blindSpotSideCalibration) {
        if (booleanRef.element) {
            objectRef.element = blindSpotSideCalibration;
        } else {
            objectRef2.element = blindSpotSideCalibration;
        }
    }

    private static final void openModalInternal$setCurrentCamId(Ref.BooleanRef booleanRef, Ref.ObjectRef<String> objectRef, Ref.ObjectRef<String> objectRef2, String str) {
        if (booleanRef.element) {
            objectRef.element = str;
        } else {
            objectRef2.element = str;
        }
    }

    private static final String openModalInternal$formatCameraLabel(Activity activity, boolean z, String str) {
        Activity activity2 = activity;
        return BlindSpotPickerDialogs.INSTANCE.fpShapeLensPill(activity2, str, BlindSpotDeviceScanner.listCameras$default(BlindSpotDeviceScanner.INSTANCE, activity2, false, 2, null), z);
    }

    private static final BlindSpotRenderSpec openModalInternal$buildCurrentSpec(Ref.BooleanRef booleanRef, Ref.BooleanRef booleanRef2, Ref.BooleanRef booleanRef3, Ref.IntRef intRef, Ref.BooleanRef booleanRef4, boolean z, Ref.BooleanRef booleanRef5, Ref.ObjectRef<BlindSpotSideCalibration> objectRef, Ref.ObjectRef<BlindSpotSideCalibration> objectRef2) {
        int iCoerceAtLeast;
        BlindSpotSide blindSpotSide = booleanRef.element ? BlindSpotSide.RIGHT : BlindSpotSide.LEFT;
        boolean z2 = booleanRef2.element && booleanRef3.element;
        if (booleanRef3.element) {
            iCoerceAtLeast = RangesKt.coerceAtLeast(intRef.element - 2, 0);
        } else {
            iCoerceAtLeast = intRef.element + 25;
        }
        return new BlindSpotRenderSpec(blindSpotSide, booleanRef4.element, z2, z, false, iCoerceAtLeast, true, openModalInternal$currentCal(booleanRef, objectRef, objectRef2), booleanRef5.element, false, null, 1536, null);
    }

    static /* synthetic */ TextView openModalInternal$makeText$default(Activity activity, BlindSpotUiScaler blindSpotUiScaler, String str, float f, int i, boolean z, boolean z2, int i2, Object obj) {
        if ((i2 & 32) != 0) {
            z = false;
        }
        if ((i2 & 64) != 0) {
            z2 = false;
        }
        return openModalInternal$makeText(activity, blindSpotUiScaler, str, f, i, z, z2);
    }

    private static final TextView openModalInternal$makeText(Activity activity, BlindSpotUiScaler blindSpotUiScaler, String str, float f, int i, boolean z, boolean z2) {
        TextView textView = new TextView(activity);
        textView.setText(str);
        textView.setTextSize(0, blindSpotUiScaler.spPx(f));
        textView.setTextColor(i);
        if (z) {
            textView.setTypeface(Typeface.create("sans-serif-medium", 1));
        }
        if (z2) {
            textView.setSingleLine(true);
            textView.setEllipsize(TextUtils.TruncateAt.END);
        }
        return textView;
    }

    static /* synthetic */ void openModalInternal$styleSegmentButton$default(BlindSpotUiScaler blindSpotUiScaler, boolean z, TextView textView, boolean z2, boolean z3, int i, Object obj) {
        if ((i & 16) != 0) {
            z3 = true;
        }
        openModalInternal$styleSegmentButton(blindSpotUiScaler, z, textView, z2, z3);
    }

    private static final void openModalInternal$styleSegmentButton(BlindSpotUiScaler blindSpotUiScaler, boolean z, TextView textView, boolean z2, boolean z3) {
        GradientDrawable gradientDrawableSecondaryGlassButton;
        textView.setEnabled(z3);
        textView.setAlpha(z3 ? 1.0f : 0.42f);
        if (z2) {
            gradientDrawableSecondaryGlassButton = BlindSpotUiTheme.INSTANCE.primaryCopperButton(blindSpotUiScaler, 8);
        } else {
            gradientDrawableSecondaryGlassButton = BlindSpotUiTheme.INSTANCE.secondaryGlassButton(blindSpotUiScaler, z, 8);
        }
        textView.setBackground(gradientDrawableSecondaryGlassButton);
        textView.setTextColor(z2 ? BlindSpotUiTheme.PRIMARY_CTA_TEXT : BlindSpotUiTheme.INSTANCE.primaryText(z));
    }

    private static final TextView openModalInternal$makeSegmentButton(boolean z, Activity activity, BlindSpotUiScaler blindSpotUiScaler, String str, final Function0<Unit> function0) {
        TextView textViewOpenModalInternal$makeText = openModalInternal$makeText(activity, blindSpotUiScaler, str, 12.5f, BlindSpotUiTheme.INSTANCE.primaryText(z), true, true);
        textViewOpenModalInternal$makeText.setGravity(17);
        textViewOpenModalInternal$makeText.setPadding(blindSpotUiScaler.dp(8), blindSpotUiScaler.dp(8), blindSpotUiScaler.dp(8), blindSpotUiScaler.dp(8));
        textViewOpenModalInternal$makeText.setOnClickListener(new View.OnClickListener() { // from class: com.zcplay.ext.blindspot.BlindSpotCalibrationDialog$$ExternalSyntheticLambda33
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                function0.invoke();
            }
        });
        return textViewOpenModalInternal$makeText;
    }

    static /* synthetic */ TextView openModalInternal$addControlSectionTitle$default(boolean z, LinearLayout linearLayout, Activity activity, BlindSpotUiScaler blindSpotUiScaler, String str, int i, int i2, Object obj) {
        if ((i2 & 32) != 0) {
            i = 10;
        }
        return openModalInternal$addControlSectionTitle(z, linearLayout, activity, blindSpotUiScaler, str, i);
    }

    private static final TextView openModalInternal$addControlSectionTitle(boolean z, LinearLayout linearLayout, Activity activity, BlindSpotUiScaler blindSpotUiScaler, String str, int i) {
        TextView textViewOpenModalInternal$makeText = openModalInternal$makeText(activity, blindSpotUiScaler, str, 12.5f, BlindSpotUiTheme.INSTANCE.secondaryText(z), true, true);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        layoutParams.topMargin = blindSpotUiScaler.dp(i);
        layoutParams.bottomMargin = blindSpotUiScaler.dp(6);
        Unit unit = Unit.INSTANCE;
        linearLayout.addView(textViewOpenModalInternal$makeText, layoutParams);
        return textViewOpenModalInternal$makeText;
    }

    private static final Pair<LinearLayout, Switch> openModalInternal$makeSwitchRow(boolean z, Activity activity, BlindSpotUiScaler blindSpotUiScaler, String str, String str2) {
        TextView textViewOpenModalInternal$makeText = openModalInternal$makeText(activity, blindSpotUiScaler, str, 13.5f, BlindSpotUiTheme.INSTANCE.primaryText(z), true, true);
        TextView textViewOpenModalInternal$makeText$default = openModalInternal$makeText$default(activity, blindSpotUiScaler, str2, 11.0f, BlindSpotUiTheme.INSTANCE.faintText(z), false, false, 96, null);
        Activity activity2 = activity;
        LinearLayout linearLayout = new LinearLayout(activity2);
        linearLayout.setOrientation(1);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(0, -2, 1.0f);
        layoutParams.setMarginEnd(blindSpotUiScaler.dp(8));
        linearLayout.setLayoutParams(layoutParams);
        linearLayout.addView(textViewOpenModalInternal$makeText);
        if (!StringsKt.isBlank(str2)) {
            linearLayout.addView(textViewOpenModalInternal$makeText$default);
        }
        Switch r9 = new Switch(activity2);
        LinearLayout linearLayout2 = new LinearLayout(activity2);
        linearLayout2.setOrientation(0);
        linearLayout2.setGravity(16);
        linearLayout2.setPadding(0, blindSpotUiScaler.dp(6), 0, blindSpotUiScaler.dp(6));
        linearLayout2.addView(linearLayout);
        linearLayout2.addView(r9);
        return TuplesKt.to(linearLayout2, r9);
    }

    /* JADX WARN: Code duplicated, block: B:118:0x0438 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:119:0x043a  */
    /* JADX WARN: Code duplicated, block: B:120:0x043d  */
    /* JADX WARN: Code duplicated, block: B:123:0x044f  */
    /* JADX WARN: Code duplicated, block: B:125:0x045f  */
    /* JADX WARN: Code duplicated, block: B:131:0x047c  */
    /* JADX WARN: Code duplicated, block: B:134:0x0488  */
    /* JADX WARN: Code duplicated, block: B:136:0x0534  */
    /* JADX WARN: Code duplicated, block: B:138:0x053a  */
    /* JADX WARN: Code duplicated, block: B:139:0x054e  */
    private static final void openModalInternal$syncStageAndUi(Ref.BooleanRef booleanRef, final TextView textView, final Ref.BooleanRef booleanRef2, final TextView textView2, final TextView textView3, final boolean z, final Ref.IntRef intRef, final TextView textView4, final Ref.BooleanRef booleanRef3, final Ref.BooleanRef booleanRef4, final Ref.BooleanRef booleanRef5, final TextView textView5, final Switch r59, final Switch r60, final LinearLayout linearLayout, final TextView textView6, final ArrayList<Pair<Integer, TextView>> arrayList, final ArrayList<Pair<Integer, TextView>> arrayList2, final Switch r65, final TextView textView7, final SeekBar seekBar, final TextView textView8, final SeekBar seekBar2, final TextView textView9, final Ref.IntRef intRef2, final Ref.IntRef intRef3, TextView textView10, Ref.BooleanRef booleanRef6, Ref.BooleanRef booleanRef7, final TextView textView11, final Ref.ObjectRef<BlindSpotCameraController> objectRef, final BlindSpotStageView blindSpotStageView, final Ref.ObjectRef<String> objectRef2, final Activity activity, final PluginRuntimeHost pluginRuntimeHost, final Ref.ObjectRef<BlindSpotSideCalibration> objectRef3, final Ref.ObjectRef<BlindSpotSideCalibration> objectRef4, final Ref.ObjectRef<String> objectRef5, final Ref.ObjectRef<String> objectRef6, final BlindSpotUiScaler blindSpotUiScaler, final boolean z2, final boolean z3, boolean z4) {
        StringBuilder sb;
        String str;
        StringBuilder sb2;
        String str2;
        String str3;
        String strValueOf;
        String str4;
        String str5;
        String str6;
        Ref.BooleanRef booleanRef8;
        Ref.BooleanRef booleanRef9;
        String string;
        String str7;
        StringBuilder sb3;
        String str8;
        CharSequence charSequence;
        BlindSpotCameraController blindSpotCameraController;
        final Ref.BooleanRef booleanRef10;
        boolean z5;
        String str9;
        BlindSpotCameraController blindSpotCameraController2;
        String strValueOf2;
        booleanRef.element = true;
        BlindSpotSideCalibration blindSpotSideCalibrationOpenModalInternal$currentCal = openModalInternal$currentCal(booleanRef2, objectRef3, objectRef4);
        String strOpenModalInternal$currentCamId = openModalInternal$currentCamId(booleanRef2, objectRef5, objectRef6);
        openModalInternal$styleSegmentButton$default(blindSpotUiScaler, z2, textView, !booleanRef2.element, false, 16, null);
        openModalInternal$styleSegmentButton$default(blindSpotUiScaler, z2, textView2, booleanRef2.element, false, 16, null);
        BlindSpotUiScaler blindSpotUiScaler2 = blindSpotUiScaler;
        boolean z6 = z2;
        int i = intRef.element;
        if (z) {
            sb = new StringBuilder("≤ ");
            sb.append(i);
            str = " km/h 双视预览";
        } else {
            sb = new StringBuilder("≤ ");
            sb.append(i);
            str = " km/h PiP";
        }
        sb.append(str);
        textView3.setText(sb.toString());
        int i2 = intRef.element;
        if (z) {
            sb2 = new StringBuilder("> ");
            sb2.append(i2);
            str2 = " km/h 纯净预览";
        } else {
            sb2 = new StringBuilder("> ");
            sb2.append(i2);
            str2 = " km/h Pure";
        }
        sb2.append(str2);
        textView4.setText(sb2.toString());
        openModalInternal$styleSegmentButton(blindSpotUiScaler2, z6, textView3, booleanRef3.element, booleanRef4.element && booleanRef5.element);
        openModalInternal$styleSegmentButton(blindSpotUiScaler2, z6, textView4, !booleanRef3.element, booleanRef4.element && booleanRef5.element);
        textView5.setText(openModalInternal$formatCameraLabel(activity, z, strOpenModalInternal$currentCamId));
        openModalInternal$styleSegmentButton$default(blindSpotUiScaler2, z6, textView5, false, false, 16, null);
        r59.setChecked(booleanRef5.element);
        r60.setChecked(booleanRef4.element);
        r60.setEnabled(booleanRef5.element);
        linearLayout.setAlpha(booleanRef5.element ? 1.0f : 0.48f);
        if (z) {
            str3 = "画中画触发车速上限：≤ " + intRef.element + " km/h（超 " + (intRef.element + 2) + " km/h 隐藏）";
        } else {
            str3 = "PiP Max Speed: ≤ " + intRef.element + " km/h (hides > " + (intRef.element + 2) + ")";
        }
        textView6.setText(str3);
        boolean z7 = booleanRef5.element && booleanRef4.element;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Pair pair = (Pair) it.next();
            Iterator it2 = it;
            openModalInternal$styleSegmentButton(blindSpotUiScaler2, z6, (TextView) pair.component2(), intRef.element == ((Number) pair.component1()).intValue(), z7);
            it = it2;
        }
        Iterator<T> it3 = arrayList2.iterator();
        while (it3.hasNext()) {
            Pair pair2 = (Pair) it3.next();
            openModalInternal$styleSegmentButton$default(blindSpotUiScaler2, z6, (TextView) pair2.component2(), BlindSpotPrefsKt.fpCanonSideZoneRotationDegrees(blindSpotSideCalibrationOpenModalInternal$currentCal.getRotationDegrees()) == ((Number) pair2.component1()).intValue(), false, 16, null);
            blindSpotUiScaler2 = blindSpotUiScaler;
            z6 = z2;
        }
        r65.setChecked(blindSpotSideCalibrationOpenModalInternal$currentCal.fpFetchHorizontalFlip());
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str10 = String.format(Locale.US, z ? "视野缩放：%.2f×" : "Zoom: %.2fx", Arrays.copyOf(new Object[]{Float.valueOf(blindSpotSideCalibrationOpenModalInternal$currentCal.getZoom())}, 1));
        Intrinsics.checkNotNullExpressionValue(str10, "format(...)");
        textView7.setText(str10);
        seekBar.setProgress(RangesKt.coerceIn(MathKt.roundToInt((blindSpotSideCalibrationOpenModalInternal$currentCal.getZoom() - 0.75f) * 100.0f), 0, 85));
        int iCoerceIn = RangesKt.coerceIn(MathKt.roundToInt(blindSpotSideCalibrationOpenModalInternal$currentCal.fpFetchPitchDeg()), -18, 18);
        if (z) {
            if (iCoerceIn > 0) {
                strValueOf2 = "+" + iCoerceIn;
            } else {
                strValueOf2 = String.valueOf(iCoerceIn);
            }
            str4 = "视角俯仰偏移：" + strValueOf2 + "°";
        } else {
            if (iCoerceIn > 0) {
                strValueOf = "+" + iCoerceIn;
            } else {
                strValueOf = String.valueOf(iCoerceIn);
            }
            str4 = "Pitch Offset: " + strValueOf + "°";
        }
        textView8.setText(str4);
        seekBar2.setProgress(RangesKt.coerceIn(iCoerceIn + 18, 0, 36));
        int iRoundToInt = MathKt.roundToInt(blindSpotSideCalibrationOpenModalInternal$currentCal.fpFetchPipNormX() * 100.0f);
        int iRoundToInt2 = MathKt.roundToInt(blindSpotSideCalibrationOpenModalInternal$currentCal.fpFetchPipNormY() * 100.0f);
        int iRoundToInt3 = MathKt.roundToInt(blindSpotSideCalibrationOpenModalInternal$currentCal.fpFetchPipSpanFraction() * 100.0f);
        String str11 = strOpenModalInternal$currentCamId;
        if (StringsKt.isBlank(str11)) {
            str6 = z ? "当前侧尚未绑定摄像头，请在右侧选择本侧镜头" : "No camera bound for this side yet";
        } else {
            if (z) {
                str5 = openModalInternal$formatCameraLabel(activity, z, strOpenModalInternal$currentCamId) + " · " + intRef2.element + "×" + intRef3.element + " · 画中画 宽" + iRoundToInt3 + "% (X:" + iRoundToInt + "% Y:" + iRoundToInt2 + "%)";
            } else {
                str5 = openModalInternal$formatCameraLabel(activity, z, strOpenModalInternal$currentCamId) + " · " + intRef2.element + "x" + intRef3.element + " · PiP W:" + iRoundToInt3 + "% (X:" + iRoundToInt + "% Y:" + iRoundToInt2 + "%)";
            }
            str6 = str5;
        }
        textView9.setText(str6);
        BlindSpotRenderSpec blindSpotRenderSpecOpenModalInternal$buildCurrentSpec = openModalInternal$buildCurrentSpec(booleanRef2, booleanRef4, booleanRef3, intRef, booleanRef5, z3, booleanRef7, objectRef3, objectRef4);
        if (!booleanRef5.element) {
            string = z ? "提示：开启「鱼眼镜头畸变矫正」后可启用并调节低速画中画" : "Enable Fisheye Dewarp to adjust PiP";
        } else {
            if (booleanRef4.element) {
                if (booleanRef3.element) {
                    booleanRef8 = booleanRef6;
                    if (booleanRef8.element) {
                        if (z) {
                            sb3 = new StringBuilder("正在调节画中画大小（宽度 ");
                            sb3.append(iRoundToInt3);
                            sb3.append("%），松手锁定");
                        } else {
                            sb3 = new StringBuilder("Resizing PiP (W:");
                            sb3.append(iRoundToInt3);
                            sb3.append("%)");
                        }
                        string = sb3.toString();
                        booleanRef9 = booleanRef7;
                    } else {
                        booleanRef9 = booleanRef7;
                        if (booleanRef9.element) {
                            if (z) {
                                str7 = "正在拖动画中画位置（X:" + iRoundToInt + "% · Y:" + iRoundToInt2 + "%），松手锁定";
                            } else {
                                str7 = "Dragging PiP (X:" + iRoundToInt + "% · Y:" + iRoundToInt2 + "%)";
                            }
                            string = str7;
                        } else {
                            string = z ? "提示：拖动画中画主体可调位置，拉动底角缩放图标可调大小" : "Tip: Drag PiP to move, pull corner grip to resize";
                        }
                        textView10 = textView10;
                    }
                } else {
                    if (z) {
                        str8 = "提示：当前为高速纯净预览，切回「≤ " + intRef.element + " km/h 双视预览」即可调节画中画";
                    } else {
                        str8 = "Switch to low-speed preview to move or resize PiP";
                    }
                    string = str8;
                }
                textView10.setText(string);
                if (StringsKt.isBlank(str11)) {
                    if (z) {
                        str9 = "请在右侧为本侧绑定摄像头";
                    } else {
                        str9 = "Select a camera on the right";
                    }
                    textView11.setText(str9);
                    textView11.setVisibility(0);
                    blindSpotCameraController2 = (BlindSpotCameraController) objectRef.element;
                    if (blindSpotCameraController2 != null) {
                        BlindSpotCameraController.release$default(blindSpotCameraController2, null, 1, null);
                    }
                    objectRef.element = null;
                    blindSpotStageView.fpPatchSideZonePaintSpec(blindSpotRenderSpecOpenModalInternal$buildCurrentSpec);
                    z5 = false;
                    booleanRef10 = booleanRef;
                } else {
                    charSequence = (CharSequence) objectRef2.element;
                    if (charSequence == null && !StringsKt.isBlank(charSequence)) {
                        textView11.setText((CharSequence) objectRef2.element);
                        textView11.setVisibility(0);
                    } else {
                        textView11.setVisibility(8);
                    }
                    blindSpotCameraController = (BlindSpotCameraController) objectRef.element;
                    if (blindSpotCameraController == null) {
                        Context applicationContext = activity.getApplicationContext();
                        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
                        final TextView textView12 = textView10;
                        final Ref.BooleanRef booleanRef11 = booleanRef8;
                        final Ref.BooleanRef booleanRef12 = booleanRef9;
                        booleanRef10 = booleanRef;
                        BlindSpotCameraController blindSpotCameraController3 = new BlindSpotCameraController(applicationContext, blindSpotStageView, strOpenModalInternal$currentCamId, blindSpotRenderSpecOpenModalInternal$buildCurrentSpec, pluginRuntimeHost, 160L, false, false, 0L, new Function2() { // from class: com.zcplay.ext.blindspot.BlindSpotCalibrationDialog$$ExternalSyntheticLambda26
                            public final Object invoke(Object obj, Object obj2) {
                                return BlindSpotCalibrationDialog.openModalInternal$syncStageAndUi$lambda$62(intRef2, intRef3, booleanRef10, textView, booleanRef2, textView2, textView3, z, intRef, textView4, booleanRef3, booleanRef4, booleanRef5, textView5, r59, r60, linearLayout, textView6, arrayList, arrayList2, r65, textView7, seekBar, textView8, seekBar2, textView9, textView12, booleanRef11, booleanRef12, textView11, objectRef, blindSpotStageView, objectRef2, activity, pluginRuntimeHost, objectRef3, objectRef4, objectRef5, objectRef6, blindSpotUiScaler, z2, z3, ((Integer) obj).intValue(), ((Integer) obj2).intValue());
                            }
                        }, new Function1() { // from class: com.zcplay.ext.blindspot.BlindSpotCalibrationDialog$$ExternalSyntheticLambda27
                            public final Object invoke(Object obj) {
                                return BlindSpotCalibrationDialog.openModalInternal$syncStageAndUi$lambda$63(objectRef2, textView11, (String) obj);
                            }
                        }, true, null, null, null, 29120, null);
                        objectRef.element = blindSpotCameraController3;
                        blindSpotCameraController3.attach();
                    } else {
                        booleanRef10 = booleanRef;
                        if (z4) {
                            BlindSpotCameraController.updateSpecAndCamera$default(blindSpotCameraController, strOpenModalInternal$currentCamId, blindSpotRenderSpecOpenModalInternal$buildCurrentSpec, 0L, 4, null);
                        } else {
                            blindSpotCameraController.fpPatchSpecOnly(blindSpotRenderSpecOpenModalInternal$buildCurrentSpec);
                        }
                    }
                    z5 = false;
                }
                booleanRef10.element = z5;
            }
            string = z ? "提示：低速画中画已关闭；开启后可在预览内拖动位置与大小" : "PiP is off; turn it on to move or resize";
        }
        booleanRef8 = booleanRef6;
        booleanRef9 = booleanRef7;
        textView10.setText(string);
        if (StringsKt.isBlank(str11)) {
            if (z) {
                str9 = "请在右侧为本侧绑定摄像头";
            } else {
                str9 = "Select a camera on the right";
            }
            textView11.setText(str9);
            textView11.setVisibility(0);
            blindSpotCameraController2 = (BlindSpotCameraController) objectRef.element;
            if (blindSpotCameraController2 != null) {
                BlindSpotCameraController.release$default(blindSpotCameraController2, null, 1, null);
            }
            objectRef.element = null;
            blindSpotStageView.fpPatchSideZonePaintSpec(blindSpotRenderSpecOpenModalInternal$buildCurrentSpec);
            z5 = false;
            booleanRef10 = booleanRef;
        } else {
            charSequence = (CharSequence) objectRef2.element;
            if (charSequence == null) {
                textView11.setVisibility(8);
            } else {
                textView11.setVisibility(8);
            }
            blindSpotCameraController = (BlindSpotCameraController) objectRef.element;
            if (blindSpotCameraController == null) {
                Context applicationContext2 = activity.getApplicationContext();
                Intrinsics.checkNotNullExpressionValue(applicationContext2, "getApplicationContext(...)");
                final TextView textView13 = textView10;
                final Ref.BooleanRef booleanRef13 = booleanRef8;
                final Ref.BooleanRef booleanRef14 = booleanRef9;
                booleanRef10 = booleanRef;
                BlindSpotCameraController blindSpotCameraController4 = new BlindSpotCameraController(applicationContext2, blindSpotStageView, strOpenModalInternal$currentCamId, blindSpotRenderSpecOpenModalInternal$buildCurrentSpec, pluginRuntimeHost, 160L, false, false, 0L, new Function2() { // from class: com.zcplay.ext.blindspot.BlindSpotCalibrationDialog$$ExternalSyntheticLambda26
                    public final Object invoke(Object obj, Object obj2) {
                        return BlindSpotCalibrationDialog.openModalInternal$syncStageAndUi$lambda$62(intRef2, intRef3, booleanRef10, textView, booleanRef2, textView2, textView3, z, intRef, textView4, booleanRef3, booleanRef4, booleanRef5, textView5, r59, r60, linearLayout, textView6, arrayList, arrayList2, r65, textView7, seekBar, textView8, seekBar2, textView9, textView13, booleanRef13, booleanRef14, textView11, objectRef, blindSpotStageView, objectRef2, activity, pluginRuntimeHost, objectRef3, objectRef4, objectRef5, objectRef6, blindSpotUiScaler, z2, z3, ((Integer) obj).intValue(), ((Integer) obj2).intValue());
                    }
                }, new Function1() { // from class: com.zcplay.ext.blindspot.BlindSpotCalibrationDialog$$ExternalSyntheticLambda27
                    public final Object invoke(Object obj) {
                        return BlindSpotCalibrationDialog.openModalInternal$syncStageAndUi$lambda$63(objectRef2, textView11, (String) obj);
                    }
                }, true, null, null, null, 29120, null);
                objectRef.element = blindSpotCameraController4;
                blindSpotCameraController4.attach();
            } else {
                booleanRef10 = booleanRef;
                if (z4) {
                    BlindSpotCameraController.updateSpecAndCamera$default(blindSpotCameraController, strOpenModalInternal$currentCamId, blindSpotRenderSpecOpenModalInternal$buildCurrentSpec, 0L, 4, null);
                } else {
                    blindSpotCameraController.fpPatchSpecOnly(blindSpotRenderSpecOpenModalInternal$buildCurrentSpec);
                }
            }
            z5 = false;
        }
        booleanRef10.element = z5;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit openModalInternal$syncStageAndUi$lambda$62(Ref.IntRef intRef, Ref.IntRef intRef2, Ref.BooleanRef booleanRef, TextView textView, Ref.BooleanRef booleanRef2, TextView textView2, TextView textView3, boolean z, Ref.IntRef intRef3, TextView textView4, Ref.BooleanRef booleanRef3, Ref.BooleanRef booleanRef4, Ref.BooleanRef booleanRef5, TextView textView5, Switch r57, Switch r58, LinearLayout linearLayout, TextView textView6, ArrayList arrayList, ArrayList arrayList2, Switch r63, TextView textView7, SeekBar seekBar, TextView textView8, SeekBar seekBar2, TextView textView9, TextView textView10, Ref.BooleanRef booleanRef6, Ref.BooleanRef booleanRef7, TextView textView11, Ref.ObjectRef objectRef, BlindSpotStageView blindSpotStageView, Ref.ObjectRef objectRef2, Activity activity, PluginRuntimeHost pluginRuntimeHost, Ref.ObjectRef objectRef3, Ref.ObjectRef objectRef4, Ref.ObjectRef objectRef5, Ref.ObjectRef objectRef6, BlindSpotUiScaler blindSpotUiScaler, boolean z2, boolean z3, int i, int i2) {
        intRef.element = i;
        intRef2.element = i2;
        openModalInternal$syncStageAndUi(booleanRef, textView, booleanRef2, textView2, textView3, z, intRef3, textView4, booleanRef3, booleanRef4, booleanRef5, textView5, r57, r58, linearLayout, textView6, arrayList, arrayList2, r63, textView7, seekBar, textView8, seekBar2, textView9, intRef, intRef2, textView10, booleanRef6, booleanRef7, textView11, objectRef, blindSpotStageView, objectRef2, activity, pluginRuntimeHost, objectRef3, objectRef4, objectRef5, objectRef6, blindSpotUiScaler, z2, z3, false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit openModalInternal$syncStageAndUi$lambda$63(Ref.ObjectRef objectRef, TextView textView, String str) {
        objectRef.element = str;
        String str2 = str;
        if (str2 == null || StringsKt.isBlank(str2)) {
            textView.setVisibility(8);
        } else {
            textView.setText(str2);
            textView.setVisibility(0);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void openModalInternal$updateStageAndMetaFast(TextView textView, boolean z, Ref.IntRef intRef, Ref.IntRef intRef2, TextView textView2, Ref.BooleanRef booleanRef, Ref.BooleanRef booleanRef2, Ref.BooleanRef booleanRef3, Ref.IntRef intRef3, Ref.BooleanRef booleanRef4, Ref.BooleanRef booleanRef5, Ref.ObjectRef<BlindSpotCameraController> objectRef, BlindSpotStageView blindSpotStageView, Ref.BooleanRef booleanRef6, Ref.ObjectRef<BlindSpotSideCalibration> objectRef2, Ref.ObjectRef<BlindSpotSideCalibration> objectRef3, Ref.ObjectRef<String> objectRef4, Ref.ObjectRef<String> objectRef5, Activity activity, boolean z2) {
        String str;
        String str2;
        String string;
        StringBuilder sb;
        StringBuilder sb2;
        String str3;
        BlindSpotSideCalibration blindSpotSideCalibrationOpenModalInternal$currentCal = openModalInternal$currentCal(booleanRef6, objectRef2, objectRef3);
        String strOpenModalInternal$currentCamId = openModalInternal$currentCamId(booleanRef6, objectRef4, objectRef5);
        int iRoundToInt = MathKt.roundToInt(blindSpotSideCalibrationOpenModalInternal$currentCal.fpFetchPipNormX() * 100.0f);
        int iRoundToInt2 = MathKt.roundToInt(blindSpotSideCalibrationOpenModalInternal$currentCal.fpFetchPipNormY() * 100.0f);
        int iRoundToInt3 = MathKt.roundToInt(blindSpotSideCalibrationOpenModalInternal$currentCal.fpFetchPipSpanFraction() * 100.0f);
        if (StringsKt.isBlank(strOpenModalInternal$currentCamId)) {
            str2 = z ? "当前侧尚未绑定摄像头，请在右侧选择本侧镜头" : "No camera bound for this side yet";
        } else {
            if (z) {
                str = openModalInternal$formatCameraLabel(activity, z, strOpenModalInternal$currentCamId) + " · " + intRef.element + "×" + intRef2.element + " · 画中画 宽" + iRoundToInt3 + "% (X:" + iRoundToInt + "% Y:" + iRoundToInt2 + "%)";
            } else {
                str = openModalInternal$formatCameraLabel(activity, z, strOpenModalInternal$currentCamId) + " · " + intRef.element + "x" + intRef2.element + " · PiP W:" + iRoundToInt3 + "% (X:" + iRoundToInt + "% Y:" + iRoundToInt2 + "%)";
            }
            str2 = str;
        }
        textView.setText(str2);
        BlindSpotRenderSpec blindSpotRenderSpecOpenModalInternal$buildCurrentSpec = openModalInternal$buildCurrentSpec(booleanRef6, booleanRef2, booleanRef3, intRef3, booleanRef, z2, booleanRef5, objectRef2, objectRef3);
        if (!booleanRef.element) {
            string = z ? "提示：开启「鱼眼镜头畸变矫正」后可启用并调节低速画中画" : "Enable Fisheye Dewarp to adjust PiP";
        } else if (!booleanRef2.element) {
            string = z ? "提示：低速画中画已关闭；开启后可在预览内拖动位置与大小" : "PiP is off; turn it on to move or resize";
        } else if (!booleanRef3.element) {
            if (z) {
                str3 = "提示：当前为高速纯净预览，切回「≤ " + intRef3.element + " km/h 双视预览」即可调节画中画";
            } else {
                str3 = "Switch to low-speed preview to move or resize PiP";
            }
            string = str3;
        } else if (booleanRef4.element) {
            if (z) {
                sb2 = new StringBuilder("正在调节画中画大小（宽度 ");
                sb2.append(iRoundToInt3);
                sb2.append("%），松手锁定");
            } else {
                sb2 = new StringBuilder("Resizing PiP (W:");
                sb2.append(iRoundToInt3);
                sb2.append("%)");
            }
            string = sb2.toString();
        } else if (booleanRef5.element) {
            if (z) {
                sb = new StringBuilder("正在拖动画中画位置（X:");
                sb.append(iRoundToInt);
                sb.append("% · Y:");
                sb.append(iRoundToInt2);
                sb.append("%），松手锁定");
            } else {
                sb = new StringBuilder("Dragging PiP (X:");
                sb.append(iRoundToInt);
                sb.append("% · Y:");
                sb.append(iRoundToInt2);
                sb.append("%)");
            }
            string = sb.toString();
        } else {
            string = z ? "提示：拖动画中画主体可调位置，拉动底角缩放图标可调大小" : "Tip: Drag PiP to move, pull corner grip to resize";
        }
        textView2.setText(string);
        BlindSpotCameraController blindSpotCameraController = (BlindSpotCameraController) objectRef.element;
        if (blindSpotCameraController != null) {
            blindSpotCameraController.fpPatchSpecOnly(blindSpotRenderSpecOpenModalInternal$buildCurrentSpec);
        } else {
            blindSpotStageView.fpPatchSideZonePaintSpec(blindSpotRenderSpecOpenModalInternal$buildCurrentSpec);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit openModalInternal$lambda$64(Ref.BooleanRef booleanRef, Ref.BooleanRef booleanRef2, TextView textView, boolean z, Ref.IntRef intRef, Ref.IntRef intRef2, TextView textView2, Ref.BooleanRef booleanRef3, Ref.BooleanRef booleanRef4, Ref.BooleanRef booleanRef5, Ref.IntRef intRef3, Ref.ObjectRef objectRef, BlindSpotStageView blindSpotStageView, Ref.BooleanRef booleanRef6, Ref.ObjectRef objectRef2, Ref.ObjectRef objectRef3, Ref.ObjectRef objectRef4, Ref.ObjectRef objectRef5, Activity activity, boolean z2, boolean z3, boolean z4) {
        booleanRef.element = z3;
        booleanRef2.element = z4;
        openModalInternal$updateStageAndMetaFast(textView, z, intRef, intRef2, textView2, booleanRef3, booleanRef4, booleanRef5, intRef3, booleanRef2, booleanRef, objectRef, blindSpotStageView, booleanRef6, objectRef2, objectRef3, objectRef4, objectRef5, activity, z2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit openModalInternal$lambda$65(Ref.BooleanRef booleanRef, Ref.ObjectRef objectRef, Ref.ObjectRef objectRef2, TextView textView, boolean z, Ref.IntRef intRef, Ref.IntRef intRef2, TextView textView2, Ref.BooleanRef booleanRef2, Ref.BooleanRef booleanRef3, Ref.BooleanRef booleanRef4, Ref.IntRef intRef3, Ref.BooleanRef booleanRef5, Ref.BooleanRef booleanRef6, Ref.ObjectRef objectRef3, BlindSpotStageView blindSpotStageView, Ref.ObjectRef objectRef4, Ref.ObjectRef objectRef5, Activity activity, boolean z2, float f, float f2, float f3) {
        openModalInternal$setCurrentCal(booleanRef, objectRef, objectRef2, BlindSpotSideCalibration.copy$default(openModalInternal$currentCal(booleanRef, objectRef, objectRef2), 0, false, 0.0f, 0.0f, f, f2, f3, 15, null));
        openModalInternal$updateStageAndMetaFast(textView, z, intRef, intRef2, textView2, booleanRef2, booleanRef3, booleanRef4, intRef3, booleanRef5, booleanRef6, objectRef3, blindSpotStageView, booleanRef, objectRef, objectRef2, objectRef4, objectRef5, activity, z2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void openModalInternal$lambda$66(Ref.BooleanRef booleanRef, Ref.BooleanRef booleanRef2, TextView textView, TextView textView2, TextView textView3, boolean z, Ref.IntRef intRef, TextView textView4, Ref.BooleanRef booleanRef3, Ref.BooleanRef booleanRef4, Ref.BooleanRef booleanRef5, TextView textView5, Switch r55, Switch r56, LinearLayout linearLayout, TextView textView6, ArrayList arrayList, ArrayList arrayList2, Switch r61, TextView textView7, SeekBar seekBar, TextView textView8, SeekBar seekBar2, TextView textView9, Ref.IntRef intRef2, Ref.IntRef intRef3, TextView textView10, Ref.BooleanRef booleanRef6, Ref.BooleanRef booleanRef7, TextView textView11, Ref.ObjectRef objectRef, BlindSpotStageView blindSpotStageView, Ref.ObjectRef objectRef2, Activity activity, PluginRuntimeHost pluginRuntimeHost, Ref.ObjectRef objectRef3, Ref.ObjectRef objectRef4, Ref.ObjectRef objectRef5, Ref.ObjectRef objectRef6, BlindSpotUiScaler blindSpotUiScaler, boolean z2, boolean z3, View view) {
        if (booleanRef.element) {
            booleanRef.element = false;
            openModalInternal$syncStageAndUi(booleanRef2, textView, booleanRef, textView2, textView3, z, intRef, textView4, booleanRef3, booleanRef4, booleanRef5, textView5, r55, r56, linearLayout, textView6, arrayList, arrayList2, r61, textView7, seekBar, textView8, seekBar2, textView9, intRef2, intRef3, textView10, booleanRef6, booleanRef7, textView11, objectRef, blindSpotStageView, objectRef2, activity, pluginRuntimeHost, objectRef3, objectRef4, objectRef5, objectRef6, blindSpotUiScaler, z2, z3, true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void openModalInternal$lambda$67(Ref.BooleanRef booleanRef, Ref.BooleanRef booleanRef2, TextView textView, TextView textView2, TextView textView3, boolean z, Ref.IntRef intRef, TextView textView4, Ref.BooleanRef booleanRef3, Ref.BooleanRef booleanRef4, Ref.BooleanRef booleanRef5, TextView textView5, Switch r55, Switch r56, LinearLayout linearLayout, TextView textView6, ArrayList arrayList, ArrayList arrayList2, Switch r61, TextView textView7, SeekBar seekBar, TextView textView8, SeekBar seekBar2, TextView textView9, Ref.IntRef intRef2, Ref.IntRef intRef3, TextView textView10, Ref.BooleanRef booleanRef6, Ref.BooleanRef booleanRef7, TextView textView11, Ref.ObjectRef objectRef, BlindSpotStageView blindSpotStageView, Ref.ObjectRef objectRef2, Activity activity, PluginRuntimeHost pluginRuntimeHost, Ref.ObjectRef objectRef3, Ref.ObjectRef objectRef4, Ref.ObjectRef objectRef5, Ref.ObjectRef objectRef6, BlindSpotUiScaler blindSpotUiScaler, boolean z2, boolean z3, View view) {
        if (booleanRef.element) {
            return;
        }
        booleanRef.element = true;
        openModalInternal$syncStageAndUi(booleanRef2, textView, booleanRef, textView2, textView3, z, intRef, textView4, booleanRef3, booleanRef4, booleanRef5, textView5, r55, r56, linearLayout, textView6, arrayList, arrayList2, r61, textView7, seekBar, textView8, seekBar2, textView9, intRef2, intRef3, textView10, booleanRef6, booleanRef7, textView11, objectRef, blindSpotStageView, objectRef2, activity, pluginRuntimeHost, objectRef3, objectRef4, objectRef5, objectRef6, blindSpotUiScaler, z2, z3, true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void openModalInternal$lambda$68(Ref.BooleanRef booleanRef, Ref.BooleanRef booleanRef2, TextView textView, Ref.BooleanRef booleanRef3, TextView textView2, TextView textView3, boolean z, Ref.IntRef intRef, TextView textView4, Ref.BooleanRef booleanRef4, Ref.BooleanRef booleanRef5, TextView textView5, Switch r56, Switch r57, LinearLayout linearLayout, TextView textView6, ArrayList arrayList, ArrayList arrayList2, Switch r62, TextView textView7, SeekBar seekBar, TextView textView8, SeekBar seekBar2, TextView textView9, Ref.IntRef intRef2, Ref.IntRef intRef3, TextView textView10, Ref.BooleanRef booleanRef6, Ref.BooleanRef booleanRef7, TextView textView11, Ref.ObjectRef objectRef, BlindSpotStageView blindSpotStageView, Ref.ObjectRef objectRef2, Activity activity, PluginRuntimeHost pluginRuntimeHost, Ref.ObjectRef objectRef3, Ref.ObjectRef objectRef4, Ref.ObjectRef objectRef5, Ref.ObjectRef objectRef6, BlindSpotUiScaler blindSpotUiScaler, boolean z2, boolean z3, View view) {
        booleanRef.element = true;
        openModalInternal$syncStageAndUi(booleanRef2, textView, booleanRef3, textView2, textView3, z, intRef, textView4, booleanRef, booleanRef4, booleanRef5, textView5, r56, r57, linearLayout, textView6, arrayList, arrayList2, r62, textView7, seekBar, textView8, seekBar2, textView9, intRef2, intRef3, textView10, booleanRef6, booleanRef7, textView11, objectRef, blindSpotStageView, objectRef2, activity, pluginRuntimeHost, objectRef3, objectRef4, objectRef5, objectRef6, blindSpotUiScaler, z2, z3, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void openModalInternal$lambda$69(Ref.BooleanRef booleanRef, Ref.BooleanRef booleanRef2, TextView textView, Ref.BooleanRef booleanRef3, TextView textView2, TextView textView3, boolean z, Ref.IntRef intRef, TextView textView4, Ref.BooleanRef booleanRef4, Ref.BooleanRef booleanRef5, TextView textView5, Switch r56, Switch r57, LinearLayout linearLayout, TextView textView6, ArrayList arrayList, ArrayList arrayList2, Switch r62, TextView textView7, SeekBar seekBar, TextView textView8, SeekBar seekBar2, TextView textView9, Ref.IntRef intRef2, Ref.IntRef intRef3, TextView textView10, Ref.BooleanRef booleanRef6, Ref.BooleanRef booleanRef7, TextView textView11, Ref.ObjectRef objectRef, BlindSpotStageView blindSpotStageView, Ref.ObjectRef objectRef2, Activity activity, PluginRuntimeHost pluginRuntimeHost, Ref.ObjectRef objectRef3, Ref.ObjectRef objectRef4, Ref.ObjectRef objectRef5, Ref.ObjectRef objectRef6, BlindSpotUiScaler blindSpotUiScaler, boolean z2, boolean z3, View view) {
        booleanRef.element = false;
        openModalInternal$syncStageAndUi(booleanRef2, textView, booleanRef3, textView2, textView3, z, intRef, textView4, booleanRef, booleanRef4, booleanRef5, textView5, r56, r57, linearLayout, textView6, arrayList, arrayList2, r62, textView7, seekBar, textView8, seekBar2, textView9, intRef2, intRef3, textView10, booleanRef6, booleanRef7, textView11, objectRef, blindSpotStageView, objectRef2, activity, pluginRuntimeHost, objectRef3, objectRef4, objectRef5, objectRef6, blindSpotUiScaler, z2, z3, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final void openModalInternal$lambda$72(final Ref.BooleanRef booleanRef, final Ref.ObjectRef objectRef, final Ref.ObjectRef objectRef2, final Activity activity, final boolean z, final Ref.ObjectRef objectRef3, final Ref.BooleanRef booleanRef2, final TextView textView, final TextView textView2, final TextView textView3, final Ref.IntRef intRef, final TextView textView4, final Ref.BooleanRef booleanRef3, final Ref.BooleanRef booleanRef4, final Ref.BooleanRef booleanRef5, final TextView textView5, final Switch r64, final Switch r65, final LinearLayout linearLayout, final TextView textView6, final ArrayList arrayList, final ArrayList arrayList2, final Switch r70, final TextView textView7, final SeekBar seekBar, final TextView textView8, final SeekBar seekBar2, final TextView textView9, final Ref.IntRef intRef2, final Ref.IntRef intRef3, final TextView textView10, final Ref.BooleanRef booleanRef6, final Ref.BooleanRef booleanRef7, final TextView textView11, final Ref.ObjectRef objectRef4, final BlindSpotStageView blindSpotStageView, final PluginRuntimeHost pluginRuntimeHost, final Ref.ObjectRef objectRef5, final Ref.ObjectRef objectRef6, final BlindSpotUiScaler blindSpotUiScaler, final boolean z2, final boolean z3, View view) throws NoWhenBranchMatchedException {
        String str;
        String str2 = (String) (booleanRef.element ? objectRef.element : objectRef2.element);
        BlindSpotPickerDialogs blindSpotPickerDialogs = BlindSpotPickerDialogs.INSTANCE;
        if (z) {
            str = booleanRef.element ? "选择右侧补盲摄像头" : "选择左侧补盲摄像头";
        } else {
            str = booleanRef.element ? "Right Blind-Spot Camera" : "Left Blind-Spot Camera";
        }
        blindSpotPickerDialogs.fpPresentLensPicker(activity, str, openModalInternal$currentCamId(booleanRef, objectRef2, objectRef), str2, new Function1() { // from class: com.zcplay.ext.blindspot.BlindSpotCalibrationDialog$$ExternalSyntheticLambda28
            public final Object invoke(Object obj) {
                return BlindSpotCalibrationDialog.openModalInternal$lambda$72$lambda$70(objectRef3, booleanRef, objectRef2, objectRef, booleanRef2, textView, textView2, textView3, z, intRef, textView4, booleanRef3, booleanRef4, booleanRef5, textView5, r64, r65, linearLayout, textView6, arrayList, arrayList2, r70, textView7, seekBar, textView8, seekBar2, textView9, intRef2, intRef3, textView10, booleanRef6, booleanRef7, textView11, objectRef4, blindSpotStageView, activity, pluginRuntimeHost, objectRef5, objectRef6, blindSpotUiScaler, z2, z3, (String) obj);
            }
        }, new Function0() { // from class: com.zcplay.ext.blindspot.BlindSpotCalibrationDialog$$ExternalSyntheticLambda29
            public final Object invoke() {
                return BlindSpotCalibrationDialog.openModalInternal$lambda$72$lambda$71(pluginRuntimeHost, booleanRef2, textView, booleanRef, textView2, textView3, z, intRef, textView4, booleanRef3, booleanRef4, booleanRef5, textView5, r64, r65, linearLayout, textView6, arrayList, arrayList2, r70, textView7, seekBar, textView8, seekBar2, textView9, intRef2, intRef3, textView10, booleanRef6, booleanRef7, textView11, objectRef4, blindSpotStageView, objectRef3, activity, objectRef5, objectRef6, objectRef2, objectRef, blindSpotUiScaler, z2, z3);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit openModalInternal$lambda$72$lambda$70(Ref.ObjectRef objectRef, Ref.BooleanRef booleanRef, Ref.ObjectRef objectRef2, Ref.ObjectRef objectRef3, Ref.BooleanRef booleanRef2, TextView textView, TextView textView2, TextView textView3, boolean z, Ref.IntRef intRef, TextView textView4, Ref.BooleanRef booleanRef3, Ref.BooleanRef booleanRef4, Ref.BooleanRef booleanRef5, TextView textView5, Switch r60, Switch r61, LinearLayout linearLayout, TextView textView6, ArrayList arrayList, ArrayList arrayList2, Switch r66, TextView textView7, SeekBar seekBar, TextView textView8, SeekBar seekBar2, TextView textView9, Ref.IntRef intRef2, Ref.IntRef intRef3, TextView textView10, Ref.BooleanRef booleanRef6, Ref.BooleanRef booleanRef7, TextView textView11, Ref.ObjectRef objectRef4, BlindSpotStageView blindSpotStageView, Activity activity, PluginRuntimeHost pluginRuntimeHost, Ref.ObjectRef objectRef5, Ref.ObjectRef objectRef6, BlindSpotUiScaler blindSpotUiScaler, boolean z2, boolean z3, String str) {
        Intrinsics.checkNotNullParameter(str, "chosen");
        openModalInternal$setCurrentCamId(booleanRef, objectRef2, objectRef3, str);
        objectRef.element = null;
        openModalInternal$syncStageAndUi(booleanRef2, textView, booleanRef, textView2, textView3, z, intRef, textView4, booleanRef3, booleanRef4, booleanRef5, textView5, r60, r61, linearLayout, textView6, arrayList, arrayList2, r66, textView7, seekBar, textView8, seekBar2, textView9, intRef2, intRef3, textView10, booleanRef6, booleanRef7, textView11, objectRef4, blindSpotStageView, objectRef, activity, pluginRuntimeHost, objectRef5, objectRef6, objectRef2, objectRef3, blindSpotUiScaler, z2, z3, true);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit openModalInternal$lambda$72$lambda$71(PluginRuntimeHost pluginRuntimeHost, Ref.BooleanRef booleanRef, TextView textView, Ref.BooleanRef booleanRef2, TextView textView2, TextView textView3, boolean z, Ref.IntRef intRef, TextView textView4, Ref.BooleanRef booleanRef3, Ref.BooleanRef booleanRef4, Ref.BooleanRef booleanRef5, TextView textView5, Switch r56, Switch r57, LinearLayout linearLayout, TextView textView6, ArrayList arrayList, ArrayList arrayList2, Switch r62, TextView textView7, SeekBar seekBar, TextView textView8, SeekBar seekBar2, TextView textView9, Ref.IntRef intRef2, Ref.IntRef intRef3, TextView textView10, Ref.BooleanRef booleanRef6, Ref.BooleanRef booleanRef7, TextView textView11, Ref.ObjectRef objectRef, BlindSpotStageView blindSpotStageView, Ref.ObjectRef objectRef2, Activity activity, Ref.ObjectRef objectRef3, Ref.ObjectRef objectRef4, Ref.ObjectRef objectRef5, Ref.ObjectRef objectRef6, BlindSpotUiScaler blindSpotUiScaler, boolean z2, boolean z3) {
        if (pluginRuntimeHost != null) {
            pluginRuntimeHost.notifySettingsChanged();
        }
        openModalInternal$syncStageAndUi(booleanRef, textView, booleanRef2, textView2, textView3, z, intRef, textView4, booleanRef3, booleanRef4, booleanRef5, textView5, r56, r57, linearLayout, textView6, arrayList, arrayList2, r62, textView7, seekBar, textView8, seekBar2, textView9, intRef2, intRef3, textView10, booleanRef6, booleanRef7, textView11, objectRef, blindSpotStageView, objectRef2, activity, pluginRuntimeHost, objectRef3, objectRef4, objectRef5, objectRef6, blindSpotUiScaler, z2, z3, false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void openModalInternal$lambda$73(Ref.BooleanRef booleanRef, Ref.BooleanRef booleanRef2, TextView textView, Ref.BooleanRef booleanRef3, TextView textView2, TextView textView3, boolean z, Ref.IntRef intRef, TextView textView4, Ref.BooleanRef booleanRef4, Ref.BooleanRef booleanRef5, TextView textView5, Switch r56, Switch r57, LinearLayout linearLayout, TextView textView6, ArrayList arrayList, ArrayList arrayList2, Switch r62, TextView textView7, SeekBar seekBar, TextView textView8, SeekBar seekBar2, TextView textView9, Ref.IntRef intRef2, Ref.IntRef intRef3, TextView textView10, Ref.BooleanRef booleanRef6, Ref.BooleanRef booleanRef7, TextView textView11, Ref.ObjectRef objectRef, BlindSpotStageView blindSpotStageView, Ref.ObjectRef objectRef2, Activity activity, PluginRuntimeHost pluginRuntimeHost, Ref.ObjectRef objectRef3, Ref.ObjectRef objectRef4, Ref.ObjectRef objectRef5, Ref.ObjectRef objectRef6, BlindSpotUiScaler blindSpotUiScaler, boolean z2, boolean z3, CompoundButton compoundButton, boolean z4) {
        Intrinsics.checkNotNullParameter(compoundButton, "<unused var>");
        if (booleanRef.element) {
            return;
        }
        booleanRef2.element = z4;
        openModalInternal$syncStageAndUi(booleanRef, textView, booleanRef3, textView2, textView3, z, intRef, textView4, booleanRef4, booleanRef5, booleanRef2, textView5, r56, r57, linearLayout, textView6, arrayList, arrayList2, r62, textView7, seekBar, textView8, seekBar2, textView9, intRef2, intRef3, textView10, booleanRef6, booleanRef7, textView11, objectRef, blindSpotStageView, objectRef2, activity, pluginRuntimeHost, objectRef3, objectRef4, objectRef5, objectRef6, blindSpotUiScaler, z2, z3, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void openModalInternal$lambda$74(Ref.BooleanRef booleanRef, Ref.BooleanRef booleanRef2, Ref.BooleanRef booleanRef3, TextView textView, Ref.BooleanRef booleanRef4, TextView textView2, TextView textView3, boolean z, Ref.IntRef intRef, TextView textView4, Ref.BooleanRef booleanRef5, TextView textView5, Switch r57, Switch r58, LinearLayout linearLayout, TextView textView6, ArrayList arrayList, ArrayList arrayList2, Switch r63, TextView textView7, SeekBar seekBar, TextView textView8, SeekBar seekBar2, TextView textView9, Ref.IntRef intRef2, Ref.IntRef intRef3, TextView textView10, Ref.BooleanRef booleanRef6, Ref.BooleanRef booleanRef7, TextView textView11, Ref.ObjectRef objectRef, BlindSpotStageView blindSpotStageView, Ref.ObjectRef objectRef2, Activity activity, PluginRuntimeHost pluginRuntimeHost, Ref.ObjectRef objectRef3, Ref.ObjectRef objectRef4, Ref.ObjectRef objectRef5, Ref.ObjectRef objectRef6, BlindSpotUiScaler blindSpotUiScaler, boolean z2, boolean z3, CompoundButton compoundButton, boolean z4) {
        Ref.BooleanRef booleanRef8;
        Intrinsics.checkNotNullParameter(compoundButton, "<unused var>");
        if (booleanRef.element) {
            return;
        }
        booleanRef2.element = z4;
        if (z4) {
            booleanRef8 = booleanRef3;
            booleanRef8.element = true;
        } else {
            booleanRef8 = booleanRef3;
        }
        openModalInternal$syncStageAndUi(booleanRef, textView, booleanRef4, textView2, textView3, z, intRef, textView4, booleanRef8, booleanRef2, booleanRef5, textView5, r57, r58, linearLayout, textView6, arrayList, arrayList2, r63, textView7, seekBar, textView8, seekBar2, textView9, intRef2, intRef3, textView10, booleanRef6, booleanRef7, textView11, objectRef, blindSpotStageView, objectRef2, activity, pluginRuntimeHost, objectRef3, objectRef4, objectRef5, objectRef6, blindSpotUiScaler, z2, z3, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void openModalInternal$lambda$76$lambda$75(Ref.IntRef intRef, int i, Ref.BooleanRef booleanRef, Ref.BooleanRef booleanRef2, Ref.BooleanRef booleanRef3, TextView textView, Ref.BooleanRef booleanRef4, TextView textView2, TextView textView3, boolean z, TextView textView4, Ref.BooleanRef booleanRef5, TextView textView5, Switch r56, Switch r57, LinearLayout linearLayout, TextView textView6, ArrayList arrayList, ArrayList arrayList2, Switch r62, TextView textView7, SeekBar seekBar, TextView textView8, SeekBar seekBar2, TextView textView9, Ref.IntRef intRef2, Ref.IntRef intRef3, TextView textView10, Ref.BooleanRef booleanRef6, Ref.BooleanRef booleanRef7, TextView textView11, Ref.ObjectRef objectRef, BlindSpotStageView blindSpotStageView, Ref.ObjectRef objectRef2, Activity activity, PluginRuntimeHost pluginRuntimeHost, Ref.ObjectRef objectRef3, Ref.ObjectRef objectRef4, Ref.ObjectRef objectRef5, Ref.ObjectRef objectRef6, BlindSpotUiScaler blindSpotUiScaler, boolean z2, boolean z3, View view) {
        Ref.BooleanRef booleanRef8;
        intRef.element = i;
        if (booleanRef.element) {
            booleanRef8 = booleanRef2;
            booleanRef8.element = true;
        } else {
            booleanRef8 = booleanRef2;
        }
        openModalInternal$syncStageAndUi(booleanRef3, textView, booleanRef4, textView2, textView3, z, intRef, textView4, booleanRef8, booleanRef, booleanRef5, textView5, r56, r57, linearLayout, textView6, arrayList, arrayList2, r62, textView7, seekBar, textView8, seekBar2, textView9, intRef2, intRef3, textView10, booleanRef6, booleanRef7, textView11, objectRef, blindSpotStageView, objectRef2, activity, pluginRuntimeHost, objectRef3, objectRef4, objectRef5, objectRef6, blindSpotUiScaler, z2, z3, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void openModalInternal$lambda$78$lambda$77(int i, Ref.BooleanRef booleanRef, Ref.ObjectRef objectRef, Ref.ObjectRef objectRef2, Ref.BooleanRef booleanRef2, TextView textView, TextView textView2, TextView textView3, boolean z, Ref.IntRef intRef, TextView textView4, Ref.BooleanRef booleanRef3, Ref.BooleanRef booleanRef4, Ref.BooleanRef booleanRef5, TextView textView5, Switch r59, Switch r60, LinearLayout linearLayout, TextView textView6, ArrayList arrayList, ArrayList arrayList2, Switch r65, TextView textView7, SeekBar seekBar, TextView textView8, SeekBar seekBar2, TextView textView9, Ref.IntRef intRef2, Ref.IntRef intRef3, TextView textView10, Ref.BooleanRef booleanRef6, Ref.BooleanRef booleanRef7, TextView textView11, Ref.ObjectRef objectRef3, BlindSpotStageView blindSpotStageView, Ref.ObjectRef objectRef4, Activity activity, PluginRuntimeHost pluginRuntimeHost, Ref.ObjectRef objectRef5, Ref.ObjectRef objectRef6, BlindSpotUiScaler blindSpotUiScaler, boolean z2, boolean z3, View view) {
        openModalInternal$setCurrentCal(booleanRef, objectRef, objectRef2, BlindSpotSideCalibration.copy$default(openModalInternal$currentCal(booleanRef, objectRef, objectRef2), i, false, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 126, null));
        openModalInternal$syncStageAndUi(booleanRef2, textView, booleanRef, textView2, textView3, z, intRef, textView4, booleanRef3, booleanRef4, booleanRef5, textView5, r59, r60, linearLayout, textView6, arrayList, arrayList2, r65, textView7, seekBar, textView8, seekBar2, textView9, intRef2, intRef3, textView10, booleanRef6, booleanRef7, textView11, objectRef3, blindSpotStageView, objectRef4, activity, pluginRuntimeHost, objectRef, objectRef2, objectRef5, objectRef6, blindSpotUiScaler, z2, z3, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void openModalInternal$lambda$79(Ref.BooleanRef booleanRef, Ref.BooleanRef booleanRef2, Ref.ObjectRef objectRef, Ref.ObjectRef objectRef2, TextView textView, TextView textView2, TextView textView3, boolean z, Ref.IntRef intRef, TextView textView4, Ref.BooleanRef booleanRef3, Ref.BooleanRef booleanRef4, Ref.BooleanRef booleanRef5, TextView textView5, Switch r58, Switch r59, LinearLayout linearLayout, TextView textView6, ArrayList arrayList, ArrayList arrayList2, Switch r64, TextView textView7, SeekBar seekBar, TextView textView8, SeekBar seekBar2, TextView textView9, Ref.IntRef intRef2, Ref.IntRef intRef3, TextView textView10, Ref.BooleanRef booleanRef6, Ref.BooleanRef booleanRef7, TextView textView11, Ref.ObjectRef objectRef3, BlindSpotStageView blindSpotStageView, Ref.ObjectRef objectRef4, Activity activity, PluginRuntimeHost pluginRuntimeHost, Ref.ObjectRef objectRef5, Ref.ObjectRef objectRef6, BlindSpotUiScaler blindSpotUiScaler, boolean z2, boolean z3, CompoundButton compoundButton, boolean z4) {
        Intrinsics.checkNotNullParameter(compoundButton, "<unused var>");
        if (booleanRef.element) {
            return;
        }
        openModalInternal$setCurrentCal(booleanRef2, objectRef, objectRef2, BlindSpotSideCalibration.copy$default(openModalInternal$currentCal(booleanRef2, objectRef, objectRef2), 0, z4, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 125, null));
        openModalInternal$syncStageAndUi(booleanRef, textView, booleanRef2, textView2, textView3, z, intRef, textView4, booleanRef3, booleanRef4, booleanRef5, textView5, r58, r59, linearLayout, textView6, arrayList, arrayList2, r64, textView7, seekBar, textView8, seekBar2, textView9, intRef2, intRef3, textView10, booleanRef6, booleanRef7, textView11, objectRef3, blindSpotStageView, objectRef4, activity, pluginRuntimeHost, objectRef, objectRef2, objectRef5, objectRef6, blindSpotUiScaler, z2, z3, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void openModalInternal$lambda$80(Ref.BooleanRef booleanRef, Ref.ObjectRef objectRef, Ref.ObjectRef objectRef2, Ref.BooleanRef booleanRef2, TextView textView, TextView textView2, TextView textView3, boolean z, Ref.IntRef intRef, TextView textView4, Ref.BooleanRef booleanRef3, Ref.BooleanRef booleanRef4, Ref.BooleanRef booleanRef5, TextView textView5, Switch r57, Switch r58, LinearLayout linearLayout, TextView textView6, ArrayList arrayList, ArrayList arrayList2, Switch r63, TextView textView7, SeekBar seekBar, TextView textView8, SeekBar seekBar2, TextView textView9, Ref.IntRef intRef2, Ref.IntRef intRef3, TextView textView10, Ref.BooleanRef booleanRef6, Ref.BooleanRef booleanRef7, TextView textView11, Ref.ObjectRef objectRef3, BlindSpotStageView blindSpotStageView, Ref.ObjectRef objectRef4, Activity activity, PluginRuntimeHost pluginRuntimeHost, Ref.ObjectRef objectRef5, Ref.ObjectRef objectRef6, BlindSpotUiScaler blindSpotUiScaler, boolean z2, boolean z3, View view) {
        openModalInternal$setCurrentCal(booleanRef, objectRef, objectRef2, BlindSpotPrefs.INSTANCE.fpBaseSideCalibration(booleanRef.element));
        openModalInternal$syncStageAndUi(booleanRef2, textView, booleanRef, textView2, textView3, z, intRef, textView4, booleanRef3, booleanRef4, booleanRef5, textView5, r57, r58, linearLayout, textView6, arrayList, arrayList2, r63, textView7, seekBar, textView8, seekBar2, textView9, intRef2, intRef3, textView10, booleanRef6, booleanRef7, textView11, objectRef3, blindSpotStageView, objectRef4, activity, pluginRuntimeHost, objectRef, objectRef2, objectRef5, objectRef6, blindSpotUiScaler, z2, z3, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void openModalInternal$lambda$84(Activity activity, Ref.ObjectRef objectRef, Ref.ObjectRef objectRef2, Ref.BooleanRef booleanRef, Ref.BooleanRef booleanRef2, Ref.IntRef intRef, Ref.ObjectRef objectRef3, Ref.ObjectRef objectRef4, PluginRuntimeHost pluginRuntimeHost, Dialog dialog, View view) {
        Activity activity2 = activity;
        BlindSpotPrefs.INSTANCE.fpStoreLhLensUid(activity2, (String) objectRef.element);
        BlindSpotPrefs.INSTANCE.fpStoreRhLensUid(activity2, (String) objectRef2.element);
        BlindSpotPrefs.INSTANCE.fpStoreFisheyeDewarp(activity2, booleanRef.element);
        BlindSpotPrefs.INSTANCE.fpStoreLowVelPip(activity2, booleanRef2.element);
        BlindSpotPrefs.INSTANCE.fpStorePipMaxVelKmh(activity2, intRef.element);
        BlindSpotPrefs.INSTANCE.fpStoreSideCalibration(activity2, false, (BlindSpotSideCalibration) objectRef3.element);
        BlindSpotPrefs.INSTANCE.fpStoreSideCalibration(activity2, true, (BlindSpotSideCalibration) objectRef4.element);
        if (pluginRuntimeHost != null) {
            pluginRuntimeHost.notifySettingsChanged();
        }
        dialog.dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void openModalInternal$lambda$87(BlindSpotStageView blindSpotStageView, Ref.ObjectRef objectRef, Dialog dialog, DialogInterface dialogInterface) {
        BlindSpotStageView.setPipCalibrationInteraction$default(blindSpotStageView, false, null, null, 6, null);
        BlindSpotCameraController blindSpotCameraController = (BlindSpotCameraController) objectRef.element;
        objectRef.element = null;
        if (currentDialog == dialog) {
            currentDialog = null;
        }
        if (blindSpotCameraController != null) {
            final Handler handler = new Handler(Looper.getMainLooper());
            final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
            final Runnable runnable = new Runnable() { // from class: com.zcplay.ext.blindspot.BlindSpotCalibrationDialog$$ExternalSyntheticLambda30
                @Override // java.lang.Runnable
                public final void run() {
                    BlindSpotCalibrationDialog.openModalInternal$lambda$87$lambda$85(booleanRef);
                }
            };
            handler.postDelayed(runnable, 450L);
            blindSpotCameraController.release(new Function0() { // from class: com.zcplay.ext.blindspot.BlindSpotCalibrationDialog$$ExternalSyntheticLambda31
                public final Object invoke() {
                    return BlindSpotCalibrationDialog.openModalInternal$lambda$87$lambda$86(handler, runnable);
                }
            });
            return;
        }
        BlindSpotController.INSTANCE.fpContinueAfterCalibration();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void openModalInternal$lambda$87$lambda$85(Ref.BooleanRef booleanRef) {
        if (booleanRef.element) {
            return;
        }
        booleanRef.element = true;
        BlindSpotController.INSTANCE.fpContinueAfterCalibration();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit openModalInternal$lambda$87$lambda$86(Handler handler, Runnable runnable) {
        handler.removeCallbacks(runnable);
        runnable.run();
        return Unit.INSTANCE;
    }
}
