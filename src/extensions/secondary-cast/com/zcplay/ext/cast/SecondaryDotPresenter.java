package com.zcplay.ext.cast;

import android.app.Activity;
import android.app.Presentation;
import android.content.Context;
import android.graphics.Typeface;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.GradientDrawable;
import android.view.Display;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.LinkedHashMap;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: SecondaryBoardManager.kt */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J*\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u00062\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\n0\u000fJ\u000e\u0010\u0010\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u0006J\u0006\u0010\u0011\u001a\u00020\nR*\u0010\u0004\u001a\u001e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005j\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0007`\bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/zcplay/ext/cast/SecondaryDotPresenter;", "", "<init>", "()V", "shown", "Ljava/util/LinkedHashMap;", "", "Landroid/app/Presentation;", "Lkotlin/collections/LinkedHashMap;", "show", "", "hostActivity", "Landroid/app/Activity;", "displayId", "onTap", "Lkotlin/Function1;", "hide", "hideAll", SecondaryCastExtensionPlugin.MODULE_ID}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class SecondaryDotPresenter {
    public static final SecondaryDotPresenter INSTANCE = new SecondaryDotPresenter();
    private static final LinkedHashMap<Integer, Presentation> shown = new LinkedHashMap<>();

    private SecondaryDotPresenter() {
    }

    public final synchronized void show(Activity hostActivity, final int displayId, final Function1<? super Integer, Unit> onTap) {
        Intrinsics.checkNotNullParameter(hostActivity, "hostActivity");
        Intrinsics.checkNotNullParameter(onTap, "onTap");
        if (displayId > 0) {
            LinkedHashMap<Integer, Presentation> linkedHashMap = shown;
            if (!linkedHashMap.containsKey(Integer.valueOf(displayId))) {
                if (!hostActivity.isFinishing() && !hostActivity.isDestroyed()) {
                    Display displayDisplayById = CastDisplayScanner.INSTANCE.displayById(hostActivity, displayId);
                    if (displayDisplayById == null) {
                        return;
                    }
                    try {
                        Result.Companion companion = Result.Companion;
                        SecondaryDotPresenter secondaryDotPresenter = this;
                        Presentation presentation = new Presentation(hostActivity, displayDisplayById);
                        Context context = presentation.getContext();
                        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                        float f = context.getResources().getDisplayMetrics().density;
                        LinearLayout linearLayout = new LinearLayout(context);
                        linearLayout.setOrientation(1);
                        linearLayout.setGravity(17);
                        GradientDrawable gradientDrawable = new GradientDrawable();
                        gradientDrawable.setShape(1);
                        gradientDrawable.setColor(1711276032);
                        gradientDrawable.setStroke(RangesKt.coerceAtLeast(show$lambda$5$dp(f, 2), 1), 1308622847);
                        linearLayout.setBackground(gradientDrawable);
                        linearLayout.setOnClickListener(new View.OnClickListener() { // from class: com.zcplay.ext.cast.SecondaryDotPresenter$$ExternalSyntheticLambda0
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                SecondaryDotPresenter.show$lambda$5$lambda$2$lambda$1(onTap, displayId, view);
                            }
                        });
                        TextView textView = new TextView(context);
                        textView.setText("A");
                        textView.setTextColor(-520093697);
                        textView.setTextSize(2, 42.0f);
                        textView.setTypeface(Typeface.create("sans-serif-medium", 1));
                        textView.setGravity(17);
                        linearLayout.addView(textView);
                        presentation.setContentView(linearLayout);
                        Window window = presentation.getWindow();
                        if (window != null) {
                            window.setBackgroundDrawable(new ColorDrawable(0));
                            window.setFormat(-3);
                            window.clearFlags(2);
                            WindowManager.LayoutParams attributes = window.getAttributes();
                            attributes.width = show$lambda$5$dp(f, 88);
                            attributes.height = show$lambda$5$dp(f, 88);
                            attributes.gravity = 8388661;
                            attributes.x = show$lambda$5$dp(f, 18);
                            attributes.y = show$lambda$5$dp(f, 18);
                            attributes.flags |= 8;
                            window.setAttributes(attributes);
                        }
                        presentation.show();
                        linkedHashMap.put(Integer.valueOf(displayId), presentation);
                        Result.constructor-impl(Unit.INSTANCE);
                    } catch (Throwable th) {
                        Result.Companion companion2 = Result.Companion;
                        Result.constructor-impl(ResultKt.createFailure(th));
                    }
                }
            }
        }
    }

    private static final int show$lambda$5$dp(float f, int i) {
        return MathKt.roundToInt(i * f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void show$lambda$5$lambda$2$lambda$1(Function1 function1, int i, View view) {
        function1.invoke(Integer.valueOf(i));
    }

    public final synchronized void hide(int displayId) {
        Presentation presentationRemove = shown.remove(Integer.valueOf(displayId));
        if (presentationRemove == null) {
            return;
        }
        try {
            Result.Companion companion = Result.Companion;
            SecondaryDotPresenter secondaryDotPresenter = this;
            presentationRemove.dismiss();
            Result.constructor-impl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            Result.constructor-impl(ResultKt.createFailure(th));
        }
    }

    public final synchronized void fpConcealEvery() {
        Set<Integer> setKeySet = shown.keySet();
        Intrinsics.checkNotNullExpressionValue(setKeySet, "<get-keys>(...)");
        for (Object obj : CollectionsKt.toList(setKeySet)) {
            Intrinsics.checkNotNullExpressionValue(obj, "next(...)");
            hide(((Number) obj).intValue());
        }
    }
}
