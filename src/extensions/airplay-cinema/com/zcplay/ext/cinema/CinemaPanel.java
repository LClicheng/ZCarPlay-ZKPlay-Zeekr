package com.zcplay.ext.cinema;

import android.app.Activity;
import android.app.Dialog;
import android.content.DialogInterface;
import android.content.res.ColorStateList;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.RippleDrawable;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.ScrollView;
import android.widget.TextView;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: CinemaPanel.kt */
@Metadata(d1 = {"\u0000\u0082\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\b\u0004\b\u0000\u0018\u0000 H2\u00020\u0001:\u0001HB5\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u000b\u0010\fJ\u0006\u0010'\u001a\u00020%J\u0018\u0010(\u001a\u00020\u00002\u0010\b\u0002\u0010)\u001a\n\u0012\u0004\u0012\u00020%\u0018\u00010$J\b\u0010*\u001a\u00020%H\u0002J\u000e\u0010+\u001a\u00020%2\u0006\u0010,\u001a\u00020\u001dJ&\u0010-\u001a\u00020%2\u001e\u0010.\u001a\u001a\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020%0/J\u000e\u00100\u001a\u00020\t2\u0006\u00101\u001a\u00020\tJ*\u00102\u001a\u00020\u001d2\u0006\u00103\u001a\u00020\u00052\u0006\u00104\u001a\u0002052\b\b\u0002\u00106\u001a\u00020\u00072\b\b\u0002\u00107\u001a\u00020\u0007J&\u00108\u001a\u00020\u001d2\u0006\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u00109\u001a\u00020\u00072\f\u0010:\u001a\b\u0012\u0004\u0012\u00020%0$J\u0016\u0010;\u001a\u00020%2\u0006\u0010<\u001a\u00020\u001d2\u0006\u00109\u001a\u00020\u0007J\u000e\u0010=\u001a\u00020>2\u0006\u0010?\u001a\u00020\u0005J\u0006\u0010@\u001a\u00020AJ'\u0010B\u001a\u00020%2\u0006\u0010C\u001a\u00020\u00172\u0012\u0010D\u001a\n\u0012\u0006\b\u0001\u0012\u00020 0E\"\u00020 ¢\u0006\u0002\u0010FJ&\u0010G\u001a\u00020\u001d2\u0006\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u00109\u001a\u00020\u00072\f\u0010:\u001a\b\u0012\u0004\u0012\u00020%0$R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0012\u0010\n\u001a\u0004\u0018\u00010\tX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u000fR\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0012\u001a\u00020\u0013¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0016\u001a\u00020\u0017¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\u001a\u001a\u00020\u0017¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0019R\u000e\u0010\u001c\u001a\u00020\u001dX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u0017X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020 X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\"X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010#\u001a\n\u0012\u0004\u0012\u00020%\u0018\u00010$X\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010&\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\b&\u0010\u000e¨\u0006I"}, d2 = {"Lcom/zcplay/ext/cinema/CinemaPanel;", "", "activity", "Landroid/app/Activity;", "title", "", "night", "", "preferredWidthDp", "", "preferredHeightDp", "<init>", "(Landroid/app/Activity;Ljava/lang/String;ZILjava/lang/Integer;)V", "getNight", "()Z", "Ljava/lang/Integer;", "dialog", "Landroid/app/Dialog;", "ui", "Lcom/zcplay/ext/cinema/CinemaUiScaler;", "getUi", "()Lcom/zcplay/ext/cinema/CinemaUiScaler;", "content", "Landroid/widget/LinearLayout;", "getContent", "()Landroid/widget/LinearLayout;", "footer", "getFooter", "heading", "Landroid/widget/TextView;", "titleRow", "hostView", "Landroid/view/View;", "relayout", "Landroid/view/View$OnLayoutChangeListener;", "onClosed", "Lkotlin/Function0;", "", "isShowing", "dismiss", "show", "onDismiss", "fitWindow", "addTitleAction", "button", "adaptHeader", "update", "Lkotlin/Function3;", "dp", "n", "label", "text", "size", "", "bold", "secondary", "action", "primary", "onClick", "applyActionAppearance", "view", "input", "Landroid/widget/EditText;", "hintText", "list", "Landroid/widget/ListView;", "addActions", "parent", "buttons", "", "(Landroid/widget/LinearLayout;[Landroid/view/View;)V", "addFooter", "Companion", AirPlayCinemaExtensionPlugin.MODULE_ID}, k = 1, mv = {2, 2, 0}, xi = CinemaPanel.TOUCH_HEIGHT)
public final class CinemaPanel {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final int GAP = 8;
    private static final int INSET = 18;
    private static final int TOUCH_HEIGHT = 48;
    private final Activity activity;
    private final LinearLayout content;
    private final Dialog dialog;
    private final LinearLayout footer;
    private final TextView heading;
    private final View hostView;
    private final boolean night;
    private Function0<Unit> onClosed;
    private final Integer preferredHeightDp;
    private final int preferredWidthDp;
    private final View.OnLayoutChangeListener relayout;
    private final LinearLayout titleRow;
    private final CinemaUiScaler ui;

    public CinemaPanel(Activity activity, String str, boolean z, int i, Integer num) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(str, "title");
        this.activity = activity;
        this.night = z;
        this.preferredWidthDp = i;
        this.preferredHeightDp = num;
        Dialog dialog = new Dialog(activity);
        this.dialog = dialog;
        CinemaUiScaler cinemaUiScaler = new CinemaUiScaler(activity, CinemaTheme.INSTANCE.fpLocateStageScale(activity));
        this.ui = cinemaUiScaler;
        LinearLayout linearLayout = new LinearLayout(activity);
        linearLayout.setOrientation(1);
        this.content = linearLayout;
        LinearLayout linearLayout2 = new LinearLayout(activity);
        linearLayout2.setOrientation(0);
        linearLayout2.setGravity(8388629);
        this.footer = linearLayout2;
        TextView textViewLabel$default = label$default(this, str, 21.0f, true, false, 8, null);
        textViewLabel$default.setMaxLines(1);
        textViewLabel$default.setEllipsize(TextUtils.TruncateAt.END);
        this.heading = textViewLabel$default;
        LinearLayout linearLayout3 = new LinearLayout(activity);
        linearLayout3.setGravity(16);
        linearLayout3.addView(textViewLabel$default, new LinearLayout.LayoutParams(0, -2, 1.0f));
        this.titleRow = linearLayout3;
        View decorView = activity.getWindow().getDecorView();
        Intrinsics.checkNotNullExpressionValue(decorView, "getDecorView(...)");
        this.hostView = decorView;
        this.relayout = new View.OnLayoutChangeListener() { // from class: com.zcplay.ext.cinema.CinemaPanel$$ExternalSyntheticLambda2
            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(View view, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9) {
                CinemaPanel.relayout$lambda$4(this.f$0, view, i2, i3, i4, i5, i6, i7, i8, i9);
            }
        };
        dialog.requestWindowFeature(1);
        LinearLayout linearLayout4 = new LinearLayout(activity);
        linearLayout4.setOrientation(1);
        linearLayout4.setBackground(CinemaTheme.glassCard$default(CinemaTheme.INSTANCE, cinemaUiScaler, z, 0, false, 12, (Object) null));
        linearLayout4.setClipToOutline(true);
        linearLayout4.setPadding(dp(INSET), dp(INSET), dp(INSET), dp(INSET));
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        layoutParams.bottomMargin = dp(16);
        Unit unit = Unit.INSTANCE;
        linearLayout4.addView(linearLayout3, layoutParams);
        if (num != null) {
            linearLayout4.addView(linearLayout, new LinearLayout.LayoutParams(-1, 0, 1.0f));
        } else {
            ScrollView scrollView = new ScrollView(activity);
            scrollView.addView(linearLayout);
            linearLayout4.addView(scrollView, new LinearLayout.LayoutParams(-1, -2, 1.0f));
        }
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams2.topMargin = dp(16);
        Unit unit2 = Unit.INSTANCE;
        linearLayout4.addView(linearLayout2, layoutParams2);
        dialog.setContentView(linearLayout4);
        Window window = dialog.getWindow();
        if (window != null) {
            window.setBackgroundDrawable(new ColorDrawable(0));
            window.addFlags(2);
            window.setDimAmount(z ? 0.52f : 0.36f);
            window.setSoftInputMode(19);
        }
        dialog.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: com.zcplay.ext.cinema.CinemaPanel$$ExternalSyntheticLambda3
            @Override // android.content.DialogInterface.OnDismissListener
            public final void onDismiss(DialogInterface dialogInterface) {
                CinemaPanel._init_$lambda$10(this.f$0, dialogInterface);
            }
        });
    }

    public /* synthetic */ CinemaPanel(Activity activity, String str, boolean z, int i, Integer num, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(activity, str, z, (i2 & 8) != 0 ? 560 : i, (i2 & 16) != 0 ? null : num);
    }

    public final boolean getNight() {
        return this.night;
    }

    /* JADX INFO: renamed from: fpFetchUi, reason: from getter */
    public final CinemaUiScaler getUi() {
        return this.ui;
    }

    public final LinearLayout getContent() {
        return this.content;
    }

    /* JADX INFO: renamed from: fpFetchBottom, reason: from getter */
    public final LinearLayout getFooter() {
        return this.footer;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void relayout$lambda$4(CinemaPanel cinemaPanel, View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        if (i3 - i == i7 - i5 && i4 - i2 == i8 - i6) {
            return;
        }
        cinemaPanel.fpFitViewport();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void _init_$lambda$10(CinemaPanel cinemaPanel, DialogInterface dialogInterface) {
        cinemaPanel.hostView.removeOnLayoutChangeListener(cinemaPanel.relayout);
        Function0<Unit> function0 = cinemaPanel.onClosed;
        if (function0 != null) {
            function0.invoke();
        }
    }

    public final boolean isShowing() {
        return this.dialog.isShowing();
    }

    public final void dismiss() {
        this.dialog.dismiss();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ CinemaPanel show$default(CinemaPanel cinemaPanel, Function0 function0, int i, Object obj) {
        if ((i & 1) != 0) {
            function0 = null;
        }
        return cinemaPanel.show(function0);
    }

    public final CinemaPanel show(Function0<Unit> onDismiss) {
        if (!this.activity.isFinishing() && !this.activity.isDestroyed() && !isShowing()) {
            this.onClosed = onDismiss;
            this.dialog.show();
            fpFitViewport();
            this.hostView.addOnLayoutChangeListener(this.relayout);
        }
        return this;
    }

    private final void fpFitViewport() {
        Rect rectFpTheaterViewportBounds = CinemaPanelKt.fpTheaterViewportBounds(this.activity);
        int iCoerceAtMost = RangesKt.coerceAtMost(dp(8), rectFpTheaterViewportBounds.width() / 8) * 2;
        int iCoerceAtLeast = RangesKt.coerceAtLeast(rectFpTheaterViewportBounds.width() - iCoerceAtMost, 1);
        int iCoerceAtLeast2 = RangesKt.coerceAtLeast(rectFpTheaterViewportBounds.height() - iCoerceAtMost, 1);
        Integer num = this.preferredHeightDp;
        int iMin = num != null ? Math.min(dp(num.intValue()), iCoerceAtLeast2) : -2;
        Window window = this.dialog.getWindow();
        if (window != null) {
            window.setLayout(Math.min(dp(this.preferredWidthDp), iCoerceAtLeast), iMin);
        }
    }

    public final void fpAppendHeadingOp(TextView textView) {
        Intrinsics.checkNotNullParameter(textView, "button");
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        layoutParams.setMarginStart(dp(8));
        Unit unit = Unit.INSTANCE;
        this.titleRow.addView(textView, layoutParams);
    }

    public final void fpAdaptTop(final Function3<? super Integer, ? super Integer, ? super TextView, Unit> function3) {
        Intrinsics.checkNotNullParameter(function3, "update");
        ViewParent parent = this.titleRow.getParent();
        Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.widget.LinearLayout");
        final LinearLayout linearLayout = (LinearLayout) parent;
        final Ref.IntRef intRef = new Ref.IntRef();
        intRef.element = -1;
        final Ref.IntRef intRef2 = new Ref.IntRef();
        intRef2.element = -1;
        linearLayout.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: com.zcplay.ext.cinema.CinemaPanel$$ExternalSyntheticLambda1
            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                CinemaPanel.adaptHeader$lambda$13(intRef, intRef2, this, linearLayout, function3, view, i, i2, i3, i4, i5, i6, i7, i8);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void adaptHeader$lambda$13(Ref.IntRef intRef, Ref.IntRef intRef2, CinemaPanel cinemaPanel, LinearLayout linearLayout, Function3 function3, View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        int i9 = i3 - i;
        if (i9 == intRef.element && i4 - i2 == intRef2.element) {
            return;
        }
        intRef.element = i9;
        intRef2.element = i4 - i2;
        boolean z = intRef2.element < cinemaPanel.dp(440) || intRef.element < cinemaPanel.dp(440);
        int iDp = cinemaPanel.dp(z ? 10 : INSET);
        linearLayout.setPadding(iDp, iDp, iDp, iDp);
        int iDp2 = cinemaPanel.dp(z ? 8 : 16);
        ViewGroup.LayoutParams layoutParams = cinemaPanel.titleRow.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
        ((LinearLayout.LayoutParams) layoutParams).bottomMargin = z ? 0 : cinemaPanel.dp(8);
        ViewGroup.LayoutParams layoutParams2 = cinemaPanel.footer.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams2, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
        ((LinearLayout.LayoutParams) layoutParams2).topMargin = iDp2;
        function3.invoke(Integer.valueOf(intRef.element), Integer.valueOf(intRef2.element), cinemaPanel.heading);
    }

    public final int dp(int n) {
        return this.ui.dp(n);
    }

    public static /* synthetic */ TextView label$default(CinemaPanel cinemaPanel, String str, float f, boolean z, boolean z2, int i, Object obj) {
        if ((i & 4) != 0) {
            z = false;
        }
        if ((i & 8) != 0) {
            z2 = false;
        }
        return cinemaPanel.label(str, f, z, z2);
    }

    public final TextView label(String text, float size, boolean bold, boolean secondary) {
        Intrinsics.checkNotNullParameter(text, "text");
        TextView textView = new TextView(this.activity);
        textView.setText(text);
        CinemaTheme cinemaTheme = CinemaTheme.INSTANCE;
        textView.setTextColor(secondary ? cinemaTheme.secondaryText(this.night) : cinemaTheme.primaryText(this.night));
        textView.setTextSize(0, this.ui.spPx(size));
        if (bold) {
            textView.setTypeface(textView.getTypeface(), 1);
        }
        return textView;
    }

    public static /* synthetic */ TextView action$default(CinemaPanel cinemaPanel, String str, boolean z, Function0 function0, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        return cinemaPanel.action(str, z, function0);
    }

    public final TextView action(String title, boolean primary, final Function0<Unit> onClick) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        TextView textViewLabel$default = label$default(this, title, 14.0f, true, false, 8, null);
        textViewLabel$default.setGravity(17);
        textViewLabel$default.setMinimumHeight(dp(TOUCH_HEIGHT));
        textViewLabel$default.setMaxLines(2);
        textViewLabel$default.setEllipsize(TextUtils.TruncateAt.END);
        textViewLabel$default.setPadding(dp(8), dp(8), dp(8), dp(8));
        textViewLabel$default.setFocusable(true);
        fpCommitOpLook(textViewLabel$default, primary);
        textViewLabel$default.setOnClickListener(new View.OnClickListener() { // from class: com.zcplay.ext.cinema.CinemaPanel$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                onClick.invoke();
            }
        });
        return textViewLabel$default;
    }

    public final void fpCommitOpLook(TextView textView, boolean z) {
        Intrinsics.checkNotNullParameter(textView, "view");
        textView.setBackground(new RippleDrawable(ColorStateList.valueOf(this.night ? 687865855 : 402653184), z ? CinemaTheme.primaryCopperButton$default(CinemaTheme.INSTANCE, this.ui, 0, 2, (Object) null) : CinemaTheme.secondaryGlassButton$default(CinemaTheme.INSTANCE, this.ui, this.night, 0, 4, null), null));
        textView.setTextColor(z ? CinemaTheme.INSTANCE.fpFetchMainCtaCopyTint() : CinemaTheme.INSTANCE.primaryText(this.night));
    }

    public final EditText input(String hintText) {
        Intrinsics.checkNotNullParameter(hintText, "hintText");
        EditText editText = new EditText(this.activity);
        editText.setHint(hintText);
        editText.setSingleLine(true);
        editText.setTextColor(CinemaTheme.INSTANCE.primaryText(this.night));
        editText.setHintTextColor(CinemaTheme.INSTANCE.secondaryText(this.night));
        editText.setTextSize(0, this.ui.spPx(15.0f));
        editText.setPadding(dp(INSET), dp(8), dp(INSET), dp(8));
        editText.setMinHeight(dp(TOUCH_HEIGHT));
        editText.setBackground(CinemaTheme.recessedBar$default(CinemaTheme.INSTANCE, this.ui, this.night, 0, 4, null));
        return editText;
    }

    public final ListView list() {
        ListView listView = new ListView(this.activity);
        listView.setDivider(new ColorDrawable(CinemaTheme.INSTANCE.hairlineColor(this.night)));
        listView.setDividerHeight(RangesKt.coerceAtLeast(dp(1), 1));
        listView.setCacheColorHint(0);
        listView.setVerticalScrollBarEnabled(true);
        return listView;
    }

    public final void addActions(LinearLayout parent, View... buttons) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(buttons, "buttons");
        LinearLayout linearLayout = new LinearLayout(this.activity);
        linearLayout.setOrientation(0);
        int length = buttons.length;
        int i = 0;
        int i2 = 0;
        while (i < length) {
            View view = buttons[i];
            int i3 = i2 + 1;
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(0, -1, 1.0f);
            if (i2 > 0) {
                layoutParams.setMarginStart(dp(8));
            }
            Unit unit = Unit.INSTANCE;
            linearLayout.addView(view, layoutParams);
            i++;
            i2 = i3;
        }
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams2.topMargin = dp(8);
        Unit unit2 = Unit.INSTANCE;
        parent.addView(linearLayout, layoutParams2);
    }

    public static /* synthetic */ TextView addFooter$default(CinemaPanel cinemaPanel, String str, boolean z, Function0 function0, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        return cinemaPanel.fpAppendBottom(str, z, function0);
    }

    public final TextView fpAppendBottom(String str, boolean z, Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(str, "title");
        Intrinsics.checkNotNullParameter(function0, "onClick");
        TextView textViewAction = action(str, z, function0);
        LinearLayout linearLayout = this.footer;
        TextView textView = textViewAction;
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(0, -1, 1.0f);
        if (this.footer.getChildCount() > 0) {
            layoutParams.setMarginStart(dp(8));
        }
        Unit unit = Unit.INSTANCE;
        linearLayout.addView(textView, layoutParams);
        return textViewAction;
    }

    /* JADX INFO: compiled from: CinemaPanel.kt */
    @Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JT\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2\b\b\u0002\u0010\u0011\u001a\u00020\u00122\u0010\b\u0002\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u00142\u0012\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00150\u0017R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"Lcom/zcplay/ext/cinema/CinemaPanel$Companion;", "", "<init>", "()V", "INSET", "", "GAP", "TOUCH_HEIGHT", "choose", "Lcom/zcplay/ext/cinema/CinemaPanel;", "activity", "Landroid/app/Activity;", "title", "", "options", "", "Lcom/zcplay/ext/cinema/CinemaPanelOption;", "night", "", "onDismiss", "Lkotlin/Function0;", "", "onSelection", "Lkotlin/Function1;", AirPlayCinemaExtensionPlugin.MODULE_ID}, k = 1, mv = {2, 2, 0}, xi = CinemaPanel.TOUCH_HEIGHT)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ CinemaPanel choose$default(Companion companion, Activity activity, String str, List list, boolean z, Function0 function0, Function1 function1, int i, Object obj) {
            if ((i & 8) != 0) {
                z = CinemaTheme.INSTANCE.isNight(activity);
            }
            boolean z2 = z;
            if ((i & 16) != 0) {
                function0 = null;
            }
            return companion.choose(activity, str, list, z2, function0, function1);
        }

        public final CinemaPanel choose(final Activity activity, String title, final List<CinemaPanelOption> options, final boolean night, Function0<Unit> onDismiss, final Function1<? super Integer, Unit> onSelection) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(options, "options");
            Intrinsics.checkNotNullParameter(onSelection, "onSelection");
            final CinemaPanel cinemaPanel = new CinemaPanel(activity, title, night, 0, Integer.valueOf(RangesKt.coerceAtMost((options.size() * 64) + 128, 500)), 8, null);
            ListView list = cinemaPanel.list();
            list.setAdapter((ListAdapter) new BaseAdapter() { // from class: com.zcplay.ext.cinema.CinemaPanel$Companion$choose$list$1$1
                @Override // android.widget.Adapter
                public long getItemId(int position) {
                    return position;
                }

                @Override // android.widget.Adapter
                public int getCount() {
                    return options.size();
                }

                @Override // android.widget.Adapter
                public CinemaPanelOption getItem(int position) {
                    return options.get(position);
                }

                @Override // android.widget.Adapter
                public View getView(int position, View convertView, ViewGroup parent) {
                    Intrinsics.checkNotNullParameter(parent, "parent");
                    CinemaPanelOption item = getItem(position);
                    LinearLayout linearLayout = convertView instanceof LinearLayout ? (LinearLayout) convertView : null;
                    if (linearLayout == null) {
                        linearLayout = new LinearLayout(activity);
                        CinemaPanel cinemaPanel2 = cinemaPanel;
                        linearLayout.setOrientation(1);
                        linearLayout.setGravity(16);
                        linearLayout.setMinimumHeight(cinemaPanel2.dp(56));
                        linearLayout.setPadding(cinemaPanel2.dp(18), cinemaPanel2.dp(8), cinemaPanel2.dp(18), cinemaPanel2.dp(8));
                        linearLayout.addView(CinemaPanel.label$default(cinemaPanel2, "", 15.0f, true, false, 8, null));
                        linearLayout.addView(CinemaPanel.label$default(cinemaPanel2, "", 12.0f, false, true, 4, null));
                        linearLayout.setImportantForAccessibility(1);
                    }
                    View childAt = linearLayout.getChildAt(0);
                    Intrinsics.checkNotNull(childAt, "null cannot be cast to non-null type android.widget.TextView");
                    ((TextView) childAt).setText(item.getTitle());
                    String detail = item.getDetail();
                    Activity activity2 = activity;
                    if (detail.length() == 0) {
                        if (item.getSelected()) {
                            detail = CinemaLanguageKt.fpTheaterChinese(activity2) ? "当前使用" : "In use";
                        } else {
                            detail = "";
                        }
                    }
                    View childAt2 = linearLayout.getChildAt(1);
                    Intrinsics.checkNotNull(childAt2, "null cannot be cast to non-null type android.widget.TextView");
                    TextView textView = (TextView) childAt2;
                    String str = detail;
                    textView.setText(str);
                    textView.setVisibility(str.length() != 0 ? 0 : 8);
                    linearLayout.setBackground(item.getSelected() ? CinemaTheme.recessedBar$default(CinemaTheme.INSTANCE, cinemaPanel.getUi(), night, 0, 4, null) : null);
                    linearLayout.setSelected(item.getSelected());
                    return linearLayout;
                }
            });
            list.setOnItemClickListener(new AdapterView.OnItemClickListener() { // from class: com.zcplay.ext.cinema.CinemaPanel$Companion$$ExternalSyntheticLambda0
                @Override // android.widget.AdapterView.OnItemClickListener
                public final void onItemClick(AdapterView adapterView, View view, int i, long j) {
                    CinemaPanel.Companion.choose$lambda$2$lambda$0(cinemaPanel, onSelection, adapterView, view, i, j);
                }
            });
            Iterator<CinemaPanelOption> it = options.iterator();
            int i = 0;
            while (true) {
                if (!it.hasNext()) {
                    i = -1;
                    break;
                }
                if (it.next().getSelected()) {
                    break;
                }
                i++;
            }
            if (i >= 0) {
                list.setSelection(i);
            }
            cinemaPanel.getContent().addView(list, new LinearLayout.LayoutParams(-1, -1));
            CinemaPanel.addFooter$default(cinemaPanel, CinemaLanguageKt.fpTheaterChinese(activity) ? "取消" : "Cancel", false, new Function0() { // from class: com.zcplay.ext.cinema.CinemaPanel$Companion$$ExternalSyntheticLambda1
                public final Object invoke() {
                    return CinemaPanel.Companion.choose$lambda$3(cinemaPanel);
                }
            }, 2, null);
            return cinemaPanel.show(onDismiss);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void choose$lambda$2$lambda$0(CinemaPanel cinemaPanel, Function1 function1, AdapterView adapterView, View view, int i, long j) {
            cinemaPanel.dismiss();
            function1.invoke(Integer.valueOf(i));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit choose$lambda$3(CinemaPanel cinemaPanel) {
            cinemaPanel.dismiss();
            return Unit.INSTANCE;
        }
    }
}
