package com.zcplay.ext.performance;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: InstrumentReadout.kt */
@Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u0018\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0000¨\u0006\u0006"}, d2 = {"dashboardArea", "Landroid/widget/FrameLayout;", "context", "Landroid/content/Context;", "content", "Landroid/view/View;", "ext-performance"}, k = SoundProfile.V8, mv = {SoundProfile.V8, SoundProfile.V8, SoundProfile.FLAT6}, xi = 48)
public final class InstrumentReadoutKt {
    public static final FrameLayout fpOpDashboardArea(final Context context, final View view) {
        List listSplit$default;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(view, "content");
        final ArrayList arrayList = null;
        String string = context.getSharedPreferences("xcertplay_airplay", 0).getString("cluster_safe_area_1920x720", null);
        if (string != null && (listSplit$default = StringsKt.split$default(string, new char[]{','}, false, 0, 6, (Object) null)) != null) {
            ArrayList arrayList2 = new ArrayList();
            Iterator it = listSplit$default.iterator();
            while (it.hasNext()) {
                Integer intOrNull = StringsKt.toIntOrNull((String) it.next());
                if (intOrNull != null) {
                    arrayList2.add(intOrNull);
                }
            }
            arrayList = arrayList2;
        }
        return new FrameLayout(view, context, arrayList) { // from class: com.zcplay.ext.performance.InstrumentReadoutKt$dashboardArea$1
            final /* synthetic */ List<Integer> $calibration;
            final /* synthetic */ View $content;
            final /* synthetic */ Context $context;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(context);
                this.$content = view;
                this.$context = context;
                this.$calibration = arrayList;
                setBackgroundColor(-16777216);
                addView(view);
            }

            @Override // android.widget.FrameLayout, android.view.View
            protected void onMeasure(int widthSpec, int heightSpec) {
                super.onMeasure(widthSpec, heightSpec);
                Bounds boundsFpDashBounds = PerformancePluginKt.fpDashBounds(getMeasuredWidth(), getMeasuredHeight(), this.$calibration, PerformancePrefs.INSTANCE.fpPullDashFitProfile(this.$context));
                this.$content.measure(View.MeasureSpec.makeMeasureSpec(boundsFpDashBounds.getWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(boundsFpDashBounds.getHeight(), 1073741824));
            }

            @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
            protected void onLayout(boolean changed, int l, int t, int r, int b) {
                Bounds boundsFpDashBounds = PerformancePluginKt.fpDashBounds(r - l, b - t, this.$calibration, PerformancePrefs.INSTANCE.fpPullDashFitProfile(this.$context));
                this.$content.layout(boundsFpDashBounds.getLeft(), boundsFpDashBounds.getTop(), boundsFpDashBounds.getLeft() + boundsFpDashBounds.getWidth(), boundsFpDashBounds.getTop() + boundsFpDashBounds.getHeight());
            }
        };
    }
}
