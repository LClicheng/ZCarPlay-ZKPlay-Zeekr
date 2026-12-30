package com.zcplay.ext.blindspot;

import android.R;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.Typeface;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.Display;
import android.view.View;
import android.view.Window;
import android.widget.LinearLayout;
import android.widget.SeekBar;
import android.widget.TextView;
import android.widget.Toast;
import com.zcplay.plugin.sdk.PluginRuntimeHost;
import java.text.NumberFormat;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.math.MathKt;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: BlindSpotHudCalibrationDialog.kt */
@Metadata(d1 = {"\u0000À\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\t\b\u0000\u0018\u00002\u00020\u0001BE\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u000e0\r¢\u0006\u0004\b\u000f\u0010\u0010J\u0018\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0019\u001a\u00020\u0017H\u0002J\u0010\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\u001fH\u0002J\"\u0010M\u001a\u00020N2\u0006\u0010O\u001a\u00020\u001f2\u0006\u0010P\u001a\u00020\u001f2\b\b\u0002\u0010Q\u001a\u00020\u001fH\u0002J\u0012\u0010R\u001a\u00020S2\b\b\u0002\u0010T\u001a\u00020\u000bH\u0002J,\u0010U\u001a\u0002062\u0006\u0010V\u001a\u00020\u00172\u0006\u0010W\u001a\u00020\u001f2\b\b\u0002\u0010X\u001a\u00020\u001f2\b\b\u0002\u0010Y\u001a\u00020\u000bH\u0002J*\u0010Z\u001a\u0002062\u0006\u0010[\u001a\u00020\u00172\b\b\u0002\u0010W\u001a\u00020\u001f2\u000e\b\u0002\u0010\\\u001a\b\u0012\u0004\u0012\u00020\u000e0]H\u0002J2\u0010^\u001a\u00020\u000e*\u00020S2\u0006\u0010_\u001a\u00020`2\b\b\u0002\u0010a\u001a\u00020\u001d2\b\b\u0002\u0010b\u001a\u00020\u001f2\b\b\u0002\u0010c\u001a\u00020\u001fH\u0002J0\u0010d\u001a\u00020\u000e*\u00020S2\u0006\u0010_\u001a\u00020`2\u0006\u0010e\u001a\u00020\u001f2\b\b\u0002\u0010b\u001a\u00020\u001f2\b\b\u0002\u0010a\u001a\u00020\u001dH\u0002J\u0018\u0010f\u001a\u00020\u000e2\u0006\u0010_\u001a\u0002062\u0006\u0010g\u001a\u00020\u000bH\u0002J\u0010\u0010h\u001a\u00020\u000e2\u0006\u0010i\u001a\u00020+H\u0002J\b\u0010j\u001a\u00020\u0017H\u0002J\b\u0010k\u001a\u00020lH\u0002J\u0006\u0010m\u001a\u00020\u000eJ\u0014\u0010n\u001a\u00020\u000e2\n\b\u0002\u0010o\u001a\u0004\u0018\u00010\u0017H\u0002J\b\u0010p\u001a\u00020\u000eH\u0002J\b\u0010q\u001a\u00020\u000eH\u0002J\b\u0010r\u001a\u00020\u000eH\u0014J\u0006\u0010s\u001a\u00020\u000eJ\b\u0010t\u001a\u00020\u000eH\u0002R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u000e0\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u001bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u001dX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\u001fX\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020\u001fX\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020\u001fX\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020\u001fX\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010%\u001a\u00020\u001fX\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010&\u001a\u00020\u001fX\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010'\u001a\u00020(X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010)\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010*\u001a\u00020+X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010,\u001a\u00020+X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010-\u001a\u00020+8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b.\u0010/R\u000e\u00100\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00101\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00102\u001a\u000203X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u00104\u001a\b\u0012\u0004\u0012\u00020605X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u00107\u001a\n 9*\u0004\u0018\u00010808X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010:\u001a\u0004\u0018\u00010;X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010<\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010=\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010>\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010?\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010@\u001a\u00020\u001fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010A\u001a\u00020\u001fX\u0082\u000e¢\u0006\u0002\n\u0000R&\u0010B\u001a\r\u0012\t\u0012\u00070D¢\u0006\u0002\bE0C8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bH\u0010I\u001a\u0004\bF\u0010GR\u000e\u0010J\u001a\u00020KX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010L\u001a\u00020KX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006u"}, d2 = {"Lcom/zcplay/ext/blindspot/BlindSpotHudCalibrationDialog;", "Landroid/app/Dialog;", "activity", "Landroid/app/Activity;", "target", "Landroid/view/Display;", "plane", "Lcom/zcplay/ext/blindspot/BlindSpotHudPlane;", "host", "Lcom/zcplay/plugin/sdk/PluginRuntimeHost;", "canOverlay", "", "finished", "Lkotlin/Function1;", "", "<init>", "(Landroid/app/Activity;Landroid/view/Display;Lcom/zcplay/ext/blindspot/BlindSpotHudPlane;Lcom/zcplay/plugin/sdk/PluginRuntimeHost;ZLkotlin/jvm/functions/Function1;)V", "getActivity", "()Landroid/app/Activity;", "getTarget", "()Landroid/view/Display;", "zh", "text", "", "cn", "en", "handler", "Landroid/os/Handler;", "density", "", "dp", "", "n", "accent", "dark", "button", "muted", "darkText", "active", "tone", "Lcom/zcplay/ext/blindspot/HudTone;", "left", "leftFrame", "Lcom/zcplay/ext/blindspot/BlindSpotViewportRect;", "rightFrame", "frame", "getFrame", "()Lcom/zcplay/ext/blindspot/BlindSpotViewportRect;", "dewarp", "pip", "canvas", "Lcom/zcplay/ext/blindspot/BlindSpotHudEditorView;", "values", "", "Landroid/widget/TextView;", "pixels", "Ljava/text/NumberFormat;", "kotlin.jvm.PlatformType", "projection", "Lcom/zcplay/ext/blindspot/BlindSpotController$BlindSpotPresentation;", "closing", "completed", "live", "copying", "generation", "bufferIndex", "buffers", "", "Landroid/graphics/Bitmap;", "Lkotlin/jvm/internal/EnhancedNullability;", "getBuffers", "()Ljava/util/List;", "buffers$delegate", "Lkotlin/Lazy;", "poll", "Ljava/lang/Runnable;", "complete", "shape", "Landroid/graphics/drawable/GradientDrawable;", "fill", "radius", "stroke", "row", "Landroid/widget/LinearLayout;", "vertical", "label", "value", "size", "color", "bold", "action", "name", "click", "Lkotlin/Function0;", "slot", "view", "Landroid/view/View;", "weight", "gap", "height", "line", "h", "mark", "checked", "update", "next", "cameraId", "spec", "Lcom/zcplay/ext/blindspot/BlindSpotRenderSpec;", "startProjection", "waiting", "message", "scheduleSample", "sample", "onStop", "closeEditor", "releaseProjection", BlindSpotExtensionPlugin.MODULE_ID}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class BlindSpotHudCalibrationDialog extends Dialog {
    private final int accent;
    private final int active;
    private final Activity activity;
    private int bufferIndex;

    /* JADX INFO: renamed from: buffers$delegate, reason: from kotlin metadata */
    private final Lazy buffers;
    private final int button;
    private final boolean canOverlay;
    private final BlindSpotHudEditorView canvas;
    private boolean closing;
    private final Runnable complete;
    private boolean completed;
    private boolean copying;
    private final int dark;
    private final int darkText;
    private final float density;
    private final boolean dewarp;
    private final Function1<BlindSpotHudCalibrationDialog, Unit> finished;
    private int generation;
    private final Handler handler;
    private final PluginRuntimeHost host;
    private boolean left;
    private BlindSpotViewportRect leftFrame;
    private boolean live;
    private final int muted;
    private boolean pip;
    private final NumberFormat pixels;
    private final BlindSpotHudPlane plane;
    private final Runnable poll;
    private BlindSpotController.BlindSpotPresentation projection;
    private BlindSpotViewportRect rightFrame;
    private final Display target;
    private HudTone tone;
    private final List<TextView> values;
    private final boolean zh;

    public final Activity getActivity() {
        return this.activity;
    }

    public final Display getTarget() {
        return this.target;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v0 */
    /* JADX WARN: Type inference failed for: r10v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r10v4 */
    public BlindSpotHudCalibrationDialog(Activity activity, Display display, BlindSpotHudPlane blindSpotHudPlane, PluginRuntimeHost pluginRuntimeHost, boolean z, Function1<? super BlindSpotHudCalibrationDialog, Unit> function1) {
        int i;
        final BlindSpotHudCalibrationDialog blindSpotHudCalibrationDialog;
        boolean z2;
        boolean z3;
        final BlindSpotHudCalibrationDialog blindSpotHudCalibrationDialog2;
        LinearLayout linearLayout;
        super(activity);
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(display, "target");
        Intrinsics.checkNotNullParameter(blindSpotHudPlane, "plane");
        Intrinsics.checkNotNullParameter(function1, "finished");
        this.activity = activity;
        this.target = display;
        this.plane = blindSpotHudPlane;
        this.host = pluginRuntimeHost;
        this.canOverlay = z;
        this.finished = function1;
        this.zh = BlindSpotLanguageKt.fpSideZoneChinese(activity);
        this.handler = new Handler(Looper.getMainLooper());
        this.density = activity.getResources().getDisplayMetrics().density;
        this.accent = -16504;
        this.dark = -15394270;
        this.button = -14011585;
        this.muted = -5062447;
        this.darkText = -12770801;
        this.active = -15986150;
        this.tone = BlindSpotPrefs.INSTANCE.hudTone(activity);
        ?? r10 = 1;
        this.leftFrame = BlindSpotPrefs.INSTANCE.fpPullHudSlice(activity, blindSpotHudPlane, true);
        boolean z4 = false;
        this.rightFrame = BlindSpotPrefs.INSTANCE.fpPullHudSlice(activity, blindSpotHudPlane, false);
        boolean zFpPullFisheyeDewarp = BlindSpotPrefs.INSTANCE.fpPullFisheyeDewarp(activity);
        this.dewarp = zFpPullFisheyeDewarp;
        this.pip = zFpPullFisheyeDewarp && BlindSpotPrefs.INSTANCE.fpPullLowVelPip(activity);
        BlindSpotHudEditorView blindSpotHudEditorView = new BlindSpotHudEditorView(activity, blindSpotHudPlane, new BlindSpotHudCalibrationDialog$canvas$1(this));
        this.canvas = blindSpotHudEditorView;
        this.values = new ArrayList();
        NumberFormat integerInstance = NumberFormat.getIntegerInstance(Locale.US);
        integerInstance.setGroupingUsed(false);
        this.pixels = integerInstance;
        this.buffers = LazyKt.lazy(new Function0() { // from class: com.zcplay.ext.blindspot.BlindSpotHudCalibrationDialog$$ExternalSyntheticLambda0
            public final Object invoke() {
                return BlindSpotHudCalibrationDialog.buffers_delegate$lambda$2();
            }
        });
        this.poll = new Runnable() { // from class: com.zcplay.ext.blindspot.BlindSpotHudCalibrationDialog$$ExternalSyntheticLambda3
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.sample();
            }
        };
        this.complete = new Runnable() { // from class: com.zcplay.ext.blindspot.BlindSpotHudCalibrationDialog$$ExternalSyntheticLambda4
            @Override // java.lang.Runnable
            public final void run() {
                BlindSpotHudCalibrationDialog.complete$lambda$4(this.f$0);
            }
        };
        requestWindowFeature(1);
        setCanceledOnTouchOutside(false);
        View decorView = activity.getWindow().getDecorView();
        Intrinsics.checkNotNullExpressionValue(decorView, "getDecorView(...)");
        Integer numValueOf = Integer.valueOf(decorView.getWidth());
        Object obj = null;
        numValueOf = numValueOf.intValue() <= 0 ? null : numValueOf;
        int iIntValue = numValueOf != null ? numValueOf.intValue() : activity.getResources().getDisplayMetrics().widthPixels;
        Integer numValueOf2 = Integer.valueOf(decorView.getHeight());
        numValueOf2 = numValueOf2.intValue() <= 0 ? null : numValueOf2;
        int iIntValue2 = numValueOf2 != null ? numValueOf2.intValue() : activity.getResources().getDisplayMetrics().heightPixels;
        boolean z5 = iIntValue >= dp(680);
        boolean z6 = iIntValue2 < dp(510) || (!z5 && iIntValue2 < dp(610));
        int i2 = (z6 || !z5) ? 10 : 20;
        int i3 = z6 ? 6 : 13;
        int i4 = z6 ? 40 : 48;
        LinearLayout linearLayoutRow = row(true);
        linearLayoutRow.setPadding(dp(i2), dp(i2), dp(i2), dp(i2));
        linearLayoutRow.setBackground(shape$default(this, -15394270, 20, 0, 4, null));
        LinearLayout linearLayoutRow$default = row$default(this, false, 1, null);
        TextView textViewLabel$default = label$default(this, text("HUD 补盲调校", "HUD Calibration"), z5 ? 22 : 18, 0, true, 4, null);
        textViewLabel$default.setGravity(8388627);
        LinearLayout linearLayoutRow$default2 = row$default(this, false, 1, null);
        final TextView textViewAction$default = action$default(this, text("画中画", "PiP"), 14, null, 4, null);
        final TextView textViewAction$default2 = action$default(this, text("辅助线", "Guides"), 14, null, 4, null);
        textViewAction$default.setOnClickListener(new View.OnClickListener() { // from class: com.zcplay.ext.blindspot.BlindSpotHudCalibrationDialog$$ExternalSyntheticLambda5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                BlindSpotHudCalibrationDialog._init_$lambda$18(this.f$0, textViewAction$default, view);
            }
        });
        textViewAction$default2.setOnClickListener(new View.OnClickListener() { // from class: com.zcplay.ext.blindspot.BlindSpotHudCalibrationDialog$$ExternalSyntheticLambda6
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                BlindSpotHudCalibrationDialog._init_$lambda$19(this.f$0, textViewAction$default2, view);
            }
        });
        _init_$toggle(this, textViewAction$default, this.pip);
        _init_$toggle(this, textViewAction$default2, blindSpotHudEditorView.getGuides());
        if (zFpPullFisheyeDewarp) {
            slot$default(this, linearLayoutRow$default2, textViewAction$default, 0.0f, 0, 0, 14, null);
        }
        slot$default(this, linearLayoutRow$default2, textViewAction$default2, 0.0f, 6, 0, 10, null);
        LinearLayout linearLayoutRow$default3 = row$default(this, false, 1, null);
        linearLayoutRow$default3.setPadding(dp(3), dp(3), dp(3), dp(3));
        linearLayoutRow$default3.setBackground(shape(-15986150, 12, 0));
        final TextView textViewAction$default3 = action$default(this, text("←  左侧", "←  Left"), 0, null, 6, null);
        final TextView textViewAction$default4 = action$default(this, text("右侧  →", "Right  →"), 0, null, 6, null);
        textViewAction$default3.setOnClickListener(new View.OnClickListener() { // from class: com.zcplay.ext.blindspot.BlindSpotHudCalibrationDialog$$ExternalSyntheticLambda7
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                BlindSpotHudCalibrationDialog._init_$selectSide(this.f$0, textViewAction$default3, textViewAction$default4, true);
            }
        });
        textViewAction$default4.setOnClickListener(new View.OnClickListener() { // from class: com.zcplay.ext.blindspot.BlindSpotHudCalibrationDialog$$ExternalSyntheticLambda8
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                BlindSpotHudCalibrationDialog._init_$selectSide(this.f$0, textViewAction$default3, textViewAction$default4, false);
            }
        });
        mark(textViewAction$default3, false);
        mark(textViewAction$default4, true);
        slot$default(this, linearLayoutRow$default3, textViewAction$default3, 0.0f, 0, 0, 14, null);
        slot$default(this, linearLayoutRow$default3, textViewAction$default4, 0.0f, 0, 0, 14, null);
        slot$default(this, linearLayoutRow$default, textViewLabel$default, 1.12f, 0, 0, 12, null);
        if (z5) {
            slot$default(this, linearLayoutRow$default, linearLayoutRow$default3, 1.0f, 8, 0, 8, null);
        }
        slot$default(this, linearLayoutRow$default, linearLayoutRow$default2, 0.94f, 10, 0, 8, null);
        line$default(this, linearLayoutRow, linearLayoutRow$default, i4, 0, 0.0f, 12, null);
        if (z5) {
            i = i3;
        } else {
            i = i3;
            line$default(this, linearLayoutRow, linearLayoutRow$default3, i4, i, 0.0f, 8, null);
        }
        int i5 = i4;
        blindSpotHudEditorView.setBackground(shape$default(this, -15919326, 14, 0, 4, null));
        blindSpotHudEditorView.setClipToOutline(true);
        int i6 = i;
        line(linearLayoutRow, blindSpotHudEditorView, 0, i6, 1.0f);
        BlindSpotHudCalibrationDialog blindSpotHudCalibrationDialog3 = this;
        LinearLayout linearLayoutRow$default4 = row$default(blindSpotHudCalibrationDialog3, false, 1, null);
        List listListOf = CollectionsKt.listOf(new String[]{blindSpotHudCalibrationDialog3.text("宽度", "Width"), blindSpotHudCalibrationDialog3.text("高度", "Height"), blindSpotHudCalibrationDialog3.text("水平位置", "Horizontal"), blindSpotHudCalibrationDialog3.text("垂直位置", "Vertical")});
        char c = 2;
        List listListOf2 = CollectionsKt.listOf(new Pair[]{TuplesKt.to("−", "+"), TuplesKt.to("−", "+"), TuplesKt.to("←", "→"), TuplesKt.to("↑", "↓")});
        boolean z7 = iIntValue < blindSpotHudCalibrationDialog3.dp(610) && iIntValue2 >= blindSpotHudCalibrationDialog3.dp(460);
        LinearLayout linearLayoutRow$default5 = row$default(blindSpotHudCalibrationDialog3, false, 1, null);
        BlindSpotHudCalibrationDialog blindSpotHudCalibrationDialog4 = blindSpotHudCalibrationDialog3;
        for (HudField hudField : HudField.getEntries()) {
            int iOrdinal = hudField.ordinal();
            LinearLayout linearLayoutRow2 = blindSpotHudCalibrationDialog4.row(r10);
            LinearLayout linearLayoutRow$default6 = row$default(blindSpotHudCalibrationDialog4, z4, r10, obj);
            BlindSpotHudCalibrationDialog blindSpotHudCalibrationDialog5 = blindSpotHudCalibrationDialog4;
            linearLayoutRow$default6.setBackground(shape$default(blindSpotHudCalibrationDialog5, blindSpotHudCalibrationDialog4.active, 11, 0, 4, null));
            String str = (String) listListOf.get(iOrdinal);
            List list = listListOf2;
            TextView textViewLabel$default2 = label$default(this, str, 14, blindSpotHudCalibrationDialog5.muted, false, 8, null);
            textViewLabel$default2.setGravity(8388627);
            List list2 = listListOf;
            int i7 = i5;
            boolean z8 = z5;
            line$default(this, linearLayoutRow2, textViewLabel$default2, z6 ? 17 : 22, 0, 0.0f, 12, null);
            TextView textViewLabel$default3 = label$default(this, "", 19, 0, true, 4, null);
            this.values.add(textViewLabel$default3);
            slot$default(this, linearLayoutRow$default6, _init_$nudge(this, hudField, str, (String) ((Pair) list.get(iOrdinal)).getFirst(), -5), 0.0f, 0, 0, 14, null);
            slot$default(this, linearLayoutRow$default6, textViewLabel$default3, 1.74f, 0, 0, 12, null);
            slot$default(this, linearLayoutRow$default6, _init_$nudge(this, hudField, str, (String) ((Pair) list.get(iOrdinal)).getSecond(), 5), 0.0f, 0, 0, 14, null);
            line$default(this, linearLayoutRow2, linearLayoutRow$default6, i7, 3, 0.0f, 8, null);
            LinearLayout linearLayout2 = (!z7 || iOrdinal < 2) ? linearLayoutRow$default4 : linearLayoutRow$default5;
            BlindSpotHudCalibrationDialog blindSpotHudCalibrationDialog6 = this;
            slot$default(blindSpotHudCalibrationDialog6, linearLayout2, linearLayoutRow2, 0.0f, linearLayout2.getChildCount() == 0 ? 0 : z8 ? 16 : 6, 0, 10, null);
            z5 = z8;
            c = 2;
            listListOf2 = list;
            i5 = i7;
            listListOf = list2;
            r10 = 1;
            z4 = false;
            obj = null;
            blindSpotHudCalibrationDialog4 = blindSpotHudCalibrationDialog6;
        }
        int i8 = i5;
        boolean z9 = z5;
        line$default(this, linearLayoutRow, linearLayoutRow$default4, i8 + (z6 ? 20 : 25), i6, 0.0f, 8, null);
        if (z7) {
            blindSpotHudCalibrationDialog = this;
            line$default(blindSpotHudCalibrationDialog, linearLayoutRow, linearLayoutRow$default5, i8 + (z6 ? 20 : 25), i6, 0.0f, 8, null);
        } else {
            blindSpotHudCalibrationDialog = this;
        }
        LinearLayout linearLayoutRow$default7 = row$default(blindSpotHudCalibrationDialog, false, 1, null);
        if (iIntValue < blindSpotHudCalibrationDialog.dp(565)) {
            z2 = true;
            z3 = false;
        } else {
            z2 = false;
            z3 = false;
        }
        LinearLayout linearLayoutRow$default8 = row$default(blindSpotHudCalibrationDialog, z3, 1, null);
        boolean z10 = z2;
        _init_$slider(blindSpotHudCalibrationDialog, z10, linearLayoutRow$default7, linearLayoutRow$default8, z9, blindSpotHudCalibrationDialog.text("对比度", "Contrast"), 50, 150, blindSpotHudCalibrationDialog.tone.fpFetchContrast(), new Function1() { // from class: com.zcplay.ext.blindspot.BlindSpotHudCalibrationDialog$$ExternalSyntheticLambda9
            public final Object invoke(Object obj2) {
                return BlindSpotHudCalibrationDialog._init_$lambda$29(this.f$0, ((Integer) obj2).intValue());
            }
        });
        _init_$slider(blindSpotHudCalibrationDialog, z10, linearLayoutRow$default7, linearLayoutRow$default8, z9, blindSpotHudCalibrationDialog.text("饱和度", "Saturation"), 0, 200, blindSpotHudCalibrationDialog.tone.fpFetchSaturation(), new Function1() { // from class: com.zcplay.ext.blindspot.BlindSpotHudCalibrationDialog$$ExternalSyntheticLambda10
            public final Object invoke(Object obj2) {
                return BlindSpotHudCalibrationDialog._init_$lambda$30(this.f$0, ((Integer) obj2).intValue());
            }
        });
        line$default(this, linearLayoutRow, linearLayoutRow$default7, i8, i6, 0.0f, 8, null);
        if (z10) {
            blindSpotHudCalibrationDialog2 = this;
            line$default(blindSpotHudCalibrationDialog2, linearLayoutRow, linearLayoutRow$default8, i8, 4, 0.0f, 8, null);
        } else {
            blindSpotHudCalibrationDialog2 = this;
        }
        LinearLayout linearLayoutRow$default9 = row$default(blindSpotHudCalibrationDialog2, false, 1, null);
        TextView textViewAction = blindSpotHudCalibrationDialog2.action(blindSpotHudCalibrationDialog2.text("↺  恢复本侧默认", "Reset side"), 14, new Function0() { // from class: com.zcplay.ext.blindspot.BlindSpotHudCalibrationDialog$$ExternalSyntheticLambda11
            public final Object invoke() {
                return BlindSpotHudCalibrationDialog._init_$lambda$31(this.f$0);
            }
        });
        textViewAction.setBackground(null);
        textViewAction.setGravity(8388627);
        textViewAction.setTextColor(blindSpotHudCalibrationDialog2.muted);
        Unit unit = Unit.INSTANCE;
        slot$default(blindSpotHudCalibrationDialog2, linearLayoutRow$default9, textViewAction, 1.45f, 0, 0, 12, null);
        if (z9) {
            TextView textViewLabel$default4 = label$default(blindSpotHudCalibrationDialog2, blindSpotHudCalibrationDialog2.text("拖动中间移动，拖动边角调大小", "Drag to move · Drag edges to resize"), 13, blindSpotHudCalibrationDialog2.muted, false, 8, null);
            linearLayout = linearLayoutRow$default9;
            blindSpotHudCalibrationDialog2 = this;
            slot$default(blindSpotHudCalibrationDialog2, linearLayout, textViewLabel$default4, 2.5f, 0, 0, 12, null);
        } else {
            linearLayout = linearLayoutRow$default9;
        }
        slot$default(this, linearLayout, action$default(blindSpotHudCalibrationDialog2, blindSpotHudCalibrationDialog2.text("取消", "Cancel"), 0, new Function0() { // from class: com.zcplay.ext.blindspot.BlindSpotHudCalibrationDialog$$ExternalSyntheticLambda1
            public final Object invoke() {
                return BlindSpotHudCalibrationDialog._init_$lambda$33(this.f$0);
            }
        }, 2, null), 1.0f, 10, 0, 8, null);
        TextView textViewAction$default5 = action$default(this, text("保存", "Save"), 0, new Function0() { // from class: com.zcplay.ext.blindspot.BlindSpotHudCalibrationDialog$$ExternalSyntheticLambda2
            public final Object invoke() {
                return BlindSpotHudCalibrationDialog._init_$lambda$34(this.f$0);
            }
        }, 2, null);
        textViewAction$default5.setBackground(shape$default(this, this.accent, 11, 0, 4, null));
        textViewAction$default5.setTextColor(this.darkText);
        Unit unit2 = Unit.INSTANCE;
        slot$default(this, linearLayout, textViewAction$default5, 1.15f, 10, 0, 8, null);
        line$default(this, linearLayoutRow, linearLayout, i8, i6, 0.0f, 8, null);
        setContentView(linearLayoutRow);
        Window window = getWindow();
        if (window != null) {
            window.setBackgroundDrawable(new ColorDrawable(0));
            window.setDimAmount(0.65f);
            window.addFlags(130);
            window.setLayout(Math.min(MathKt.roundToInt(iIntValue * 0.96f), dp(1240)), MathKt.roundToInt(iIntValue2 * 0.94f));
        }
        BlindSpotSplitHelper.fpAttachDialogResize(this.activity, this, 0.96f, 0.96f, 1240, 0.94f);
        update(getFrame());
        waiting$default(this, null, 1, null);
    }

    private final String text(String cn, String en) {
        return this.zh ? cn : en;
    }

    private final int dp(int n) {
        return MathKt.roundToInt(n * this.density);
    }

    private final BlindSpotViewportRect getFrame() {
        return this.left ? this.leftFrame : this.rightFrame;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List buffers_delegate$lambda$2() {
        ArrayList arrayList = new ArrayList(2);
        for (int i = 0; i < 2; i++) {
            arrayList.add(Bitmap.createBitmap(480, 288, Bitmap.Config.ARGB_8888));
        }
        return arrayList;
    }

    private final List<Bitmap> fpFetchBuffers() {
        return (List) this.buffers.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void complete$lambda$4(BlindSpotHudCalibrationDialog blindSpotHudCalibrationDialog) {
        if (blindSpotHudCalibrationDialog.completed) {
            return;
        }
        blindSpotHudCalibrationDialog.completed = true;
        blindSpotHudCalibrationDialog.finished.invoke(blindSpotHudCalibrationDialog);
    }

    private final GradientDrawable shape(int fill, int radius, int stroke) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(fill);
        gradientDrawable.setCornerRadius(dp(radius));
        if (stroke != 0) {
            gradientDrawable.setStroke(RangesKt.coerceAtLeast(dp(1), 1), stroke);
        }
        return gradientDrawable;
    }

    static /* synthetic */ GradientDrawable shape$default(BlindSpotHudCalibrationDialog blindSpotHudCalibrationDialog, int i, int i2, int i3, int i4, Object obj) {
        if ((i4 & 4) != 0) {
            i3 = 419430399;
        }
        return blindSpotHudCalibrationDialog.shape(i, i2, i3);
    }

    private final LinearLayout row(boolean vertical) {
        LinearLayout linearLayout = new LinearLayout(this.activity);
        linearLayout.setOrientation(vertical ? 1 : 0);
        linearLayout.setGravity(16);
        linearLayout.setLayoutDirection(0);
        return linearLayout;
    }

    static /* synthetic */ LinearLayout row$default(BlindSpotHudCalibrationDialog blindSpotHudCalibrationDialog, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        return blindSpotHudCalibrationDialog.row(z);
    }

    static /* synthetic */ TextView label$default(BlindSpotHudCalibrationDialog blindSpotHudCalibrationDialog, String str, int i, int i2, boolean z, int i3, Object obj) {
        if ((i3 & 4) != 0) {
            i2 = -1;
        }
        if ((i3 & 8) != 0) {
            z = false;
        }
        return blindSpotHudCalibrationDialog.label(str, i, i2, z);
    }

    private final TextView label(String value, int size, int color, boolean bold) {
        TextView textView = new TextView(this.activity);
        textView.setText(value);
        textView.setTextSize(size);
        textView.setTextColor(color);
        if (bold) {
            textView.setTypeface(Typeface.DEFAULT_BOLD);
        }
        textView.setGravity(17);
        textView.setIncludeFontPadding(false);
        textView.setMaxLines(1);
        textView.setHorizontallyScrolling(false);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        if (Build.VERSION.SDK_INT >= 26) {
            textView.setAutoSizeTextTypeUniformWithConfiguration(10, size, 1, 2);
        }
        return textView;
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ TextView action$default(BlindSpotHudCalibrationDialog blindSpotHudCalibrationDialog, String str, int i, Function0 function0, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = 16;
        }
        if ((i2 & 4) != 0) {
            function0 = new Function0() { // from class: com.zcplay.ext.blindspot.BlindSpotHudCalibrationDialog$$ExternalSyntheticLambda16
                public final Object invoke() {
                    return Unit.INSTANCE;
                }
            };
        }
        return blindSpotHudCalibrationDialog.action(str, i, function0);
    }

    private final TextView action(String name, int size, final Function0<Unit> click) {
        TextView textViewLabel$default = label$default(this, name, size, 0, true, 4, null);
        textViewLabel$default.setBackground(shape$default(this, this.button, 11, 0, 4, null));
        textViewLabel$default.setFocusable(true);
        textViewLabel$default.setOnClickListener(new View.OnClickListener() { // from class: com.zcplay.ext.blindspot.BlindSpotHudCalibrationDialog$$ExternalSyntheticLambda14
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                click.invoke();
            }
        });
        TypedValue typedValue = new TypedValue();
        if (textViewLabel$default.getContext().getTheme().resolveAttribute(R.attr.selectableItemBackground, typedValue, true) && typedValue.resourceId != 0) {
            textViewLabel$default.setForeground(textViewLabel$default.getContext().getDrawable(typedValue.resourceId));
        }
        return textViewLabel$default;
    }

    static /* synthetic */ void slot$default(BlindSpotHudCalibrationDialog blindSpotHudCalibrationDialog, LinearLayout linearLayout, View view, float f, int i, int i2, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            f = 1.0f;
        }
        float f2 = f;
        if ((i3 & 4) != 0) {
            i = 0;
        }
        int i4 = i;
        if ((i3 & 8) != 0) {
            i2 = -1;
        }
        blindSpotHudCalibrationDialog.fpOpSlot(linearLayout, view, f2, i4, i2);
    }

    private final void fpOpSlot(LinearLayout linearLayout, View view, float f, int i, int i2) {
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(0, i2, f);
        layoutParams.leftMargin = dp(i);
        Unit unit = Unit.INSTANCE;
        linearLayout.addView(view, layoutParams);
    }

    static /* synthetic */ void line$default(BlindSpotHudCalibrationDialog blindSpotHudCalibrationDialog, LinearLayout linearLayout, View view, int i, int i2, float f, int i3, Object obj) {
        if ((i3 & 4) != 0) {
            i2 = 0;
        }
        int i4 = i2;
        if ((i3 & 8) != 0) {
            f = 0.0f;
        }
        blindSpotHudCalibrationDialog.line(linearLayout, view, i, i4, f);
    }

    private final void line(LinearLayout linearLayout, View view, int i, int i2, float f) {
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, dp(i), f);
        layoutParams.topMargin = dp(i2);
        Unit unit = Unit.INSTANCE;
        linearLayout.addView(view, layoutParams);
    }

    private final void mark(TextView view, boolean checked) {
        view.setSelected(checked);
        view.setTextColor(checked ? this.darkText : this.muted);
        view.setBackground(shape(checked ? this.accent : this.active, 9, 0));
    }

    private static final void _init_$toggle(BlindSpotHudCalibrationDialog blindSpotHudCalibrationDialog, TextView textView, boolean z) {
        textView.setSelected(z);
        textView.setTextColor(z ? blindSpotHudCalibrationDialog.accent : blindSpotHudCalibrationDialog.muted);
        textView.setBackground(blindSpotHudCalibrationDialog.shape(z ? -13161436 : blindSpotHudCalibrationDialog.button, 10, z ? -1996505208 : 553648127));
        GradientDrawable gradientDrawableShape = blindSpotHudCalibrationDialog.shape(z ? blindSpotHudCalibrationDialog.accent : -9207148, 5, 0);
        gradientDrawableShape.setSize(blindSpotHudCalibrationDialog.dp(9), blindSpotHudCalibrationDialog.dp(9));
        Unit unit = Unit.INSTANCE;
        textView.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, gradientDrawableShape, (Drawable) null);
        textView.setCompoundDrawablePadding(blindSpotHudCalibrationDialog.dp(4));
        textView.setPadding(blindSpotHudCalibrationDialog.dp(6), 0, blindSpotHudCalibrationDialog.dp(7), 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void _init_$lambda$18(BlindSpotHudCalibrationDialog blindSpotHudCalibrationDialog, TextView textView, View view) {
        boolean z = !blindSpotHudCalibrationDialog.pip;
        blindSpotHudCalibrationDialog.pip = z;
        _init_$toggle(blindSpotHudCalibrationDialog, textView, z);
        BlindSpotController.BlindSpotPresentation blindSpotPresentation = blindSpotHudCalibrationDialog.projection;
        if (blindSpotPresentation != null) {
            blindSpotPresentation.fpLaunchOrPatch(blindSpotHudCalibrationDialog.cameraId(), blindSpotHudCalibrationDialog.spec());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void _init_$lambda$19(BlindSpotHudCalibrationDialog blindSpotHudCalibrationDialog, TextView textView, View view) {
        BlindSpotHudEditorView blindSpotHudEditorView = blindSpotHudCalibrationDialog.canvas;
        blindSpotHudEditorView.fpAssignGuides(!blindSpotHudEditorView.getGuides());
        _init_$toggle(blindSpotHudCalibrationDialog, textView, blindSpotHudCalibrationDialog.canvas.getGuides());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void _init_$selectSide(BlindSpotHudCalibrationDialog blindSpotHudCalibrationDialog, TextView textView, TextView textView2, boolean z) {
        if (z == blindSpotHudCalibrationDialog.left) {
            return;
        }
        String strCameraId = blindSpotHudCalibrationDialog.cameraId();
        blindSpotHudCalibrationDialog.left = z;
        blindSpotHudCalibrationDialog.mark(textView, z);
        blindSpotHudCalibrationDialog.mark(textView2, !blindSpotHudCalibrationDialog.left);
        blindSpotHudCalibrationDialog.update(blindSpotHudCalibrationDialog.getFrame());
        if (!Intrinsics.areEqual(strCameraId, blindSpotHudCalibrationDialog.cameraId())) {
            waiting$default(blindSpotHudCalibrationDialog, null, 1, null);
        }
        BlindSpotController.BlindSpotPresentation blindSpotPresentation = blindSpotHudCalibrationDialog.projection;
        if (blindSpotPresentation != null) {
            blindSpotPresentation.fpLaunchOrPatch(blindSpotHudCalibrationDialog.cameraId(), blindSpotHudCalibrationDialog.spec());
        }
    }

    private static final TextView _init_$nudge(final BlindSpotHudCalibrationDialog blindSpotHudCalibrationDialog, final HudField hudField, String str, String str2, final int i) {
        TextView textViewAction = blindSpotHudCalibrationDialog.action(str2, 21, new Function0() { // from class: com.zcplay.ext.blindspot.BlindSpotHudCalibrationDialog$$ExternalSyntheticLambda18
            public final Object invoke() {
                return BlindSpotHudCalibrationDialog.nudge$lambda$25(this.f$0, hudField, i);
            }
        });
        textViewAction.setContentDescription(str + " " + str2 + " 5 px");
        return textViewAction;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit nudge$lambda$25(BlindSpotHudCalibrationDialog blindSpotHudCalibrationDialog, HudField hudField, int i) {
        blindSpotHudCalibrationDialog.update(blindSpotHudCalibrationDialog.plane.fpOpNudge(blindSpotHudCalibrationDialog.getFrame(), blindSpotHudCalibrationDialog.left, hudField, i));
        return Unit.INSTANCE;
    }

    private static final void _init_$slider(final BlindSpotHudCalibrationDialog blindSpotHudCalibrationDialog, boolean z, LinearLayout linearLayout, LinearLayout linearLayout2, boolean z2, String str, final int i, int i2, int i3, final Function1<? super Integer, Unit> function1) {
        final TextView textViewLabel = blindSpotHudCalibrationDialog.label("", 14, blindSpotHudCalibrationDialog.accent, true);
        SeekBar seekBar = new SeekBar(blindSpotHudCalibrationDialog.activity);
        seekBar.setContentDescription(str);
        seekBar.setMax(i2 - i);
        seekBar.setProgressTintList(ColorStateList.valueOf(blindSpotHudCalibrationDialog.accent));
        seekBar.setThumbTintList(ColorStateList.valueOf(blindSpotHudCalibrationDialog.accent));
        seekBar.setProgressBackgroundTintList(ColorStateList.valueOf(-12234141));
        seekBar.setProgress(i3 - i);
        textViewLabel.setText(i3 + "%");
        seekBar.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() { // from class: com.zcplay.ext.blindspot.BlindSpotHudCalibrationDialog$slider$seek$1$1
            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onStartTrackingTouch(SeekBar bar) {
                Intrinsics.checkNotNullParameter(bar, "bar");
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onStopTrackingTouch(SeekBar bar) {
                Intrinsics.checkNotNullParameter(bar, "bar");
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onProgressChanged(SeekBar bar, int pos, boolean fromUser) {
                Intrinsics.checkNotNullParameter(bar, "bar");
                int i4 = i + pos;
                textViewLabel.setText(i4 + "%");
                function1.invoke(Integer.valueOf(i4));
                BlindSpotController.BlindSpotPresentation blindSpotPresentation = blindSpotHudCalibrationDialog.projection;
                if (blindSpotPresentation != null) {
                    blindSpotPresentation.fpOpPreviewTone(blindSpotHudCalibrationDialog.tone);
                }
            }
        });
        int i4 = 0;
        LinearLayout linearLayoutRow$default = row$default(blindSpotHudCalibrationDialog, false, 1, null);
        linearLayoutRow$default.setBackground(shape$default(blindSpotHudCalibrationDialog, blindSpotHudCalibrationDialog.active, 11, 0, 4, null));
        slot$default(blindSpotHudCalibrationDialog, linearLayoutRow$default, label$default(blindSpotHudCalibrationDialog, str, 14, blindSpotHudCalibrationDialog.muted, false, 8, null), blindSpotHudCalibrationDialog.zh ? 1.0f : 1.35f, 0, 0, 12, null);
        slot$default(blindSpotHudCalibrationDialog, linearLayoutRow$default, seekBar, 3.1f, 0, 0, 12, null);
        slot$default(blindSpotHudCalibrationDialog, linearLayoutRow$default, textViewLabel, 0.92f, 0, 0, 12, null);
        LinearLayout linearLayout3 = (!z || linearLayout.getChildCount() <= 0) ? linearLayout : linearLayout2;
        LinearLayout linearLayout4 = linearLayoutRow$default;
        if (linearLayout3.getChildCount() != 0) {
            i4 = z2 ? 16 : 6;
        }
        slot$default(blindSpotHudCalibrationDialog, linearLayout3, linearLayout4, 0.0f, i4, 0, 10, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit _init_$lambda$29(BlindSpotHudCalibrationDialog blindSpotHudCalibrationDialog, int i) {
        blindSpotHudCalibrationDialog.tone = HudTone.copy$default(blindSpotHudCalibrationDialog.tone, i, 0, 2, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit _init_$lambda$30(BlindSpotHudCalibrationDialog blindSpotHudCalibrationDialog, int i) {
        blindSpotHudCalibrationDialog.tone = HudTone.copy$default(blindSpotHudCalibrationDialog.tone, 0, i, 1, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit _init_$lambda$31(BlindSpotHudCalibrationDialog blindSpotHudCalibrationDialog) {
        blindSpotHudCalibrationDialog.update(blindSpotHudCalibrationDialog.plane.fpBaseSlice(blindSpotHudCalibrationDialog.left));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit _init_$lambda$33(BlindSpotHudCalibrationDialog blindSpotHudCalibrationDialog) {
        blindSpotHudCalibrationDialog.dismiss();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit _init_$lambda$34(BlindSpotHudCalibrationDialog blindSpotHudCalibrationDialog) {
        if (blindSpotHudCalibrationDialog.closing || !blindSpotHudCalibrationDialog.target.isValid()) {
            return Unit.INSTANCE;
        }
        BlindSpotPrefs.INSTANCE.fpStoreHudFrames(blindSpotHudCalibrationDialog.activity, blindSpotHudCalibrationDialog.plane, blindSpotHudCalibrationDialog.leftFrame, blindSpotHudCalibrationDialog.rightFrame, blindSpotHudCalibrationDialog.tone);
        blindSpotHudCalibrationDialog.dismiss();
        PluginRuntimeHost pluginRuntimeHost = blindSpotHudCalibrationDialog.host;
        if (pluginRuntimeHost != null) {
            pluginRuntimeHost.notifySettingsChanged();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void update(BlindSpotViewportRect next) {
        boolean z = this.left;
        if (z) {
            this.leftFrame = next;
        } else {
            this.rightFrame = next;
        }
        this.canvas.fpPresentSlice(z, next);
        this.values.get(0).setText(this.pixels.format(Integer.valueOf(next.getWidth())));
        this.values.get(1).setText(this.pixels.format(Integer.valueOf(next.getHeight())));
        this.values.get(2).setText(this.pixels.format(Integer.valueOf(next.getLeft())));
        this.values.get(3).setText(this.pixels.format(Integer.valueOf(next.getTop())));
        BlindSpotController.BlindSpotPresentation blindSpotPresentation = this.projection;
        if (blindSpotPresentation != null) {
            blindSpotPresentation.fpOpPreviewBounds(next);
        }
    }

    private final String cameraId() {
        return BlindSpotPrefs.INSTANCE.fpPullLensUid(this.activity, !this.left);
    }

    private final BlindSpotRenderSpec spec() {
        return new BlindSpotRenderSpec(this.left ? BlindSpotSide.LEFT : BlindSpotSide.RIGHT, this.dewarp, this.pip, false, false, 0.0f, false, BlindSpotPrefs.INSTANCE.fpPullSideCalibration(this.activity, !this.left), false, true, this.tone, 360, null);
    }

    public final void fpLaunchProjection() {
        if (!this.closing && isShowing() && this.projection == null) {
            if (!this.target.isValid() || this.activity.isFinishing() || this.activity.isDestroyed()) {
                fpShutEditor();
                return;
            }
            Context applicationContext = this.activity.getApplicationContext();
            if ((this.canOverlay && startProjection$attempt(applicationContext, this, true)) || startProjection$attempt(applicationContext, this, false)) {
                return;
            }
            Toast.makeText(this.activity, text("无法在 HUD 上预览", "HUD preview unavailable"), 0).show();
            fpShutEditor();
        }
    }

    private static final boolean startProjection$attempt(Context context, final BlindSpotHudCalibrationDialog blindSpotHudCalibrationDialog, boolean z) {
        Context context2;
        Activity activityCreateDisplayContext;
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        Unit unit = null;
        try {
            if (z) {
                context2 = context;
                activityCreateDisplayContext = context2.createDisplayContext(blindSpotHudCalibrationDialog.target);
            } else {
                context2 = context;
                activityCreateDisplayContext = blindSpotHudCalibrationDialog.activity;
            }
            Context context3 = activityCreateDisplayContext;
            Intrinsics.checkNotNull(context3);
            Intrinsics.checkNotNull(context2);
            final BlindSpotController.BlindSpotPresentation blindSpotPresentation = new BlindSpotController.BlindSpotPresentation(context3, context2, blindSpotHudCalibrationDialog.target, blindSpotHudCalibrationDialog.host, z, blindSpotHudCalibrationDialog.cameraId(), blindSpotHudCalibrationDialog.spec(), false, false, 0L, blindSpotHudCalibrationDialog.getFrame(), new Function1() { // from class: com.zcplay.ext.blindspot.BlindSpotHudCalibrationDialog$$ExternalSyntheticLambda12
                public final Object invoke(Object obj) {
                    return BlindSpotHudCalibrationDialog.startProjection$attempt$lambda$37(this.f$0, objectRef, (String) obj);
                }
            }, null, 4992, null);
            objectRef.element = blindSpotPresentation;
            blindSpotHudCalibrationDialog.projection = blindSpotPresentation;
            blindSpotPresentation.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: com.zcplay.ext.blindspot.BlindSpotHudCalibrationDialog$$ExternalSyntheticLambda13
                @Override // android.content.DialogInterface.OnDismissListener
                public final void onDismiss(DialogInterface dialogInterface) {
                    BlindSpotHudCalibrationDialog.startProjection$attempt$lambda$38(this.f$0, blindSpotPresentation, dialogInterface);
                }
            });
            blindSpotPresentation.show();
            waiting$default(blindSpotHudCalibrationDialog, null, 1, null);
            return true;
        } catch (Exception e) {
            blindSpotHudCalibrationDialog.projection = null;
            try {
                Result.Companion companion = Result.Companion;
                BlindSpotController.BlindSpotPresentation blindSpotPresentation2 = (BlindSpotController.BlindSpotPresentation) objectRef.element;
                if (blindSpotPresentation2 != null) {
                    blindSpotPresentation2.dismiss();
                    unit = Unit.INSTANCE;
                }
                Result.constructor-impl(unit);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                Result.constructor-impl(ResultKt.createFailure(th));
            }
            BlindSpotDiagLog.INSTANCE.i(blindSpotHudCalibrationDialog.host, "ZCarPlay-BlindSpot", "Cannot preview on HUD: " + e.getClass().getSimpleName());
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit startProjection$attempt$lambda$37(BlindSpotHudCalibrationDialog blindSpotHudCalibrationDialog, Ref.ObjectRef objectRef, String str) {
        if (!blindSpotHudCalibrationDialog.closing && objectRef.element == blindSpotHudCalibrationDialog.projection && !StringsKt.isBlank(blindSpotHudCalibrationDialog.cameraId())) {
            if (str == null) {
                blindSpotHudCalibrationDialog.live = true;
                BlindSpotController.BlindSpotPresentation blindSpotPresentation = blindSpotHudCalibrationDialog.projection;
                if (blindSpotPresentation != null) {
                    blindSpotPresentation.fpOpPreviewPlaceholder(false);
                }
                blindSpotHudCalibrationDialog.fpQueueSample();
            } else {
                blindSpotHudCalibrationDialog.fpOpWaiting(str);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void startProjection$attempt$lambda$38(BlindSpotHudCalibrationDialog blindSpotHudCalibrationDialog, BlindSpotController.BlindSpotPresentation blindSpotPresentation, DialogInterface dialogInterface) {
        if (blindSpotHudCalibrationDialog.projection == blindSpotPresentation) {
            blindSpotHudCalibrationDialog.fpShutEditor();
        }
    }

    static /* synthetic */ void waiting$default(BlindSpotHudCalibrationDialog blindSpotHudCalibrationDialog, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = null;
        }
        blindSpotHudCalibrationDialog.fpOpWaiting(str);
    }

    private final void fpOpWaiting(String str) {
        this.generation++;
        this.live = false;
        this.handler.removeCallbacks(this.poll);
        BlindSpotController.BlindSpotPresentation blindSpotPresentation = this.projection;
        if (blindSpotPresentation != null) {
            blindSpotPresentation.fpOpPreviewPlaceholder(true);
        }
        BlindSpotHudEditorView blindSpotHudEditorView = this.canvas;
        if (str == null) {
            str = StringsKt.isBlank(cameraId()) ? text("本侧未选择摄像头", "No camera selected") : text("正在连接摄像头…", "Opening camera…");
        }
        blindSpotHudEditorView.preview(null, str);
    }

    private final void fpQueueSample() {
        this.handler.removeCallbacks(this.poll);
        if (this.closing || !this.live || this.copying) {
            return;
        }
        this.handler.postDelayed(this.poll, 70L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void sample() {
        BlindSpotController.BlindSpotPresentation blindSpotPresentation = this.projection;
        if (blindSpotPresentation == null || !isShowing() || !this.live || this.copying || this.closing) {
            return;
        }
        final int i = this.generation;
        Bitmap bitmap = fpFetchBuffers().get(this.bufferIndex);
        Intrinsics.checkNotNullExpressionValue(bitmap, "get(...)");
        final Bitmap bitmap2 = bitmap;
        this.copying = true;
        blindSpotPresentation.previewImage(bitmap2, new Function1() { // from class: com.zcplay.ext.blindspot.BlindSpotHudCalibrationDialog$$ExternalSyntheticLambda15
            public final Object invoke(Object obj) {
                return BlindSpotHudCalibrationDialog.sample$lambda$40(this.f$0, i, bitmap2, ((Boolean) obj).booleanValue());
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit sample$lambda$40(BlindSpotHudCalibrationDialog blindSpotHudCalibrationDialog, int i, Bitmap bitmap, boolean z) {
        blindSpotHudCalibrationDialog.copying = false;
        if (!blindSpotHudCalibrationDialog.closing && i == blindSpotHudCalibrationDialog.generation && blindSpotHudCalibrationDialog.live) {
            if (z) {
                BlindSpotHudEditorView.preview$default(blindSpotHudCalibrationDialog.canvas, bitmap, null, 2, null);
                blindSpotHudCalibrationDialog.bufferIndex = 1 - blindSpotHudCalibrationDialog.bufferIndex;
            } else {
                blindSpotHudCalibrationDialog.canvas.preview(null, blindSpotHudCalibrationDialog.text("请查看 HUD 画面", "Check the HUD"));
            }
        }
        blindSpotHudCalibrationDialog.fpQueueSample();
        return Unit.INSTANCE;
    }

    @Override // android.app.Dialog
    protected void onStop() {
        fpDropProjection();
        super.onStop();
    }

    public final void fpShutEditor() {
        fpDropProjection();
        if (isShowing()) {
            dismiss();
        }
    }

    private final void fpDropProjection() {
        Object obj;
        if (this.closing) {
            return;
        }
        this.closing = true;
        this.generation++;
        this.handler.removeCallbacks(this.poll);
        BlindSpotHudEditorView.preview$default(this.canvas, null, null, 2, null);
        BlindSpotController.BlindSpotPresentation blindSpotPresentation = this.projection;
        this.projection = null;
        if (blindSpotPresentation == null) {
            Boolean.valueOf(this.handler.post(this.complete));
            return;
        }
        this.handler.postDelayed(this.complete, 600L);
        try {
            Result.Companion companion = Result.Companion;
            BlindSpotHudCalibrationDialog blindSpotHudCalibrationDialog = this;
            blindSpotPresentation.stopPreview(new Function0() { // from class: com.zcplay.ext.blindspot.BlindSpotHudCalibrationDialog$$ExternalSyntheticLambda17
                public final Object invoke() {
                    return BlindSpotHudCalibrationDialog.releaseProjection$lambda$42$lambda$41(this.f$0);
                }
            });
            obj = Result.constructor-impl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
        if (Result.exceptionOrNull-impl(obj) != null) {
            try {
                Result.Companion companion3 = Result.Companion;
                BlindSpotHudCalibrationDialog blindSpotHudCalibrationDialog2 = this;
                blindSpotPresentation.dismiss();
                Result.constructor-impl(Unit.INSTANCE);
            } catch (Throwable th2) {
                Result.Companion companion4 = Result.Companion;
                Result.constructor-impl(ResultKt.createFailure(th2));
            }
        }
        Result.box-impl(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit releaseProjection$lambda$42$lambda$41(BlindSpotHudCalibrationDialog blindSpotHudCalibrationDialog) {
        blindSpotHudCalibrationDialog.handler.removeCallbacks(blindSpotHudCalibrationDialog.complete);
        blindSpotHudCalibrationDialog.complete.run();
        return Unit.INSTANCE;
    }
}
