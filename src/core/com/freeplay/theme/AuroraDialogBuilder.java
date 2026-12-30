package com.freeplay.theme;

import android.app.Activity;
import android.app.AlertDialog;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Configuration;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import android.view.WindowManager;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;

import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;

/**
 * FreePlay 车机全自制弹框引擎（彻底替代系统原生 AlertDialog 样式，按车机分辨率自适应宽/高）：
 * - 适配极氪 8295（2560x1600 / 3200x1800）、8155（1920x1080）、超宽带鱼屏、车机分屏及手机竖屏；
 * - 100% 自绘极光液态碳黑（Aurora Liquid Carbon）悬浮玻璃面板、单选/列表大触控行与双态底栏按钮；
 * - 完整兼容 AlertDialog.Builder / AlertDialog.getButton(...) 契约，全应用所有弹框自动统一视觉与缩放。
 */
public final class AuroraDialogBuilder extends AlertDialog.Builder {
    private final Context hostContext;
    private final boolean darkMode;

    private CharSequence titleText;
    private CharSequence messageText;
    private View customView;
    private CharSequence[] listItems;
    private boolean isSingleChoice;
    private int checkedItemIndex = -1;
    private DialogInterface.OnClickListener itemsClickListener;

    private CharSequence positiveText;
    private DialogInterface.OnClickListener positiveListener;
    private CharSequence negativeText;
    private DialogInterface.OnClickListener negativeListener;
    private CharSequence neutralText;
    private DialogInterface.OnClickListener neutralListener;

    private boolean cancelable = true;
    private DialogInterface.OnDismissListener dismissListener;
    private DialogInterface.OnCancelListener cancelListener;
    private int maxWidthDp = 640;

    public AuroraDialogBuilder(Context context) {
        this(context, fpResolveDarkMode(context));
    }

    /** 兼容 2 参 AlertDialog.Builder(Context, int themeResId) 构造签名，优先尊重显式深浅主题再回退宿主主题。 */
    public AuroraDialogBuilder(Context context, int themeResId) {
        this(context, fpResolveDarkModeWithTheme(context, themeResId));
    }

    public AuroraDialogBuilder(Context context, boolean darkMode) {
        super(context, android.R.style.Theme_Translucent_NoTitleBar);
        this.hostContext = context;
        this.darkMode = darkMode;
    }

    /** 供 AppDialogsKt.appDialogBuilder(Context) 统一接管全应用弹框。 */
    public static AlertDialog.Builder fpNewBuilder(Context context, boolean darkMode) {
        return new AuroraDialogBuilder(context, darkMode);
    }

    /** 供 AppDialogsKt.appDialog(Context) 与自研业务创建全自制自适应纯 Dialog。 */
    public static Dialog fpCreateBareDialog(Context context, boolean darkMode) {
        return new AuroraAdaptiveDialog(context, darkMode, 680, 0.86f);
    }

    /** 供意见反馈等自研页面直接弹出全自制分辨率自适应弹窗（完全不走系统 AlertDialog）。 */
    public static Dialog fpCreateModalDialog(
            Activity activity,
            View innerContent,
            boolean darkMode,
            int maxWidthDp,
            float maxHeightRatio) {
        AuroraAdaptiveDialog dialog = new AuroraAdaptiveDialog(activity, darkMode, maxWidthDp, maxHeightRatio);
        dialog.setContentView(innerContent);
        return dialog;
    }

    /**
     * 按屏幕分辨率与 DPI 自适应计算车机弹框目标宽度与最大高度（像素），返回 int[]{widthPx, maxHeightPx}。
     */
    public static int[] fpComputeAdaptiveBoundsPx(
            int screenWidthPx,
            int screenHeightPx,
            float density,
            int preferredMaxWidthDp,
            float preferredMaxHeightRatio) {
        return com.freeplay.analytics.AnalyticsPolicy.fpComputeAdaptiveDialogBoundsPx(
                screenWidthPx, screenHeightPx, density, preferredMaxWidthDp, preferredMaxHeightRatio);
    }

    public static void fpApplyAdaptiveWindow(
            Context context,
            Window window,
            boolean darkMode,
            int preferredMaxWidthDp,
            float preferredMaxHeightRatio) {
        if (context == null || window == null) {
            return;
        }
        try {
            DisplayMetrics dm = context.getResources().getDisplayMetrics();
            int[] bounds = fpComputeAdaptiveBoundsPx(
                    dm.widthPixels, dm.heightPixels, dm.density, preferredMaxWidthDp, preferredMaxHeightRatio);
            window.setBackgroundDrawable(new ColorDrawable(Color.TRANSPARENT));
            window.addFlags(WindowManager.LayoutParams.FLAG_DIM_BEHIND);
            window.clearFlags(WindowManager.LayoutParams.FLAG_NOT_FOCUSABLE
                    | WindowManager.LayoutParams.FLAG_ALT_FOCUSABLE_IM);
            window.setSoftInputMode(WindowManager.LayoutParams.SOFT_INPUT_ADJUST_RESIZE);
            WindowManager.LayoutParams lp = window.getAttributes();
            lp.width = bounds[0];
            lp.height = WindowManager.LayoutParams.WRAP_CONTENT;
            lp.gravity = Gravity.CENTER;
            lp.dimAmount = darkMode ? 0.72f : 0.46f;
            window.setAttributes(lp);
        } catch (Throwable ignored) {
        }
    }

    private static boolean fpResolveDarkModeWithTheme(Context ctx, int themeResId) {
        if (ctx != null && themeResId != 0) {
            try {
                String entry = ctx.getResources().getResourceEntryName(themeResId);
                if (entry != null) {
                    String lower = entry.toLowerCase(java.util.Locale.US);
                    if (lower.contains("light")) {
                        return false;
                    }
                    if (lower.contains("dark") || lower.contains("night")) {
                        return true;
                    }
                }
            } catch (Throwable ignored) {
            }
        }
        return fpResolveDarkMode(ctx);
    }

    private static boolean fpResolveDarkMode(Context ctx) {
        if (ctx == null) {
            return true;
        }
        // 优先同步宿主应用内手动/定时日夜模式，再回退系统 uiMode，避免弹框与应用主题割裂
        try {
            Object val = ctx.getClass().getMethod("getCurrentAppNight").invoke(ctx);
            if (val instanceof Boolean) {
                return ((Boolean) val).booleanValue();
            }
        } catch (Throwable ignored) {
        }
        try {
            Class<?> rtCls = Class.forName("com.shilapi.xcertplay.AppAppearanceRuntime");
            Object inst = rtCls.getField("INSTANCE").get(null);
            if (inst != null) {
                Object val = rtCls.getMethod("fpPeerDark").invoke(inst);
                if (val instanceof Boolean) {
                    return ((Boolean) val).booleanValue();
                }
            }
        } catch (Throwable ignored) {
        }
        try {
            int mode = ctx.getResources().getConfiguration().uiMode & Configuration.UI_MODE_NIGHT_MASK;
            return mode == Configuration.UI_MODE_NIGHT_YES;
        } catch (Throwable ignored) {
            return true;
        }
    }

    private CharSequence fpResolveText(int resId) {
        try {
            return hostContext.getText(resId);
        } catch (Throwable ignored) {
            return "";
        }
    }

    @Override
    public AlertDialog.Builder setTitle(int titleId) {
        this.titleText = fpResolveText(titleId);
        return this;
    }

    @Override
    public AlertDialog.Builder setTitle(CharSequence title) {
        this.titleText = title;
        return this;
    }

    @Override
    public AlertDialog.Builder setMessage(int messageId) {
        this.messageText = fpResolveText(messageId);
        return this;
    }

    @Override
    public AlertDialog.Builder setMessage(CharSequence message) {
        this.messageText = message;
        return this;
    }

    @Override
    public AlertDialog.Builder setView(View view) {
        this.customView = view;
        return this;
    }

    @Override
    public AlertDialog.Builder setItems(int itemsId, DialogInterface.OnClickListener listener) {
        try {
            this.listItems = hostContext.getResources().getTextArray(itemsId);
        } catch (Throwable ignored) {
            this.listItems = null;
        }
        this.isSingleChoice = false;
        this.itemsClickListener = listener;
        return this;
    }

    @Override
    public AlertDialog.Builder setItems(CharSequence[] items, DialogInterface.OnClickListener listener) {
        this.listItems = items;
        this.isSingleChoice = false;
        this.itemsClickListener = listener;
        return this;
    }

    @Override
    public AlertDialog.Builder setSingleChoiceItems(
            int itemsId, int checkedItem, DialogInterface.OnClickListener listener) {
        try {
            this.listItems = hostContext.getResources().getTextArray(itemsId);
        } catch (Throwable ignored) {
            this.listItems = null;
        }
        this.isSingleChoice = true;
        this.checkedItemIndex = checkedItem;
        this.itemsClickListener = listener;
        return this;
    }

    @Override
    public AlertDialog.Builder setSingleChoiceItems(
            CharSequence[] items, int checkedItem, DialogInterface.OnClickListener listener) {
        this.listItems = items;
        this.isSingleChoice = true;
        this.checkedItemIndex = checkedItem;
        this.itemsClickListener = listener;
        return this;
    }

    @Override
    public AlertDialog.Builder setPositiveButton(int textId, DialogInterface.OnClickListener listener) {
        this.positiveText = fpResolveText(textId);
        this.positiveListener = listener;
        return this;
    }

    @Override
    public AlertDialog.Builder setPositiveButton(CharSequence text, DialogInterface.OnClickListener listener) {
        this.positiveText = text;
        this.positiveListener = listener;
        return this;
    }

    @Override
    public AlertDialog.Builder setNegativeButton(int textId, DialogInterface.OnClickListener listener) {
        this.negativeText = fpResolveText(textId);
        this.negativeListener = listener;
        return this;
    }

    @Override
    public AlertDialog.Builder setNegativeButton(CharSequence text, DialogInterface.OnClickListener listener) {
        this.negativeText = text;
        this.negativeListener = listener;
        return this;
    }

    @Override
    public AlertDialog.Builder setNeutralButton(int textId, DialogInterface.OnClickListener listener) {
        this.neutralText = fpResolveText(textId);
        this.neutralListener = listener;
        return this;
    }

    @Override
    public AlertDialog.Builder setNeutralButton(CharSequence text, DialogInterface.OnClickListener listener) {
        this.neutralText = text;
        this.neutralListener = listener;
        return this;
    }

    @Override
    public AlertDialog.Builder setCancelable(boolean cancelable) {
        this.cancelable = cancelable;
        return this;
    }

    @Override
    public AlertDialog.Builder setOnDismissListener(DialogInterface.OnDismissListener listener) {
        this.dismissListener = listener;
        return this;
    }

    @Override
    public AlertDialog.Builder setOnCancelListener(DialogInterface.OnCancelListener listener) {
        this.cancelListener = listener;
        return this;
    }

    @Override
    public AlertDialog create() {
        AuroraAlertDialog dialog = new AuroraAlertDialog(
                hostContext,
                darkMode,
                titleText,
                messageText,
                customView,
                listItems,
                isSingleChoice,
                checkedItemIndex,
                itemsClickListener,
                positiveText,
                positiveListener,
                negativeText,
                negativeListener,
                neutralText,
                neutralListener,
                maxWidthDp);
        dialog.setCancelable(cancelable);
        dialog.setCanceledOnTouchOutside(cancelable);
        if (dismissListener != null) {
            dialog.setOnDismissListener(dismissListener);
        }
        if (cancelListener != null) {
            dialog.setOnCancelListener(cancelListener);
        }
        return dialog;
    }

    @Override
    public AlertDialog show() {
        AlertDialog dialog = create();
        dialog.show();
        return dialog;
    }

    /** 限制最大高度的自适应容器：内容短时紧凑包裹，内容长或弹出软键盘时内部平滑滚动，绝不裁掉底部按钮。 */
    private static final class AdaptiveMaxHeightLayout extends FrameLayout {
        private final int maxHeightPx;

        AdaptiveMaxHeightLayout(Context context, int maxHeightPx) {
            super(context);
            this.maxHeightPx = maxHeightPx;
        }

        @Override
        protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
            int hSpec = heightMeasureSpec;
            if (maxHeightPx > 0) {
                int mode = MeasureSpec.getMode(heightMeasureSpec);
                int size = MeasureSpec.getSize(heightMeasureSpec);
                if (mode == MeasureSpec.UNSPECIFIED || size > maxHeightPx) {
                    hSpec = MeasureSpec.makeMeasureSpec(maxHeightPx, MeasureSpec.AT_MOST);
                }
            }
            super.onMeasure(widthMeasureSpec, hSpec);
        }
    }

    /** 纯自制自适应 Dialog（用于意见反馈、二维码、自定义浮层等完全不依赖 AlertDialog 的场景）。 */
    private static final class AuroraAdaptiveDialog extends Dialog {
        private final boolean darkMode;
        private final int maxWidthDp;
        private final float maxHeightRatio;

        AuroraAdaptiveDialog(Context context, boolean darkMode, int maxWidthDp, float maxHeightRatio) {
            super(context, android.R.style.Theme_Translucent_NoTitleBar);
            this.darkMode = darkMode;
            this.maxWidthDp = maxWidthDp;
            this.maxHeightRatio = maxHeightRatio;
            requestWindowFeature(Window.FEATURE_NO_TITLE);
        }

        @Override
        public void setContentView(View view) {
            if (view == null) {
                return;
            }
            DisplayMetrics dm = getContext().getResources().getDisplayMetrics();
            int[] bounds = fpComputeAdaptiveBoundsPx(
                    dm.widthPixels, dm.heightPixels, dm.density, maxWidthDp, maxHeightRatio);
            AdaptiveMaxHeightLayout frame = new AdaptiveMaxHeightLayout(getContext(), bounds[1]);
            fpDetachFromParent(view);
            frame.addView(view, new FrameLayout.LayoutParams(
                    ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT));
            super.setContentView(frame);
        }

        @Override
        protected void onStart() {
            super.onStart();
            fpApplyAdaptiveWindow(getContext(), getWindow(), darkMode, maxWidthDp, maxHeightRatio);
        }
    }

    /**
     * 全自制 AlertDialog 子类：在 onCreate 中以自绘 Aurora 玻璃布局完整替换系统 alert_dialog.xml，
     * 并真实实现 getButton(-1/-2/-3)、setTitle、setMessage 以 100% 兼容所有宿主调用方。
     */
    private static final class AuroraAlertDialog extends AlertDialog {
        private final boolean darkMode;
        private final View customView;
        private final CharSequence[] listItems;
        private final boolean isSingleChoice;
        private final DialogInterface.OnClickListener itemsListener;
        private final CharSequence positiveText;
        private final DialogInterface.OnClickListener positiveListener;
        private final CharSequence negativeText;
        private final DialogInterface.OnClickListener negativeListener;
        private final CharSequence neutralText;
        private final DialogInterface.OnClickListener neutralListener;
        private final int maxWidthDp;

        private CharSequence titleText;
        private CharSequence messageText;
        private int checkedIndex;

        private TextView titleView;
        private TextView messageView;
        private Button positiveBtn;
        private Button negativeBtn;
        private Button neutralBtn;
        private boolean customContentInstalled;

        AuroraAlertDialog(
                Context context,
                boolean darkMode,
                CharSequence titleText,
                CharSequence messageText,
                View customView,
                CharSequence[] listItems,
                boolean isSingleChoice,
                int checkedIndex,
                DialogInterface.OnClickListener itemsListener,
                CharSequence positiveText,
                DialogInterface.OnClickListener positiveListener,
                CharSequence negativeText,
                DialogInterface.OnClickListener negativeListener,
                CharSequence neutralText,
                DialogInterface.OnClickListener neutralListener,
                int maxWidthDp) {
            super(context, android.R.style.Theme_Translucent_NoTitleBar);
            this.darkMode = darkMode;
            this.titleText = titleText;
            this.messageText = messageText;
            this.customView = customView;
            this.listItems = listItems;
            this.isSingleChoice = isSingleChoice;
            this.checkedIndex = checkedIndex;
            this.itemsListener = itemsListener;
            this.positiveText = positiveText;
            this.positiveListener = positiveListener;
            this.negativeText = negativeText;
            this.negativeListener = negativeListener;
            this.neutralText = neutralText;
            this.neutralListener = neutralListener;
            this.maxWidthDp = maxWidthDp;
            fpBuildCustomViews();
        }

        private void fpBuildCustomViews() {
            Context ctx = getContext();
            int panelBg = darkMode ? 0xFF0C111B : 0xFFF8FAFC;
            int panelBorder = darkMode ? 0x4A38E8C6 : 0x330D9488;
            int surfaceBg = darkMode ? 0xFF141C29 : Color.WHITE;
            int surfaceBorder = darkMode ? 0x268CEAD8 : 0xFFCBD5E1;
            int textPrimary = darkMode ? 0xFFF1F6FA : 0xFF0F172A;
            int textSecondary = darkMode ? 0xFF9EB0C4 : 0xFF475569;
            int accent = darkMode ? 0xFF38E8C6 : 0xFF0D9488;
            int onAccent = darkMode ? 0xFF061A18 : Color.WHITE;

            LinearLayout card = new LinearLayout(ctx);
            card.setOrientation(LinearLayout.VERTICAL);
            card.setBackground(fpBox(ctx, panelBg, panelBorder, 18));
            card.setPadding(fpDp(ctx, 22), fpDp(ctx, 20), fpDp(ctx, 22), fpDp(ctx, 18));

            // 顶部细微极光装饰条 + 标题
            if (titleText != null && titleText.length() > 0) {
                LinearLayout titleRow = new LinearLayout(ctx);
                titleRow.setOrientation(LinearLayout.HORIZONTAL);
                titleRow.setGravity(Gravity.CENTER_VERTICAL);

                View accentBar = new View(ctx);
                GradientDrawable barBg = new GradientDrawable();
                barBg.setColor(accent);
                barBg.setCornerRadius(fpDp(ctx, 2));
                accentBar.setBackground(barBg);
                LinearLayout.LayoutParams barLp = new LinearLayout.LayoutParams(fpDp(ctx, 4), fpDp(ctx, 20));
                barLp.rightMargin = fpDp(ctx, 10);
                titleRow.addView(accentBar, barLp);

                titleView = new TextView(ctx);
                titleView.setText(titleText);
                titleView.setTextSize(TypedValue.COMPLEX_UNIT_SP, 19.5f);
                titleView.setTypeface(Typeface.DEFAULT_BOLD);
                titleView.setTextColor(textPrimary);
                titleRow.addView(titleView, new LinearLayout.LayoutParams(0, ViewGroup.LayoutParams.WRAP_CONTENT, 1f));

                LinearLayout.LayoutParams trLp = new LinearLayout.LayoutParams(
                        ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
                trLp.bottomMargin = fpDp(ctx, 14);
                card.addView(titleRow, trLp);
            }

            // 中间自适应可滚动内容区（weight=1 保证底部操作按钮永远固定可见不被挤出屏幕）
            ScrollView bodyScroll = new ScrollView(ctx);
            bodyScroll.setFillViewport(false);
            bodyScroll.setOverScrollMode(View.OVER_SCROLL_IF_CONTENT_SCROLLS);
            LinearLayout bodyCol = new LinearLayout(ctx);
            bodyCol.setOrientation(LinearLayout.VERTICAL);
            bodyScroll.addView(bodyCol, new ViewGroup.LayoutParams(
                    ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT));

            boolean hasBody = false;
            if (messageText != null && messageText.length() > 0) {
                messageView = new TextView(ctx);
                messageView.setText(messageText);
                messageView.setTextSize(TypedValue.COMPLEX_UNIT_SP, 15.5f);
                messageView.setTextColor(textSecondary);
                messageView.setLineSpacing(fpDp(ctx, 4), 1.0f);
                LinearLayout.LayoutParams msgLp = new LinearLayout.LayoutParams(
                        ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
                msgLp.bottomMargin = fpDp(ctx, 10);
                bodyCol.addView(messageView, msgLp);
                hasBody = true;
            }

            if (listItems != null && listItems.length > 0) {
                final List<TextView> itemViews = new ArrayList<TextView>(listItems.length);
                final List<View> dotViews = new ArrayList<View>(listItems.length);
                final List<View> rowViews = new ArrayList<View>(listItems.length);
                for (int i = 0; i < listItems.length; i++) {
                    CharSequence itemLabel = listItems[i] == null ? "" : listItems[i];
                    boolean selected = isSingleChoice && i == checkedIndex;

                    LinearLayout row = new LinearLayout(ctx);
                    row.setOrientation(LinearLayout.HORIZONTAL);
                    row.setGravity(Gravity.CENTER_VERTICAL);
                    row.setMinimumHeight(fpDp(ctx, 50));
                    row.setPadding(fpDp(ctx, 14), fpDp(ctx, 10), fpDp(ctx, 14), fpDp(ctx, 10));
                    row.setClickable(true);
                    row.setFocusable(true);
                    row.setBackground(fpItemRowBg(ctx, selected, darkMode, surfaceBg, surfaceBorder, accent));
                    rowViews.add(row);

                    View dot = null;
                    if (isSingleChoice) {
                        dot = new View(ctx);
                        dot.setBackground(fpRadioDot(ctx, selected, accent, surfaceBorder));
                        LinearLayout.LayoutParams dotLp = new LinearLayout.LayoutParams(fpDp(ctx, 14), fpDp(ctx, 14));
                        dotLp.rightMargin = fpDp(ctx, 12);
                        row.addView(dot, dotLp);
                    }
                    dotViews.add(dot);

                    TextView tv = new TextView(ctx);
                    tv.setText(itemLabel);
                    tv.setTextSize(TypedValue.COMPLEX_UNIT_SP, 15.5f);
                    tv.setTextColor(selected ? (darkMode ? 0xFF67F9DC : 0xFF0F766E) : textPrimary);
                    tv.setTypeface(selected ? Typeface.DEFAULT_BOLD : Typeface.DEFAULT);
                    row.addView(tv, new LinearLayout.LayoutParams(0, ViewGroup.LayoutParams.WRAP_CONTENT, 1f));
                    itemViews.add(tv);

                    row.setOnClickListener(new ListItemClickListener(
                            this, i, isSingleChoice, itemsListener, rowViews, itemViews, dotViews,
                            darkMode, surfaceBg, surfaceBorder, textPrimary, accent));

                    LinearLayout.LayoutParams rowLp = new LinearLayout.LayoutParams(
                            ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
                    rowLp.bottomMargin = fpDp(ctx, 8);
                    bodyCol.addView(row, rowLp);
                }
                hasBody = true;
            }

            if (customView != null) {
                fpDetachFromParent(customView);
                LinearLayout.LayoutParams cvLp = new LinearLayout.LayoutParams(
                        ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
                cvLp.topMargin = fpDp(ctx, 4);
                cvLp.bottomMargin = fpDp(ctx, 6);
                bodyCol.addView(customView, cvLp);
                hasBody = true;
            }

            if (hasBody) {
                LinearLayout.LayoutParams scrollLp = new LinearLayout.LayoutParams(
                        ViewGroup.LayoutParams.MATCH_PARENT, 0, 1.0f);
                card.addView(bodyScroll, scrollLp);
            }

            // 底部按钮行（真实 Button 实例以兼容 getButton(-1/-2/-3) 调用）
            boolean hasButtons = (positiveText != null && positiveText.length() > 0)
                    || (negativeText != null && negativeText.length() > 0)
                    || (neutralText != null && neutralText.length() > 0);
            if (hasButtons) {
                LinearLayout btnRow = new LinearLayout(ctx);
                btnRow.setOrientation(LinearLayout.HORIZONTAL);
                btnRow.setGravity(Gravity.END | Gravity.CENTER_VERTICAL);
                LinearLayout.LayoutParams btnRowLp = new LinearLayout.LayoutParams(
                        ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
                btnRowLp.topMargin = fpDp(ctx, 14);

                if (neutralText != null && neutralText.length() > 0) {
                    neutralBtn = fpMakeDialogButton(ctx, neutralText, false, darkMode, surfaceBg, surfaceBorder, textPrimary, onAccent);
                    neutralBtn.setOnClickListener(new ActionButtonClickListener(this, DialogInterface.BUTTON_NEUTRAL, neutralListener));
                    LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(0, fpDp(ctx, 48), 1f);
                    lp.rightMargin = fpDp(ctx, 10);
                    btnRow.addView(neutralBtn, lp);
                }
                if (negativeText != null && negativeText.length() > 0) {
                    negativeBtn = fpMakeDialogButton(ctx, negativeText, false, darkMode, surfaceBg, surfaceBorder, textPrimary, onAccent);
                    negativeBtn.setOnClickListener(new ActionButtonClickListener(this, DialogInterface.BUTTON_NEGATIVE, negativeListener));
                    LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(0, fpDp(ctx, 48), 1f);
                    if (positiveText != null && positiveText.length() > 0) {
                        lp.rightMargin = fpDp(ctx, 10);
                    }
                    btnRow.addView(negativeBtn, lp);
                }
                if (positiveText != null && positiveText.length() > 0) {
                    positiveBtn = fpMakeDialogButton(ctx, positiveText, true, darkMode, surfaceBg, surfaceBorder, textPrimary, onAccent);
                    positiveBtn.setOnClickListener(new ActionButtonClickListener(this, DialogInterface.BUTTON_POSITIVE, positiveListener));
                    LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(0, fpDp(ctx, 48), 1.25f);
                    btnRow.addView(positiveBtn, lp);
                }
                card.addView(btnRow, btnRowLp);
            }

            DisplayMetrics dm = ctx.getResources().getDisplayMetrics();
            int[] bounds = fpComputeAdaptiveBoundsPx(dm.widthPixels, dm.heightPixels, dm.density, maxWidthDp, 0.86f);
            AdaptiveMaxHeightLayout wrapper = new AdaptiveMaxHeightLayout(ctx, bounds[1]);
            wrapper.addView(card, new FrameLayout.LayoutParams(
                    ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT));
            this.builtRootView = wrapper;
        }

        private View builtRootView;

        @Override
        protected void onCreate(Bundle savedInstanceState) {
            super.onCreate(savedInstanceState);
            Window w = getWindow();
            if (w != null && builtRootView != null && !customContentInstalled) {
                fpDetachFromParent(builtRootView);
                w.setContentView(builtRootView);
                customContentInstalled = true;
            }
        }

        @Override
        protected void onStart() {
            super.onStart();
            fpApplyAdaptiveWindow(getContext(), getWindow(), darkMode, maxWidthDp, 0.86f);
        }

        @Override
        public Button getButton(int whichButton) {
            if (whichButton == DialogInterface.BUTTON_POSITIVE) {
                return positiveBtn;
            }
            if (whichButton == DialogInterface.BUTTON_NEGATIVE) {
                return negativeBtn;
            }
            if (whichButton == DialogInterface.BUTTON_NEUTRAL) {
                return neutralBtn;
            }
            return null;
        }

        @Override
        public void setTitle(CharSequence title) {
            this.titleText = title;
            if (titleView != null) {
                titleView.setText(title == null ? "" : title);
            }
        }

        @Override
        public void setMessage(CharSequence message) {
            this.messageText = message;
            if (messageView != null) {
                messageView.setText(message == null ? "" : message);
            }
        }

        void fpSetCheckedIndex(int idx) {
            this.checkedIndex = idx;
        }
    }

    private static Button fpMakeDialogButton(
            Context ctx,
            CharSequence label,
            boolean primary,
            boolean dark,
            int surfaceBg,
            int surfaceBorder,
            int textPrimary,
            int onAccent) {
        Button btn = new Button(ctx);
        btn.setText(label);
        btn.setAllCaps(false);
        btn.setSingleLine(true);
        btn.setEllipsize(android.text.TextUtils.TruncateAt.END);
        btn.setTextSize(TypedValue.COMPLEX_UNIT_SP, 15f);
        btn.setTypeface(Typeface.DEFAULT_BOLD);
        btn.setGravity(Gravity.CENTER);
        btn.setPadding(fpDp(ctx, 14), 0, fpDp(ctx, 14), 0);
        btn.setStateListAnimator(null);
        if (primary) {
            btn.setTextColor(onAccent);
            int[] cols = dark
                    ? new int[] { 0xFF5FF5D8, 0xFF32E2C3, 0xFF18BDA8 }
                    : new int[] { 0xFF14B8A6, 0xFF0D9488, 0xFF0F766E };
            GradientDrawable bg = new GradientDrawable(GradientDrawable.Orientation.TL_BR, cols);
            bg.setCornerRadius(fpDp(ctx, 12));
            bg.setStroke(Math.max(1, fpDp(ctx, 1)), dark ? 0x66B8FFF0 : 0x330F766E);
            btn.setBackground(bg);
        } else {
            btn.setTextColor(textPrimary);
            btn.setBackground(fpBox(ctx, surfaceBg, surfaceBorder, 12));
        }
        return btn;
    }

    private static GradientDrawable fpItemRowBg(
            Context ctx, boolean selected, boolean dark, int surfaceBg, int surfaceBorder, int accent) {
        if (selected) {
            return fpBox(ctx, dark ? 0x2638E8C6 : 0x1E0D9488, accent, 12);
        }
        return fpBox(ctx, surfaceBg, surfaceBorder, 12);
    }

    private static GradientDrawable fpRadioDot(Context ctx, boolean selected, int accent, int border) {
        GradientDrawable d = new GradientDrawable();
        d.setShape(GradientDrawable.OVAL);
        if (selected) {
            d.setColor(accent);
            d.setStroke(fpDp(ctx, 2), accent);
        } else {
            d.setColor(Color.TRANSPARENT);
            d.setStroke(fpDp(ctx, 2), border);
        }
        return d;
    }

    private static GradientDrawable fpBox(Context ctx, int fill, int stroke, int radiusDp) {
        GradientDrawable d = new GradientDrawable();
        d.setColor(fill);
        d.setCornerRadius(fpDp(ctx, radiusDp));
        d.setStroke(Math.max(1, fpDp(ctx, 1)), stroke);
        return d;
    }

    private static void fpDetachFromParent(View view) {
        if (view == null) return;
        ViewParent parent = view.getParent();
        if (parent instanceof ViewGroup) {
            ((ViewGroup) parent).removeView(view);
        }
    }

    private static int fpDp(Context ctx, int dp) {
        return Math.round(dp * ctx.getResources().getDisplayMetrics().density);
    }

    private static final class ActionButtonClickListener implements View.OnClickListener {
        private final WeakReference<AuroraAlertDialog> dialogRef;
        private final int which;
        private final DialogInterface.OnClickListener listener;

        ActionButtonClickListener(AuroraAlertDialog dialog, int which, DialogInterface.OnClickListener listener) {
            this.dialogRef = new WeakReference<AuroraAlertDialog>(dialog);
            this.which = which;
            this.listener = listener;
        }

        @Override
        public void onClick(View v) {
            AuroraAlertDialog dlg = dialogRef.get();
            if (dlg == null) return;
            if (listener != null) {
                try {
                    listener.onClick(dlg, which);
                } catch (Throwable ignored) {
                }
            }
            try {
                if (dlg.isShowing()) {
                    dlg.dismiss();
                }
            } catch (Throwable ignored) {
            }
        }
    }

    private static final class ListItemClickListener implements View.OnClickListener {
        private final WeakReference<AuroraAlertDialog> dialogRef;
        private final int index;
        private final boolean singleChoice;
        private final DialogInterface.OnClickListener listener;
        private final List<View> rowViews;
        private final List<TextView> itemViews;
        private final List<View> dotViews;
        private final boolean dark;
        private final int surfaceBg;
        private final int surfaceBorder;
        private final int textPrimary;
        private final int accent;

        ListItemClickListener(
                AuroraAlertDialog dialog,
                int index,
                boolean singleChoice,
                DialogInterface.OnClickListener listener,
                List<View> rowViews,
                List<TextView> itemViews,
                List<View> dotViews,
                boolean dark,
                int surfaceBg,
                int surfaceBorder,
                int textPrimary,
                int accent) {
            this.dialogRef = new WeakReference<AuroraAlertDialog>(dialog);
            this.index = index;
            this.singleChoice = singleChoice;
            this.listener = listener;
            this.rowViews = rowViews;
            this.itemViews = itemViews;
            this.dotViews = dotViews;
            this.dark = dark;
            this.surfaceBg = surfaceBg;
            this.surfaceBorder = surfaceBorder;
            this.textPrimary = textPrimary;
            this.accent = accent;
        }

        @Override
        public void onClick(View v) {
            AuroraAlertDialog dlg = dialogRef.get();
            if (dlg == null) return;
            if (singleChoice) {
                dlg.fpSetCheckedIndex(index);
                Context ctx = dlg.getContext();
                for (int i = 0; i < itemViews.size(); i++) {
                    boolean sel = (i == index);
                    TextView tv = itemViews.get(i);
                    tv.setTextColor(sel ? (dark ? 0xFF67F9DC : 0xFF0F766E) : textPrimary);
                    tv.setTypeface(sel ? Typeface.DEFAULT_BOLD : Typeface.DEFAULT);
                    View dot = dotViews.get(i);
                    if (dot != null) {
                        dot.setBackground(fpRadioDot(ctx, sel, accent, surfaceBorder));
                    }
                    if (rowViews != null && i < rowViews.size()) {
                        View rowV = rowViews.get(i);
                        if (rowV != null) {
                            rowV.setBackground(fpItemRowBg(ctx, sel, dark, surfaceBg, surfaceBorder, accent));
                        }
                    }
                }
            }
            if (listener != null) {
                try {
                    listener.onClick(dlg, index);
                } catch (Throwable ignored) {
                }
            }
            if (!singleChoice) {
                try {
                    if (dlg.isShowing()) {
                        dlg.dismiss();
                    }
                } catch (Throwable ignored) {
                }
            }
        }
    }
}
