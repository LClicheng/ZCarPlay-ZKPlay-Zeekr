package com.zcplay.ext.cinema;

import android.app.Activity;
import android.app.Dialog;
import android.graphics.Typeface;
import android.graphics.drawable.ColorDrawable;
import android.text.Editable;
import android.text.InputFilter;
import android.view.KeyEvent;
import android.view.View;
import android.view.Window;
import android.widget.EditText;
import android.widget.HorizontalScrollView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: CinemaUiViews.kt */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J4\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00050\r¨\u0006\u000e"}, d2 = {"Lcom/zcplay/ext/cinema/CinemaNameEditorDialog;", "", "<init>", "()V", "show", "", "activity", "Landroid/app/Activity;", "currentName", "", "scaler", "Lcom/zcplay/ext/cinema/CinemaUiScaler;", "onSaved", "Lkotlin/Function1;", AirPlayCinemaExtensionPlugin.MODULE_ID}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class CinemaNameEditorDialog {
    public static final CinemaNameEditorDialog INSTANCE = new CinemaNameEditorDialog();

    private CinemaNameEditorDialog() {
    }

    public static /* synthetic */ void show$default(CinemaNameEditorDialog cinemaNameEditorDialog, Activity activity, String str, CinemaUiScaler cinemaUiScaler, Function1 function1, int i, Object obj) {
        if ((i & 4) != 0) {
            cinemaUiScaler = new CinemaUiScaler(activity, CinemaTheme.INSTANCE.fpLocateStageScale(activity));
        }
        cinemaNameEditorDialog.show(activity, str, cinemaUiScaler, function1);
    }

    public final void show(Activity activity, String currentName, CinemaUiScaler scaler, final Function1<? super String, Unit> onSaved) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(currentName, "currentName");
        Intrinsics.checkNotNullParameter(scaler, "scaler");
        Intrinsics.checkNotNullParameter(onSaved, "onSaved");
        if (activity.isFinishing() || activity.isDestroyed()) {
            return;
        }
        Activity activity2 = activity;
        boolean zIsNight = CinemaTheme.INSTANCE.isNight(activity2);
        final Dialog dialog = new Dialog(activity2);
        dialog.requestWindowFeature(1);
        Window window = dialog.getWindow();
        if (window != null) {
            window.setBackgroundDrawable(new ColorDrawable(0));
            window.setSoftInputMode(4);
        }
        LinearLayout linearLayout = new LinearLayout(activity2);
        linearLayout.setOrientation(1);
        linearLayout.setBackground(CinemaTheme.glassCard$default(CinemaTheme.INSTANCE, scaler, zIsNight, 24, false, 8, (Object) null));
        linearLayout.setClipToOutline(true);
        linearLayout.setPadding(scaler.dp(24), scaler.dp(22), scaler.dp(24), scaler.dp(22));
        LinearLayout linearLayout2 = new LinearLayout(activity2);
        linearLayout2.setOrientation(0);
        linearLayout2.setGravity(16);
        View view = new View(activity2);
        view.setBackground(CinemaTheme.INSTANCE.sectionAccentBar(scaler, zIsNight));
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(scaler.dp(3), scaler.dp(18));
        layoutParams.setMarginEnd(scaler.dp(10));
        view.setLayoutParams(layoutParams);
        linearLayout2.addView(view);
        TextView textView = new TextView(activity2);
        textView.setText(CinemaLanguageKt.fpTheaterChinese(activity2) ? "自定义投屏发现名称" : "Cast device name");
        textView.setTextColor(CinemaTheme.INSTANCE.primaryText(zIsNight));
        textView.setTextSize(0, scaler.spPx(20.0f));
        textView.setTypeface(Typeface.create("sans-serif-medium", 1));
        linearLayout2.addView(textView);
        linearLayout.addView(linearLayout2);
        TextView textView2 = new TextView(activity2);
        textView2.setText(CinemaLanguageKt.fpTheaterChinese(activity2) ? "支持自由输入中英文名称（最多 32 字），保存后 AirPlay 与 DLNA 投屏列表将自动更新。" : "Enter up to 32 characters. Your new name will appear in AirPlay and DLNA after saving.");
        textView2.setTextColor(CinemaTheme.INSTANCE.secondaryText(zIsNight));
        textView2.setTextSize(0, scaler.spPx(13.5f));
        textView2.setPadding(0, scaler.dp(8), 0, scaler.dp(16));
        linearLayout.addView(textView2);
        LinearLayout linearLayout3 = new LinearLayout(activity2);
        linearLayout3.setOrientation(0);
        linearLayout3.setGravity(16);
        linearLayout3.setBackground(CinemaTheme.INSTANCE.recessedBar(scaler, zIsNight, 14));
        linearLayout3.setPadding(scaler.dp(14), scaler.dp(4), scaler.dp(10), scaler.dp(4));
        final EditText editText = new EditText(activity2);
        editText.setText(currentName);
        Editable text = editText.getText();
        editText.setSelection(text != null ? text.length() : 0);
        editText.setHint(CinemaLanguageKt.fpTheaterChinese(activity2) ? "例如：我的座舱影院 或 AirPlay" : "Example · AirPlay");
        editText.setTextColor(CinemaTheme.INSTANCE.primaryText(zIsNight));
        editText.setHintTextColor(CinemaTheme.INSTANCE.faintText(zIsNight));
        editText.setTextSize(0, scaler.spPx(17.0f));
        editText.setTypeface(Typeface.create("sans-serif-medium", 0));
        editText.setBackground(null);
        editText.setSingleLine(true);
        editText.setImeOptions(6);
        editText.setFilters(new InputFilter.LengthFilter[]{new InputFilter.LengthFilter(32)});
        editText.setMinHeight(scaler.dp(48));
        editText.setLayoutParams(new LinearLayout.LayoutParams(0, -2, 1.0f));
        TextView textView3 = new TextView(activity2);
        textView3.setText(CinemaLanguageKt.fpTheaterChinese(activity2) ? "清空" : "Clear");
        textView3.setTextColor(CinemaTheme.INSTANCE.secondaryText(zIsNight));
        textView3.setTextSize(0, scaler.spPx(13.0f));
        textView3.setTypeface(Typeface.create("sans-serif-medium", 1));
        textView3.setGravity(17);
        textView3.setBackground(CinemaTheme.INSTANCE.subtlePillButton(scaler, zIsNight, 10));
        textView3.setPadding(scaler.dp(12), scaler.dp(8), scaler.dp(12), scaler.dp(8));
        textView3.setOnClickListener(new View.OnClickListener() { // from class: com.zcplay.ext.cinema.CinemaNameEditorDialog$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                CinemaNameEditorDialog.show$lambda$10$lambda$9(editText, view2);
            }
        });
        linearLayout3.addView(editText);
        linearLayout3.addView(textView3);
        linearLayout.addView(linearLayout3, new LinearLayout.LayoutParams(-1, -2));
        TextView textView4 = new TextView(activity2);
        textView4.setText(CinemaLanguageKt.fpTheaterChinese(activity2) ? "快捷模板（点击填入，可继续修改）" : "Choose a name or edit your own");
        textView4.setTextColor(CinemaTheme.INSTANCE.faintText(zIsNight));
        textView4.setTextSize(0, scaler.spPx(12.5f));
        textView4.setPadding(0, scaler.dp(14), 0, scaler.dp(8));
        linearLayout.addView(textView4);
        LinearLayout linearLayout4 = new LinearLayout(activity2);
        linearLayout4.setOrientation(0);
        linearLayout4.setGravity(16);
        for (Iterator<String> it = (CinemaLanguageKt.fpTheaterChinese(activity2) ? CinemaPrefs.INSTANCE.fpFetchPresets() : CollectionsKt.listOf(new String[]{"AirPlay", "Car Cinema", "ZCarPlay Cinema", "My Car"})).iterator(); it.hasNext(); it = it) {
            final String next = it.next();
            TextView textView5 = new TextView(activity2);
            textView5.setText(next);
            textView5.setTextColor(CinemaTheme.INSTANCE.primaryText(zIsNight));
            textView5.setTextSize(0, scaler.spPx(13.5f));
            textView5.setTypeface(Typeface.create("sans-serif-medium", 0));
            textView5.setBackground(CinemaTheme.INSTANCE.subtlePillButton(scaler, zIsNight, 11));
            textView5.setPadding(scaler.dp(14), scaler.dp(9), scaler.dp(14), scaler.dp(9));
            LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
            layoutParams2.setMarginEnd(scaler.dp(8));
            textView5.setLayoutParams(layoutParams2);
            textView5.setOnClickListener(new View.OnClickListener() { // from class: com.zcplay.ext.cinema.CinemaNameEditorDialog$$ExternalSyntheticLambda1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    CinemaNameEditorDialog.show$lambda$15$lambda$14(editText, next, view2);
                }
            });
            linearLayout4.addView(textView5);
        }
        HorizontalScrollView horizontalScrollView = new HorizontalScrollView(activity2);
        horizontalScrollView.setHorizontalScrollBarEnabled(false);
        horizontalScrollView.addView(linearLayout4);
        linearLayout.addView(horizontalScrollView, new LinearLayout.LayoutParams(-1, -2));
        final Function0 function0 = new Function0() { // from class: com.zcplay.ext.cinema.CinemaNameEditorDialog$$ExternalSyntheticLambda2
            public final Object invoke() {
                return CinemaNameEditorDialog.show$lambda$17(editText, onSaved, dialog);
            }
        };
        editText.setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: com.zcplay.ext.cinema.CinemaNameEditorDialog$$ExternalSyntheticLambda3
            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView6, int i, KeyEvent keyEvent) {
                return CinemaNameEditorDialog.show$lambda$18(function0, textView6, i, keyEvent);
            }
        });
        LinearLayout linearLayout5 = new LinearLayout(activity2);
        linearLayout5.setOrientation(0);
        linearLayout5.setGravity(8388629);
        linearLayout5.setPadding(0, scaler.dp(20), 0, 0);
        TextView textView6 = new TextView(activity2);
        textView6.setText(CinemaLanguageKt.fpTheaterChinese(activity2) ? "取消" : "Cancel");
        textView6.setTextColor(CinemaTheme.INSTANCE.primaryText(zIsNight));
        textView6.setTextSize(0, scaler.spPx(15.0f));
        textView6.setTypeface(Typeface.create("sans-serif-medium", 1));
        textView6.setGravity(17);
        textView6.setMinHeight(scaler.dp(48));
        textView6.setMinWidth(scaler.dp(104));
        textView6.setBackground(CinemaTheme.INSTANCE.secondaryGlassButton(scaler, zIsNight, 14));
        textView6.setPadding(scaler.dp(20), scaler.dp(10), scaler.dp(20), scaler.dp(10));
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams3.setMarginEnd(scaler.dp(12));
        textView6.setLayoutParams(layoutParams3);
        textView6.setOnClickListener(new View.OnClickListener() { // from class: com.zcplay.ext.cinema.CinemaNameEditorDialog$$ExternalSyntheticLambda4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                dialog.dismiss();
            }
        });
        TextView textView7 = new TextView(activity2);
        textView7.setText(CinemaLanguageKt.fpTheaterChinese(activity2) ? "保存并生效" : "Save");
        textView7.setTextColor(CinemaTheme.INSTANCE.fpFetchMainCtaCopyTint());
        textView7.setTextSize(0, scaler.spPx(15.0f));
        textView7.setTypeface(Typeface.create("sans-serif-medium", 1));
        textView7.setGravity(17);
        textView7.setMinHeight(scaler.dp(48));
        textView7.setMinWidth(scaler.dp(136));
        textView7.setBackground(CinemaTheme.INSTANCE.primaryCopperButton(scaler, 14));
        textView7.setPadding(scaler.dp(24), scaler.dp(10), scaler.dp(24), scaler.dp(10));
        textView7.setOnClickListener(new View.OnClickListener() { // from class: com.zcplay.ext.cinema.CinemaNameEditorDialog$$ExternalSyntheticLambda5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                function0.invoke();
            }
        });
        linearLayout5.addView(textView6);
        linearLayout5.addView(textView7);
        linearLayout.addView(linearLayout5, new LinearLayout.LayoutParams(-1, -2));
        dialog.setContentView(linearLayout);
        int iCoerceAtMost = RangesKt.coerceAtMost(RangesKt.coerceIn(MathKt.roundToInt(activity.getResources().getDisplayMetrics().widthPixels * 0.56f), scaler.dp(420), scaler.dp(620)), MathKt.roundToInt(activity.getResources().getDisplayMetrics().widthPixels * 0.92f));
        Window window2 = dialog.getWindow();
        if (window2 != null) {
            window2.setLayout(iCoerceAtMost, -2);
        }
        dialog.show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void show$lambda$10$lambda$9(EditText editText, View view) {
        editText.setText("");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void show$lambda$15$lambda$14(EditText editText, String str, View view) {
        editText.setText(str);
        editText.setSelection(str.length());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit show$lambda$17(EditText editText, Function1 function1, Dialog dialog) {
        CinemaMdnsAdvertiser.Companion companion = CinemaMdnsAdvertiser.INSTANCE;
        Editable text = editText.getText();
        String string = text != null ? text.toString() : null;
        if (string == null) {
            string = "";
        }
        function1.invoke(companion.fpSanitizeNodeTag(string));
        dialog.dismiss();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean show$lambda$18(Function0 function0, TextView textView, int i, KeyEvent keyEvent) {
        if (i != 6) {
            return false;
        }
        function0.invoke();
        return true;
    }
}
