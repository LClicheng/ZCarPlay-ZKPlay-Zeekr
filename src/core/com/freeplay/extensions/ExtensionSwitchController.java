package com.freeplay.extensions;

import android.app.Activity;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.util.Log;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import android.widget.LinearLayout;
import android.widget.Switch;
import android.widget.TextView;
import android.widget.Toast;

import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;

/**
 * 内置扩展热开关控制器（对齐极光液态碳黑 Aurora Liquid Carbon 视觉规范）：
 * - 在「设置 → 扩展」顶部呈现全部 10 项内置扩展的独立启用/禁用开关（车机宽屏自动双列、窄屏单列）；
 * - 关闭扩展：持久化 disabled_<extId>=true 并热卸载（removeExtension -> onPluginDetach 释放线程/浮层/服务），重启后仍保持禁用；
 * - 打开扩展：持久化 disabled_<extId>=false 并从内置资产包热加载恢复（bootstrapSelfBundledExtensions），无需重启应用即刻生效；
 * - 全部操作串行排队并带并发防抖，确保开关切换稳定不崩溃。
 */
public final class ExtensionSwitchController {
    public static final String PREF_NAME = "fp_extension_toggles";
    public static final String KEY_PREFIX = "disabled_";

    public static final class ExtSpec {
        public final String extId;
        public final String titleZh;
        public final String titleEn;
        public final String descZh;
        public final String descEn;

        ExtSpec(String extId, String titleZh, String titleEn, String descZh, String descEn) {
            this.extId = extId;
            this.titleZh = titleZh;
            this.titleEn = titleEn;
            this.descZh = descZh;
            this.descEn = descEn;
        }
    }

    public static final ExtSpec[] BUILTIN_SPECS = new ExtSpec[] {
            new ExtSpec("music_surround_upmix", "多声道上混 · 环绕音效", "Surround Upmix",
                    "立体声实时上混 5.1 / 7.1 / 7.1.4 环绕声场", "Real-time 5.1 / 7.1 / 7.1.4 surround upmix"),
            new ExtSpec("car_dsp_eq", "声学引擎（Car DSP EQ）", "Acoustic Engine (DSP EQ)",
                    "10 段参量均衡器、声场聚焦与随速音量", "10-band parametric EQ, focus & speed volume"),
            new ExtSpec("spatial_audio_dolby", "空间音频 · 杜比全景声", "Spatial Audio & Dolby Atmos",
                    "原生 APAC 空间音频与 Dolby Atmos 解码", "Native APAC spatial & Dolby Atmos decoding"),
            new ExtSpec("blind_spot_assist", "转向补盲", "Blind-Spot Assist",
                    "打灯自动弹出侧视鱼眼正畸影像与低速画中画", "Turn-signal side camera & low-speed PiP"),
            new ExtSpec("streaming_mirror", "流媒体后视镜", "Streaming Mirror",
                    "1080p 车载摄像头实时输出与副屏常驻", "Live 1080p rear camera & secondary display"),
            new ExtSpec("vehicle_telemetry_gps", "车况数据与 GPS / 轮速", "Vehicle Telemetry & GPS",
                    "电量/续航/胎压面板与 CarPlay 轮速融合定位", "EV dashboard & wheel-speed navigation fusion"),
            new ExtSpec("airplay_cinema", "AirPlay 影院", "AirPlay Cinema",
                    "iPhone 无线镜像、DLNA 投屏与影院音效", "iPhone mirroring, DLNA cast & cinema audio"),
            new ExtSpec("secondary_cast", "副驾 / 后排投屏", "Secondary Cast",
                    "将车机应用投射至副驾屏或后排娱乐屏", "Cast apps to passenger or rear screens"),
            new ExtSpec("performance_test", "性能测试", "Performance Test",
                    "0-100 加速、制动、赛道计时与模拟声浪", "0-100, braking, lap timer & sound synth"),
            new ExtSpec("megaphone", "车外喊话", "Exterior Megaphone",
                    "车内麦克风直通车外扬声器，无车速限制", "Cabin mic to exterior speaker, no speed cap")
    };

    private static final Handler MAIN_HANDLER = new Handler(Looper.getMainLooper());
    private static final Set<String> IN_FLIGHT = Collections.synchronizedSet(new HashSet<String>());
    private static volatile boolean panelExpanded = true;
    private static final ExecutorService WORKER = Executors.newSingleThreadExecutor(new ThreadFactory() {
        @Override
        public Thread newThread(Runnable r) {
            Thread t = new Thread(r, "fp-ext-toggle");
            t.setDaemon(true);
            return t;
        }
    });

    private ExtensionSwitchController() {
    }

    public static String fpPrefKeyFor(String extId) {
        if (extId == null) {
            return "";
        }
        String trimmed = extId.trim();
        return trimmed.isEmpty() ? "" : KEY_PREFIX + trimmed;
    }

    public static boolean fpIsDisabled(Context context, String extId) {
        String key = fpPrefKeyFor(extId);
        if (context == null || key.isEmpty()) {
            return false;
        }
        try {
            Context app = context.getApplicationContext();
            SharedPreferences sp = (app != null ? app : context).getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);
            return sp != null && sp.getBoolean(key, false);
        } catch (Throwable ignored) {
            return false;
        }
    }

    public static boolean fpPersistEnabled(Context context, String extId, boolean enabled) {
        String key = fpPrefKeyFor(extId);
        if (context == null || key.isEmpty()) {
            return false;
        }
        try {
            Context app = context.getApplicationContext();
            SharedPreferences sp = (app != null ? app : context).getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);
            if (sp != null) {
                return sp.edit().putBoolean(key, !enabled).commit();
            }
        } catch (Throwable ignored) {
        }
        return false;
    }

    public static int fpCountEnabled(Context context) {
        int count = 0;
        for (ExtSpec spec : BUILTIN_SPECS) {
            if (!fpIsDisabled(context, spec.extId)) {
                count++;
            }
        }
        return count;
    }

    /** 检查当前是否所有扩展均未加载（供 extensionsSettings 避免渲染已失效的“前往扩展中心”空态卡）。 */
    public static boolean fpHasAnyLoadedExtension() {
        try {
            Class<?> regCls = Class.forName("com.zcplay.plugin.sdk.PluginRegistry");
            Object reg = regCls.getField("INSTANCE").get(null);
            Object loaded = regCls.getMethod("loadedPlugins").invoke(reg);
            if (loaded instanceof Collection) {
                return !((Collection<?>) loaded).isEmpty();
            }
        } catch (Throwable ignored) {
        }
        return true;
    }

    /** 在「设置 → 扩展」页面顶部挂载内置扩展启用/禁用开关卡片。 */
    public static void fpAttachExtensionManagerCard(
            final Activity activity,
            final LinearLayout container,
            final boolean dark,
            final boolean zh) {
        if (activity == null || container == null) {
            return;
        }
        try {
            View existing = container.findViewWithTag("fp_ext_toggle_manager_card");
            if (existing != null) {
                container.removeView(existing);
            }

            final int cardFill = dark ? 0xE8101824 : 0xF7FFFFFF;
            final int cardStroke = dark ? 0x3A38E8C6 : 0x330D9488;
            final int rowFill = dark ? 0xFF152030 : 0xFFF3F7FA;
            final int rowStroke = dark ? 0x2494A3B8 : 0x2464748B;
            final int rowDisabledFill = dark ? 0x88101722 : 0xFFF8FAFC;
            final int titleColor = dark ? 0xFFF1F6FA : 0xFF0F172A;
            final int mutedColor = dark ? 0xFF8FA0B5 : 0xFF475569;
            final int accentText = dark ? 0xFF5EF4D7 : 0xFF0F766E;
            final int accentFill = dark ? 0x2438E8C6 : 0x1A0D9488;
            final int accentStroke = dark ? 0x5538E8C6 : 0x4D0D9488;
            final int offBadgeFill = dark ? 0x2664748B : 0x1E64748B;
            final int offBadgeText = dark ? 0xFF94A3B8 : 0xFF64748B;

            LinearLayout card = new LinearLayout(activity);
            card.setTag("fp_ext_toggle_manager_card");
            card.setOrientation(LinearLayout.VERTICAL);
            card.setBackground(fpRoundedBox(activity, cardFill, cardStroke, 18));
            card.setPadding(fpDp(activity, 18), fpDp(activity, 16), fpDp(activity, 18), fpDp(activity, 16));

            // 头部行：标题 + 已启用计数 + 全部启用按钮 + 收起/展开按钮
            LinearLayout header = new LinearLayout(activity);
            header.setOrientation(LinearLayout.HORIZONTAL);
            header.setGravity(Gravity.CENTER_VERTICAL);

            LinearLayout titleCol = new LinearLayout(activity);
            titleCol.setOrientation(LinearLayout.VERTICAL);
            LinearLayout.LayoutParams titleColLp = new LinearLayout.LayoutParams(
                    0, ViewGroup.LayoutParams.WRAP_CONTENT, 1.0f);

            int enabledCount = fpCountEnabled(activity);
            TextView heading = new TextView(activity);
            heading.setText(zh
                    ? ("内置扩展开关（" + enabledCount + "/" + BUILTIN_SPECS.length + " 已启用）")
                    : ("Built-in Extension Switches (" + enabledCount + "/" + BUILTIN_SPECS.length + " enabled)"));
            heading.setTextSize(TypedValue.COMPLEX_UNIT_SP, 16.5f);
            heading.setTypeface(Typeface.DEFAULT_BOLD);
            heading.setTextColor(titleColor);
            titleCol.addView(heading);

            TextView subtitle = new TextView(activity);
            subtitle.setText(zh
                    ? "按需关闭不用的扩展可立即释放内存与后台资源，重启后保持生效"
                    : "Disable unused extensions to free memory immediately; persists across restarts");
            subtitle.setTextSize(TypedValue.COMPLEX_UNIT_SP, 12.5f);
            subtitle.setTextColor(mutedColor);
            LinearLayout.LayoutParams subLp = new LinearLayout.LayoutParams(
                    ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
            subLp.topMargin = fpDp(activity, 3);
            titleCol.addView(subtitle, subLp);
            header.addView(titleCol, titleColLp);

            if (enabledCount < BUILTIN_SPECS.length) {
                final TextView enableAllBtn = fpMakePillButton(
                        activity,
                        zh ? "全部启用" : "Enable All",
                        accentText, accentFill, accentStroke);
                enableAllBtn.setTag("fp_ext_enable_all_btn");
                enableAllBtn.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        enableAllBtn.setEnabled(false);
                        enableAllBtn.setText(zh ? "启用中..." : "Enabling...");
                        fpEnableAllAsync(activity, zh);
                    }
                });
                LinearLayout.LayoutParams eaLp = new LinearLayout.LayoutParams(
                        ViewGroup.LayoutParams.WRAP_CONTENT, fpDp(activity, 36));
                eaLp.setMarginEnd(fpDp(activity, 8));
                header.addView(enableAllBtn, eaLp);
            }

            final TextView foldBtn = fpMakePillButton(
                    activity,
                    panelExpanded ? (zh ? "收起" : "Collapse") : (zh ? "展开管理" : "Manage"),
                    mutedColor, offBadgeFill, rowStroke);
            foldBtn.setTag("fp_ext_fold_btn");
            header.addView(foldBtn, new LinearLayout.LayoutParams(
                    ViewGroup.LayoutParams.WRAP_CONTENT, fpDp(activity, 36)));

            card.addView(header, new LinearLayout.LayoutParams(
                    ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT));

            // 扩展列表容器（宽屏 >= 680dp 自动双列网格，窄屏单列）
            final LinearLayout listHost = new LinearLayout(activity);
            listHost.setOrientation(LinearLayout.VERTICAL);
            listHost.setVisibility(panelExpanded ? View.VISIBLE : View.GONE);
            LinearLayout.LayoutParams listLp = new LinearLayout.LayoutParams(
                    ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
            listLp.topMargin = fpDp(activity, 14);

            boolean twoColumns = activity.getResources().getConfiguration().screenWidthDp >= 680;
            if (twoColumns) {
                for (int i = 0; i < BUILTIN_SPECS.length; i += 2) {
                    LinearLayout pairRow = new LinearLayout(activity);
                    pairRow.setOrientation(LinearLayout.HORIZONTAL);
                    pairRow.setBaselineAligned(false);

                    View left = fpBuildExtensionRow(
                            activity, BUILTIN_SPECS[i], dark, zh,
                            rowFill, rowDisabledFill, rowStroke, titleColor, mutedColor,
                            accentText, accentFill, offBadgeText, offBadgeFill);
                    LinearLayout.LayoutParams leftLp = new LinearLayout.LayoutParams(
                            0, ViewGroup.LayoutParams.MATCH_PARENT, 1.0f);
                    leftLp.setMarginEnd(fpDp(activity, 10));
                    pairRow.addView(left, leftLp);

                    if (i + 1 < BUILTIN_SPECS.length) {
                        View right = fpBuildExtensionRow(
                                activity, BUILTIN_SPECS[i + 1], dark, zh,
                                rowFill, rowDisabledFill, rowStroke, titleColor, mutedColor,
                                accentText, accentFill, offBadgeText, offBadgeFill);
                        LinearLayout.LayoutParams rightLp = new LinearLayout.LayoutParams(
                                0, ViewGroup.LayoutParams.MATCH_PARENT, 1.0f);
                        pairRow.addView(right, rightLp);
                    } else {
                        View spacer = new View(activity);
                        pairRow.addView(spacer, new LinearLayout.LayoutParams(0, 1, 1.0f));
                    }

                    LinearLayout.LayoutParams pLp = new LinearLayout.LayoutParams(
                            ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
                    if (i > 0) {
                        pLp.topMargin = fpDp(activity, 8);
                    }
                    listHost.addView(pairRow, pLp);
                }
            } else {
                for (int i = 0; i < BUILTIN_SPECS.length; i++) {
                    View row = fpBuildExtensionRow(
                            activity, BUILTIN_SPECS[i], dark, zh,
                            rowFill, rowDisabledFill, rowStroke, titleColor, mutedColor,
                            accentText, accentFill, offBadgeText, offBadgeFill);
                    LinearLayout.LayoutParams rLp = new LinearLayout.LayoutParams(
                            ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
                    if (i > 0) {
                        rLp.topMargin = fpDp(activity, 8);
                    }
                    listHost.addView(row, rLp);
                }
            }
            card.addView(listHost, listLp);

            foldBtn.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    panelExpanded = !panelExpanded;
                    listHost.setVisibility(panelExpanded ? View.VISIBLE : View.GONE);
                    foldBtn.setText(panelExpanded
                            ? (zh ? "收起" : "Collapse")
                            : (zh ? "展开管理" : "Manage"));
                }
            });

            if (enabledCount == 0) {
                TextView emptyTip = new TextView(activity);
                emptyTip.setText(zh
                        ? "当前所有内置扩展均已关闭，核心 CarPlay 连接不受影响；打开上方开关即可随时热启用。"
                        : "All built-in extensions are currently disabled. Core CarPlay continues to work normally.");
                emptyTip.setTextSize(TypedValue.COMPLEX_UNIT_SP, 13f);
                emptyTip.setTextColor(mutedColor);
                LinearLayout.LayoutParams tipLp = new LinearLayout.LayoutParams(
                        ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
                tipLp.topMargin = fpDp(activity, 12);
                card.addView(emptyTip, tipLp);
            }

            LinearLayout.LayoutParams cardLp = new LinearLayout.LayoutParams(
                    ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
            cardLp.bottomMargin = fpDp(activity, 16);
            container.addView(card, cardLp);
        } catch (Throwable ignored) {
        }
    }

    private static View fpBuildExtensionRow(
            final Activity activity,
            final ExtSpec spec,
            final boolean dark,
            final boolean zh,
            int rowFill,
            int rowDisabledFill,
            int rowStroke,
            int titleColor,
            int mutedColor,
            int accentText,
            int accentFill,
            int offBadgeText,
            int offBadgeFill) {
        final boolean enabled = !fpIsDisabled(activity, spec.extId);
        final boolean busy = IN_FLIGHT.contains(spec.extId);

        LinearLayout row = new LinearLayout(activity);
        row.setOrientation(LinearLayout.HORIZONTAL);
        row.setGravity(Gravity.CENTER_VERTICAL);
        row.setBackground(fpRoundedBox(activity, enabled ? rowFill : rowDisabledFill, rowStroke, 13));
        row.setPadding(fpDp(activity, 14), fpDp(activity, 11), fpDp(activity, 12), fpDp(activity, 11));

        LinearLayout info = new LinearLayout(activity);
        info.setOrientation(LinearLayout.VERTICAL);

        LinearLayout topLine = new LinearLayout(activity);
        topLine.setOrientation(LinearLayout.HORIZONTAL);
        topLine.setGravity(Gravity.CENTER_VERTICAL);

        TextView nameTv = new TextView(activity);
        nameTv.setText(zh ? spec.titleZh : spec.titleEn);
        nameTv.setTextSize(TypedValue.COMPLEX_UNIT_SP, 14.5f);
        nameTv.setTypeface(Typeface.DEFAULT_BOLD);
        nameTv.setTextColor(enabled ? titleColor : mutedColor);
        nameTv.setSingleLine(true);
        topLine.addView(nameTv, new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.WRAP_CONTENT, ViewGroup.LayoutParams.WRAP_CONTENT));

        final TextView badge = new TextView(activity);
        if (busy) {
            badge.setText(zh ? "切换中" : "Updating");
            badge.setTextColor(accentText);
            badge.setBackground(fpRoundedBox(activity, accentFill, 0, 7));
        } else if (enabled) {
            badge.setText(zh ? "已启用" : "ON");
            badge.setTextColor(accentText);
            badge.setBackground(fpRoundedBox(activity, accentFill, 0, 7));
        } else {
            badge.setText(zh ? "已禁用" : "OFF");
            badge.setTextColor(offBadgeText);
            badge.setBackground(fpRoundedBox(activity, offBadgeFill, 0, 7));
        }
        badge.setTextSize(TypedValue.COMPLEX_UNIT_SP, 11f);
        badge.setTypeface(Typeface.DEFAULT_BOLD);
        badge.setPadding(fpDp(activity, 7), fpDp(activity, 2), fpDp(activity, 7), fpDp(activity, 2));
        LinearLayout.LayoutParams bLp = new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.WRAP_CONTENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        bLp.setMarginStart(fpDp(activity, 8));
        topLine.addView(badge, bLp);

        info.addView(topLine, new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT));

        TextView descTv = new TextView(activity);
        descTv.setText(zh ? spec.descZh : spec.descEn);
        descTv.setTextSize(TypedValue.COMPLEX_UNIT_SP, 12f);
        descTv.setTextColor(mutedColor);
        descTv.setMaxLines(2);
        LinearLayout.LayoutParams dLp = new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        dLp.topMargin = fpDp(activity, 3);
        info.addView(descTv, dLp);

        LinearLayout.LayoutParams infoLp = new LinearLayout.LayoutParams(
                0, ViewGroup.LayoutParams.WRAP_CONTENT, 1.0f);
        infoLp.setMarginEnd(fpDp(activity, 10));
        row.addView(info, infoLp);

        final Switch sw = new Switch(activity);
        sw.setTag("fp_ext_switch_" + spec.extId);
        sw.setContentDescription("switch_" + spec.extId);
        sw.setChecked(enabled);
        sw.setEnabled(!busy);
        fpStyleSwitch(sw, dark);
        sw.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
                if (!IN_FLIGHT.add(spec.extId)) {
                    return;
                }
                sw.setEnabled(false);
                badge.setText(isChecked ? (zh ? "加载中..." : "Loading...") : (zh ? "卸载中..." : "Disabling..."));
                fpToggleSingleAsync(activity, spec, isChecked, zh);
            }
        });
        row.addView(sw, new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.WRAP_CONTENT, ViewGroup.LayoutParams.WRAP_CONTENT));

        return row;
    }

    private static void fpToggleSingleAsync(
            final Activity activity,
            final ExtSpec spec,
            final boolean targetEnabled,
            final boolean zh) {
        final Context app = activity.getApplicationContext();
        WORKER.execute(new Runnable() {
            @Override
            public void run() {
                long startMs = SystemClock.elapsedRealtime();
                boolean persisted = false;
                boolean ok = false;
                try {
                    persisted = fpPersistEnabled(app, spec.extId, targetEnabled);
                    if (persisted) {
                        if (targetEnabled) {
                            fpLoadBundledExtensionsReflect(app);
                            ok = fpIsExtensionLoadedReflect(spec.extId);
                        } else {
                            fpRemoveExtensionReflect(app, spec.extId);
                            ok = !fpIsExtensionLoadedReflect(spec.extId);
                        }
                    }
                } catch (Throwable t) {
                    Log.w("FreePlayExt", "toggle failed: " + spec.extId + " -> " + targetEnabled, t);
                } finally {
                    long elapsedMs = Math.max(0L, SystemClock.elapsedRealtime() - startMs);
                    Log.i("FreePlayExt", "toggle " + spec.extId + " enabled=" + targetEnabled
                            + " persisted=" + persisted + " hotOk=" + ok + " elapsedMs=" + elapsedMs);
                    // 务必先移除 IN_FLIGHT 再通知 PluginRegistry 重绘，避免 80ms 防抖回调读到 busy=true 导致开关永久灰置
                    IN_FLIGHT.remove(spec.extId);
                    fpNotifyRegistryChangedReflect();
                    try {
                        com.freeplay.analytics.FreePlayAnalytics.fpReportExtensionToggle(
                                app, spec.extId, targetEnabled, ok, elapsedMs);
                    } catch (Throwable ignored) {
                    }
                    final boolean finalOk = ok;
                    final boolean finalPersisted = persisted;
                    MAIN_HANDLER.post(new Runnable() {
                        @Override
                        public void run() {
                            if (activity.isFinishing() || activity.isDestroyed()) {
                                return;
                            }
                            String name = zh ? spec.titleZh : spec.titleEn;
                            String msg;
                            if (!finalPersisted) {
                                msg = zh ? ("保存「" + name + "」开关状态失败") : ("Failed to save switch state for " + name);
                            } else if (targetEnabled) {
                                msg = finalOk
                                        ? (zh ? ("已启用「" + name + "」") : ("Enabled " + name))
                                        : (zh ? ("已开启「" + name + "」，重启后生效") : ("Enabled " + name + " (takes effect on restart)"));
                            } else {
                                msg = finalOk
                                        ? (zh ? ("已禁用「" + name + "」") : ("Disabled " + name))
                                        : (zh ? ("已标记禁用「" + name + "」，重启后生效") : ("Marked " + name + " disabled (takes effect on restart)"));
                            }
                            Toast.makeText(activity, msg, Toast.LENGTH_SHORT).show();
                        }
                    });
                }
            }
        });
    }

    private static void fpEnableAllAsync(final Activity activity, final boolean zh) {
        final Context app = activity.getApplicationContext();
        final Set<String> reserved = new HashSet<String>();
        for (ExtSpec spec : BUILTIN_SPECS) {
            if (IN_FLIGHT.add(spec.extId)) {
                reserved.add(spec.extId);
            }
        }
        if (reserved.isEmpty()) {
            return;
        }
        WORKER.execute(new Runnable() {
            @Override
            public void run() {
                long startMs = SystemClock.elapsedRealtime();
                boolean allPersisted = true;
                int loadedAfter = 0;
                boolean ok = false;
                try {
                    for (ExtSpec spec : BUILTIN_SPECS) {
                        if (!fpPersistEnabled(app, spec.extId, true)) {
                            allPersisted = false;
                        }
                    }
                    fpLoadBundledExtensionsReflect(app);
                    for (ExtSpec spec : BUILTIN_SPECS) {
                        if (fpIsExtensionLoadedReflect(spec.extId)) {
                            loadedAfter++;
                        }
                    }
                    ok = allPersisted && (loadedAfter == BUILTIN_SPECS.length);
                } catch (Throwable t) {
                    Log.w("FreePlayExt", "enableAll failed", t);
                } finally {
                    long elapsedMs = Math.max(0L, SystemClock.elapsedRealtime() - startMs);
                    Log.i("FreePlayExt", "enableAll hotOk=" + ok + " loaded=" + loadedAfter
                            + "/" + BUILTIN_SPECS.length + " elapsedMs=" + elapsedMs);
                    for (String id : reserved) {
                        IN_FLIGHT.remove(id);
                    }
                    fpNotifyRegistryChangedReflect();
                    try {
                        com.freeplay.analytics.FreePlayAnalytics.fpReportExtensionToggle(
                                app, "all", true, ok, elapsedMs);
                    } catch (Throwable ignored) {
                    }
                    final boolean finalOk = ok;
                    final int finalLoaded = loadedAfter;
                    MAIN_HANDLER.post(new Runnable() {
                        @Override
                        public void run() {
                            if (!activity.isFinishing() && !activity.isDestroyed()) {
                                String msg = finalOk
                                        ? (zh ? "已重新启用全部 10 项内置扩展" : "All 10 built-in extensions enabled")
                                        : (zh ? ("已启用 " + finalLoaded + "/" + BUILTIN_SPECS.length + " 项扩展，其余将在重启后生效")
                                        : ("Enabled " + finalLoaded + "/" + BUILTIN_SPECS.length + " extensions (rest take effect on restart)"));
                                Toast.makeText(activity, msg, Toast.LENGTH_SHORT).show();
                            }
                        }
                    });
                }
            }
        });
    }

    private static boolean fpIsExtensionLoadedReflect(String extId) {
        if (extId == null || extId.isEmpty()) {
            return false;
        }
        try {
            Class<?> regCls = Class.forName("com.zcplay.plugin.sdk.PluginRegistry");
            Object reg = regCls.getField("INSTANCE").get(null);
            Object loaded = regCls.getMethod("loadedPlugins").invoke(reg);
            if (loaded instanceof Collection) {
                for (Object item : (Collection<?>) loaded) {
                    if (item == null) continue;
                    Object id = item.getClass().getMethod("getExtensionId").invoke(item);
                    if (extId.equals(id)) {
                        return true;
                    }
                }
            }
        } catch (Throwable ignored) {
        }
        return false;
    }

    private static boolean fpRemoveExtensionReflect(Context app, String extId) {
        try {
            Class<?> cblCls = Class.forName("com.zcplay.shell.runtime.CoreBootLoader");
            Object cbl = cblCls.getField("INSTANCE").get(null);
            Method rm = cblCls.getMethod("removeExtension", Context.class, String.class);
            rm.invoke(cbl, app, extId);
            return true;
        } catch (Throwable ignored) {
            return false;
        }
    }

    private static boolean fpLoadBundledExtensionsReflect(Context app) {
        try {
            Class<?> cblCls = Class.forName("com.zcplay.shell.runtime.CoreBootLoader");
            Object cbl = cblCls.getField("INSTANCE").get(null);
            Method defaultHost = cblCls.getMethod("defaultPluginHost", Context.class);
            Object host = defaultHost.invoke(cbl, app);
            Class<?> hostCls = Class.forName("com.zcplay.plugin.sdk.PluginRuntimeHost");
            Method boot = cblCls.getMethod("bootstrapSelfBundledExtensions", Context.class, hostCls);
            boot.invoke(cbl, app, host);
            return true;
        } catch (Throwable ignored) {
            return false;
        }
    }

    private static void fpNotifyRegistryChangedReflect() {
        try {
            Class<?> regCls = Class.forName("com.zcplay.plugin.sdk.PluginRegistry");
            Object reg = regCls.getField("INSTANCE").get(null);
            Method notify = regCls.getMethod("notifySettingsChanged");
            notify.invoke(reg);
        } catch (Throwable ignored) {
        }
    }

    private static void fpStyleSwitch(Switch sw, boolean dark) {
        try {
            int[][] states = new int[][] {
                    new int[] { android.R.attr.state_checked },
                    new int[] {}
            };
            int thumbOn = dark ? 0xFF38E8C6 : 0xFF0D9488;
            int thumbOff = dark ? 0xFF94A3B8 : 0xFFCBD5E1;
            int trackOn = dark ? 0x5538E8C6 : 0x550D9488;
            int trackOff = dark ? 0x44475569 : 0x4494A3B8;
            sw.setThumbTintList(new ColorStateList(states, new int[] { thumbOn, thumbOff }));
            sw.setTrackTintList(new ColorStateList(states, new int[] { trackOn, trackOff }));
        } catch (Throwable ignored) {
        }
    }

    private static TextView fpMakePillButton(
            Context ctx, String text, int textColor, int fillColor, int strokeColor) {
        TextView btn = new TextView(ctx);
        btn.setText(text);
        btn.setTextSize(TypedValue.COMPLEX_UNIT_SP, 13f);
        btn.setTypeface(Typeface.DEFAULT_BOLD);
        btn.setTextColor(textColor);
        btn.setGravity(Gravity.CENTER);
        btn.setSingleLine(true);
        btn.setPadding(fpDp(ctx, 13), 0, fpDp(ctx, 13), 0);
        btn.setBackground(fpRoundedBox(ctx, fillColor, strokeColor, 10));
        btn.setClickable(true);
        btn.setFocusable(true);
        return btn;
    }

    private static GradientDrawable fpRoundedBox(Context ctx, int fill, int stroke, int radiusDp) {
        GradientDrawable d = new GradientDrawable();
        d.setColor(fill);
        d.setCornerRadius(fpDp(ctx, radiusDp));
        if (stroke != 0) {
            d.setStroke(Math.max(1, fpDp(ctx, 1)), stroke);
        }
        return d;
    }

    private static int fpDp(Context ctx, int dp) {
        float density = ctx.getResources().getDisplayMetrics().density;
        return Math.round(dp * density);
    }
}
