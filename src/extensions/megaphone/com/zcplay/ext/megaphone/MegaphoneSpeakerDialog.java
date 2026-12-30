package com.zcplay.ext.megaphone;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.graphics.Typeface;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.GradientDrawable;
import android.media.AudioManager;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import android.widget.Toast;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.math.MathKt;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: MegaphoneSpeakerDialog.kt */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tJ.\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u001e\u0010\u000e\u001a\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u0010\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u000b0\u000fJ0\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\t2\u0006\u0010\u0016\u001a\u00020\u00052\u0006\u0010\u0017\u001a\u00020\tH\u0002¨\u0006\u0018"}, d2 = {"Lcom/zcplay/ext/megaphone/MegaphoneSpeakerDialog;", "", "<init>", "()V", "formatBadge", "", "context", "Landroid/content/Context;", "zh", "", "show", "", "activity", "Landroid/app/Activity;", "onSaved", "Lkotlin/Function2;", "", "makePillButton", "Landroid/widget/TextView;", "ui", "Lcom/zcplay/ext/megaphone/MegaphoneUiScaler;", "night", "label", "primary", "ext-megaphone"}, k = MegaphonePrefs.BOOST_NORMAL, mv = {MegaphonePrefs.BOOST_HIGH, MegaphonePrefs.BOOST_HIGH, 0}, xi = 48)
public final class MegaphoneSpeakerDialog {
    public static final MegaphoneSpeakerDialog INSTANCE = new MegaphoneSpeakerDialog();

    private MegaphoneSpeakerDialog() {
    }

    public final String fpShapePill(Context context, boolean z) {
        Intrinsics.checkNotNullParameter(context, "context");
        List<String> listFpPullSpeakers = MegaphonePrefs.INSTANCE.fpPullSpeakers(context);
        if (listFpPullSpeakers.isEmpty()) {
            return MegaphonePrefsKt.DEFAULT_OUTER_BUS_ADDRESS;
        }
        if (listFpPullSpeakers.size() == 1) {
            String str = (String) CollectionsKt.first(listFpPullSpeakers);
            if (!Intrinsics.areEqual(str, MegaphonePrefsKt.DEFAULT_OUTER_BUS_ADDRESS) || !z) {
                return str;
            }
            return "车外默认 (" + str + ")";
        }
        int size = listFpPullSpeakers.size();
        if (z) {
            return "已选 " + size + " 路通道";
        }
        return size + " buses";
    }

    public final void show(final Activity activity, final Function2<? super List<String>, ? super Boolean, Unit> onSaved) {
        String str;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(onSaved, "onSaved");
        if (activity.isFinishing() || activity.isDestroyed()) {
            return;
        }
        Activity activity2 = activity;
        final boolean zFpHornChinese = MegaphonePrefsKt.fpHornChinese(activity2);
        final boolean zIsNight = MegaphoneTheme.INSTANCE.isNight(activity2);
        final MegaphoneUiScaler megaphoneUiScaler = new MegaphoneUiScaler(activity2, MegaphoneTheme.INSTANCE.resolveScale(activity));
        final AudioManager audioManager = (AudioManager) activity.getSystemService(AudioManager.class);
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = MegaphoneSpeakerSet.INSTANCE.fpCatalogOutOptions(audioManager);
        final LinkedHashSet linkedHashSet = new LinkedHashSet(MegaphonePrefs.INSTANCE.fpPullSpeakers(activity2));
        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        final Ref.BooleanRef booleanRef2 = new Ref.BooleanRef();
        int[] liveSize = MegaphoneSplitHelper.fpLiveWindowSize(activity);
        int iCoerceAtLeast = RangesKt.coerceAtLeast(liveSize[0], 320);
        int iCoerceAtLeast2 = RangesKt.coerceAtLeast(liveSize[1], 240);
        float f = iCoerceAtLeast;
        int iCoerceAtLeast3 = RangesKt.coerceAtLeast(MathKt.roundToInt(0.9f * f), 200);
        final int iCoerceIn = RangesKt.coerceIn(MathKt.roundToInt(f * 0.66f), Math.min(megaphoneUiScaler.dp(340), iCoerceAtLeast3), iCoerceAtLeast3);
        float f2 = iCoerceAtLeast2;
        int iCoerceAtLeast4 = RangesKt.coerceAtLeast(MathKt.roundToInt(0.6f * f2), 180);
        final int iCoerceIn2 = RangesKt.coerceIn(MathKt.roundToInt(0.46f * f2), Math.min(megaphoneUiScaler.dp(260), iCoerceAtLeast4), iCoerceAtLeast4);
        int iCoerceAtLeast5 = RangesKt.coerceAtLeast(MathKt.roundToInt(0.86f * f2), iCoerceAtLeast4);
        final int iCoerceIn3 = RangesKt.coerceIn(MathKt.roundToInt(f2 * 0.74f), Math.min(megaphoneUiScaler.dp(320), iCoerceAtLeast5), iCoerceAtLeast5);
        LinearLayout linearLayout = new LinearLayout(activity2);
        linearLayout.setOrientation(1);
        linearLayout.setBackground(MegaphoneTheme.INSTANCE.glassCard(megaphoneUiScaler, zIsNight, 20));
        linearLayout.setPadding(megaphoneUiScaler.dp(18), megaphoneUiScaler.dp(14), megaphoneUiScaler.dp(18), megaphoneUiScaler.dp(14));
        TextView textViewFpCraftPillCtrl = fpCraftPillCtrl(activity2, megaphoneUiScaler, zIsNight, zFpHornChinese ? "刷新通道" : "Refresh", false);
        LinearLayout linearLayout2 = new LinearLayout(activity2);
        linearLayout2.setOrientation(1);
        TextView textView = new TextView(activity2);
        textView.setText(zFpHornChinese ? "选择车外扬声器通道" : "Outside Speaker Bus");
        textView.setTextSize(0, megaphoneUiScaler.spPx(16.0f));
        textView.setTextColor(MegaphoneTheme.INSTANCE.primaryText(zIsNight));
        textView.setTypeface(Typeface.create("sans-serif-medium", 1));
        linearLayout2.addView(textView);
        TextView textView2 = new TextView(activity2);
        if (zFpHornChinese) {
        }
        textView2.setText(str);
        textView2.setTextSize(0, megaphoneUiScaler.spPx(11.5f));
        textView2.setTextColor(MegaphoneTheme.INSTANCE.secondaryText(zIsNight));
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        layoutParams.topMargin = megaphoneUiScaler.dp(3);
        Unit unit = Unit.INSTANCE;
        linearLayout2.addView(textView2, layoutParams);
        LinearLayout linearLayout3 = new LinearLayout(activity2);
        linearLayout3.setOrientation(0);
        linearLayout3.setGravity(16);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(0, -2, 1.0f);
        layoutParams2.setMarginEnd(megaphoneUiScaler.dp(10));
        Unit unit2 = Unit.INSTANCE;
        linearLayout3.addView(linearLayout2, layoutParams2);
        linearLayout3.addView(textViewFpCraftPillCtrl, new LinearLayout.LayoutParams(-2, -2));
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams3.bottomMargin = megaphoneUiScaler.dp(10);
        Unit unit3 = Unit.INSTANCE;
        linearLayout.addView(linearLayout3, layoutParams3);
        final LinearLayout linearLayout4 = new LinearLayout(activity2);
        linearLayout4.setOrientation(1);
        linearLayout4.setPadding(megaphoneUiScaler.dp(4), megaphoneUiScaler.dp(2), megaphoneUiScaler.dp(4), megaphoneUiScaler.dp(2));
        ScrollView scrollView = new ScrollView(activity2);
        scrollView.setVerticalScrollBarEnabled(true);
        scrollView.setBackground(MegaphoneTheme.INSTANCE.recessedCard(megaphoneUiScaler, zIsNight, 14));
        scrollView.setPadding(megaphoneUiScaler.dp(8), megaphoneUiScaler.dp(6), megaphoneUiScaler.dp(8), megaphoneUiScaler.dp(6));
        scrollView.addView(linearLayout4, new ViewGroup.LayoutParams(-1, -2));
        linearLayout.addView(scrollView, new LinearLayout.LayoutParams(-1, 0, 1.0f));
        TextView textViewFpCraftPillCtrl2 = fpCraftPillCtrl(activity2, megaphoneUiScaler, zIsNight, zFpHornChinese ? "恢复默认" : "Reset", false);
        TextView textViewFpCraftPillCtrl3 = fpCraftPillCtrl(activity2, megaphoneUiScaler, zIsNight, zFpHornChinese ? "取消" : "Cancel", false);
        TextView textViewFpCraftPillCtrl4 = fpCraftPillCtrl(activity2, megaphoneUiScaler, zIsNight, zFpHornChinese ? "保存选择" : "Save", true);
        LinearLayout linearLayout5 = new LinearLayout(activity2);
        linearLayout5.setOrientation(0);
        linearLayout5.setGravity(16);
        linearLayout5.addView(textViewFpCraftPillCtrl2, new LinearLayout.LayoutParams(-2, -2));
        linearLayout5.addView(new View(activity2), new LinearLayout.LayoutParams(0, 1, 1.0f));
        LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams4.setMarginEnd(megaphoneUiScaler.dp(10));
        Unit unit4 = Unit.INSTANCE;
        linearLayout5.addView(textViewFpCraftPillCtrl3, layoutParams4);
        linearLayout5.addView(textViewFpCraftPillCtrl4, new LinearLayout.LayoutParams(-2, -2));
        LinearLayout.LayoutParams layoutParams5 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams5.topMargin = megaphoneUiScaler.dp(12);
        Unit unit5 = Unit.INSTANCE;
        linearLayout.addView(linearLayout5, layoutParams5);
        final Dialog dialog = new Dialog(activity2);
        dialog.requestWindowFeature(1);
        dialog.setContentView(linearLayout);
        dialog.setCancelable(true);
        dialog.setCanceledOnTouchOutside(true);
        Window window = dialog.getWindow();
        if (window != null) {
            window.setBackgroundDrawable(new ColorDrawable(0));
            window.setLayout(iCoerceIn, iCoerceIn2);
            window.addFlags(2);
            window.setDimAmount(zIsNight ? 0.52f : 0.34f);
        }
        textViewFpCraftPillCtrl.setOnClickListener(new View.OnClickListener() { // from class: com.zcplay.ext.megaphone.MegaphoneSpeakerDialog$$ExternalSyntheticLambda2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MegaphoneSpeakerDialog.show$lambda$34(objectRef, audioManager, linearLayout4, dialog, iCoerceIn, iCoerceIn2, activity, linkedHashSet, booleanRef2, iCoerceIn3, zFpHornChinese, megaphoneUiScaler, zIsNight, booleanRef, view);
            }
        });
        textViewFpCraftPillCtrl2.setOnClickListener(new View.OnClickListener() { // from class: com.zcplay.ext.megaphone.MegaphoneSpeakerDialog$$ExternalSyntheticLambda3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MegaphoneSpeakerDialog.show$lambda$35(linkedHashSet, booleanRef, booleanRef2, linearLayout4, objectRef, dialog, iCoerceIn, iCoerceIn2, activity, iCoerceIn3, zFpHornChinese, megaphoneUiScaler, zIsNight, view);
            }
        });
        textViewFpCraftPillCtrl3.setOnClickListener(new View.OnClickListener() { // from class: com.zcplay.ext.megaphone.MegaphoneSpeakerDialog$$ExternalSyntheticLambda4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                dialog.dismiss();
            }
        });
        textViewFpCraftPillCtrl4.setOnClickListener(new View.OnClickListener() { // from class: com.zcplay.ext.megaphone.MegaphoneSpeakerDialog$$ExternalSyntheticLambda5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MegaphoneSpeakerDialog.show$lambda$37(linkedHashSet, booleanRef, onSaved, dialog, view);
            }
        });
        show$rebuildRows(linearLayout4, objectRef, dialog, iCoerceIn, iCoerceIn2, activity, linkedHashSet, booleanRef2, iCoerceIn3, zFpHornChinese, megaphoneUiScaler, zIsNight, booleanRef);
        try {
            Result.Companion companion = Result.Companion;
            MegaphoneSpeakerDialog megaphoneSpeakerDialog = this;
            dialog.show();
            MegaphoneSplitHelper.fpAttachSpeakerDialogResize(activity, dialog, megaphoneUiScaler.dp(340));
            Result.constructor-impl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            Result.constructor-impl(ResultKt.createFailure(th));
        }
    }

    private static final void show$rebuildRows(final LinearLayout linearLayout, final Ref.ObjectRef<List<MegaphoneSpeakerOption>> objectRef, final Dialog dialog, final int i, final int i2, final Activity activity, final LinkedHashSet<String> linkedHashSet, final Ref.BooleanRef booleanRef, final int i3, final boolean z, final MegaphoneUiScaler megaphoneUiScaler, final boolean z2, final Ref.BooleanRef booleanRef2) {
        String str;
        String str2;
        Ref.ObjectRef<List<MegaphoneSpeakerOption>> objectRef2 = objectRef;
        int i4 = i;
        linearLayout.removeAllViews();
        int i5 = 0;
        if (((List) objectRef2.element).isEmpty()) {
            Window window = dialog.getWindow();
            if (window != null) {
                window.setLayout(i4, i2);
            }
            TextView textView = new TextView(activity);
            if (z) {
            }
            textView.setText(str2);
            textView.setTextSize(0, megaphoneUiScaler.spPx(12.5f));
            textView.setTextColor(MegaphoneTheme.INSTANCE.secondaryText(z2));
            textView.setPadding(megaphoneUiScaler.dp(12), megaphoneUiScaler.dp(18), megaphoneUiScaler.dp(12), megaphoneUiScaler.dp(18));
            textView.setGravity(17);
            linearLayout.addView(textView, new LinearLayout.LayoutParams(-1, -2));
            return;
        }
        int i6 = i2;
        MegaphoneSpeakerGroups megaphoneSpeakerGroupsFpPartitionOutOptions = MegaphoneSpeakerDialogKt.fpPartitionOutOptions((List) objectRef2.element, linkedHashSet);
        Ref.BooleanRef booleanRef3 = booleanRef;
        boolean z3 = booleanRef3.element || megaphoneSpeakerGroupsFpPartitionOutOptions.fpFetchSmartExpandFolded();
        Window window2 = dialog.getWindow();
        if (window2 != null) {
            window2.setLayout(i4, (!z3 || megaphoneSpeakerGroupsFpPartitionOutOptions.fpFetchFolded().isEmpty()) ? i6 : i3);
        }
        Ref.IntRef intRef = new Ref.IntRef();
        Iterator<MegaphoneSpeakerOption> it = megaphoneSpeakerGroupsFpPartitionOutOptions.fpFetchOuter().iterator();
        while (it.hasNext()) {
            show$rebuildRows$addOptionRow(intRef, linkedHashSet, z, activity, linearLayout, z2, megaphoneUiScaler, booleanRef2, objectRef2, dialog, i4, i6, booleanRef3, i3, it.next());
            objectRef2 = objectRef;
            i4 = i;
            i6 = i2;
            booleanRef3 = booleanRef;
            i5 = i5;
        }
        int i7 = i5;
        if (megaphoneSpeakerGroupsFpPartitionOutOptions.fpFetchFolded().isEmpty()) {
            return;
        }
        show$rebuildRows$addDividerIfNeeded(intRef, linearLayout, activity, z2, megaphoneUiScaler);
        if (z3) {
            if (z) {
                str = "收起更多通道（" + megaphoneSpeakerGroupsFpPartitionOutOptions.fpFetchFolded().size() + " 路非车外） ▴";
            } else {
                str = "Hide other buses (" + megaphoneSpeakerGroupsFpPartitionOutOptions.fpFetchFolded().size() + ") ▴";
            }
        } else if (z) {
            str = "展开更多通道（非车外，不建议，" + megaphoneSpeakerGroupsFpPartitionOutOptions.fpFetchFolded().size() + " 路） ▾";
        } else {
            str = "Show other buses (not recommended, " + megaphoneSpeakerGroupsFpPartitionOutOptions.fpFetchFolded().size() + ") ▾";
        }
        TextView textView2 = new TextView(activity);
        textView2.setText(str);
        textView2.setTextSize(i7, megaphoneUiScaler.spPx(12.0f));
        textView2.setTextColor(MegaphoneTheme.INSTANCE.fpOpCopperAccent(z2));
        textView2.setTypeface(Typeface.create("sans-serif-medium", 1));
        textView2.setGravity(17);
        textView2.setPadding(megaphoneUiScaler.dp(12), megaphoneUiScaler.dp(10), megaphoneUiScaler.dp(12), megaphoneUiScaler.dp(10));
        textView2.setClickable(true);
        textView2.setFocusable(true);
        final boolean z4 = z3;
        LinearLayout linearLayout2 = linearLayout;
        textView2.setOnClickListener(new View.OnClickListener() { // from class: com.zcplay.ext.megaphone.MegaphoneSpeakerDialog$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MegaphoneSpeakerDialog.show$rebuildRows$lambda$33$lambda$32(booleanRef, z4, linearLayout, objectRef, dialog, i, i2, activity, linkedHashSet, i3, z, megaphoneUiScaler, z2, booleanRef2, view);
            }
        });
        linearLayout2.addView(textView2, new LinearLayout.LayoutParams(-1, -2));
        if (z4) {
            Iterator<MegaphoneSpeakerOption> it2 = megaphoneSpeakerGroupsFpPartitionOutOptions.fpFetchFolded().iterator();
            while (it2.hasNext()) {
                show$rebuildRows$addOptionRow(intRef, linkedHashSet, z, activity, linearLayout2, z2, megaphoneUiScaler, booleanRef2, objectRef, dialog, i, i2, booleanRef, i3, it2.next());
                linearLayout2 = linearLayout;
            }
        }
    }

    private static final void show$rebuildRows$addDividerIfNeeded(Ref.IntRef intRef, LinearLayout linearLayout, Activity activity, boolean z, MegaphoneUiScaler megaphoneUiScaler) {
        if (intRef.element > 0) {
            View view = new View(activity);
            view.setBackgroundColor(z ? 450159604 : 579444920);
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, RangesKt.coerceAtLeast(megaphoneUiScaler.dp(1), 1));
            layoutParams.topMargin = megaphoneUiScaler.dp(3);
            layoutParams.bottomMargin = megaphoneUiScaler.dp(3);
            Unit unit = Unit.INSTANCE;
            linearLayout.addView(view, layoutParams);
        }
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0063  */
    /* JADX WARN: Code duplicated, block: B:24:0x008d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:25:0x008f  */
    /* JADX WARN: Code duplicated, block: B:26:0x0092  */
    /* JADX WARN: Code duplicated, block: B:30:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:32:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:33:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:37:0x011e  */
    /* JADX WARN: Code duplicated, block: B:38:0x0121  */
    /* JADX WARN: Code duplicated, block: B:41:0x0146  */
    /* JADX WARN: Code duplicated, block: B:42:0x0150  */
    /* JADX WARN: Code duplicated, block: B:44:0x016a  */
    /* JADX WARN: Code duplicated, block: B:45:0x016e  */
    /* JADX WARN: Code duplicated, block: B:54:0x0215  */
    /* JADX WARN: Code duplicated, block: B:55:0x021c  */
    /* JADX WARN: Code duplicated, block: B:58:0x024c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:59:0x024e  */
    /* JADX WARN: Code duplicated, block: B:60:0x0252  */
    /* JADX WARN: Code duplicated, block: B:61:0x0256 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:62:0x0258  */
    /* JADX WARN: Code duplicated, block: B:63:0x025c  */
    private static final void show$rebuildRows$addOptionRow(Ref.IntRef intRef, final LinkedHashSet<String> linkedHashSet, final boolean z, final Activity activity, final LinearLayout linearLayout, final boolean z2, final MegaphoneUiScaler megaphoneUiScaler, final Ref.BooleanRef booleanRef, final Ref.ObjectRef<List<MegaphoneSpeakerOption>> objectRef, final Dialog dialog, final int i, final int i2, final Ref.BooleanRef booleanRef2, final int i3, final MegaphoneSpeakerOption megaphoneSpeakerOption) {
        String str;
        String str2;
        ArrayList arrayList;
        ArrayList arrayList2;
        Activity activity2;
        String str3;
        int i4;
        GradientDrawable gradientDrawablePrimaryCopperButton;
        LinearLayout linearLayout2;
        String str4;
        int iSecondaryText;
        int i5;
        int i6;
        String str5;
        show$rebuildRows$addDividerIfNeeded(intRef, linearLayout, activity, z2, megaphoneUiScaler);
        intRef.element++;
        boolean zContains = linkedHashSet.contains(megaphoneSpeakerOption.getAddress());
        GradientDrawable gradientDrawable = null;
        if (megaphoneSpeakerOption.fpVerifyBaseOuter()) {
            str2 = z ? "默认车外 · 推荐" : "Default Outer · Rec";
        } else {
            if (!megaphoneSpeakerOption.fpVerifyLikelyOuter()) {
                if (megaphoneSpeakerOption.getType() == 21) {
                    str2 = z ? "音频总线" : "Audio Bus";
                } else {
                    str = null;
                }
                arrayList = new ArrayList();
                if (!StringsKt.isBlank(megaphoneSpeakerOption.getProductName())) {
                    arrayList.add(megaphoneSpeakerOption.getProductName());
                }
                arrayList2 = arrayList;
                arrayList2.add("type=" + megaphoneSpeakerOption.getType());
                if (!megaphoneSpeakerOption.fpVerifyLikelyOuter()) {
                    if (z) {
                        str5 = "非车外通道，谨慎勾选";
                    } else {
                        str5 = "Non-outer bus";
                    }
                    arrayList2.add(str5);
                }
                activity2 = activity;
                LinearLayout linearLayout3 = new LinearLayout(activity2);
                linearLayout3.setOrientation(0);
                linearLayout3.setGravity(16);
                linearLayout3.setPadding(megaphoneUiScaler.dp(12), megaphoneUiScaler.dp(10), megaphoneUiScaler.dp(12), megaphoneUiScaler.dp(10));
                if (zContains) {
                    GradientDrawable gradientDrawable2 = new GradientDrawable();
                    if (z2) {
                        i6 = 617917831;
                    } else {
                        i6 = 616991317;
                    }
                    gradientDrawable2.setColor(i6);
                    gradientDrawable2.setCornerRadius(megaphoneUiScaler.dpF(10.0f));
                    gradientDrawable2.setStroke(RangesKt.coerceAtLeast(megaphoneUiScaler.dp(1), 1), MegaphoneTheme.INSTANCE.fpOpCopperAccent(z2));
                    gradientDrawable = gradientDrawable2;
                }
                linearLayout3.setBackground(gradientDrawable);
                linearLayout3.setClickable(true);
                linearLayout3.setFocusable(true);
                linearLayout3.setOnClickListener(new View.OnClickListener() { // from class: com.zcplay.ext.megaphone.MegaphoneSpeakerDialog$$ExternalSyntheticLambda0
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        MegaphoneSpeakerDialog.show$rebuildRows$addOptionRow$lambda$20$lambda$19(booleanRef, linkedHashSet, megaphoneSpeakerOption, activity, z, linearLayout, objectRef, dialog, i, i2, booleanRef2, i3, megaphoneUiScaler, z2, view);
                    }
                });
                TextView textView = new TextView(activity2);
                if (zContains) {
                    str3 = "✓";
                } else {
                    str3 = "";
                }
                textView.setText(str3);
                textView.setGravity(17);
                textView.setTextSize(0, megaphoneUiScaler.spPx(12.0f));
                textView.setTextColor(-12899037);
                textView.setTypeface(Typeface.DEFAULT_BOLD);
                if (zContains) {
                    gradientDrawablePrimaryCopperButton = MegaphoneTheme.INSTANCE.primaryCopperButton(megaphoneUiScaler, 6);
                } else {
                    GradientDrawable gradientDrawable3 = new GradientDrawable();
                    gradientDrawable3.setColor(0);
                    gradientDrawable3.setCornerRadius(megaphoneUiScaler.dpF(6.0f));
                    int iCoerceAtLeast = RangesKt.coerceAtLeast(megaphoneUiScaler.dp(1), 1);
                    if (z2) {
                        i4 = 1154802676;
                    } else {
                        i4 = 1433766817;
                    }
                    gradientDrawable3.setStroke(iCoerceAtLeast, i4);
                    gradientDrawablePrimaryCopperButton = gradientDrawable3;
                }
                textView.setBackground(gradientDrawablePrimaryCopperButton);
                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(megaphoneUiScaler.dp(22), megaphoneUiScaler.dp(22));
                layoutParams.setMarginEnd(megaphoneUiScaler.dp(12));
                Unit unit = Unit.INSTANCE;
                linearLayout3.addView(textView, layoutParams);
                LinearLayout linearLayout4 = new LinearLayout(activity2);
                linearLayout4.setOrientation(1);
                linearLayout2 = new LinearLayout(activity2);
                linearLayout2.setOrientation(0);
                linearLayout2.setGravity(16);
                TextView textView2 = new TextView(activity2);
                textView2.setText(megaphoneSpeakerOption.getAddress());
                textView2.setTextSize(0, megaphoneUiScaler.spPx(13.5f));
                textView2.setTextColor(MegaphoneTheme.INSTANCE.primaryText(z2));
                textView2.setTypeface(Typeface.create("sans-serif-medium", 1));
                textView2.setMaxLines(1);
                textView2.setEllipsize(TextUtils.TruncateAt.END);
                linearLayout2.addView(textView2, new LinearLayout.LayoutParams(-2, -2));
                str4 = str;
                if (str4 != null && !StringsKt.isBlank(str4)) {
                    TextView textView3 = new TextView(activity2);
                    textView3.setText(str4);
                    textView3.setTextSize(0, megaphoneUiScaler.spPx(10.5f));
                    if (megaphoneSpeakerOption.fpVerifyLikelyOuter()) {
                        iSecondaryText = MegaphoneTheme.INSTANCE.fpOpCopperAccent(z2);
                    } else {
                        iSecondaryText = MegaphoneTheme.INSTANCE.secondaryText(z2);
                    }
                    textView3.setTextColor(iSecondaryText);
                    textView3.setTypeface(Typeface.create("sans-serif-medium", 1));
                    textView3.setPadding(megaphoneUiScaler.dp(7), megaphoneUiScaler.dp(2), megaphoneUiScaler.dp(7), megaphoneUiScaler.dp(2));
                    GradientDrawable gradientDrawable4 = new GradientDrawable();
                    if (megaphoneSpeakerOption.fpVerifyLikelyOuter()) {
                        if (z2) {
                            i5 = 651472263;
                        } else {
                            i5 = 583436885;
                        }
                    } else if (z2) {
                        i5 = 517268468;
                    } else {
                        i5 = 443911073;
                    }
                    gradientDrawable4.setColor(i5);
                    gradientDrawable4.setCornerRadius(megaphoneUiScaler.dpF(6.0f));
                    textView3.setBackground(gradientDrawable4);
                    LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
                    layoutParams2.setMarginStart(megaphoneUiScaler.dp(8));
                    Unit unit2 = Unit.INSTANCE;
                    linearLayout2.addView(textView3, layoutParams2);
                }
                linearLayout4.addView(linearLayout2, new LinearLayout.LayoutParams(-1, -2));
                TextView textView4 = new TextView(activity2);
                textView4.setText(CollectionsKt.joinToString$default(arrayList, " · ", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null));
                textView4.setTextSize(0, megaphoneUiScaler.spPx(11.0f));
                textView4.setTextColor(MegaphoneTheme.INSTANCE.secondaryText(z2));
                textView4.setMaxLines(1);
                textView4.setEllipsize(TextUtils.TruncateAt.END);
                LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-1, -2);
                layoutParams3.topMargin = megaphoneUiScaler.dp(2);
                Unit unit3 = Unit.INSTANCE;
                linearLayout4.addView(textView4, layoutParams3);
                linearLayout3.addView(linearLayout4, new LinearLayout.LayoutParams(0, -2, 1.0f));
                linearLayout.addView(linearLayout3, new LinearLayout.LayoutParams(-1, -2));
            }
            str2 = z ? "车外总线" : "Outer Bus";
        }
        str = str2;
        arrayList = new ArrayList();
        if (!StringsKt.isBlank(megaphoneSpeakerOption.getProductName())) {
            arrayList.add(megaphoneSpeakerOption.getProductName());
        }
        arrayList2 = arrayList;
        arrayList2.add("type=" + megaphoneSpeakerOption.getType());
        if (!megaphoneSpeakerOption.fpVerifyLikelyOuter()) {
            if (z) {
                str5 = "非车外通道，谨慎勾选";
            } else {
                str5 = "Non-outer bus";
            }
            arrayList2.add(str5);
        }
        activity2 = activity;
        LinearLayout linearLayout5 = new LinearLayout(activity2);
        linearLayout5.setOrientation(0);
        linearLayout5.setGravity(16);
        linearLayout5.setPadding(megaphoneUiScaler.dp(12), megaphoneUiScaler.dp(10), megaphoneUiScaler.dp(12), megaphoneUiScaler.dp(10));
        if (zContains) {
            GradientDrawable gradientDrawable5 = new GradientDrawable();
            if (z2) {
                i6 = 617917831;
            } else {
                i6 = 616991317;
            }
            gradientDrawable5.setColor(i6);
            gradientDrawable5.setCornerRadius(megaphoneUiScaler.dpF(10.0f));
            gradientDrawable5.setStroke(RangesKt.coerceAtLeast(megaphoneUiScaler.dp(1), 1), MegaphoneTheme.INSTANCE.fpOpCopperAccent(z2));
            gradientDrawable = gradientDrawable5;
        }
        linearLayout5.setBackground(gradientDrawable);
        linearLayout5.setClickable(true);
        linearLayout5.setFocusable(true);
        linearLayout5.setOnClickListener(new View.OnClickListener() { // from class: com.zcplay.ext.megaphone.MegaphoneSpeakerDialog$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MegaphoneSpeakerDialog.show$rebuildRows$addOptionRow$lambda$20$lambda$19(booleanRef, linkedHashSet, megaphoneSpeakerOption, activity, z, linearLayout, objectRef, dialog, i, i2, booleanRef2, i3, megaphoneUiScaler, z2, view);
            }
        });
        TextView textView5 = new TextView(activity2);
        if (zContains) {
            str3 = "✓";
        } else {
            str3 = "";
        }
        textView5.setText(str3);
        textView5.setGravity(17);
        textView5.setTextSize(0, megaphoneUiScaler.spPx(12.0f));
        textView5.setTextColor(-12899037);
        textView5.setTypeface(Typeface.DEFAULT_BOLD);
        if (zContains) {
            gradientDrawablePrimaryCopperButton = MegaphoneTheme.INSTANCE.primaryCopperButton(megaphoneUiScaler, 6);
        } else {
            GradientDrawable gradientDrawable6 = new GradientDrawable();
            gradientDrawable6.setColor(0);
            gradientDrawable6.setCornerRadius(megaphoneUiScaler.dpF(6.0f));
            int iCoerceAtLeast2 = RangesKt.coerceAtLeast(megaphoneUiScaler.dp(1), 1);
            if (z2) {
                i4 = 1154802676;
            } else {
                i4 = 1433766817;
            }
            gradientDrawable6.setStroke(iCoerceAtLeast2, i4);
            gradientDrawablePrimaryCopperButton = gradientDrawable6;
        }
        textView5.setBackground(gradientDrawablePrimaryCopperButton);
        LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(megaphoneUiScaler.dp(22), megaphoneUiScaler.dp(22));
        layoutParams4.setMarginEnd(megaphoneUiScaler.dp(12));
        Unit unit4 = Unit.INSTANCE;
        linearLayout5.addView(textView5, layoutParams4);
        LinearLayout linearLayout6 = new LinearLayout(activity2);
        linearLayout6.setOrientation(1);
        linearLayout2 = new LinearLayout(activity2);
        linearLayout2.setOrientation(0);
        linearLayout2.setGravity(16);
        TextView textView6 = new TextView(activity2);
        textView6.setText(megaphoneSpeakerOption.getAddress());
        textView6.setTextSize(0, megaphoneUiScaler.spPx(13.5f));
        textView6.setTextColor(MegaphoneTheme.INSTANCE.primaryText(z2));
        textView6.setTypeface(Typeface.create("sans-serif-medium", 1));
        textView6.setMaxLines(1);
        textView6.setEllipsize(TextUtils.TruncateAt.END);
        linearLayout2.addView(textView6, new LinearLayout.LayoutParams(-2, -2));
        str4 = str;
        if (str4 != null) {
            TextView textView7 = new TextView(activity2);
            textView7.setText(str4);
            textView7.setTextSize(0, megaphoneUiScaler.spPx(10.5f));
            if (megaphoneSpeakerOption.fpVerifyLikelyOuter()) {
                iSecondaryText = MegaphoneTheme.INSTANCE.fpOpCopperAccent(z2);
            } else {
                iSecondaryText = MegaphoneTheme.INSTANCE.secondaryText(z2);
            }
            textView7.setTextColor(iSecondaryText);
            textView7.setTypeface(Typeface.create("sans-serif-medium", 1));
            textView7.setPadding(megaphoneUiScaler.dp(7), megaphoneUiScaler.dp(2), megaphoneUiScaler.dp(7), megaphoneUiScaler.dp(2));
            GradientDrawable gradientDrawable7 = new GradientDrawable();
            if (megaphoneSpeakerOption.fpVerifyLikelyOuter()) {
                if (z2) {
                    i5 = 651472263;
                } else {
                    i5 = 583436885;
                }
            } else if (z2) {
                i5 = 517268468;
            } else {
                i5 = 443911073;
            }
            gradientDrawable7.setColor(i5);
            gradientDrawable7.setCornerRadius(megaphoneUiScaler.dpF(6.0f));
            textView7.setBackground(gradientDrawable7);
            LinearLayout.LayoutParams layoutParams5 = new LinearLayout.LayoutParams(-2, -2);
            layoutParams5.setMarginStart(megaphoneUiScaler.dp(8));
            Unit unit5 = Unit.INSTANCE;
            linearLayout2.addView(textView7, layoutParams5);
        }
        linearLayout6.addView(linearLayout2, new LinearLayout.LayoutParams(-1, -2));
        TextView textView8 = new TextView(activity2);
        textView8.setText(CollectionsKt.joinToString$default(arrayList, " · ", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null));
        textView8.setTextSize(0, megaphoneUiScaler.spPx(11.0f));
        textView8.setTextColor(MegaphoneTheme.INSTANCE.secondaryText(z2));
        textView8.setMaxLines(1);
        textView8.setEllipsize(TextUtils.TruncateAt.END);
        LinearLayout.LayoutParams layoutParams6 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams6.topMargin = megaphoneUiScaler.dp(2);
        Unit unit6 = Unit.INSTANCE;
        linearLayout6.addView(textView8, layoutParams6);
        linearLayout5.addView(linearLayout6, new LinearLayout.LayoutParams(0, -2, 1.0f));
        linearLayout.addView(linearLayout5, new LinearLayout.LayoutParams(-1, -2));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void show$rebuildRows$addOptionRow$lambda$20$lambda$19(Ref.BooleanRef booleanRef, LinkedHashSet linkedHashSet, MegaphoneSpeakerOption megaphoneSpeakerOption, Activity activity, boolean z, LinearLayout linearLayout, Ref.ObjectRef objectRef, Dialog dialog, int i, int i2, Ref.BooleanRef booleanRef2, int i3, MegaphoneUiScaler megaphoneUiScaler, boolean z2, View view) {
        booleanRef.element = false;
        if (linkedHashSet.contains(megaphoneSpeakerOption.getAddress())) {
            if (linkedHashSet.size() <= 1) {
                Toast.makeText(activity, z ? "至少保留 1 路车外扬声器通道" : "Keep at least 1 output bus", 0).show();
                return;
            }
            linkedHashSet.remove(megaphoneSpeakerOption.getAddress());
        } else {
            linkedHashSet.add(megaphoneSpeakerOption.getAddress());
        }
        show$rebuildRows(linearLayout, objectRef, dialog, i, i2, activity, linkedHashSet, booleanRef2, i3, z, megaphoneUiScaler, z2, booleanRef);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void show$rebuildRows$lambda$33$lambda$32(Ref.BooleanRef booleanRef, boolean z, LinearLayout linearLayout, Ref.ObjectRef objectRef, Dialog dialog, int i, int i2, Activity activity, LinkedHashSet linkedHashSet, int i3, boolean z2, MegaphoneUiScaler megaphoneUiScaler, boolean z3, Ref.BooleanRef booleanRef2, View view) {
        booleanRef.element = !z;
        show$rebuildRows(linearLayout, objectRef, dialog, i, i2, activity, linkedHashSet, booleanRef, i3, z2, megaphoneUiScaler, z3, booleanRef2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void show$lambda$34(Ref.ObjectRef objectRef, AudioManager audioManager, LinearLayout linearLayout, Dialog dialog, int i, int i2, Activity activity, LinkedHashSet linkedHashSet, Ref.BooleanRef booleanRef, int i3, boolean z, MegaphoneUiScaler megaphoneUiScaler, boolean z2, Ref.BooleanRef booleanRef2, View view) {
        objectRef.element = MegaphoneSpeakerSet.INSTANCE.fpCatalogOutOptions(audioManager);
        show$rebuildRows(linearLayout, objectRef, dialog, i, i2, activity, linkedHashSet, booleanRef, i3, z, megaphoneUiScaler, z2, booleanRef2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void show$lambda$35(LinkedHashSet linkedHashSet, Ref.BooleanRef booleanRef, Ref.BooleanRef booleanRef2, LinearLayout linearLayout, Ref.ObjectRef objectRef, Dialog dialog, int i, int i2, Activity activity, int i3, boolean z, MegaphoneUiScaler megaphoneUiScaler, boolean z2, View view) {
        linkedHashSet.clear();
        linkedHashSet.add(MegaphonePrefsKt.DEFAULT_OUTER_BUS_ADDRESS);
        booleanRef.element = true;
        booleanRef2.element = false;
        show$rebuildRows(linearLayout, objectRef, dialog, i, i2, activity, linkedHashSet, booleanRef2, i3, z, megaphoneUiScaler, z2, booleanRef);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void show$lambda$37(LinkedHashSet linkedHashSet, Ref.BooleanRef booleanRef, Function2 function2, Dialog dialog, View view) {
        List listListOf = linkedHashSet.isEmpty() ? CollectionsKt.listOf(MegaphonePrefsKt.DEFAULT_OUTER_BUS_ADDRESS) : CollectionsKt.toList(linkedHashSet);
        function2.invoke(listListOf, Boolean.valueOf((booleanRef.element || Intrinsics.areEqual(listListOf, CollectionsKt.listOf(MegaphonePrefsKt.DEFAULT_OUTER_BUS_ADDRESS))) ? false : true));
        dialog.dismiss();
    }

    private final TextView fpCraftPillCtrl(Context context, MegaphoneUiScaler megaphoneUiScaler, boolean z, String str, boolean z2) {
        GradientDrawable gradientDrawableSecondaryGlassButton;
        TextView textView = new TextView(context);
        textView.setText(str);
        textView.setGravity(17);
        textView.setTextSize(0, megaphoneUiScaler.spPx(13.0f));
        textView.setTextColor(z2 ? -12899037 : MegaphoneTheme.INSTANCE.primaryText(z));
        textView.setTypeface(Typeface.create("sans-serif-medium", 1));
        textView.setPadding(megaphoneUiScaler.dp(15), megaphoneUiScaler.dp(8), megaphoneUiScaler.dp(15), megaphoneUiScaler.dp(8));
        if (z2) {
            gradientDrawableSecondaryGlassButton = MegaphoneTheme.INSTANCE.primaryCopperButton(megaphoneUiScaler, 10);
        } else {
            gradientDrawableSecondaryGlassButton = MegaphoneTheme.INSTANCE.secondaryGlassButton(megaphoneUiScaler, z, 10);
        }
        textView.setBackground(gradientDrawableSecondaryGlassButton);
        textView.setClickable(true);
        textView.setFocusable(true);
        return textView;
    }
}
