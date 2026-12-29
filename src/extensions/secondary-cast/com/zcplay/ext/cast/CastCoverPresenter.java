package com.zcplay.ext.cast;

import android.app.Activity;
import android.app.Presentation;
import android.content.Context;
import android.graphics.Color;
import android.graphics.Typeface;
import android.view.Display;
import android.view.Window;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: CastCloser.kt */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÀ\u0002\u0018\u00002\u00020\u0001:\u0001\u0014B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u0006J\u0010\u0010\f\u001a\u0004\u0018\u00010\r2\u0006\u0010\u000b\u001a\u00020\u0006J\u001e\u0010\u000e\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\rJ\u000e\u0010\u0012\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u0006J\u0006\u0010\u0013\u001a\u00020\u0006R*\u0010\u0004\u001a\u001e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005j\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0007`\bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Lcom/zcplay/ext/cast/CastCoverPresenter;", "", "<init>", "()V", "shown", "Ljava/util/LinkedHashMap;", "", "Lcom/zcplay/ext/cast/CastCoverPresenter$CoverEntry;", "Lkotlin/collections/LinkedHashMap;", "isCovering", "", "displayId", "coveredLabel", "", "show", "hostActivity", "Landroid/app/Activity;", "label", "dismissOn", "dismissAll", "CoverEntry", SecondaryCastExtensionPlugin.MODULE_ID}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class CastCoverPresenter {
    public static final CastCoverPresenter INSTANCE = new CastCoverPresenter();
    private static final LinkedHashMap<Integer, CoverEntry> shown = new LinkedHashMap<>();

    /* JADX INFO: compiled from: CastCloser.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0082\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0007HÆ\u0003J'\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0019"}, d2 = {"Lcom/zcplay/ext/cast/CastCoverPresenter$CoverEntry;", "", "displayId", "", "label", "", "presentation", "Landroid/app/Presentation;", "<init>", "(ILjava/lang/String;Landroid/app/Presentation;)V", "getDisplayId", "()I", "getLabel", "()Ljava/lang/String;", "getPresentation", "()Landroid/app/Presentation;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", SecondaryCastExtensionPlugin.MODULE_ID}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final /* data */ class CoverEntry {
        private final int displayId;
        private final String label;
        private final Presentation presentation;

        public static /* synthetic */ CoverEntry copy$default(CoverEntry coverEntry, int i, String str, Presentation presentation, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                i = coverEntry.displayId;
            }
            if ((i2 & 2) != 0) {
                str = coverEntry.label;
            }
            if ((i2 & 4) != 0) {
                presentation = coverEntry.presentation;
            }
            return coverEntry.copy(i, str, presentation);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getDisplayId() {
            return this.displayId;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getLabel() {
            return this.label;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final Presentation getPresentation() {
            return this.presentation;
        }

        public final CoverEntry copy(int displayId, String label, Presentation presentation) {
            Intrinsics.checkNotNullParameter(label, "label");
            Intrinsics.checkNotNullParameter(presentation, "presentation");
            return new CoverEntry(displayId, label, presentation);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof CoverEntry)) {
                return false;
            }
            CoverEntry coverEntry = (CoverEntry) other;
            return this.displayId == coverEntry.displayId && Intrinsics.areEqual(this.label, coverEntry.label) && Intrinsics.areEqual(this.presentation, coverEntry.presentation);
        }

        public int hashCode() {
            return (((Integer.hashCode(this.displayId) * 31) + this.label.hashCode()) * 31) + this.presentation.hashCode();
        }

        public String toString() {
            return "CoverEntry(displayId=" + this.displayId + ", label=" + this.label + ", presentation=" + this.presentation + ")";
        }

        public CoverEntry(int i, String str, Presentation presentation) {
            Intrinsics.checkNotNullParameter(str, "label");
            Intrinsics.checkNotNullParameter(presentation, "presentation");
            this.displayId = i;
            this.label = str;
            this.presentation = presentation;
        }

        public final int getDisplayId() {
            return this.displayId;
        }

        public final String getLabel() {
            return this.label;
        }

        public final Presentation fpFetchPresentation() {
            return this.presentation;
        }
    }

    private CastCoverPresenter() {
    }

    public final synchronized boolean fpVerifyCovering(int i) {
        return shown.containsKey(Integer.valueOf(i));
    }

    public final synchronized String fpCoveredCaption(int i) {
        CoverEntry coverEntry;
        coverEntry = shown.get(Integer.valueOf(i));
        return coverEntry != null ? coverEntry.getLabel() : null;
    }

    public final synchronized boolean show(Activity hostActivity, final int displayId, String label) {
        Object obj;
        String str;
        Intrinsics.checkNotNullParameter(hostActivity, "hostActivity");
        Intrinsics.checkNotNullParameter(label, "label");
        if (displayId <= 0) {
            return false;
        }
        if (!hostActivity.isFinishing() && !hostActivity.isDestroyed()) {
            Display displayDisplayById = CastDisplayScanner.INSTANCE.displayById(hostActivity, displayId);
            if (displayDisplayById == null) {
                return false;
            }
            fpOpDismissOn(displayId);
            try {
                Result.Companion companion = Result.Companion;
                CastCoverPresenter castCoverPresenter = this;
                Presentation presentation = new Presentation(hostActivity, displayDisplayById);
                Context context = presentation.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                Float fValueOf = Float.valueOf(context.getResources().getDisplayMetrics().density);
                if (fValueOf.floatValue() <= 0.0f) {
                    fValueOf = null;
                }
                float fFloatValue = fValueOf != null ? fValueOf.floatValue() : hostActivity.getResources().getDisplayMetrics().density;
                LinearLayout linearLayout = new LinearLayout(context);
                linearLayout.setOrientation(1);
                linearLayout.setGravity(17);
                linearLayout.setBackgroundColor(Color.parseColor("#0D0E11"));
                linearLayout.setPadding(show$lambda$6$dp(fFloatValue, 32), show$lambda$6$dp(fFloatValue, 32), show$lambda$6$dp(fFloatValue, 32), show$lambda$6$dp(fFloatValue, 32));
                TextView textView = new TextView(context);
                textView.setText("已撤回投屏");
                textView.setTextColor(Color.parseColor("#F2F3F5"));
                textView.setTextSize(2, 28.0f);
                textView.setTypeface(Typeface.create("sans-serif-medium", 1));
                textView.setGravity(17);
                linearLayout.addView(textView);
                TextView textView2 = new TextView(context);
                if (!StringsKt.isBlank(label)) {
                    str = "已遮挡「" + label + "」，重新投放应用或点击解除遮挡即可恢复";
                }
                textView2.setText(str);
                textView2.setTextColor(Color.parseColor("#8E9096"));
                textView2.setTextSize(2, 16.0f);
                textView2.setGravity(17);
                textView2.setPadding(0, show$lambda$6$dp(fFloatValue, 14), 0, show$lambda$6$dp(fFloatValue, 28));
                linearLayout.addView(textView2);
                linearLayout.addView(SecondaryBoardManagerKt.fpComposeBoardPillCtrl(context, "解除遮挡", false, true, new Function0() { // from class: com.zcplay.ext.cast.CastCoverPresenter$$ExternalSyntheticLambda0
                    public final Object invoke() {
                        return CastCoverPresenter.show$lambda$6$lambda$4(this.f$0, displayId);
                    }
                }), new LinearLayout.LayoutParams(-2, show$lambda$6$dp(fFloatValue, 46)));
                presentation.setContentView(linearLayout);
                Window window = presentation.getWindow();
                if (window != null) {
                    window.clearFlags(2);
                    window.setDimAmount(0.0f);
                    window.setLayout(-1, -1);
                }
                presentation.show();
                shown.put(Integer.valueOf(displayId), new CoverEntry(displayId, label, presentation));
                obj = Result.constructor-impl(true);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj = Result.constructor-impl(ResultKt.createFailure(th));
            }
            if (Result.isFailure-impl(obj)) {
                obj = false;
            }
            return ((Boolean) obj).booleanValue();
        }
        return false;
    }

    private static final int show$lambda$6$dp(float f, int i) {
        return MathKt.roundToInt(i * f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit show$lambda$6$lambda$4(CastCoverPresenter castCoverPresenter, int i) {
        castCoverPresenter.fpOpDismissOn(i);
        SecondaryBoardManager.INSTANCE.notifyStateExternally$ext_secondary_cast();
        return Unit.INSTANCE;
    }

    public final synchronized boolean fpOpDismissOn(int i) {
        try {
            CoverEntry coverEntryRemove = shown.remove(Integer.valueOf(i));
            if (coverEntryRemove == null) {
                return false;
            }
            try {
                Result.Companion companion = Result.Companion;
                CastCoverPresenter castCoverPresenter = this;
                coverEntryRemove.fpFetchPresentation().dismiss();
                Result.constructor-impl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                Result.constructor-impl(ResultKt.createFailure(th));
            }
            return true;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public final synchronized int fpDismissEvery() {
        List list;
        LinkedHashMap<Integer, CoverEntry> linkedHashMap = shown;
        Collection<CoverEntry> collectionValues = linkedHashMap.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        list = CollectionsKt.toList(collectionValues);
        linkedHashMap.clear();
        for (Object obj : list) {
            Intrinsics.checkNotNullExpressionValue(obj, "next(...)");
            CoverEntry coverEntry = (CoverEntry) obj;
            try {
                Result.Companion companion = Result.Companion;
                CastCoverPresenter castCoverPresenter = this;
                coverEntry.fpFetchPresentation().dismiss();
                Result.constructor-impl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                Result.constructor-impl(ResultKt.createFailure(th));
            }
        }
        return list.size();
    }
}
