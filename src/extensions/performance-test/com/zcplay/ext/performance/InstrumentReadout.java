package com.zcplay.ext.performance;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RadialGradient;
import android.graphics.Shader;
import android.graphics.Typeface;
import android.text.format.DateFormat;
import android.view.View;
import java.util.Arrays;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: InstrumentReadout.kt */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\b\u0010\u0016\u001a\u00020\u0017H\u0014J\u0010\u0010\u0018\u001a\u00020\u00172\b\u0010\u0019\u001a\u0004\u0018\u00010\u0011J\u0010\u0010\u001a\u001a\u00020\u00172\u0006\u0010\u001b\u001a\u00020\u001cH\u0014R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0005X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001d"}, d2 = {"Lcom/zcplay/ext/performance/InstrumentReadout;", "Landroid/view/View;", "context", "Landroid/content/Context;", "previewId", "", "<init>", "(Landroid/content/Context;I)V", "ink", "Landroid/graphics/Paint;", "glowShader", "Landroid/graphics/RadialGradient;", "glowW", "", "white", "accent", "event", "", "value", "caption", "tick", "Ljava/lang/Runnable;", "onDetachedFromWindow", "", "update", "frame", "onDraw", "c", "Landroid/graphics/Canvas;", "ext-performance"}, k = SoundProfile.ELECTRIC, mv = {SoundProfile.V8, SoundProfile.V8, SoundProfile.FLAT6}, xi = 48)
public final class InstrumentReadout extends View {
    private final int accent;
    private String caption;
    private String event;
    private RadialGradient glowShader;
    private float glowW;
    private final Paint ink;
    private final int previewId;
    private final Runnable tick;
    private String value;
    private final int white;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InstrumentReadout(Context context, int i) {
        String str;
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.previewId = i;
        Paint paint = new Paint(1);
        paint.setTextAlign(Paint.Align.CENTER);
        this.ink = paint;
        this.white = -263687;
        this.accent = -44726;
        this.event = "ZCARPLAY PERFORMANCE";
        if (i > 0) {
            str = "仪表 #" + i;
        } else {
            str = "等待中控开始测试";
        }
        this.value = str;
        this.caption = i > 0 ? "性能测试  ·  全宽铺满预览" : "仅限封闭场地";
        this.tick = new Runnable() { // from class: com.zcplay.ext.performance.InstrumentReadout$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.invalidate();
            }
        };
    }

    public /* synthetic */ InstrumentReadout(Context context, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? 0 : i);
    }

    @Override // android.view.View
    protected void onDetachedFromWindow() {
        removeCallbacks(this.tick);
        super.onDetachedFromWindow();
    }

    /* JADX WARN: Code duplicated, block: B:62:0x0119 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:63:0x011b  */
    /* JADX WARN: Code duplicated, block: B:64:0x0122  */
    public final void update(String frame) {
        String str;
        String strUpdate$number;
        String str2;
        int iHashCode;
        if (frame == null) {
            this.event = "ZCARPLAY PERFORMANCE";
            this.value = "等待中控开始测试";
            this.caption = "仅限封闭场地";
        } else {
            JSONObject jSONObject = new JSONObject(frame);
            int iOptInt = jSONObject.optInt("g");
            int iOptInt2 = jSONObject.optInt("a");
            int iOptInt3 = jSONObject.optInt("b");
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("p");
            String strOptString = jSONObject.optString("phase");
            String strOptString2 = jSONObject.optString("gear", "");
            if (iOptInt != 4) {
                if (iOptInt != 5) {
                    str = iOptInt2 + "–" + iOptInt3 + " " + (iOptInt == 2 ? "m" : "km/h");
                } else {
                    str = "车身动态";
                }
            } else if (iOptInt2 == 1) {
                str = "A→B 自由赛段";
            } else if (iOptInt2 == 2) {
                String strOptString3 = jSONObject.optString("stageName", "自定义赛段");
                str = StringsKt.isBlank(strOptString3) ? "自定义赛段" : strOptString3;
            } else if (iOptInt3 == 1) {
                str = "赛道多圈 · 第" + RangesKt.coerceAtLeast(jSONObject.optInt("lap", 1), 1) + "圈";
            } else {
                str = "GPS 单圈";
            }
            this.event = str;
            if (strOptString != null) {
                int iHashCode2 = strOptString.hashCode();
                if (iHashCode2 != 2656629) {
                    if (iHashCode2 != 77848963) {
                        if (iHashCode2 == 2066319421 && strOptString.equals("FAILED")) {
                            strUpdate$number = "本次未计成绩";
                        } else if (iOptInt == 3) {
                            strUpdate$number = update$number(jSONArrayOptJSONArray, 2, "%.2f m");
                        } else {
                            strUpdate$number = update$number(jSONArrayOptJSONArray, 0, "%.2f s");
                        }
                    } else if (strOptString.equals("READY")) {
                        strUpdate$number = "已就绪";
                    } else if (iOptInt == 3) {
                        strUpdate$number = update$number(jSONArrayOptJSONArray, 2, "%.2f m");
                    } else {
                        strUpdate$number = update$number(jSONArrayOptJSONArray, 0, "%.2f s");
                    }
                } else if (strOptString.equals("WAIT")) {
                    strUpdate$number = (strOptString2 == null || ((iHashCode = strOptString2.hashCode()) == 78 ? !strOptString2.equals("N") : iHashCode == 80 ? !strOptString2.equals("P") : !(iHashCode == 82 && strOptString2.equals("R")))) ? "等待测试" : "请挂 D 档";
                } else if (iOptInt == 3) {
                    strUpdate$number = update$number(jSONArrayOptJSONArray, 2, "%.2f m");
                } else {
                    strUpdate$number = update$number(jSONArrayOptJSONArray, 0, "%.2f s");
                }
            } else if (iOptInt == 3) {
                strUpdate$number = update$number(jSONArrayOptJSONArray, 2, "%.2f m");
            } else {
                strUpdate$number = update$number(jSONArrayOptJSONArray, 0, "%.2f s");
            }
            this.value = strUpdate$number;
            Intrinsics.checkNotNull(strOptString2);
            if (strOptString2.length() <= 0 || Intrinsics.areEqual(strOptString2, "-")) {
                str2 = "";
            } else {
                str2 = "[" + strOptString2 + "]  ";
            }
            this.caption = str2 + (Intrinsics.areEqual(strOptString, "DONE") ? "已完成    " : "") + update$number(jSONArrayOptJSONArray, 1, "%.0f km/h") + "    ·    " + (iOptInt == 3 ? update$number(jSONArrayOptJSONArray, 0, "%.2f s") : update$number(jSONArrayOptJSONArray, 2, "%.1f m"));
        }
        invalidate();
    }

    private static final String update$number(JSONArray jSONArray, int i, String str) {
        if (jSONArray == null) {
            return "—";
        }
        Double dValueOf = Double.valueOf(jSONArray.optDouble(i));
        if (Math.abs(dValueOf.doubleValue()) > Double.MAX_VALUE) {
            dValueOf = null;
        }
        if (dValueOf == null) {
            return "—";
        }
        double dDoubleValue = dValueOf.doubleValue();
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str2 = String.format(Locale.ROOT, str, Arrays.copyOf(new Object[]{Double.valueOf(dDoubleValue)}, 1));
        Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
        return str2 != null ? str2 : "—";
    }

    @Override // android.view.View
    protected void onDraw(Canvas c) {
        Intrinsics.checkNotNullParameter(c, "c");
        if (getWidth() <= 0 || getHeight() <= 0) {
            return;
        }
        float height = getHeight() / 536.0f;
        float fCoerceAtLeast = RangesKt.coerceAtLeast(getWidth() / height, 953.0f);
        float f = fCoerceAtLeast * 0.5f;
        if (this.glowShader == null || Math.abs(this.glowW - fCoerceAtLeast) > 2.0f) {
            this.glowW = fCoerceAtLeast;
            this.glowShader = new RadialGradient(f, 295.0f, RangesKt.coerceAtLeast(0.58f * fCoerceAtLeast, 520.0f), -13038831, -16382455, Shader.TileMode.CLAMP);
        }
        c.save();
        c.scale(height, height);
        this.ink.setShader(this.glowShader);
        c.drawRect(0.0f, 0.0f, fCoerceAtLeast, 536.0f, this.ink);
        this.ink.setShader(null);
        this.ink.setColor(this.white);
        this.ink.setTextSize(28.0f);
        this.ink.setTypeface(Typeface.DEFAULT);
        long jCurrentTimeMillis = System.currentTimeMillis();
        c.drawText(DateFormat.format("HH:mm", jCurrentTimeMillis).toString(), f, 54.0f, this.ink);
        removeCallbacks(this.tick);
        if (this.previewId == 0) {
            postDelayed(this.tick, 60050 - (jCurrentTimeMillis % 60000));
        }
        this.ink.setColor(this.accent);
        this.ink.setTextSize(32.0f);
        this.ink.setTypeface(Typeface.DEFAULT_BOLD);
        c.drawText(this.event, f, 112.0f, this.ink);
        this.ink.setColor(this.white);
        this.ink.setTextSize(this.value.length() > 6 ? 84.0f : 108.0f);
        c.drawText(this.value, f, 296.0f, this.ink);
        this.ink.setColor(this.accent);
        c.drawRoundRect(f - 108.0f, 350.0f, f + 108.0f, 355.0f, 2.0f, 2.0f, this.ink);
        this.ink.setColor(-2170909);
        this.ink.setTextSize(34.0f);
        this.ink.setTypeface(Typeface.DEFAULT);
        c.drawText(this.caption, f, 438.0f, this.ink);
        c.restore();
    }
}
