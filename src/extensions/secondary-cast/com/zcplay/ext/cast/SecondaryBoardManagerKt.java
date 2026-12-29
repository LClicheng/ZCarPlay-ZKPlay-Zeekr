package com.zcplay.ext.cast;

import android.content.Context;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: SecondaryBoardManager.kt */
@Metadata(d1 = {"\u0000L\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u001a\\\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\n2\b\b\u0002\u0010\r\u001a\u00020\u000e2\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00010\u0010H\u0000\u001a8\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\b\b\u0002\u0010\u0017\u001a\u00020\u00162\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00010\u0019H\u0000¨\u0006\u001a"}, d2 = {"populateAppGrid", "", "context", "Landroid/content/Context;", "container", "Landroid/widget/LinearLayout;", "apps", "", "Lcom/zcplay/ext/cast/CastAppEntry;", "cols", "", "iconSizeDp", "textColor", "labelTextSp", "", "onAppClick", "Lkotlin/Function1;", "buildBoardPillButton", "Landroid/widget/TextView;", "label", "", "highlight", "", "darkMode", "onClick", "Lkotlin/Function0;", SecondaryCastExtensionPlugin.MODULE_ID}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class SecondaryBoardManagerKt {
    public static /* synthetic */ void populateAppGrid$default(Context context, LinearLayout linearLayout, List list, int i, int i2, int i3, float f, Function1 function1, int i4, Object obj) {
        if ((i4 & 64) != 0) {
            f = 14.0f;
        }
        fpPopulateClientGrid(context, linearLayout, list, i, i2, i3, f, function1);
    }

    public static final void fpPopulateClientGrid(Context context, LinearLayout linearLayout, List<CastAppEntry> list, int i, int i2, int i3, float f, final Function1<? super CastAppEntry, Unit> function1) {
        Context context2 = context;
        List<CastAppEntry> list2 = list;
        Intrinsics.checkNotNullParameter(context2, "context");
        Intrinsics.checkNotNullParameter(linearLayout, "container");
        Intrinsics.checkNotNullParameter(list2, "apps");
        Intrinsics.checkNotNullParameter(function1, "onAppClick");
        float f2 = context2.getResources().getDisplayMetrics().density;
        int iCoerceAtLeast = RangesKt.coerceAtLeast(i, 2);
        linearLayout.removeAllViews();
        int i4 = 0;
        int i5 = 0;
        while (i5 < list2.size()) {
            LinearLayout linearLayout2 = new LinearLayout(context2);
            linearLayout2.setOrientation(i4);
            int i6 = i4;
            while (i6 < iCoerceAtLeast) {
                LinearLayout linearLayout3 = new LinearLayout(context2);
                linearLayout3.setOrientation(1);
                linearLayout3.setGravity(1);
                linearLayout3.setPadding(populateAppGrid$dp(f2, 6), populateAppGrid$dp(f2, 10), populateAppGrid$dp(f2, 6), populateAppGrid$dp(f2, 12));
                if (i5 < list2.size()) {
                    int i7 = i5 + 1;
                    final CastAppEntry castAppEntry = list2.get(i5);
                    int iPopulateAppGrid$dp = populateAppGrid$dp(f2, i2);
                    ImageView imageView = new ImageView(context2);
                    imageView.setImageDrawable(castAppEntry.getIcon());
                    imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
                    GradientDrawable gradientDrawable = new GradientDrawable();
                    gradientDrawable.setColor(620756991);
                    gradientDrawable.setCornerRadius(populateAppGrid$dp(f2, MathKt.roundToInt(i2 * 0.22f)));
                    imageView.setBackground(gradientDrawable);
                    imageView.setClipToOutline(true);
                    linearLayout3.addView(imageView, new LinearLayout.LayoutParams(iPopulateAppGrid$dp, iPopulateAppGrid$dp));
                    TextView textView = new TextView(context2);
                    textView.setText(castAppEntry.getLabel());
                    textView.setTextColor(i3);
                    textView.setTextSize(2, f);
                    textView.setTypeface(Typeface.create("sans-serif-medium", 0));
                    textView.setGravity(1);
                    textView.setSingleLine(true);
                    textView.setEllipsize(TextUtils.TruncateAt.END);
                    LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
                    layoutParams.topMargin = populateAppGrid$dp(f2, 7);
                    Unit unit = Unit.INSTANCE;
                    linearLayout3.addView(textView, layoutParams);
                    linearLayout3.setClickable(true);
                    linearLayout3.setFocusable(true);
                    linearLayout3.setOnClickListener(new View.OnClickListener() { // from class: com.zcplay.ext.cast.SecondaryBoardManagerKt$$ExternalSyntheticLambda0
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            function1.invoke(castAppEntry);
                        }
                    });
                    i5 = i7;
                }
                i4 = 0;
                linearLayout2.addView(linearLayout3, new LinearLayout.LayoutParams(0, -2, 1.0f));
                i6++;
                context2 = context;
                list2 = list;
            }
            linearLayout.addView(linearLayout2, new LinearLayout.LayoutParams(-1, -2));
            context2 = context;
            list2 = list;
        }
    }

    private static final int populateAppGrid$dp(float f, int i) {
        return MathKt.roundToInt(i * f);
    }

    public static /* synthetic */ TextView buildBoardPillButton$default(Context context, String str, boolean z, boolean z2, Function0 function0, int i, Object obj) {
        if ((i & 8) != 0) {
            z2 = true;
        }
        return fpComposeBoardPillCtrl(context, str, z, z2, function0);
    }

    public static final TextView fpComposeBoardPillCtrl(Context context, String str, boolean z, boolean z2, final Function0<Unit> function0) {
        int color;
        int i;
        int color2;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(str, "label");
        Intrinsics.checkNotNullParameter(function0, "onClick");
        float f = context.getResources().getDisplayMetrics().density;
        if (z) {
            color = Color.parseColor("#D9FF8A00");
        } else {
            color = z2 ? 1090519039 : 638852134;
        }
        if (z) {
            i = 1728053247;
        } else {
            i = z2 ? 872415231 : 773069862;
        }
        if (z) {
            color2 = -1;
        } else if (z2) {
            color2 = Color.parseColor("#F2F3F5");
        } else {
            color2 = Color.parseColor("#18202B");
        }
        TextView textView = new TextView(context);
        textView.setText(str);
        textView.setTextColor(color2);
        textView.setTextSize(2, 13.5f);
        textView.setTypeface(Typeface.create("sans-serif-medium", z ? 1 : 0));
        textView.setGravity(17);
        textView.setSingleLine(true);
        textView.setPadding(buildBoardPillButton$dp$7(f, 14), 0, buildBoardPillButton$dp$7(f, 14), 0);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(color);
        gradientDrawable.setStroke(RangesKt.coerceAtLeast(buildBoardPillButton$dp$7(f, 1), 1), i);
        gradientDrawable.setCornerRadius(buildBoardPillButton$dp$7(f, 18));
        textView.setBackground(gradientDrawable);
        textView.setClickable(true);
        textView.setFocusable(true);
        textView.setOnClickListener(new View.OnClickListener() { // from class: com.zcplay.ext.cast.SecondaryBoardManagerKt$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                function0.invoke();
            }
        });
        return textView;
    }

    private static final int buildBoardPillButton$dp$7(float f, int i) {
        return MathKt.roundToInt(i * f);
    }
}
