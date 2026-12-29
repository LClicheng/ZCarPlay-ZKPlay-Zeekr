package com.freeplay.analytics;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.text.Editable;
import android.text.InputFilter;
import android.text.TextWatcher;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import android.widget.Toast;

import com.freeplay.theme.AuroraDialogBuilder;

import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

/**
 * FreePlay 车机端原生意见反馈入口与弹窗控制器（对齐极光液态碳黑 Aurora Liquid Carbon 视觉系统）：
 * - 顶栏一键直达入口（首页顶栏「反馈」胶囊按钮）+「关于」与「诊断」设置页顶部入口卡片；
 * - 横屏车机（width >= 640dp）自动采用左右双栏免滚动座舱布局，竖屏自动切换纵向滚动布局；
 * - 支持多选问题分类标签、问题描述（上限 1000 字）、选填联系方式与“是否附带诊断日志”开关；
 * - 提交后直连 FreePlay 专属域名（四级优选加速），断网自动转入高优先级离线队列补传。
 */
public final class FeedbackDialogController {
    private static final String[] TAG_PRESETS = new String[] {
            "CarPlay连接",
            "音频/杜比/环绕",
            "转向补盲",
            "流媒体后视镜",
            "车况/轮速/导航",
            "车外喊话",
            "卡顿/闪退",
            "功能建议"
    };

    private static WeakReference<Dialog> activeDialogRef = new WeakReference<Dialog>(null);

    private FeedbackDialogController() {
    }

    /** 在首页顶栏操作区右侧前部挂载紧凑「反馈」直达胶囊按钮，1 步直达问题上报。 */
    public static void fpAttachHeaderFeedbackAction(
            Activity activity,
            LinearLayout headerRow,
            boolean dark) {
        if (activity == null || headerRow == null || !AnalyticsConfig.fpIsEnabled()) {
            return;
        }
        try {
            if (headerRow.findViewWithTag("fp_header_feedback_btn") != null) {
                return;
            }
            int childCount = headerRow.getChildCount();
            // 仅在首页顶栏（图标 + 标题 + 设置 + 昼夜 + 车机桌面 >= 5 项）插入，避免挤压向导页返回键
            if (childCount < 5) {
                return;
            }
            boolean compact = false;
            View lastChild = headerRow.getChildAt(childCount - 1);
            if (lastChild != null && lastChild.getLayoutParams() != null && lastChild.getLayoutParams().height > 0) {
                compact = lastChild.getLayoutParams().height <= fpDp(activity, 46);
            }
            int btnFill = dark ? 0x2238E8C6 : 0x1A0D9488;
            int btnStroke = dark ? 0x5538E8C6 : 0x4D0D9488;
            int btnText = dark ? 0xFF5EF4D7 : 0xFF0F766E;

            TextView btn = new TextView(activity);
            btn.setTag("fp_header_feedback_btn");
            btn.setContentDescription("fp_header_feedback_btn");
            btn.setText("反馈");
            btn.setTextSize(TypedValue.COMPLEX_UNIT_SP, compact ? 14f : 15f);
            btn.setTypeface(Typeface.DEFAULT_BOLD);
            btn.setTextColor(btnText);
            btn.setGravity(Gravity.CENTER);
            btn.setSingleLine(true);
            btn.setPadding(fpDp(activity, compact ? 14 : 18), 0, fpDp(activity, compact ? 14 : 18), 0);
            btn.setBackground(fpRoundedBox(activity, btnFill, btnStroke, 14));
            btn.setClickable(true);
            btn.setFocusable(true);
            btn.setOnClickListener(new OpenDialogClickListener(activity, dark));

            int h = fpDp(activity, compact ? 44 : 52);
            LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(
                    ViewGroup.LayoutParams.WRAP_CONTENT, h);
            lp.setMarginEnd(fpDp(activity, compact ? 8 : 10));
            headerRow.addView(btn, 2, lp);
        } catch (Throwable ignored) {
        }
    }

    /** 在「关于」页首张卡片内补充清晰的 FreePlay 全量内置扩展状态说明，替代原有无效的在线更新开关组。 */
    public static void fpPopulateCleanAboutCard(Activity activity, LinearLayout card, boolean dark) {
        if (activity == null || card == null) {
            return;
        }
        try {
            int titleColor = dark ? 0xFFF1F6FA : 0xFF0F172A;
            int mutedColor = dark ? 0xFF8FA0B5 : 0xFF475569;
            int badgeFill = dark ? 0x2238E8C6 : 0x1A0D9488;
            int badgeStroke = dark ? 0x4E38E8C6 : 0x450D9488;
            int badgeText = dark ? 0xFF5EF4D7 : 0xFF0F766E;

            TextView intro = new TextView(activity);
            intro.setText("面向新能源车机的独立 CarPlay / AirPlay 座舱互联套件，全部功能均已本地化集成，即装即用。");
            intro.setTextSize(TypedValue.COMPLEX_UNIT_SP, 15.5f);
            intro.setTextColor(titleColor);
            intro.setLineSpacing(fpDp(activity, 3), 1.0f);
            card.addView(intro);

            TextView pill = new TextView(activity);
            pill.setText("已内置 10 项全量扩展 v1.0 · 车辆总线纯只读访问");
            pill.setTextSize(TypedValue.COMPLEX_UNIT_SP, 13.5f);
            pill.setTypeface(Typeface.DEFAULT_BOLD);
            pill.setTextColor(badgeText);
            pill.setPadding(fpDp(activity, 12), fpDp(activity, 7), fpDp(activity, 12), fpDp(activity, 7));
            pill.setBackground(fpRoundedBox(activity, badgeFill, badgeStroke, 10));
            LinearLayout.LayoutParams pillLp = new LinearLayout.LayoutParams(
                    ViewGroup.LayoutParams.WRAP_CONTENT, ViewGroup.LayoutParams.WRAP_CONTENT);
            pillLp.topMargin = fpDp(activity, 12);
            pillLp.bottomMargin = fpDp(activity, 10);
            card.addView(pill, pillLp);

            TextView note = new TextView(activity);
            note.setText("包含：杜比全景声 · 7.1.4 环绕上混 · 10 段参量声学引擎 · 转向补盲 · 流媒体后视镜 · 车况与 GPS/轮速融合 · AirPlay 影院 · 副屏投屏 · 车外喊话 · 性能测试。");
            note.setTextSize(TypedValue.COMPLEX_UNIT_SP, 13.5f);
            note.setTextColor(mutedColor);
            note.setLineSpacing(fpDp(activity, 3), 1.0f);
            card.addView(note);

            if (AnalyticsConfig.fpIsUpdateEnabled()) {
                TextView checkUpdateBtn = new TextView(activity);
                checkUpdateBtn.setTag("fp_check_update_btn");
                checkUpdateBtn.setContentDescription("fp_check_update_btn");
                checkUpdateBtn.setText("检查版本更新");
                checkUpdateBtn.setTextSize(TypedValue.COMPLEX_UNIT_SP, 15f);
                checkUpdateBtn.setTypeface(Typeface.DEFAULT_BOLD);
                checkUpdateBtn.setTextColor(badgeText);
                checkUpdateBtn.setGravity(Gravity.CENTER);
                checkUpdateBtn.setMinHeight(fpDp(activity, 46));
                checkUpdateBtn.setPadding(fpDp(activity, 18), fpDp(activity, 10), fpDp(activity, 18), fpDp(activity, 10));
                checkUpdateBtn.setBackground(fpRoundedBox(activity, badgeFill, badgeStroke, 12));
                checkUpdateBtn.setClickable(true);
                checkUpdateBtn.setFocusable(true);
                checkUpdateBtn.setOnClickListener(new CheckUpdateClickListener(activity, dark));
                LinearLayout.LayoutParams uLp = new LinearLayout.LayoutParams(
                        ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
                uLp.topMargin = fpDp(activity, 14);
                card.addView(checkUpdateBtn, uLp);
            }
        } catch (Throwable ignored) {
        }
    }

    /** 在「关于」与「诊断」设置页内容容器中挂载「意见反馈与问题上报」入口卡片。 */
    public static void fpAttachFeedbackCard(Activity activity, LinearLayout content) {
        if (activity == null || content == null || !AnalyticsConfig.fpIsEnabled()) {
            return;
        }
        try {
            if (content.findViewWithTag("fp_feedback_card") != null) {
                return;
            }
            boolean dark = fpDetectDarkTheme(activity, content);

            int cardFill = dark ? 0xE6111824 : 0xF5FFFFFF;
            int cardStroke = dark ? 0x3A38E8C6 : 0x2E0D9488;
            int titleColor = dark ? 0xFFF1F6FA : 0xFF0F172A;
            int subColor = dark ? 0xFF8FA0B5 : 0xFF475569;
            int btnText = dark ? 0xFF061A18 : Color.WHITE;

            LinearLayout card = new LinearLayout(activity);
            card.setTag("fp_feedback_card");
            card.setOrientation(LinearLayout.VERTICAL);
            card.setBackground(fpRoundedBox(activity, cardFill, cardStroke, 16));
            card.setPadding(fpDp(activity, 20), fpDp(activity, 18), fpDp(activity, 20), fpDp(activity, 18));

            LinearLayout.LayoutParams cardLp = new LinearLayout.LayoutParams(
                    ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
            cardLp.topMargin = fpDp(activity, 6);
            cardLp.bottomMargin = fpDp(activity, 16);

            TextView titleView = new TextView(activity);
            titleView.setText("意见反馈与问题上报");
            titleView.setTextSize(TypedValue.COMPLEX_UNIT_SP, 18f);
            titleView.setTypeface(Typeface.DEFAULT_BOLD);
            titleView.setTextColor(titleColor);
            card.addView(titleView);

            TextView descView = new TextView(activity);
            descView.setText("遇到车型适配、CarPlay 连接、音频或扩展异常？可一键提交反馈并附带诊断日志，协助按车型快速修复。");
            descView.setTextSize(TypedValue.COMPLEX_UNIT_SP, 14f);
            descView.setTextColor(subColor);
            descView.setLineSpacing(fpDp(activity, 3), 1.0f);
            LinearLayout.LayoutParams descLp = new LinearLayout.LayoutParams(
                    ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
            descLp.topMargin = fpDp(activity, 8);
            descLp.bottomMargin = fpDp(activity, 14);
            card.addView(descView, descLp);

            TextView actionBtn = new TextView(activity);
            actionBtn.setTag("fp_open_feedback_btn");
            actionBtn.setContentDescription("fp_open_feedback_btn");
            actionBtn.setText("提交意见反馈");
            actionBtn.setTextSize(TypedValue.COMPLEX_UNIT_SP, 16f);
            actionBtn.setTypeface(Typeface.DEFAULT_BOLD);
            actionBtn.setTextColor(btnText);
            actionBtn.setGravity(Gravity.CENTER);
            actionBtn.setMinHeight(fpDp(activity, 50));
            actionBtn.setPadding(fpDp(activity, 20), fpDp(activity, 12), fpDp(activity, 20), fpDp(activity, 12));
            actionBtn.setBackground(fpPrimaryAccentButton(activity, dark, 12));
            actionBtn.setClickable(true);
            actionBtn.setFocusable(true);
            actionBtn.setOnClickListener(new OpenDialogClickListener(activity, dark));

            LinearLayout.LayoutParams btnLp = new LinearLayout.LayoutParams(
                    ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
            card.addView(actionBtn, btnLp);

            content.addView(card, cardLp);
        } catch (Throwable ignored) {
        }
    }

    /** 打开车机适配的极光液态碳黑意见反馈弹窗（横屏自动双栏免滚动，竖屏平滑纵向布局）。 */
    public static void fpShowFeedbackDialog(Activity activity, boolean dark) {
        if (activity == null || activity.isFinishing() || activity.isDestroyed() || !AnalyticsConfig.fpIsEnabled()) {
            return;
        }
        Dialog existing = activeDialogRef.get();
        if (existing != null && existing.isShowing()) {
            return;
        }
        try {
            boolean wideLandscape = activity.getResources().getConfiguration().screenWidthDp >= 640;

            int panelBgColor = dark ? 0xFF0C111B : 0xFFF8FAFC;
            int panelBorderColor = dark ? 0x4A38E8C6 : 0x330D9488;
            int surfaceColor = dark ? 0xFF141C29 : Color.WHITE;
            int borderColor = dark ? 0x2E8CEAD8 : 0xFFCBD5E1;
            int textPrimary = dark ? 0xFFF1F6FA : 0xFF0F172A;
            int textMuted = dark ? 0xFF8FA0B5 : 0xFF64748B;
            int accentColor = dark ? 0xFF38E8C6 : 0xFF0D9488;
            int onAccentColor = dark ? 0xFF061A18 : Color.WHITE;
            int warnColor = dark ? 0xFFFCA5A5 : 0xFFDC2626;

            ScrollView scroll = new ScrollView(activity);
            scroll.setFillViewport(true);
            scroll.setBackground(fpRoundedBox(activity, panelBgColor, panelBorderColor, 18));

            LinearLayout root = new LinearLayout(activity);
            root.setOrientation(LinearLayout.VERTICAL);
            root.setPadding(fpDp(activity, 20), fpDp(activity, 14), fpDp(activity, 20), fpDp(activity, 14));
            scroll.addView(root, new ViewGroup.LayoutParams(
                    ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT));

            // 顶部标题栏
            LinearLayout titleBar = new LinearLayout(activity);
            titleBar.setOrientation(LinearLayout.HORIZONTAL);
            titleBar.setGravity(Gravity.CENTER_VERTICAL);
            TextView header = new TextView(activity);
            header.setText("意见反馈");
            header.setTextSize(TypedValue.COMPLEX_UNIT_SP, 20f);
            header.setTypeface(Typeface.DEFAULT_BOLD);
            header.setTextColor(textPrimary);
            titleBar.addView(header);

            TextView badge = new TextView(activity);
            badge.setText("直达 ZCarPlay 专属通道");
            badge.setTextSize(TypedValue.COMPLEX_UNIT_SP, 12f);
            badge.setTypeface(Typeface.DEFAULT_BOLD);
            badge.setTextColor(accentColor);
            badge.setPadding(fpDp(activity, 10), fpDp(activity, 4), fpDp(activity, 10), fpDp(activity, 4));
            badge.setBackground(fpRoundedBox(activity, dark ? 0x2238E8C6 : 0x1A0D9488, dark ? 0x4A38E8C6 : 0x420D9488, 9));
            LinearLayout.LayoutParams badgeLp = new LinearLayout.LayoutParams(
                    ViewGroup.LayoutParams.WRAP_CONTENT, ViewGroup.LayoutParams.WRAP_CONTENT);
            badgeLp.leftMargin = fpDp(activity, 12);
            titleBar.addView(badge, badgeLp);
            root.addView(titleBar);

            TextView sub = new TextView(activity);
            sub.setText("勾选问题分类或简述现象即可提交，便于针对具体车型快速排查修复");
            sub.setTextSize(TypedValue.COMPLEX_UNIT_SP, 13.5f);
            sub.setTextColor(textMuted);
            LinearLayout.LayoutParams subLp = new LinearLayout.LayoutParams(
                    ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
            subLp.topMargin = fpDp(activity, 4);
            subLp.bottomMargin = fpDp(activity, 10);
            root.addView(sub, subLp);

            // 左栏：分类多选标签 + 诊断日志开关
            LinearLayout leftCol = new LinearLayout(activity);
            leftCol.setOrientation(LinearLayout.VERTICAL);

            TextView tagHeader = new TextView(activity);
            tagHeader.setText("问题分类（可多选）");
            tagHeader.setTextSize(TypedValue.COMPLEX_UNIT_SP, 14f);
            tagHeader.setTypeface(Typeface.DEFAULT_BOLD);
            tagHeader.setTextColor(textPrimary);
            leftCol.addView(tagHeader);

            final Set<String> selectedTags = new LinkedHashSet<String>();
            LinearLayout grid = new LinearLayout(activity);
            grid.setOrientation(LinearLayout.VERTICAL);
            LinearLayout.LayoutParams gridLp = new LinearLayout.LayoutParams(
                    ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
            gridLp.topMargin = fpDp(activity, 6);
            gridLp.bottomMargin = fpDp(activity, 8);

            for (int i = 0; i < TAG_PRESETS.length; i += 2) {
                LinearLayout row = new LinearLayout(activity);
                row.setOrientation(LinearLayout.HORIZONTAL);
                LinearLayout.LayoutParams rowLp = new LinearLayout.LayoutParams(
                        ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
                if (i > 0) {
                    rowLp.topMargin = fpDp(activity, 6);
                }
                for (int col = 0; col < 2; col++) {
                    int idx = i + col;
                    if (idx >= TAG_PRESETS.length) {
                        row.addView(new View(activity), new LinearLayout.LayoutParams(0, 1, 1f));
                        break;
                    }
                    String tagText = TAG_PRESETS[idx];
                    TextView chip = fpCreateTagChip(activity, tagText, dark, surfaceColor, borderColor, textPrimary, accentColor);
                    chip.setOnClickListener(new TagToggleListener(
                            activity, chip, tagText, selectedTags, dark, surfaceColor, borderColor, textPrimary, accentColor));
                    LinearLayout.LayoutParams chipLp = new LinearLayout.LayoutParams(0, ViewGroup.LayoutParams.WRAP_CONTENT, 1f);
                    if (col == 0) {
                        chipLp.rightMargin = fpDp(activity, 8);
                    }
                    row.addView(chip, chipLp);
                }
                grid.addView(row, rowLp);
            }
            leftCol.addView(grid, gridLp);

            CheckBox diagCheck = new CheckBox(activity);
            diagCheck.setTag("fp_feedback_diag_check");
            diagCheck.setText("附带车型与诊断日志（便于按车型排查）");
            diagCheck.setTextSize(TypedValue.COMPLEX_UNIT_SP, 12.5f);
            diagCheck.setTextColor(textMuted);
            diagCheck.setChecked(true);
            leftCol.addView(diagCheck);

            // 右栏：问题描述 + 联系方式 + 状态提示 + 提交/取消按钮
            LinearLayout rightCol = new LinearLayout(activity);
            rightCol.setOrientation(LinearLayout.VERTICAL);

            LinearLayout descHeaderRow = new LinearLayout(activity);
            descHeaderRow.setOrientation(LinearLayout.HORIZONTAL);
            descHeaderRow.setGravity(Gravity.CENTER_VERTICAL);
            TextView descLabel = new TextView(activity);
            descLabel.setText("问题描述");
            descLabel.setTextSize(TypedValue.COMPLEX_UNIT_SP, 14f);
            descLabel.setTypeface(Typeface.DEFAULT_BOLD);
            descLabel.setTextColor(textPrimary);
            descHeaderRow.addView(descLabel, new LinearLayout.LayoutParams(0, ViewGroup.LayoutParams.WRAP_CONTENT, 1f));

            TextView counterView = new TextView(activity);
            counterView.setText("0/" + AnalyticsPolicy.MAX_FEEDBACK_CONTENT_CHARS);
            counterView.setTextSize(TypedValue.COMPLEX_UNIT_SP, 12.5f);
            counterView.setTextColor(textMuted);
            descHeaderRow.addView(counterView);
            rightCol.addView(descHeaderRow);

            EditText contentInput = new EditText(activity);
            contentInput.setTag("fp_feedback_content_input");
            contentInput.setContentDescription("fp_feedback_content_input");
            contentInput.setHint("请描述车型、现象及复现步骤（例如：极氪001 8295 无线CarPlay偶发断连）");
            contentInput.setHintTextColor(textMuted);
            contentInput.setTextColor(textPrimary);
            contentInput.setTextSize(TypedValue.COMPLEX_UNIT_SP, 14.5f);
            contentInput.setGravity(Gravity.TOP | Gravity.START);
            contentInput.setMinLines(wideLandscape ? 4 : 3);
            contentInput.setMaxLines(6);
            contentInput.setFilters(new InputFilter[] {
                    new InputFilter.LengthFilter(AnalyticsPolicy.MAX_FEEDBACK_CONTENT_CHARS)
            });
            contentInput.setPadding(fpDp(activity, 14), fpDp(activity, 11), fpDp(activity, 14), fpDp(activity, 11));
            contentInput.setBackground(fpRoundedBox(activity, surfaceColor, borderColor, 12));
            contentInput.addTextChangedListener(new ContentCounterWatcher(counterView));
            LinearLayout.LayoutParams contentLp = new LinearLayout.LayoutParams(
                    ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
            contentLp.topMargin = fpDp(activity, 8);
            contentLp.bottomMargin = fpDp(activity, 10);
            rightCol.addView(contentInput, contentLp);

            EditText contactInput = new EditText(activity);
            contactInput.setTag("fp_feedback_contact_input");
            contactInput.setContentDescription("fp_feedback_contact_input");
            contactInput.setHint("联系方式（选填，微信 / QQ / 邮箱）");
            contactInput.setHintTextColor(textMuted);
            contactInput.setTextColor(textPrimary);
            contactInput.setTextSize(TypedValue.COMPLEX_UNIT_SP, 14f);
            contactInput.setSingleLine(true);
            contactInput.setFilters(new InputFilter[] {
                    new InputFilter.LengthFilter(AnalyticsPolicy.MAX_FEEDBACK_CONTACT_CHARS)
            });
            contactInput.setPadding(fpDp(activity, 14), fpDp(activity, 10), fpDp(activity, 14), fpDp(activity, 10));
            contactInput.setBackground(fpRoundedBox(activity, surfaceColor, borderColor, 12));
            LinearLayout.LayoutParams contactLp = new LinearLayout.LayoutParams(
                    ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
            contactLp.bottomMargin = fpDp(activity, 10);
            rightCol.addView(contactInput, contactLp);

            TextView statusText = new TextView(activity);
            statusText.setTextSize(TypedValue.COMPLEX_UNIT_SP, 13.5f);
            statusText.setTextColor(warnColor);
            statusText.setVisibility(View.GONE);
            LinearLayout.LayoutParams statusLp = new LinearLayout.LayoutParams(
                    ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
            statusLp.bottomMargin = fpDp(activity, 8);
            rightCol.addView(statusText, statusLp);

            LinearLayout btnRow = new LinearLayout(activity);
            btnRow.setOrientation(LinearLayout.HORIZONTAL);
            LinearLayout.LayoutParams btnRowLp = new LinearLayout.LayoutParams(
                    ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
            btnRowLp.topMargin = fpDp(activity, 4);

            TextView cancelBtn = new TextView(activity);
            cancelBtn.setText("取消");
            cancelBtn.setTextSize(TypedValue.COMPLEX_UNIT_SP, 15f);
            cancelBtn.setTypeface(Typeface.DEFAULT_BOLD);
            cancelBtn.setTextColor(textPrimary);
            cancelBtn.setGravity(Gravity.CENTER);
            cancelBtn.setMinHeight(fpDp(activity, 48));
            cancelBtn.setBackground(fpRoundedBox(activity, surfaceColor, borderColor, 12));
            cancelBtn.setClickable(true);
            cancelBtn.setFocusable(true);

            TextView submitBtn = new TextView(activity);
            submitBtn.setTag("fp_feedback_submit_btn");
            submitBtn.setContentDescription("fp_feedback_submit_btn");
            submitBtn.setText("提交反馈");
            submitBtn.setTextSize(TypedValue.COMPLEX_UNIT_SP, 15f);
            submitBtn.setTypeface(Typeface.DEFAULT_BOLD);
            submitBtn.setTextColor(onAccentColor);
            submitBtn.setGravity(Gravity.CENTER);
            submitBtn.setMinHeight(fpDp(activity, 48));
            submitBtn.setBackground(fpPrimaryAccentButton(activity, dark, 12));
            submitBtn.setClickable(true);
            submitBtn.setFocusable(true);

            LinearLayout.LayoutParams cancelLp = new LinearLayout.LayoutParams(0, ViewGroup.LayoutParams.WRAP_CONTENT, 1f);
            cancelLp.rightMargin = fpDp(activity, 10);
            LinearLayout.LayoutParams submitLp = new LinearLayout.LayoutParams(0, ViewGroup.LayoutParams.WRAP_CONTENT, 1.5f);
            btnRow.addView(cancelBtn, cancelLp);
            btnRow.addView(submitBtn, submitLp);
            rightCol.addView(btnRow, btnRowLp);

            if (wideLandscape) {
                LinearLayout bodyRow = new LinearLayout(activity);
                bodyRow.setOrientation(LinearLayout.HORIZONTAL);
                LinearLayout.LayoutParams leftLp = new LinearLayout.LayoutParams(0, ViewGroup.LayoutParams.WRAP_CONTENT, 1.02f);
                leftLp.rightMargin = fpDp(activity, 18);
                LinearLayout.LayoutParams rightLp = new LinearLayout.LayoutParams(0, ViewGroup.LayoutParams.WRAP_CONTENT, 1.0f);
                bodyRow.addView(leftCol, leftLp);
                bodyRow.addView(rightCol, rightLp);
                root.addView(bodyRow, new LinearLayout.LayoutParams(
                        ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT));
            } else {
                root.addView(leftCol, new LinearLayout.LayoutParams(
                        ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT));
                LinearLayout.LayoutParams rightLp = new LinearLayout.LayoutParams(
                        ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
                rightLp.topMargin = fpDp(activity, 12);
                root.addView(rightCol, rightLp);
            }

            Dialog dialog = AuroraDialogBuilder.fpCreateModalDialog(
                    activity,
                    scroll,
                    dark,
                    wideLandscape ? 840 : 560,
                    wideLandscape ? 0.86f : 0.88f);
            dialog.setCancelable(true);
            dialog.setCanceledOnTouchOutside(true);
            activeDialogRef = new WeakReference<Dialog>(dialog);

            cancelBtn.setOnClickListener(new DismissClickListener(dialog));
            submitBtn.setOnClickListener(new SubmitClickListener(
                    activity, dialog, selectedTags, contentInput, contactInput, diagCheck, statusText, submitBtn, cancelBtn));

            dialog.show();
        } catch (Throwable ignored) {
        }
    }

    private static GradientDrawable fpPrimaryAccentButton(Context ctx, boolean dark, int radiusDp) {
        int[] colors = dark
                ? new int[] { 0xFF5FF5D8, 0xFF32E2C3, 0xFF18BDA8 }
                : new int[] { 0xFF14B8A6, 0xFF0D9488, 0xFF0F766E };
        GradientDrawable d = new GradientDrawable(GradientDrawable.Orientation.TL_BR, colors);
        d.setCornerRadius(fpDp(ctx, radiusDp));
        d.setStroke(Math.max(1, fpDp(ctx, 1)), dark ? 0x66B8FFF0 : 0x330F766E);
        return d;
    }

    private static TextView fpCreateTagChip(
            Context ctx,
            String text,
            boolean dark,
            int surfaceColor,
            int borderColor,
            int textPrimary,
            int accentColor) {
        TextView chip = new TextView(ctx);
        chip.setText(text);
        chip.setContentDescription("fp_tag_" + text);
        chip.setTextSize(TypedValue.COMPLEX_UNIT_SP, 13.5f);
        chip.setGravity(Gravity.CENTER);
        chip.setSingleLine(true);
        chip.setMinHeight(fpDp(ctx, 38));
        chip.setPadding(fpDp(ctx, 8), fpDp(ctx, 6), fpDp(ctx, 8), fpDp(ctx, 6));
        chip.setClickable(true);
        chip.setFocusable(true);
        fpStyleTagChip(ctx, chip, false, dark, surfaceColor, borderColor, textPrimary, accentColor);
        return chip;
    }

    private static void fpStyleTagChip(
            Context ctx,
            TextView chip,
            boolean selected,
            boolean dark,
            int surfaceColor,
            int borderColor,
            int textPrimary,
            int accentColor) {
        if (selected) {
            int fill = dark ? 0x2E38E8C6 : 0x220D9488;
            chip.setBackground(fpRoundedBox(ctx, fill, accentColor, 12));
            chip.setTextColor(dark ? 0xFF67F9DC : 0xFF0F766E);
            chip.setTypeface(Typeface.DEFAULT_BOLD);
        } else {
            chip.setBackground(fpRoundedBox(ctx, surfaceColor, borderColor, 12));
            chip.setTextColor(textPrimary);
            chip.setTypeface(Typeface.DEFAULT);
        }
    }

    private static GradientDrawable fpRoundedBox(Context ctx, int fillColor, int strokeColor, int radiusDp) {
        GradientDrawable d = new GradientDrawable();
        d.setColor(fillColor);
        d.setCornerRadius(fpDp(ctx, radiusDp));
        d.setStroke(Math.max(1, fpDp(ctx, 1)), strokeColor);
        return d;
    }

    private static boolean fpDetectDarkTheme(Activity activity, LinearLayout content) {
        try {
            TextView firstTv = fpFindFirstTextView(content);
            if (firstTv != null) {
                int c = firstTv.getCurrentTextColor();
                double lum = (0.299 * Color.red(c) + 0.587 * Color.green(c) + 0.114 * Color.blue(c)) / 255.0;
                return lum > 0.52;
            }
        } catch (Throwable ignored) {
        }
        try {
            int nightMode = activity.getResources().getConfiguration().uiMode & Configuration.UI_MODE_NIGHT_MASK;
            return nightMode == Configuration.UI_MODE_NIGHT_YES;
        } catch (Throwable ignored) {
            return true;
        }
    }

    private static TextView fpFindFirstTextView(ViewGroup group) {
        if (group == null) {
            return null;
        }
        int count = group.getChildCount();
        for (int i = 0; i < count; i++) {
            View child = group.getChildAt(i);
            if (child instanceof TextView) {
                CharSequence t = ((TextView) child).getText();
                if (t != null && t.length() > 0) {
                    return (TextView) child;
                }
            } else if (child instanceof ViewGroup) {
                TextView found = fpFindFirstTextView((ViewGroup) child);
                if (found != null) {
                    return found;
                }
            }
        }
        return null;
    }

    private static int fpDp(Context ctx, int dp) {
        return Math.round(dp * ctx.getResources().getDisplayMetrics().density);
    }

    private static final class OpenDialogClickListener implements View.OnClickListener {
        private final WeakReference<Activity> activityRef;
        private final boolean dark;

        OpenDialogClickListener(Activity activity, boolean dark) {
            this.activityRef = new WeakReference<Activity>(activity);
            this.dark = dark;
        }

        @Override
        public void onClick(View v) {
            Activity act = activityRef.get();
            if (act != null && !act.isFinishing() && !act.isDestroyed()) {
                fpShowFeedbackDialog(act, dark);
            }
        }
    }

    private static final class CheckUpdateClickListener implements View.OnClickListener {
        private final WeakReference<Activity> activityRef;
        private final boolean dark;

        CheckUpdateClickListener(Activity activity, boolean dark) {
            this.activityRef = new WeakReference<Activity>(activity);
            this.dark = dark;
        }

        @Override
        public void onClick(View v) {
            Activity act = activityRef.get();
            if (act != null && !act.isFinishing() && !act.isDestroyed()) {
                AppUpdateController.fpCheckManually(act, dark);
            }
        }
    }

    private static final class DismissClickListener implements View.OnClickListener {
        private final WeakReference<Dialog> dialogRef;

        DismissClickListener(Dialog dialog) {
            this.dialogRef = new WeakReference<Dialog>(dialog);
        }

        @Override
        public void onClick(View v) {
            Dialog d = dialogRef.get();
            if (d != null && d.isShowing()) {
                d.dismiss();
            }
        }
    }

    private static final class TagToggleListener implements View.OnClickListener {
        private final WeakReference<Context> ctxRef;
        private final TextView chip;
        private final String tag;
        private final Set<String> selectedTags;
        private final boolean dark;
        private final int surfaceColor;
        private final int borderColor;
        private final int textPrimary;
        private final int accentColor;

        TagToggleListener(
                Context ctx,
                TextView chip,
                String tag,
                Set<String> selectedTags,
                boolean dark,
                int surfaceColor,
                int borderColor,
                int textPrimary,
                int accentColor) {
            this.ctxRef = new WeakReference<Context>(ctx);
            this.chip = chip;
            this.tag = tag;
            this.selectedTags = selectedTags;
            this.dark = dark;
            this.surfaceColor = surfaceColor;
            this.borderColor = borderColor;
            this.textPrimary = textPrimary;
            this.accentColor = accentColor;
        }

        @Override
        public void onClick(View v) {
            Context ctx = ctxRef.get();
            if (ctx == null) {
                return;
            }
            boolean nowSelected;
            if (selectedTags.contains(tag)) {
                selectedTags.remove(tag);
                nowSelected = false;
            } else {
                if (selectedTags.size() >= AnalyticsPolicy.MAX_FEEDBACK_TAGS) {
                    return;
                }
                selectedTags.add(tag);
                nowSelected = true;
            }
            fpStyleTagChip(ctx, chip, nowSelected, dark, surfaceColor, borderColor, textPrimary, accentColor);
        }
    }

    private static final class ContentCounterWatcher implements TextWatcher {
        private final TextView counterView;

        ContentCounterWatcher(TextView counterView) {
            this.counterView = counterView;
        }

        @Override public void beforeTextChanged(CharSequence s, int start, int count, int after) {}
        @Override public void onTextChanged(CharSequence s, int start, int before, int count) {}

        @Override
        public void afterTextChanged(Editable s) {
            int len = s == null ? 0 : s.length();
            counterView.setText(len + "/" + AnalyticsPolicy.MAX_FEEDBACK_CONTENT_CHARS);
        }
    }

    private static final class SubmitClickListener implements View.OnClickListener {
        private final WeakReference<Activity> activityRef;
        private final WeakReference<Dialog> dialogRef;
        private final Set<String> selectedTags;
        private final EditText contentInput;
        private final EditText contactInput;
        private final CheckBox diagCheck;
        private final TextView statusText;
        private final TextView submitBtn;
        private final TextView cancelBtn;

        SubmitClickListener(
                Activity activity,
                Dialog dialog,
                Set<String> selectedTags,
                EditText contentInput,
                EditText contactInput,
                CheckBox diagCheck,
                TextView statusText,
                TextView submitBtn,
                TextView cancelBtn) {
            this.activityRef = new WeakReference<Activity>(activity);
            this.dialogRef = new WeakReference<Dialog>(dialog);
            this.selectedTags = selectedTags;
            this.contentInput = contentInput;
            this.contactInput = contactInput;
            this.diagCheck = diagCheck;
            this.statusText = statusText;
            this.submitBtn = submitBtn;
            this.cancelBtn = cancelBtn;
        }

        @Override
        public void onClick(View v) {
            Activity act = activityRef.get();
            if (act == null || act.isFinishing() || act.isDestroyed()) {
                return;
            }
            List<String> tags = new ArrayList<String>(selectedTags);
            String content = contentInput.getText() == null ? "" : contentInput.getText().toString().trim();
            String contact = contactInput.getText() == null ? "" : contactInput.getText().toString().trim();
            boolean includeDiag = diagCheck.isChecked();

            if (tags.isEmpty() && content.isEmpty()) {
                statusText.setText("请至少选择一个问题分类或填写反馈说明");
                statusText.setVisibility(View.VISIBLE);
                return;
            }

            Dialog dlg = dialogRef.get();
            if (dlg != null) {
                dlg.setCancelable(false);
            }
            statusText.setVisibility(View.GONE);
            submitBtn.setEnabled(false);
            submitBtn.setAlpha(0.6f);
            submitBtn.setText("正在提交...");
            cancelBtn.setEnabled(false);

            FreePlayAnalytics.fpSubmitFeedbackAsync(
                    act,
                    tags,
                    content,
                    contact,
                    includeDiag,
                    new SubmitResultCallback(act.getApplicationContext(), activityRef, dialogRef, statusText, submitBtn, cancelBtn));
        }
    }

    private static final class SubmitResultCallback implements TelemetryQueueClient.FeedbackSubmitCallback {
        private final Context appContext;
        private final WeakReference<Activity> activityRef;
        private final WeakReference<Dialog> dialogRef;
        private final TextView statusText;
        private final TextView submitBtn;
        private final TextView cancelBtn;

        SubmitResultCallback(
                Context appContext,
                WeakReference<Activity> activityRef,
                WeakReference<Dialog> dialogRef,
                TextView statusText,
                TextView submitBtn,
                TextView cancelBtn) {
            this.appContext = appContext;
            this.activityRef = activityRef;
            this.dialogRef = dialogRef;
            this.statusText = statusText;
            this.submitBtn = submitBtn;
            this.cancelBtn = cancelBtn;
        }

        @Override
        public void fpOnFeedbackResult(int statusCode, String message) {
            String msg = (message == null || message.trim().isEmpty()) ? "提交完成" : message.trim();
            Activity act = activityRef.get();
            Dialog dialog = dialogRef.get();
            if (statusCode == 0 || statusCode == 1) {
                try {
                    if (dialog != null && dialog.isShowing()) {
                        dialog.dismiss();
                    }
                } catch (Throwable ignored) {
                }
                try {
                    Toast.makeText(appContext, msg, Toast.LENGTH_LONG).show();
                } catch (Throwable ignored) {
                }
                return;
            }
            if (act == null || act.isFinishing() || act.isDestroyed()) {
                return;
            }
            if (dialog != null) {
                dialog.setCancelable(true);
            }
            submitBtn.setEnabled(true);
            submitBtn.setAlpha(1.0f);
            submitBtn.setText("提交反馈");
            cancelBtn.setEnabled(true);
            statusText.setText(msg);
            statusText.setVisibility(View.VISIBLE);
        }
    }
}
