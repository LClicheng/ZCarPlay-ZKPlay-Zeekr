package com.zcplay.ext.cardsp;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.DashPathEffect;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.Typeface;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;
import java.util.Arrays;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.math.MathKt;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: CarDspCurveView.kt */
@Metadata(d1 = {"\u0000\u009c\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u0000 g2\u00020\u0001:\u0001gB]\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00126\u0010\u0006\u001a2\u0012\u0013\u0012\u00110\b¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u000b\u0012\u0013\u0012\u00110\f¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\r\u0012\u0004\u0012\u00020\u000e0\u0007\u0012\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0010¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\f2\u0006\u0010\u0015\u001a\u00020\fH\u0002J\u0016\u0010T\u001a\u00020\u000e2\u0006\u0010U\u001a\u00020J2\u0006\u0010V\u001a\u00020\u0005J\b\u0010W\u001a\u00020\u000eH\u0002J\b\u0010X\u001a\u00020\u000eH\u0002J\u0010\u0010Y\u001a\u00020\f2\u0006\u0010Z\u001a\u00020OH\u0002J\u0010\u0010[\u001a\u00020\f2\u0006\u0010\\\u001a\u00020\fH\u0002J\u0010\u0010]\u001a\u00020\f2\u0006\u0010^\u001a\u00020\fH\u0002J\u0010\u0010_\u001a\u00020\u000e2\u0006\u0010`\u001a\u00020aH\u0014J\u0010\u0010b\u001a\u00020\u00052\u0006\u0010c\u001a\u00020dH\u0017J\u0010\u0010e\u001a\u00020\b2\u0006\u0010f\u001a\u00020\fH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R>\u0010\u0006\u001a2\u0012\u0013\u0012\u00110\b¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u000b\u0012\u0013\u0012\u00110\f¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\r\u0012\u0004\u0012\u00020\u000e0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u001fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020\u001fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\u001fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020\u001fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020\u001fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020\u001fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010%\u001a\u00020\u001fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010&\u001a\u00020\u001fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010'\u001a\u00020\u001fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010(\u001a\u00020\u001fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010)\u001a\u00020\u001fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010*\u001a\u00020\u001fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010+\u001a\u00020\u001fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010,\u001a\u00020\u001fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010-\u001a\u00020.X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010/\u001a\u00020.X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00100\u001a\u00020.X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00101\u001a\u00020.X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00102\u001a\u000203X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00104\u001a\u000203X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00105\u001a\u000206X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00107\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00108\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00109\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010:\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010;\u001a\u00020<X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010=\u001a\u0004\u0018\u00010>X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010?\u001a\u0004\u0018\u00010>X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010@\u001a\u0004\u0018\u00010>X\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010A\u001a\b\u0012\u0004\u0012\u00020C0BX\u0082\u0004¢\u0006\u0004\n\u0002\u0010DR\u000e\u0010E\u001a\u00020CX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010F\u001a\u00020CX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010G\u001a\u00020CX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010H\u001a\u00020<X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010I\u001a\u00020JX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010K\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010L\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010M\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010N\u001a\u00020OX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010P\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010Q\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010R\u001a\u00020SX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006h"}, d2 = {"Lcom/zcplay/ext/cardsp/CarDspCurveView;", "Landroid/view/View;", "context", "Landroid/content/Context;", "night", "", "onBandLiveChange", "Lkotlin/Function2;", "", "Lkotlin/ParameterName;", "name", "bandIndex", "", "gainDb", "", "onBandCommit", "Lkotlin/Function0;", "<init>", "(Landroid/content/Context;ZLkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function0;)V", "density", "dp", "v", "bgColor", "borderColor", "gridColor", "zeroLineColor", "labelColor", "accentGold", "accentCyan", "bypassSlate", "bgPaint", "Landroid/graphics/Paint;", "borderPaint", "gridPaint", "zeroPaint", "spectrumPaint", "fillPaint", "curvePaint", "curveGlowPaint", "nodeFillPaint", "nodeStrokePaint", "labelPaint", "dbAxisPaint", "pillBgPaint", "pillTextPaint", "cardRect", "Landroid/graphics/RectF;", "plotRect", "pillRect", "barRect", "curvePath", "Landroid/graphics/Path;", "fillPath", "bypassDashEffect", "Landroid/graphics/DashPathEffect;", "cachedPlotL", "cachedPlotT", "cachedPlotR", "cachedPlotB", "bandX", "", "cachedSpecShader", "Landroid/graphics/LinearGradient;", "cachedFillShader", "cachedCurveShader", "eqFilters", "", "Lcom/zcplay/ext/cardsp/MultiChannelBiquad;", "[Lcom/zcplay/ext/cardsp/MultiChannelBiquad;", "subShelf", "vocalPeak", "airShelf", "sampledDb", "config", "Lcom/zcplay/ext/cardsp/CarDspConfig;", "bypassed", "curveDirty", "lastCurveGuard", "lastCurveSampleRate", "", "draggingBand", "lastTapBand", "lastTapMs", "", "updateState", "nextConfig", "isBypassed", "ensureGeometryCached", "ensureCurveSampled", "freqToX", "freqHz", "dbToY", "db", "yToBandGainDb", "y", "onDraw", "canvas", "Landroid/graphics/Canvas;", "onTouchEvent", "event", "Landroid/view/MotionEvent;", "findNearestBand", "x", "Companion", CarDspExtensionPlugin.MODULE_ID}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class CarDspCurveView extends View {
    private static final int CURVE_SAMPLES = 96;
    private static final String[] DB_LABELS;
    private static final int[] DB_TICKS;
    private static final double INV_LOG_SPAN;
    private static final double LOG_MAX;
    private static final double LOG_MIN;
    private static final double MAX_FREQ_HZ = 20000.0d;
    private static final double MIN_FREQ_HZ = 24.0d;
    private static final double[] SAMPLE_FREQS;
    private static final float[] SAMPLE_NORM_X;
    private final int accentCyan;
    private final int accentGold;
    private final MultiChannelBiquad airShelf;
    private final float[] bandX;
    private final RectF barRect;
    private final int bgColor;
    private final Paint bgPaint;
    private final int borderColor;
    private final Paint borderPaint;
    private final DashPathEffect bypassDashEffect;
    private final int bypassSlate;
    private boolean bypassed;
    private LinearGradient cachedCurveShader;
    private LinearGradient cachedFillShader;
    private float cachedPlotB;
    private float cachedPlotL;
    private float cachedPlotR;
    private float cachedPlotT;
    private LinearGradient cachedSpecShader;
    private final RectF cardRect;
    private CarDspConfig config;
    private boolean curveDirty;
    private final Paint curveGlowPaint;
    private final Paint curvePaint;
    private final Path curvePath;
    private final Paint dbAxisPaint;
    private final float density;
    private int draggingBand;
    private final MultiChannelBiquad[] eqFilters;
    private final Paint fillPaint;
    private final Path fillPath;
    private final int gridColor;
    private final Paint gridPaint;
    private final int labelColor;
    private final Paint labelPaint;
    private boolean lastCurveGuard;
    private double lastCurveSampleRate;
    private int lastTapBand;
    private long lastTapMs;
    private final boolean night;
    private final Paint nodeFillPaint;
    private final Paint nodeStrokePaint;
    private final Function0<Unit> onBandCommit;
    private final Function2<Integer, Float, Unit> onBandLiveChange;
    private final Paint pillBgPaint;
    private final RectF pillRect;
    private final Paint pillTextPaint;
    private final RectF plotRect;
    private final float[] sampledDb;
    private final Paint spectrumPaint;
    private final MultiChannelBiquad subShelf;
    private final MultiChannelBiquad vocalPeak;
    private final int zeroLineColor;
    private final Paint zeroPaint;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public CarDspCurveView(Context context, boolean z, Function2<? super Integer, ? super Float, Unit> function2, Function0<Unit> function0) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(function2, "onBandLiveChange");
        Intrinsics.checkNotNullParameter(function0, "onBandCommit");
        this.night = z;
        this.onBandLiveChange = function2;
        this.onBandCommit = function0;
        this.density = RangesKt.coerceAtLeast(context.getResources().getDisplayMetrics().density, 1.0f);
        int i = z ? -15722976 : -788742;
        this.bgColor = i;
        int i2 = z ? 584377332 : 677935760;
        this.borderColor = i2;
        int i3 = z ? 466936820 : 577272464;
        this.gridColor = i3;
        int i4 = z ? 1171579892 : 1164475024;
        this.zeroLineColor = i4;
        int i5 = z ? -6575684 : -10851973;
        this.labelColor = i5;
        int i6 = z ? -1658752 : -4751787;
        this.accentGold = i6;
        this.accentCyan = z ? -13058568 : -16612153;
        this.bypassSlate = z ? -10193781 : -7035976;
        Paint paint = new Paint(1);
        paint.setStyle(Paint.Style.FILL);
        paint.setColor(i);
        this.bgPaint = paint;
        Paint paint2 = new Paint(1);
        paint2.setStyle(Paint.Style.STROKE);
        paint2.setStrokeWidth(dp(1.2f));
        paint2.setColor(i2);
        this.borderPaint = paint2;
        Paint paint3 = new Paint(1);
        paint3.setStyle(Paint.Style.STROKE);
        paint3.setStrokeWidth(dp(1.0f));
        paint3.setColor(i3);
        this.gridPaint = paint3;
        Paint paint4 = new Paint(1);
        paint4.setStyle(Paint.Style.STROKE);
        paint4.setStrokeWidth(dp(1.2f));
        paint4.setColor(i4);
        paint4.setPathEffect(new DashPathEffect(new float[]{dp(5.0f), dp(4.0f)}, 0.0f));
        this.zeroPaint = paint4;
        Paint paint5 = new Paint(1);
        paint5.setStyle(Paint.Style.FILL);
        this.spectrumPaint = paint5;
        Paint paint6 = new Paint(1);
        paint6.setStyle(Paint.Style.FILL);
        this.fillPaint = paint6;
        Paint paint7 = new Paint(1);
        paint7.setStyle(Paint.Style.STROKE);
        paint7.setStrokeWidth(dp(2.8f));
        paint7.setStrokeCap(Paint.Cap.ROUND);
        paint7.setStrokeJoin(Paint.Join.ROUND);
        this.curvePaint = paint7;
        Paint paint8 = new Paint(1);
        paint8.setStyle(Paint.Style.STROKE);
        paint8.setStrokeWidth(dp(7.5f));
        paint8.setStrokeCap(Paint.Cap.ROUND);
        paint8.setStrokeJoin(Paint.Join.ROUND);
        this.curveGlowPaint = paint8;
        Paint paint9 = new Paint(1);
        paint9.setStyle(Paint.Style.FILL);
        this.nodeFillPaint = paint9;
        Paint paint10 = new Paint(1);
        paint10.setStyle(Paint.Style.STROKE);
        paint10.setStrokeWidth(dp(2.2f));
        this.nodeStrokePaint = paint10;
        Paint paint11 = new Paint(1);
        paint11.setColor(i5);
        paint11.setTextSize(dp(12.5f));
        paint11.setTextAlign(Paint.Align.CENTER);
        paint11.setTypeface(Typeface.create("sans-serif-medium", 0));
        this.labelPaint = paint11;
        Paint paint12 = new Paint(1);
        paint12.setColor(i5);
        paint12.setTextSize(dp(11.5f));
        paint12.setTextAlign(Paint.Align.RIGHT);
        paint12.setTypeface(Typeface.create("sans-serif", 0));
        this.dbAxisPaint = paint12;
        Paint paint13 = new Paint(1);
        paint13.setStyle(Paint.Style.FILL);
        paint13.setColor(z ? -300276942 : -285212673);
        this.pillBgPaint = paint13;
        Paint paint14 = new Paint(1);
        paint14.setColor(i6);
        paint14.setTextSize(dp(12.0f));
        paint14.setTextAlign(Paint.Align.CENTER);
        paint14.setTypeface(Typeface.create("sans-serif-medium", 1));
        this.pillTextPaint = paint14;
        this.cardRect = new RectF();
        this.plotRect = new RectF();
        this.pillRect = new RectF();
        this.barRect = new RectF();
        this.curvePath = new Path();
        this.fillPath = new Path();
        this.bypassDashEffect = new DashPathEffect(new float[]{dp(7.0f), dp(5.0f)}, 0.0f);
        this.cachedPlotL = -1.0f;
        this.cachedPlotT = -1.0f;
        this.cachedPlotR = -1.0f;
        this.cachedPlotB = -1.0f;
        this.bandX = new float[10];
        MultiChannelBiquad[] multiChannelBiquadArr = new MultiChannelBiquad[10];
        for (int i7 = 0; i7 < 10; i7++) {
            multiChannelBiquadArr[i7] = new MultiChannelBiquad(1);
        }
        this.eqFilters = multiChannelBiquadArr;
        this.subShelf = new MultiChannelBiquad(1);
        this.vocalPeak = new MultiChannelBiquad(1);
        this.airShelf = new MultiChannelBiquad(1);
        this.sampledDb = new float[CURVE_SAMPLES];
        this.config = CarDspLiveState.INSTANCE.getConfig();
        this.curveDirty = true;
        this.lastCurveSampleRate = 48000.0d;
        this.draggingBand = -1;
        this.lastTapBand = -1;
    }

    private final float dp(float v) {
        return v * this.density;
    }

    public final void updateState(CarDspConfig nextConfig, boolean isBypassed) {
        Intrinsics.checkNotNullParameter(nextConfig, "nextConfig");
        if (nextConfig.getRevision() != this.config.getRevision() || isBypassed != this.bypassed) {
            this.config = nextConfig;
            this.bypassed = isBypassed;
            this.curveDirty = true;
        }
        invalidate();
    }

    private final void fpGuardGeometryCached() {
        if (this.cachedPlotL == this.plotRect.left && this.cachedPlotT == this.plotRect.top && this.cachedPlotR == this.plotRect.right && this.cachedPlotB == this.plotRect.bottom && this.cachedSpecShader != null) {
            return;
        }
        this.cachedPlotL = this.plotRect.left;
        this.cachedPlotT = this.plotRect.top;
        this.cachedPlotR = this.plotRect.right;
        this.cachedPlotB = this.plotRect.bottom;
        for (int i = 0; i < 10; i++) {
            this.bandX[i] = fpOpFreqToX(CarDspBands.INSTANCE.fpFetchHz()[i]);
        }
        boolean z = this.night;
        this.cachedSpecShader = new LinearGradient(0.0f, this.plotRect.bottom, 0.0f, this.plotRect.top, z ? 976797176 : 906134727, z ? -1696157568 : -2135458219, Shader.TileMode.CLAMP);
        boolean z2 = this.night;
        this.cachedFillShader = new LinearGradient(0.0f, this.plotRect.top, 0.0f, this.plotRect.bottom, z2 ? 1122414720 : 917995093, z2 ? 272154104 : 302154951, Shader.TileMode.CLAMP);
        this.cachedCurveShader = new LinearGradient(this.plotRect.left, 0.0f, this.plotRect.right, 0.0f, this.accentGold, this.accentCyan, Shader.TileMode.CLAMP);
    }

    private final void fpGuardCurveSampled() {
        Integer numValueOf = Integer.valueOf(CarDspLiveState.INSTANCE.fpFetchTelemetry().getSampleRateHz());
        int iIntValue = numValueOf.intValue();
        if (16000 > iIntValue || iIntValue >= 192001) {
            numValueOf = null;
        }
        double dIntValue = numValueOf != null ? numValueOf.intValue() : 48000.0d;
        boolean z = this.config.fpFetchLfeStackGuardEnabled() && CarDspLiveState.INSTANCE.fpFetchTelemetry().getActiveChannels() >= 6;
        if (!this.curveDirty && dIntValue == this.lastCurveSampleRate && z == this.lastCurveGuard) {
            return;
        }
        this.lastCurveGuard = z;
        this.curveDirty = false;
        this.lastCurveSampleRate = dIntValue;
        CarDspResponseModel.configureFilterBank$default(CarDspResponseModel.INSTANCE, this.eqFilters, this.subShelf, this.vocalPeak, this.airShelf, this.config, dIntValue, 0.0d, 0.0d, z, 192, null);
        for (int i = 0; i < CURVE_SAMPLES; i++) {
            double d = dIntValue;
            dIntValue = d;
            this.sampledDb[i] = RangesKt.coerceIn(CarDspResponseModel.INSTANCE.fpEvalBankRespDb(this.eqFilters, this.subShelf, this.vocalPeak, this.airShelf, SAMPLE_FREQS[i], d, (64 & 64) != 0 ? 0.0f : 0.0f), -15.0f, 15.0f);
        }
    }

    private final float fpOpFreqToX(double d) {
        return this.plotRect.left + (((float) ((Math.log(RangesKt.coerceIn(d, MIN_FREQ_HZ, MAX_FREQ_HZ)) - LOG_MIN) * INV_LOG_SPAN)) * this.plotRect.width());
    }

    private final float fpOpDbToY(float f) {
        return this.plotRect.bottom - (((RangesKt.coerceIn(f, -14.0f, 14.0f) + 14.0f) / 28.0f) * this.plotRect.height());
    }

    private final float fpYToFreqGainDb(float f) {
        float fCoerceIn = (RangesKt.coerceIn((this.plotRect.bottom - f) / RangesKt.coerceAtLeast(this.plotRect.height(), 1.0f), 0.0f, 1.0f) * 28.0f) - 14.0f;
        if (Math.abs(fCoerceIn) < 0.35f) {
            return 0.0f;
        }
        return CarDspBands.INSTANCE.fpBoundGainDb(MathKt.roundToInt(fCoerceIn * 2.0f) * 0.5f);
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        int i;
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        float width = getWidth();
        float height = getHeight();
        if (width <= 0.0f || height <= 0.0f) {
            return;
        }
        float fDp = dp(40.0f);
        float fDp2 = dp(18.0f);
        float fDp3 = dp(18.0f);
        float fDp4 = dp(30.0f);
        this.cardRect.set(dp(1.0f), dp(1.0f), width - dp(1.0f), height - dp(1.0f));
        this.plotRect.set(fDp, fDp3, width - fDp2, height - fDp4);
        if (this.plotRect.width() <= 10.0f || this.plotRect.height() <= 10.0f) {
            return;
        }
        fpGuardGeometryCached();
        float fDp5 = dp(18.0f);
        canvas.drawRoundRect(this.cardRect, fDp5, fDp5, this.bgPaint);
        canvas.drawRoundRect(this.cardRect, fDp5, fDp5, this.borderPaint);
        int length = DB_TICKS.length;
        for (int i2 = 0; i2 < length; i2++) {
            int i3 = DB_TICKS[i2];
            float fFpOpDbToY = fpOpDbToY(i3);
            canvas.drawLine(this.plotRect.left, fFpOpDbToY, this.plotRect.right, fFpOpDbToY, i3 == 0 ? this.zeroPaint : this.gridPaint);
            canvas.drawText(DB_LABELS[i2], this.plotRect.left - dp(8.0f), fFpOpDbToY + dp(3.8f), this.dbAxisPaint);
        }
        float[] bandLevels = CarDspLiveState.INSTANCE.fpFetchTelemetry().getBandLevels();
        boolean zIsAudioActive$default = CarDspLiveTelemetry.isAudioActive$default(CarDspLiveState.INSTANCE.fpFetchTelemetry(), 0L, 1, null);
        float fCoerceIn = RangesKt.coerceIn(this.plotRect.width() / 25.0f, dp(6.0f), dp(18.0f));
        this.spectrumPaint.setShader(this.cachedSpecShader);
        int i4 = 0;
        while (i4 < 10) {
            float f = this.bandX[i4];
            int i5 = i4;
            canvas.drawLine(f, this.plotRect.top, f, this.plotRect.bottom, this.gridPaint);
            canvas.drawText(CarDspBands.INSTANCE.fpFetchLabelsCore()[i5], f, height - dp(10.0f), this.labelPaint);
            float fCoerceIn2 = zIsAudioActive$default ? RangesKt.coerceIn(bandLevels[i5], 0.0f, 1.0f) : 0.0f;
            if (fCoerceIn2 > 0.02f) {
                this.barRect.set(f - fCoerceIn, this.plotRect.bottom - ((fCoerceIn2 * this.plotRect.height()) * 0.85f), f + fCoerceIn, this.plotRect.bottom);
                canvas.drawRoundRect(this.barRect, dp(4.0f), dp(4.0f), this.spectrumPaint);
            }
            i4 = i5 + 1;
        }
        fpGuardCurveSampled();
        boolean z = this.config.getEnabled() && !this.bypassed;
        this.curvePath.reset();
        this.fillPath.reset();
        float fFpOpDbToY2 = fpOpDbToY(0.0f);
        float fWidth = this.plotRect.width();
        for (int i6 = 0; i6 < CURVE_SAMPLES; i6++) {
            float f2 = this.plotRect.left + (SAMPLE_NORM_X[i6] * fWidth);
            float fFpOpDbToY3 = fpOpDbToY(z ? this.sampledDb[i6] : 0.0f);
            if (i6 == 0) {
                this.curvePath.moveTo(f2, fFpOpDbToY3);
                this.fillPath.moveTo(f2, fFpOpDbToY2);
                this.fillPath.lineTo(f2, fFpOpDbToY3);
            } else {
                this.curvePath.lineTo(f2, fFpOpDbToY3);
                this.fillPath.lineTo(f2, fFpOpDbToY3);
            }
        }
        this.fillPath.lineTo(this.plotRect.right, fFpOpDbToY2);
        this.fillPath.close();
        if (z) {
            this.fillPaint.setShader(this.cachedFillShader);
            canvas.drawPath(this.fillPath, this.fillPaint);
            this.curveGlowPaint.setColor(this.night ? 988196992 : 716668501);
            canvas.drawPath(this.curvePath, this.curveGlowPaint);
            this.curvePaint.setShader(this.cachedCurveShader);
            this.curvePaint.setPathEffect(null);
            canvas.drawPath(this.curvePath, this.curvePaint);
        } else {
            this.curvePaint.setShader(null);
            this.curvePaint.setColor(this.bypassSlate);
            this.curvePaint.setPathEffect(this.bypassDashEffect);
            canvas.drawPath(this.curvePath, this.curvePaint);
        }
        int i7 = 0;
        while (i7 < 10) {
            float f3 = this.bandX[i7];
            float f4 = this.config.fpFetchFreqGainsDb()[i7];
            float fFpOpDbToY4 = fpOpDbToY(f4);
            boolean z2 = i7 == this.draggingBand;
            if (z2) {
                this.nodeFillPaint.setColor(this.night ? 1021751424 : 817331797);
                canvas.drawCircle(f3, fFpOpDbToY4, dp(18.0f), this.nodeFillPaint);
            }
            Paint paint = this.nodeFillPaint;
            int i8 = (z && z2) ? this.accentGold : this.bgColor;
            paint.setColor(i8);
            Paint paint2 = this.nodeStrokePaint;
            if (z) {
                i = i7 >= 6 ? this.accentCyan : this.accentGold;
            } else {
                i = this.bypassSlate;
            }
            paint2.setColor(i);
            float fDp6 = dp(z2 ? 11.5f : 8.5f);
            canvas.drawCircle(f3, fFpOpDbToY4, fDp6, this.nodeFillPaint);
            canvas.drawCircle(f3, fFpOpDbToY4, fDp6, this.nodeStrokePaint);
            if (z2) {
                StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                String str = String.format(Locale.US, "%+.1f dB", Arrays.copyOf(new Object[]{Float.valueOf(f4)}, 1));
                Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                float fDp7 = dp(68.0f);
                float fDp8 = dp(24.0f);
                float f5 = fDp7 * 0.5f;
                float fCoerceIn3 = RangesKt.coerceIn(f3, this.plotRect.left + f5, this.plotRect.right - f5);
                float fCoerceAtLeast = RangesKt.coerceAtLeast(fFpOpDbToY4 - dp(28.0f), this.plotRect.top + dp(2.0f));
                this.pillRect.set(fCoerceIn3 - f5, fCoerceAtLeast, fCoerceIn3 + f5, fCoerceAtLeast + fDp8);
                float f6 = fDp8 * 0.5f;
                canvas.drawRoundRect(this.pillRect, f6, f6, this.pillBgPaint);
                canvas.drawRoundRect(this.pillRect, f6, f6, this.borderPaint);
                canvas.drawText(str, this.pillRect.centerX(), this.pillRect.centerY() + dp(4.2f), this.pillTextPaint);
            }
            i7++;
        }
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0069  */
    /* JADX WARN: Code duplicated, block: B:23:0x006d  */
    /* JADX WARN: Code duplicated, block: B:25:0x0075  */
    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent event) {
        ViewParent parent;
        Intrinsics.checkNotNullParameter(event, "event");
        int actionMasked = event.getActionMasked();
        if (actionMasked == 0) {
            int iFpLookupNearestFreq = fpLookupNearestFreq(event.getX());
            if (iFpLookupNearestFreq >= 0) {
                ViewParent parent2 = getParent();
                if (parent2 != null) {
                    parent2.requestDisallowInterceptTouchEvent(true);
                }
                long jCurrentTimeMillis = System.currentTimeMillis();
                if (iFpLookupNearestFreq == this.lastTapBand && jCurrentTimeMillis - this.lastTapMs < 320) {
                    this.draggingBand = iFpLookupNearestFreq;
                    this.onBandLiveChange.invoke(Integer.valueOf(iFpLookupNearestFreq), Float.valueOf(0.0f));
                    this.onBandCommit.invoke();
                    this.lastTapBand = -1;
                    return true;
                }
                this.lastTapBand = iFpLookupNearestFreq;
                this.lastTapMs = jCurrentTimeMillis;
                this.draggingBand = iFpLookupNearestFreq;
                this.onBandLiveChange.invoke(Integer.valueOf(iFpLookupNearestFreq), Float.valueOf(fpYToFreqGainDb(event.getY())));
                invalidate();
                return true;
            }
        } else if (actionMasked == 1) {
            if (this.draggingBand >= 0) {
                this.draggingBand = -1;
                parent = getParent();
                if (parent != null) {
                    parent.requestDisallowInterceptTouchEvent(false);
                }
                this.onBandCommit.invoke();
                invalidate();
                return true;
            }
        } else if (actionMasked != 2) {
            if (actionMasked == 3) {
                if (this.draggingBand >= 0) {
                    this.draggingBand = -1;
                    parent = getParent();
                    if (parent != null) {
                        parent.requestDisallowInterceptTouchEvent(false);
                    }
                    this.onBandCommit.invoke();
                    invalidate();
                    return true;
                }
            }
        } else if (this.draggingBand >= 0) {
            float fFpYToFreqGainDb = fpYToFreqGainDb(event.getY());
            if (Math.abs(fFpYToFreqGainDb - this.config.fpFetchFreqGainsDb()[this.draggingBand]) >= 0.45f) {
                this.onBandLiveChange.invoke(Integer.valueOf(this.draggingBand), Float.valueOf(fFpYToFreqGainDb));
                try {
                    Result.Companion companion = Result.Companion;
                    CarDspCurveView carDspCurveView = this;
                    Result.constructor-impl(Boolean.valueOf(performHapticFeedback(4)));
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.Companion;
                    Result.constructor-impl(ResultKt.createFailure(th));
                }
            }
            invalidate();
            return true;
        }
        return super.onTouchEvent(event);
    }

    private final int fpLookupNearestFreq(float f) {
        int i = -1;
        if (f >= this.plotRect.left - dp(16.0f) && f <= this.plotRect.right + dp(16.0f)) {
            fpGuardGeometryCached();
            float f2 = Float.MAX_VALUE;
            for (int i2 = 0; i2 < 10; i2++) {
                float fAbs = Math.abs(f - this.bandX[i2]);
                if (fAbs < f2) {
                    i = i2;
                    f2 = fAbs;
                }
            }
        }
        return i;
    }

    static {
        double dLog = Math.log(MIN_FREQ_HZ);
        LOG_MIN = dLog;
        double dLog2 = Math.log(MAX_FREQ_HZ);
        LOG_MAX = dLog2;
        INV_LOG_SPAN = 1.0d / (dLog2 - dLog);
        DB_TICKS = new int[]{12, 6, 0, -6, -12};
        DB_LABELS = new String[]{"+12", "+6", "0", "-6", "-12"};
        float[] fArr = new float[CURVE_SAMPLES];
        for (int i = 0; i < CURVE_SAMPLES; i++) {
            fArr[i] = i / 95;
        }
        SAMPLE_NORM_X = fArr;
        double[] dArr = new double[CURVE_SAMPLES];
        for (int i2 = 0; i2 < CURVE_SAMPLES; i2++) {
            double d = LOG_MIN;
            dArr[i2] = Math.exp(d + ((((double) i2) / ((double) 95)) * (LOG_MAX - d)));
        }
        SAMPLE_FREQS = dArr;
    }
}
