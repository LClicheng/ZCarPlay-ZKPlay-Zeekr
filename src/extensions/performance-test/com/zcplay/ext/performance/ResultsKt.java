package com.zcplay.ext.performance;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import kotlin.ranges.RangesKt;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: Results.kt */
@Metadata(d1 = {"\u00000\n\u0000\n\u0002\u0010\u0000\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u0013\u0010\u0000\u001a\u00020\u0001*\u0004\u0018\u00010\u0002H\u0002¢\u0006\u0002\u0010\u0003\u001a\f\u0010\u0004\u001a\u00020\u0005*\u00020\u0006H\u0002\u001a\f\u0010\u0007\u001a\u00020\b*\u00020\tH\u0000\u001a\u0010\u0010\n\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\bH\u0000\u001a\u0010\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0000¨\u0006\u0010"}, d2 = {"rounded", "", "", "(Ljava/lang/Double;)Ljava/lang/Object;", "toRow", "Lorg/json/JSONArray;", "Lcom/zcplay/ext/performance/Point;", "toFrame", "", "Lcom/zcplay/ext/performance/RaceEngine;", "toCompactDashFrame", "fullFrameJson", "exportPage", "", "run", "Lorg/json/JSONObject;", "ext-performance"}, k = SoundProfile.V8, mv = {SoundProfile.V8, SoundProfile.V8, SoundProfile.FLAT6}, xi = 48)
public final class ResultsKt {

    /* JADX INFO: compiled from: Results.kt */
    @Metadata(k = 3, mv = {SoundProfile.V8, SoundProfile.V8, SoundProfile.FLAT6}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[Event.values().length];
            try {
                iArr[Event.BRAKE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Event.DYNAMICS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private static final Object rounded(Double d) {
        Object objValueOf;
        if (d == null || Math.abs(d.doubleValue()) > Double.MAX_VALUE) {
            objValueOf = JSONObject.NULL;
        } else {
            double d2 = 10000;
            objValueOf = Double.valueOf(Math.rint(d.doubleValue() * d2) / d2);
        }
        Intrinsics.checkNotNull(objValueOf);
        return objValueOf;
    }

    private static final JSONArray fpToLine(Point point) {
        JSONArray jSONArray = new JSONArray();
        Double dValueOf = Double.valueOf(point.getTime());
        Double dValueOf2 = Double.valueOf(point.getSpeed() * 3.6d);
        Double dValueOf3 = Double.valueOf(point.getDistance());
        Double dFpFetchLonG = point.fpFetchLonG();
        Double dFpFetchLatG = point.fpFetchLatG();
        Double throttle = point.getInput().getThrottle();
        Double dFpFetchBrake = point.getInput().fpFetchBrake();
        Double altitude = point.getInput().getAltitude();
        Double dFpFetchThermal = point.getInput().fpFetchThermal();
        Double dFpFetchSoc = point.getInput().fpFetchSoc();
        Double dFpFetchPedalDistance = point.fpFetchPedalDistance();
        Double dFpFetchPedalVel = point.fpFetchPedalVel();
        Iterator it = CollectionsKt.listOf(new Double[]{dValueOf, dValueOf2, dValueOf3, dFpFetchLonG, dFpFetchLatG, throttle, dFpFetchBrake, altitude, dFpFetchThermal, dFpFetchSoc, dFpFetchPedalDistance, dFpFetchPedalVel != null ? Double.valueOf(dFpFetchPedalVel.doubleValue() * 3.6d) : null, point.fpFetchSlope(), point.fpFetchRise()}).iterator();
        while (it.hasNext()) {
            jSONArray.put(rounded((Double) it.next()));
        }
        return jSONArray;
    }

    /* JADX WARN: Code duplicated, block: B:40:0x010c  */
    public static final String fpToSlice(RaceEngine raceEngine) throws JSONException {
        JSONArray jSONArray;
        boolean z;
        Double dValueOf;
        Reading input;
        Fix fixFpFetchFix;
        Reading input2;
        Reading input3;
        Intrinsics.checkNotNullParameter(raceEngine, "<this>");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("g", raceEngine.getTarget().getEvent().ordinal());
        jSONObject.put("a", raceEngine.getTarget().getFrom());
        jSONObject.put("b", raceEngine.getTarget().getTo());
        jSONObject.put("key", raceEngine.getTarget().getKey());
        jSONObject.put("phase", raceEngine.getPhase().name());
        jSONObject.put("reason", raceEngine.getReason());
        Point point = raceEngine.getPoint();
        if (point == null || (jSONArray = fpToLine(point)) == null) {
            jSONArray = new JSONArray();
        }
        jSONObject.put("p", jSONArray);
        jSONObject.put("hz", MathKt.roundToInt(raceEngine.fpFetchHz()));
        jSONObject.put("reads", raceEngine.getCount());
        jSONObject.put("changes", raceEngine.getChanges());
        jSONObject.put("gap", MathKt.roundToInt(raceEngine.getMaxGap() * ((double) 1000)));
        boolean z2 = false;
        jSONObject.put("slow", raceEngine.getSlowSource() || (raceEngine.getCount() >= 10 && raceEngine.fpFetchHz() < 15.0d) || raceEngine.getMaxGap() > 0.25d);
        Point point2 = raceEngine.getPoint();
        jSONObject.put("direct", ((point2 == null || (input3 = point2.getInput()) == null) ? null : input3.fpFetchLonG()) != null);
        Point point3 = raceEngine.getPoint();
        if (((point3 == null || (input2 = point3.getInput()) == null) ? null : input2.fpFetchLatG()) != null) {
            z = false;
        } else {
            Point point4 = raceEngine.getPoint();
            if ((point4 != null ? point4.fpFetchLatG() : null) != null) {
                z = true;
            } else {
                z = false;
            }
        }
        jSONObject.put("lateralEstimate", z);
        Point point5 = raceEngine.getPoint();
        jSONObject.put("accuracy", rounded((point5 == null || (input = point5.getInput()) == null || (fixFpFetchFix = input.fpFetchFix()) == null) ? null : Double.valueOf(fixFpFetchFix.getError())));
        jSONObject.put("gear", raceEngine.getCurrentGear().getCode());
        jSONObject.put("rollout1ft", raceEngine.getTarget().fpFetchRollout1Ft());
        jSONObject.put("maxSpeed", rounded(Double.valueOf(raceEngine.getMaxSpeedMps() * 3.6d)));
        jSONObject.put("peakAccelG", rounded(raceEngine.getPeakAccelG()));
        jSONObject.put("peakBrakeG", rounded(raceEngine.getPeakBrakeG()));
        jSONObject.put("peakLatG", rounded(raceEngine.getPeakLatG()));
        if (raceEngine.getTarget().getEvent() == Event.LAP) {
            jSONObject.put("lap", raceEngine.fpFetchActiveLapNumber());
            jSONObject.put("lapCount", raceEngine.fpFetchCompletedLaps().size());
            jSONObject.put("bestLap", rounded(raceEngine.fpFetchBestLapSec()));
            jSONObject.put("lastLap", rounded(raceEngine.fpFetchFinalLapSec()));
            CustomStage customStageFpFetchCustomStage = raceEngine.getTarget().fpFetchCustomStage();
            if (customStageFpFetchCustomStage != null) {
                jSONObject.put("stageId", customStageFpFetchCustomStage.getId());
                jSONObject.put("stageName", customStageFpFetchCustomStage.getName());
                jSONObject.put("stageDist", rounded(Double.valueOf(customStageFpFetchCustomStage.fpFetchDistanceM())));
            }
            if (raceEngine.getPhase() == Phase.DONE && raceEngine.getTarget().fpVerifyFreeStage() && raceEngine.getCapturedStartGate() != null && raceEngine.getCapturedFinishGate() != null) {
                z2 = true;
            }
            jSONObject.put("canSaveStage", z2);
        }
        JSONArray jSONArray2 = new JSONArray();
        Iterator<T> it = raceEngine.fpFetchSplits().iterator();
        while (it.hasNext()) {
            jSONArray2.put(fpToLine((Point) it.next()));
        }
        Unit unit = Unit.INSTANCE;
        jSONObject.put("splits", jSONArray2);
        if (raceEngine.getPhase() == Phase.DONE) {
            jSONObject.put("id", System.currentTimeMillis());
            JSONArray jSONArray3 = new JSONArray();
            Iterator<T> it2 = raceEngine.getSamples().iterator();
            while (it2.hasNext()) {
                jSONArray3.put(fpToLine((Point) it2.next()));
            }
            Unit unit2 = Unit.INSTANCE;
            jSONObject.put("trace", jSONArray3);
            Point point6 = raceEngine.getPoint();
            Intrinsics.checkNotNull(point6);
            int i = WhenMappings.$EnumSwitchMapping$0[raceEngine.getTarget().getEvent().ordinal()];
            if (i == 1) {
                dValueOf = Double.valueOf(point6.getDistance());
            } else if (i == 2) {
                ArrayList<Point> samples = raceEngine.getSamples();
                ArrayList arrayList = new ArrayList();
                for (Point point7 : samples) {
                    Double dValueOf2 = (point7.fpFetchLonG() == null || point7.fpFetchLatG() == null) ? null : Double.valueOf(Math.hypot(point7.fpFetchLonG().doubleValue(), point7.fpFetchLatG().doubleValue()));
                    if (dValueOf2 != null) {
                        arrayList.add(dValueOf2);
                    }
                }
                dValueOf = CollectionsKt.maxOrNull(arrayList);
            } else {
                dValueOf = Double.valueOf(point6.getTime());
            }
            jSONObject.put("score", rounded(dValueOf));
        }
        String string = jSONObject.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public static final String fpToMiniDashSlice(String str) {
        Object obj;
        Intrinsics.checkNotNullParameter(str, "fullFrameJson");
        try {
            Result.Companion companion = Result.Companion;
            JSONObject jSONObject = new JSONObject(str);
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("p");
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("g", jSONObject.optInt("g"));
            jSONObject2.put("a", jSONObject.optInt("a"));
            jSONObject2.put("b", jSONObject.optInt("b"));
            jSONObject2.put("key", jSONObject.optString("key"));
            jSONObject2.put("phase", jSONObject.optString("phase"));
            jSONObject2.put("reason", jSONObject.optString("reason"));
            jSONObject2.put("slow", jSONObject.optBoolean("slow"));
            jSONObject2.put("gear", jSONObject.optString("gear"));
            jSONObject2.put("rollout1ft", jSONObject.optBoolean("rollout1ft"));
            jSONObject2.put("accuracy", jSONObject.opt("accuracy"));
            if (jSONObject.has("lap")) {
                jSONObject2.put("lap", jSONObject.optInt("lap"));
            }
            if (jSONObject.has("lapCount")) {
                jSONObject2.put("lapCount", jSONObject.optInt("lapCount"));
            }
            if (jSONObject.has("bestLap")) {
                jSONObject2.put("bestLap", jSONObject.opt("bestLap"));
            }
            if (jSONObject.has("stageName")) {
                jSONObject2.put("stageName", jSONObject.optString("stageName"));
            }
            if (jSONObject.has("stageDist")) {
                jSONObject2.put("stageDist", jSONObject.opt("stageDist"));
            }
            if (jSONObject.has("score")) {
                jSONObject2.put("score", jSONObject.opt("score"));
            }
            if (jSONArrayOptJSONArray != null) {
                jSONObject2.put("p", jSONArrayOptJSONArray);
            }
            obj = Result.constructor-impl(jSONObject2.toString());
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
        if (Result.isFailure-impl(obj)) {
            obj = str;
        }
        return (String) obj;
    }

    public static final byte[] fpDumpView(JSONObject jSONObject) throws JSONException {
        String str;
        double d;
        JSONArray jSONArray;
        Intrinsics.checkNotNullParameter(jSONObject, "run");
        List listListOf = CollectionsKt.listOf(new String[]{"起步加速", "中途加速", "定距测试", "制动测试", "赛道圈速", "车身动态"});
        int i = jSONObject.getInt("g");
        int iOptInt = jSONObject.optInt("a", 0);
        int iOptInt2 = jSONObject.optInt("b", 0);
        String strOptString = jSONObject.optString("stageName", "");
        Object obj = listListOf.get(i);
        if (i != 4) {
            if (i == 5) {
                str = " · G";
            } else {
                str = " · " + iOptInt + "–" + iOptInt2 + (i == 2 ? " m" : " km/h");
            }
        } else if (iOptInt == 1) {
            str = " · A→B 自由赛段";
        } else if (iOptInt == 2) {
            String str2 = strOptString;
            if (StringsKt.isBlank(str2)) {
                str2 = "自定义赛段";
            }
            str = " · " + ((Object) str2);
        } else {
            str = iOptInt2 == 1 ? " · 闭环最佳单圈" : " · 单圈";
        }
        String str3 = obj + str;
        String str4 = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.ROOT).format(new Date(jSONObject.getLong("id")));
        JSONArray jSONArray2 = jSONObject.getJSONArray("p");
        JSONArray jSONArray3 = jSONObject.getJSONArray("trace");
        List listListOf2 = CollectionsKt.listOf(new String[]{"用时 s", "车速 km/h", "距离 m", "纵向 G", "横向 G", "电门 %", "刹车 %", "海拔 m", "电池 °C", "电量 %", "踏板起算 m", "触发 km/h", "坡度 %", "高差 m"});
        StringBuilder sb = new StringBuilder();
        sb.append("<!doctype html><html lang=zh-CN><meta charset=utf-8><meta name=viewport content='width=device-width,initial-scale=1'><title>ZCarPlay Performance · " + str3 + "</title>");
        sb.append("<style>body{background:#09090b;color:#fff;font:15px system-ui;margin:auto;max-width:880px;padding:22px}b{color:#ff4138;letter-spacing:2px}p{color:#bfbfc6;line-height:1.7}h1{font-size:clamp(20px,6.2vw,35px);margin:.6em 0}.info{font-size:13px}section{display:grid;grid-template-columns:repeat(auto-fit,minmax(130px,1fr));gap:8px}div{background:#18181c;padding:12px;border-radius:12px;border:1px solid #2a2a32}strong{display:block;font-size:23px}table{border-collapse:collapse;width:100%;white-space:nowrap}th,td{padding:9px 6px;text-align:right;border-bottom:1px solid #333}article{overflow:auto}summary{padding:15px}svg{background:#121215;width:100%;border-radius:10px}</style><body>");
        sb.append("<b>ZK\u3000PERFORMANCE</b><h1>" + str3 + "</h1><p class=info>" + str4 + "<br>轮速积分估算 · 仅限封闭场地");
        if (jSONObject.optBoolean("rollout1ft")) {
            sb.append(" · 1ft Rollout (0.30m 起步扣减)");
        }
        sb.append("</p><section>");
        JSONArray jSONArray4 = jSONArray2;
        int i2 = 10;
        List list = listListOf2;
        Iterator it = CollectionsKt.listOf(new Integer[]{0, 2, 1, 7, 13, 12, 8, 9, 10, 11}).iterator();
        while (it.hasNext()) {
            int iIntValue = ((Number) it.next()).intValue();
            if (10 > iIntValue || iIntValue >= 12 || i == 3) {
                List list2 = list;
                Object obj2 = list2.get(iIntValue);
                Intrinsics.checkNotNull(jSONArray4);
                sb.append("<div>" + obj2 + "<strong>" + exportPage$value(jSONArray4, iIntValue) + "</strong></div>");
                list = list2;
            }
        }
        List list3 = list;
        sb.append("<div>最高车速 km/h<strong>" + exportPage$numField(jSONObject, "maxSpeed") + "</strong></div>");
        sb.append("<div>峰值加速 G<strong>" + exportPage$numField(jSONObject, "peakAccelG") + "</strong></div>");
        sb.append("<div>峰值制动 G<strong>" + exportPage$numField(jSONObject, "peakBrakeG") + "</strong></div>");
        if (i == 5) {
            sb.append("<div>峰值合成 G<strong>" + (jSONObject.isNull("score") ? "—" : Double.valueOf(jSONObject.getDouble("score"))) + "</strong></div>");
        }
        sb.append("</section><p>读取 " + jSONObject.getInt("hz") + " Hz · " + jSONObject.getInt("reads") + " 次 · 轮速变化 " + jSONObject.getInt("changes") + " 次 · 最大间隔 " + jSONObject.getInt("gap") + " ms</p>");
        if (jSONObject.optBoolean("slow")) {
            sb.append("<p>轮速更新偏慢或存在波动，仅供参考，不参与最佳成绩。</p>");
        }
        sb.append("<p>读取频率不代表传感器更新频率。轮胎打滑及车速滤波会影响距离。纵向优先采用车身信号，缺失时由车速变化估算。横向信号缺失时按有效 GPS 航向变化估算。未确认的信号显示为 —。</p><h3>分段成绩</h3>");
        JSONArray jSONArray5 = jSONObject.getJSONArray("splits");
        Intrinsics.checkNotNullExpressionValue(jSONArray5, "getJSONArray(...)");
        exportPage$lambda$15$table(sb, list3, jSONArray5, CollectionsKt.listOf(new Integer[]{0, 1, 2, 3, 4}));
        Iterator it2 = CollectionsKt.listOf(new Integer[]{1, 3, 4, 5, 6, 7}).iterator();
        while (it2.hasNext()) {
            int iIntValue2 = ((Number) it2.next()).intValue();
            Iterable iterableUntil = RangesKt.until(0, jSONArray3.length());
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(iterableUntil, i2));
            IntIterator it3 = iterableUntil.iterator();
            while (it3.hasNext()) {
                arrayList.add(jSONArray3.getJSONArray(it3.nextInt()));
            }
            ArrayList<JSONArray> arrayList2 = arrayList;
            ArrayList arrayList3 = new ArrayList();
            for (JSONArray jSONArray6 : arrayList2) {
                Double dValueOf = jSONArray6.isNull(iIntValue2) ? null : Double.valueOf(jSONArray6.getDouble(iIntValue2));
                if (dValueOf != null) {
                    arrayList3.add(dValueOf);
                }
            }
            ArrayList arrayList4 = arrayList3;
            if (!arrayList4.isEmpty()) {
                ArrayList arrayList5 = arrayList4;
                double dMinOrThrow = CollectionsKt.minOrThrow(arrayList5);
                double dMaxOrThrow = CollectionsKt.maxOrThrow(arrayList5);
                sb.append("<h3>" + list3.get(iIntValue2) + "\u3000" + dMinOrThrow + " ~ " + dMaxOrThrow + "</h3><svg viewBox='0 0 720 145'><path fill='none' stroke='#ff3930' stroke-width='2.4' d='");
                Iterator it4 = arrayList2.iterator();
                boolean z = true;
                while (it4.hasNext()) {
                    JSONArray jSONArray7 = (JSONArray) it4.next();
                    if (jSONArray7.isNull(iIntValue2)) {
                        jSONArray = jSONArray4;
                        d = dMinOrThrow;
                        z = true;
                    } else {
                        d = dMinOrThrow;
                        double d2 = ((double) 8) + ((((double) 704) * jSONArray7.getDouble(0)) / RangesKt.coerceAtLeast(jSONArray4.getDouble(0), 0.001d));
                        jSONArray = jSONArray4;
                        double d3 = ((double) 135) - ((((double) 125) * (jSONArray7.getDouble(iIntValue2) - d)) / RangesKt.coerceAtLeast(dMaxOrThrow - d, 0.001d));
                        String str5 = z ? "M" : "L";
                        sb.append(str5 + MathKt.roundToInt(d2) + " " + MathKt.roundToInt(d3));
                        z = false;
                    }
                    it2 = it2;
                    dMinOrThrow = d;
                    list3 = list3;
                    it4 = it4;
                    jSONArray4 = jSONArray;
                }
                sb.append("'/></svg>");
                it2 = it2;
                i2 = 10;
            }
        }
        sb.append("<details><summary>查看曲线采样明细</summary>");
        Intrinsics.checkNotNull(jSONArray3);
        exportPage$lambda$15$table(sb, list3, jSONArray3, CollectionsKt.toList(CollectionsKt.getIndices(list3)));
        sb.append("</details></body></html>");
        byte[] bytes = sb.toString().getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        return bytes;
    }

    private static final String exportPage$value(JSONArray jSONArray, int i) {
        if (jSONArray.isNull(i)) {
            return "—";
        }
        String str = String.format(Locale.ROOT, "%.2f", Arrays.copyOf(new Object[]{Double.valueOf(jSONArray.getDouble(i))}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    private static final String exportPage$numField(JSONObject jSONObject, String str) {
        if (jSONObject.isNull(str)) {
            return "—";
        }
        String str2 = String.format(Locale.ROOT, "%.2f", Arrays.copyOf(new Object[]{Double.valueOf(jSONObject.getDouble(str))}, 1));
        Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
        return str2;
    }

    private static final void exportPage$lambda$15$table(StringBuilder sb, List<String> list, JSONArray jSONArray, List<Integer> list2) throws JSONException {
        sb.append("<article><table><tr>");
        Iterator<Integer> it = list2.iterator();
        while (it.hasNext()) {
            sb.append("<th>" + ((Object) list.get(it.next().intValue())) + "</th>");
        }
        sb.append("</tr>");
        int length = jSONArray.length();
        for (int i = 0; i < length; i++) {
            JSONArray jSONArray2 = jSONArray.getJSONArray(i);
            sb.append("<tr>");
            Iterator<Integer> it2 = list2.iterator();
            while (it2.hasNext()) {
                int iIntValue = it2.next().intValue();
                Intrinsics.checkNotNull(jSONArray2);
                sb.append("<td>" + exportPage$value(jSONArray2, iIntValue) + "</td>");
            }
            sb.append("</tr>");
        }
        sb.append("</table></article>");
    }
}
