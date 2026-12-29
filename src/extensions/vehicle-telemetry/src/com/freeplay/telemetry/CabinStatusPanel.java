package com.freeplay.telemetry;

import android.content.Context;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import com.zcplay.plugin.sdk.VehiclePanelViewHandle;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/**
 * CarPlay 侧边车况面板视图。
 * 纯代码构建，不依赖资源 ID，适配日/夜间车机配色与各尺寸侧栏宽度。
 */
public final class CabinStatusPanel implements VehiclePanelViewHandle {
    private static final long SPEED_STALE_MS = 2_000L;
    private static final long SIGNAL_STALE_MS = 15_000L;
    private static final float TIRE_LOW_KPA = 200.0f;
    private static final float TIRE_HIGH_KPA = 310.0f;
    private static final int PRIMARY_DARK = Color.rgb(241, 246, 250);
    private static final int PRIMARY_LIGHT = Color.rgb(15, 23, 42);
    private static final int TIRE_WARN_COLOR = Color.rgb(245, 158, 11);

    private final Context context;
    private final Handler mainHandler = new Handler(Looper.getMainLooper());
    private final ScrollView rootView;
    private final LinearLayout container;

    private final TextView titleText;
    private final TextView statusPill;
    private final TextView collapseBtn;

    private final LinearLayout speedCard;
    private final TextView speedLabel;
    private final TextView speedValue;
    private final TextView speedUnit;

    private final LinearLayout energyCard;
    private final TextView batteryLabel;
    private final TextView batteryValue;
    private final TextView rangeLabel;
    private final TextView rangeValue;
    private final TextView odoLabel;
    private final TextView odoValue;

    private final LinearLayout tempCard;
    private final TextView outTempLabel;
    private final TextView outTempValue;
    private final TextView inTempLabel;
    private final TextView inTempValue;

    private final LinearLayout tireCard;
    private final TextView tireHeader;
    private final TextView[] tireLabels = new TextView[4];
    private final TextView[] tireValues = new TextView[4];
    private final LinearLayout[] tireCells = new LinearLayout[4];
    private final boolean[] tireAbnormal = new boolean[4];

    private volatile boolean nightMode;
    private volatile boolean detached;
    private volatile Map<Integer, Pair<Float, Long>> lastReadings;
    private volatile String lastStatus;
    private volatile boolean lastPluginInstalled;
    private volatile boolean hasPendingRender;

    public CabinStatusPanel(Context context, boolean darkMode, Function0<Unit> onCollapse) {
        this.context = Objects.requireNonNull(context, "context 不能为空");
        this.nightMode = darkMode;

        rootView = new ScrollView(this.context);
        rootView.setFillViewport(true);
        rootView.setVerticalScrollBarEnabled(false);
        rootView.addOnAttachStateChangeListener(new DetachCleanupListener(this, mainHandler));

        container = new LinearLayout(context);
        container.setOrientation(LinearLayout.VERTICAL);
        int pad = dp(14);
        container.setPadding(pad, dp(12), pad, dp(16));
        rootView.addView(container, new ScrollView.LayoutParams(
                ScrollView.LayoutParams.MATCH_PARENT,
                ScrollView.LayoutParams.WRAP_CONTENT));

        // 顶部标题行：标题 + 状态徽章 + 收起按钮
        LinearLayout headerRow = new LinearLayout(context);
        headerRow.setOrientation(LinearLayout.HORIZONTAL);
        headerRow.setGravity(Gravity.CENTER_VERTICAL);
        container.addView(headerRow, fpMatchWrapParams(0, 0, 0, dp(10)));

        titleText = fpMakeText("车辆状态", 16, true);
        LinearLayout.LayoutParams titleLp = new LinearLayout.LayoutParams(0, LinearLayout.LayoutParams.WRAP_CONTENT, 1.0f);
        headerRow.addView(titleText, titleLp);

        statusPill = fpMakeText("连接中", 11, true);
        statusPill.setPadding(dp(8), dp(3), dp(8), dp(3));
        headerRow.addView(statusPill, fpWrapParams(0, 0, dp(8), 0));

        collapseBtn = fpMakeText("收起", 12, true);
        collapseBtn.setPadding(dp(10), dp(4), dp(10), dp(4));
        collapseBtn.setOnClickListener(v -> {
            if (onCollapse != null) {
                try {
                    onCollapse.invoke();
                } catch (Throwable ignored) {
                }
            }
        });
        headerRow.addView(collapseBtn, fpWrapParams(0, 0, 0, 0));

        // 车速主卡片
        speedCard = fpMakeCard();
        speedCard.setOrientation(LinearLayout.HORIZONTAL);
        speedCard.setGravity(Gravity.CENTER_VERTICAL);
        container.addView(speedCard, fpMatchWrapParams(0, 0, 0, dp(10)));

        speedLabel = fpMakeText("实时车速", 13, false);
        speedCard.addView(speedLabel, new LinearLayout.LayoutParams(0, LinearLayout.LayoutParams.WRAP_CONTENT, 1.0f));

        speedValue = fpMakeText("--", 30, true);
        speedCard.addView(speedValue, fpWrapParams(0, 0, dp(4), 0));

        speedUnit = fpMakeText("km/h", 12, false);
        speedCard.addView(speedUnit, fpWrapParams(0, dp(8), 0, 0));

        // 电量 / 续航 / 总里程卡片
        energyCard = fpMakeCard();
        energyCard.setOrientation(LinearLayout.VERTICAL);
        container.addView(energyCard, fpMatchWrapParams(0, 0, 0, dp(10)));

        LinearLayout energyRow = new LinearLayout(context);
        energyRow.setOrientation(LinearLayout.HORIZONTAL);
        energyCard.addView(energyRow, fpMatchWrapParams(0, 0, 0, dp(8)));

        LinearLayout batCol = new LinearLayout(context);
        batCol.setOrientation(LinearLayout.VERTICAL);
        batteryLabel = fpMakeText("剩余电量", 12, false);
        batteryValue = fpMakeText("--", 22, true);
        batCol.addView(batteryLabel);
        batCol.addView(batteryValue, fpWrapParams(0, dp(2), 0, 0));
        energyRow.addView(batCol, new LinearLayout.LayoutParams(0, LinearLayout.LayoutParams.WRAP_CONTENT, 1.0f));

        LinearLayout rngCol = new LinearLayout(context);
        rngCol.setOrientation(LinearLayout.VERTICAL);
        rangeLabel = fpMakeText("表显续航", 12, false);
        rangeValue = fpMakeText("--", 22, true);
        rngCol.addView(rangeLabel);
        rngCol.addView(rangeValue, fpWrapParams(0, dp(2), 0, 0));
        energyRow.addView(rngCol, new LinearLayout.LayoutParams(0, LinearLayout.LayoutParams.WRAP_CONTENT, 1.0f));

        LinearLayout odoRow = new LinearLayout(context);
        odoRow.setOrientation(LinearLayout.HORIZONTAL);
        odoRow.setGravity(Gravity.CENTER_VERTICAL);
        odoLabel = fpMakeText("总里程", 12, false);
        odoValue = fpMakeText("--", 13, true);
        odoRow.addView(odoLabel, new LinearLayout.LayoutParams(0, LinearLayout.LayoutParams.WRAP_CONTENT, 1.0f));
        odoRow.addView(odoValue);
        energyCard.addView(odoRow, fpMatchWrapParams(0, dp(2), 0, 0));

        // 内外温度卡片
        tempCard = fpMakeCard();
        tempCard.setOrientation(LinearLayout.HORIZONTAL);
        container.addView(tempCard, fpMatchWrapParams(0, 0, 0, dp(10)));

        LinearLayout outCol = new LinearLayout(context);
        outCol.setOrientation(LinearLayout.VERTICAL);
        outTempLabel = fpMakeText("车外温度", 12, false);
        outTempValue = fpMakeText("--", 18, true);
        outCol.addView(outTempLabel);
        outCol.addView(outTempValue, fpWrapParams(0, dp(2), 0, 0));
        tempCard.addView(outCol, new LinearLayout.LayoutParams(0, LinearLayout.LayoutParams.WRAP_CONTENT, 1.0f));

        LinearLayout inCol = new LinearLayout(context);
        inCol.setOrientation(LinearLayout.VERTICAL);
        inTempLabel = fpMakeText("车内温度", 12, false);
        inTempValue = fpMakeText("--", 18, true);
        inCol.addView(inTempLabel);
        inCol.addView(inTempValue, fpWrapParams(0, dp(2), 0, 0));
        tempCard.addView(inCol, new LinearLayout.LayoutParams(0, LinearLayout.LayoutParams.WRAP_CONTENT, 1.0f));

        // 四轮胎压卡片
        tireCard = fpMakeCard();
        tireCard.setOrientation(LinearLayout.VERTICAL);
        container.addView(tireCard, fpMatchWrapParams(0, 0, 0, 0));

        tireHeader = fpMakeText("四轮胎压 (bar)", 12, false);
        tireCard.addView(tireHeader, fpWrapParams(0, 0, 0, dp(8)));

        String[] names = new String[]{"左前", "右前", "左后", "右后"};
        for (int row = 0; row < 2; row++) {
            LinearLayout tireRow = new LinearLayout(context);
            tireRow.setOrientation(LinearLayout.HORIZONTAL);
            tireCard.addView(tireRow, fpMatchWrapParams(0, 0, 0, row == 0 ? dp(6) : 0));
            for (int col = 0; col < 2; col++) {
                int idx = row * 2 + col;
                LinearLayout cell = new LinearLayout(context);
                cell.setOrientation(LinearLayout.VERTICAL);
                cell.setGravity(Gravity.CENTER);
                cell.setPadding(dp(8), dp(8), dp(8), dp(8));
                tireLabels[idx] = fpMakeText(names[idx], 11, false);
                tireValues[idx] = fpMakeText("--", 16, true);
                cell.addView(tireLabels[idx]);
                cell.addView(tireValues[idx], fpWrapParams(0, dp(2), 0, 0));
                tireCells[idx] = cell;
                LinearLayout.LayoutParams cellLp = new LinearLayout.LayoutParams(0, LinearLayout.LayoutParams.WRAP_CONTENT, 1.0f);
                cellLp.setMargins(col == 0 ? 0 : dp(4), 0, col == 0 ? dp(4) : 0, 0);
                tireRow.addView(cell, cellLp);
            }
        }

        fpApplyTheme(darkMode);
    }

    @Override
    public View getView() {
        return rootView;
    }

    @Override
    public void render(Map<Integer, Pair<Float, Long>> readingsBySignalId, String status, boolean pluginInstalled) {
        final Map<Integer, Pair<Float, Long>> snapshotCopy =
                readingsBySignalId != null ? new HashMap<>(readingsBySignalId) : null;
        this.lastReadings = snapshotCopy;
        this.lastStatus = status;
        this.lastPluginInstalled = pluginInstalled;
        this.hasPendingRender = true;
        if (detached) {
            return;
        }
        if (Looper.myLooper() == Looper.getMainLooper()) {
            fpPaintTelemetry(snapshotCopy, status, pluginInstalled);
        } else {
            mainHandler.post(() -> {
                if (!detached) {
                    fpPaintTelemetry(snapshotCopy, status, pluginInstalled);
                }
            });
        }
    }

    @Override
    public void applyNight(boolean night) {
        this.nightMode = night;
        if (detached) {
            return;
        }
        if (Looper.myLooper() == Looper.getMainLooper()) {
            fpApplyTheme(night);
        } else {
            mainHandler.post(() -> {
                if (!detached) {
                    fpApplyTheme(night);
                }
            });
        }
    }

    void fpReplayStateOnAttach() {
        fpApplyTheme(this.nightMode);
        if (this.hasPendingRender) {
            fpPaintTelemetry(this.lastReadings, this.lastStatus, this.lastPluginInstalled);
        }
    }

    private void fpPaintTelemetry(Map<Integer, Pair<Float, Long>> readings, String status, boolean pluginInstalled) {
        long now = SystemClock.elapsedRealtime();

        if (!pluginInstalled) {
            statusPill.setText("未加载");
        } else if ("connected".equalsIgnoreCase(status)) {
            statusPill.setText("实时中");
        } else if ("connecting".equalsIgnoreCase(status)) {
            statusPill.setText("连接中");
        } else if ("unavailable".equalsIgnoreCase(status)) {
            statusPill.setText("不可用");
        } else {
            statusPill.setText("待机");
        }

        Float speedMps = fpResolveMetric(readings, SignalCatalog.SENSOR_SPEED, now, SPEED_STALE_MS);
        speedValue.setText(speedMps != null ? String.format(Locale.US, "%.0f", speedMps * 3.6f) : "--");

        Float battery = fpResolveMetric(readings, SignalCatalog.SENSOR_BATTERY_SOC, now, SIGNAL_STALE_MS);
        batteryValue.setText(battery != null ? String.format(Locale.US, "%.0f%%", battery) : "--");

        Float range = fpResolveMetric(readings, SignalCatalog.SENSOR_RANGE, now, SIGNAL_STALE_MS);
        rangeValue.setText(range != null ? String.format(Locale.US, "%.0f km", range) : "--");

        Float odo = fpResolveMetric(readings, SignalCatalog.SENSOR_ODOMETER, now, SIGNAL_STALE_MS);
        odoValue.setText(odo != null ? String.format(Locale.US, "%,.0f km", odo) : "--");

        Float outTemp = fpResolveMetric(readings, SignalCatalog.SENSOR_OUTSIDE_TEMP, now, SIGNAL_STALE_MS);
        outTempValue.setText(outTemp != null ? String.format(Locale.US, "%.1f°C", outTemp) : "--");

        Float inTemp = fpResolveMetric(readings, SignalCatalog.SENSOR_INSIDE_TEMP, now, SIGNAL_STALE_MS);
        inTempValue.setText(inTemp != null ? String.format(Locale.US, "%.1f°C", inTemp) : "--");

        int[] tireIds = new int[]{
                SignalCatalog.SENSOR_TIRE_FL,
                SignalCatalog.SENSOR_TIRE_FR,
                SignalCatalog.SENSOR_TIRE_RL,
                SignalCatalog.SENSOR_TIRE_RR
        };
        int primaryColor = nightMode ? PRIMARY_DARK : PRIMARY_LIGHT;
        for (int i = 0; i < 4; i++) {
            Float kpa = fpResolveMetric(readings, tireIds[i], now, SIGNAL_STALE_MS);
            if (kpa != null) {
                tireValues[i].setText(String.format(Locale.US, "%.2f", kpa / 100.0f));
                boolean abnormal = kpa < TIRE_LOW_KPA || kpa > TIRE_HIGH_KPA;
                tireAbnormal[i] = abnormal;
                tireValues[i].setTextColor(abnormal ? TIRE_WARN_COLOR : primaryColor);
            } else {
                tireAbnormal[i] = false;
                tireValues[i].setText("--");
                tireValues[i].setTextColor(primaryColor);
            }
        }
    }

    private void fpApplyTheme(boolean night) {
        this.nightMode = night;
        // 统一对齐 FreePlay 极光液态碳黑（Aurora Liquid Carbon）视觉色板
        int primary = night ? PRIMARY_DARK : PRIMARY_LIGHT;
        int secondary = night ? Color.rgb(143, 160, 181) : Color.rgb(71, 85, 105);
        int accent = night ? Color.rgb(56, 232, 198) : Color.rgb(13, 148, 136);
        int cardBg = night ? Color.argb(232, 17, 24, 36) : Color.argb(244, 255, 255, 255);
        int cardStroke = night ? Color.argb(42, 140, 234, 216) : Color.argb(36, 15, 23, 42);
        int cellBg = night ? Color.argb(226, 22, 31, 46) : Color.argb(242, 238, 244, 249);
        int pillBg = night ? Color.argb(46, 56, 232, 198) : Color.argb(34, 13, 148, 136);
        int pillStroke = night ? Color.argb(96, 56, 232, 198) : Color.argb(86, 13, 148, 136);
        int btnBg = night ? Color.argb(230, 23, 31, 44) : Color.argb(238, 236, 242, 248);

        titleText.setTextColor(primary);
        statusPill.setTextColor(accent);
        statusPill.setBackground(fpMakeRoundedBg(pillBg, pillStroke, dp(10)));
        collapseBtn.setTextColor(primary);
        collapseBtn.setBackground(fpMakeRoundedBg(btnBg, cardStroke, dp(10)));

        speedCard.setBackground(fpMakeRoundedBg(cardBg, cardStroke, dp(16)));
        energyCard.setBackground(fpMakeRoundedBg(cardBg, cardStroke, dp(16)));
        tempCard.setBackground(fpMakeRoundedBg(cardBg, cardStroke, dp(16)));
        tireCard.setBackground(fpMakeRoundedBg(cardBg, cardStroke, dp(16)));

        speedLabel.setTextColor(secondary);
        speedValue.setTextColor(accent);
        speedUnit.setTextColor(secondary);

        batteryLabel.setTextColor(secondary);
        batteryValue.setTextColor(primary);
        rangeLabel.setTextColor(secondary);
        rangeValue.setTextColor(primary);
        odoLabel.setTextColor(secondary);
        odoValue.setTextColor(primary);

        outTempLabel.setTextColor(secondary);
        outTempValue.setTextColor(primary);
        inTempLabel.setTextColor(secondary);
        inTempValue.setTextColor(primary);

        tireHeader.setTextColor(secondary);
        for (int i = 0; i < 4; i++) {
            tireCells[i].setBackground(fpMakeRoundedBg(cellBg, cardStroke, dp(12)));
            tireLabels[i].setTextColor(secondary);
            tireValues[i].setTextColor(tireAbnormal[i] ? TIRE_WARN_COLOR : primary);
        }
    }

    private Float fpResolveMetric(Map<Integer, Pair<Float, Long>> readings, int signalId, long now, long maxAgeMs) {
        if (readings == null) {
            return null;
        }
        Pair<Float, Long> entry = readings.get(signalId);
        if (entry == null || entry.getFirst() == null || entry.getSecond() == null) {
            return null;
        }
        long age = now - entry.getSecond();
        if (age < 0L || age > maxAgeMs) {
            return null;
        }
        float val = entry.getFirst();
        return Float.isFinite(val) ? val : null;
    }

    private LinearLayout fpMakeCard() {
        LinearLayout card = new LinearLayout(context);
        int p = dp(12);
        card.setPadding(p, p, p, p);
        return card;
    }

    private TextView fpMakeText(String text, float sp, boolean bold) {
        TextView tv = new TextView(context);
        tv.setText(text);
        tv.setTextSize(TypedValue.COMPLEX_UNIT_SP, sp);
        if (bold) {
            tv.setTypeface(Typeface.DEFAULT_BOLD);
        }
        return tv;
    }

    private GradientDrawable fpMakeRoundedBg(int color, int strokeColor, int radiusPx) {
        GradientDrawable d = new GradientDrawable();
        d.setColor(color);
        d.setCornerRadius(radiusPx);
        d.setStroke(Math.max(1, dp(1)), strokeColor);
        return d;
    }

    private int dp(int value) {
        float density = 1.0f;
        if (context.getResources() != null && context.getResources().getDisplayMetrics() != null) {
            density = context.getResources().getDisplayMetrics().density;
        }
        return Math.round(value * density);
    }

    private LinearLayout.LayoutParams fpMatchWrapParams(int l, int t, int r, int b) {
        LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT);
        lp.setMargins(l, t, r, b);
        return lp;
    }

    private LinearLayout.LayoutParams fpWrapParams(int l, int t, int r, int b) {
        LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.WRAP_CONTENT,
                LinearLayout.LayoutParams.WRAP_CONTENT);
        lp.setMargins(l, t, r, b);
        return lp;
    }

    /** 静态内部类避免隐式持有外层强引用，脱离窗口时标记 detached 并清理主线程未执行回调。 */
    private static final class DetachCleanupListener implements View.OnAttachStateChangeListener {
        private final java.lang.ref.WeakReference<CabinStatusPanel> ownerRef;
        private final Handler handler;

        DetachCleanupListener(CabinStatusPanel owner, Handler handler) {
            this.ownerRef = new java.lang.ref.WeakReference<>(owner);
            this.handler = handler;
        }

        @Override
        public void onViewAttachedToWindow(View v) {
            CabinStatusPanel owner = ownerRef.get();
            if (owner != null) {
                owner.detached = false;
                owner.fpReplayStateOnAttach();
            }
        }

        @Override
        public void onViewDetachedFromWindow(View v) {
            CabinStatusPanel owner = ownerRef.get();
            if (owner != null) {
                owner.detached = true;
            }
            handler.removeCallbacksAndMessages(null);
        }
    }
}
