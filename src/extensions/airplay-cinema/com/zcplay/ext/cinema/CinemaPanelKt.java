package com.zcplay.ext.cinema;

import android.app.Activity;
import android.graphics.Rect;
import android.os.Build;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: CinemaPanel.kt */
@Metadata(d1 = {"\u0000(\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u001a\u0010\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0000\u001a8\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00072\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\nH\u0000\u001a.\u0010\f\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\nH\u0000¨\u0006\r"}, d2 = {"cinemaWindowBounds", "Landroid/graphics/Rect;", "activity", "Landroid/app/Activity;", "showCinemaDisplayPicker", "Lcom/zcplay/ext/cinema/CinemaPanel;", "night", "", "mainInFloatingWindow", "onDismiss", "Lkotlin/Function0;", "", "showCinemaSpeedPicker", AirPlayCinemaExtensionPlugin.MODULE_ID}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class CinemaPanelKt {
    public static final Rect fpTheaterViewportBounds(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        View decorView = activity.getWindow().getDecorView();
        Intrinsics.checkNotNullExpressionValue(decorView, "getDecorView(...)");
        if (decorView.getWidth() > 0 && decorView.getHeight() > 0) {
            return new Rect(0, 0, decorView.getWidth(), decorView.getHeight());
        }
        if (Build.VERSION.SDK_INT < 30) {
            DisplayMetrics displayMetrics = activity.getResources().getDisplayMetrics();
            return new Rect(0, 0, displayMetrics.widthPixels, displayMetrics.heightPixels);
        }
        Rect bounds = activity.getWindowManager().getCurrentWindowMetrics().getBounds();
        Intrinsics.checkNotNullExpressionValue(bounds, "getBounds(...)");
        return bounds;
    }

    public static /* synthetic */ CinemaPanel showCinemaDisplayPicker$default(Activity activity, boolean z, boolean z2, Function0 function0, int i, Object obj) {
        if ((i & 2) != 0) {
            z = CinemaTheme.INSTANCE.isNight(activity);
        }
        if ((i & 4) != 0) {
            z2 = false;
        }
        if ((i & 8) != 0) {
            function0 = null;
        }
        return fpPresentTheaterPanelPicker(activity, z, z2, function0);
    }

    public static final CinemaPanel fpPresentTheaterPanelPicker(final Activity activity, boolean z, final boolean z2, Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Activity activity2 = activity;
        final List listSortedWith = CollectionsKt.sortedWith(CinemaSessionController.INSTANCE.fpCatalogDisplays(activity2), new Comparator() { // from class: com.zcplay.ext.cinema.CinemaPanelKt$showCinemaDisplayPicker$$inlined$sortedBy$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                return ComparisonsKt.compareValues(Integer.valueOf(((CinemaDisplayChoice) t).getDisplayId()), Integer.valueOf(((CinemaDisplayChoice) t2).getDisplayId()));
            }
        });
        if (listSortedWith.isEmpty()) {
            return null;
        }
        int iFpFetchLivePanelUid = CinemaSessionController.INSTANCE.getUiState().fpFetchLivePanelUid();
        List<CinemaDisplayChoice> list = listSortedWith;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        for (CinemaDisplayChoice cinemaDisplayChoice : list) {
            List listCreateListBuilder = CollectionsKt.createListBuilder();
            if (cinemaDisplayChoice.getDisplayId() == iFpFetchLivePanelUid) {
                listCreateListBuilder.add(CinemaLanguageKt.fpTheaterChinese(activity2) ? "当前播放屏幕" : "Current display");
            }
            if (cinemaDisplayChoice.getDisplayId() == 0 && z2) {
                listCreateListBuilder.add(CinemaLanguageKt.fpTheaterChinese(activity2) ? "在当前浮窗播放" : "Play in this window");
            }
            arrayList.add(new CinemaPanelOption(cinemaDisplayChoice.getLabel(), CollectionsKt.joinToString$default(CollectionsKt.build(listCreateListBuilder), " · ", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null), cinemaDisplayChoice.getDisplayId() == iFpFetchLivePanelUid));
        }
        return CinemaPanel.INSTANCE.choose(activity, CinemaLanguageKt.fpTheaterChinese(activity2) ? "选择播放屏幕" : "Choose display", arrayList, z, function0, new Function1() { // from class: com.zcplay.ext.cinema.CinemaPanelKt$$ExternalSyntheticLambda3
            public final Object invoke(Object obj) {
                return CinemaPanelKt.showCinemaDisplayPicker$lambda$3(listSortedWith, activity, z2, ((Integer) obj).intValue());
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit showCinemaDisplayPicker$lambda$3(List list, Activity activity, boolean z, int i) {
        if (!CinemaSessionController.INSTANCE.fpSelectPlaybackPanel(((CinemaDisplayChoice) list.get(i)).getDisplayId(), activity, z)) {
            Activity activity2 = activity;
            Toast.makeText(activity2, CinemaLanguageKt.fpTheaterChinese(activity2) ? "无法切换至该屏幕，请重新选择" : "Cannot switch to this display. Choose another.", 0).show();
        }
        return Unit.INSTANCE;
    }

    public static /* synthetic */ CinemaPanel showCinemaSpeedPicker$default(Activity activity, boolean z, Function0 function0, int i, Object obj) {
        if ((i & 2) != 0) {
            z = CinemaTheme.INSTANCE.isNight(activity);
        }
        if ((i & 4) != 0) {
            function0 = null;
        }
        return fpPresentTheaterVelPicker(activity, z, function0);
    }

    public static final CinemaPanel fpPresentTheaterVelPicker(final Activity activity, final boolean z, Function0<Unit> function0) {
        int i;
        Intrinsics.checkNotNullParameter(activity, "activity");
        CinemaUiState uiState = CinemaSessionController.INSTANCE.getUiState();
        if (!uiState.fpFetchCanAdjustPlaybackVel()) {
            return null;
        }
        boolean zFpTheaterChinese = CinemaLanguageKt.fpTheaterChinese(activity);
        float fSanitize = CinemaPlaybackSpeed.INSTANCE.sanitize(uiState.getPlaybackSpeed());
        final List<Float> listFpFetchPresets = CinemaPlaybackSpeed.INSTANCE.fpFetchPresets();
        List<Float> list = listFpFetchPresets;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (true) {
            i = 0;
            if (!it.hasNext()) {
                break;
            }
            float fFloatValue = ((Number) it.next()).floatValue();
            boolean z2 = Math.abs(fFloatValue - fSanitize) < 0.01f;
            List listCreateListBuilder = CollectionsKt.createListBuilder();
            listCreateListBuilder.add(CinemaPlaybackSpeed.INSTANCE.fpDescribeTune(fFloatValue, zFpTheaterChinese));
            if (z2) {
                listCreateListBuilder.add(zFpTheaterChinese ? "当前使用" : "In use");
            }
            arrayList.add(new CinemaPanelOption(CinemaPlaybackSpeed.INSTANCE.fpShapeCaption(fFloatValue), CollectionsKt.joinToString$default(CollectionsKt.build(listCreateListBuilder), " · ", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null), z2));
        }
        final ArrayList arrayList2 = arrayList;
        final CinemaPanel cinemaPanel = new CinemaPanel(activity, zFpTheaterChinese ? "选择播放倍速" : "Playback speed", z, 460, Integer.valueOf(RangesKt.coerceAtMost((arrayList2.size() * 58) + 132, 520)));
        ListView list2 = cinemaPanel.list();
        list2.setAdapter((ListAdapter) new BaseAdapter() { // from class: com.zcplay.ext.cinema.CinemaPanelKt$showCinemaSpeedPicker$list$1$1
            @Override // android.widget.Adapter
            public long getItemId(int position) {
                return position;
            }

            @Override // android.widget.Adapter
            public int getCount() {
                return arrayList2.size();
            }

            @Override // android.widget.Adapter
            public CinemaPanelOption getItem(int position) {
                return arrayList2.get(position);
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
                    linearLayout.setMinimumHeight(cinemaPanel2.dp(54));
                    linearLayout.setPadding(cinemaPanel2.dp(18), cinemaPanel2.dp(8), cinemaPanel2.dp(18), cinemaPanel2.dp(8));
                    linearLayout.addView(CinemaPanel.label$default(cinemaPanel2, "", 15.0f, true, false, 8, null));
                    linearLayout.addView(CinemaPanel.label$default(cinemaPanel2, "", 12.0f, false, true, 4, null));
                    linearLayout.setImportantForAccessibility(1);
                }
                View childAt = linearLayout.getChildAt(0);
                Intrinsics.checkNotNull(childAt, "null cannot be cast to non-null type android.widget.TextView");
                ((TextView) childAt).setText(item.getTitle());
                View childAt2 = linearLayout.getChildAt(1);
                Intrinsics.checkNotNull(childAt2, "null cannot be cast to non-null type android.widget.TextView");
                TextView textView = (TextView) childAt2;
                textView.setText(item.getDetail());
                textView.setVisibility(item.getDetail().length() != 0 ? 0 : 8);
                linearLayout.setBackground(item.getSelected() ? CinemaTheme.recessedBar$default(CinemaTheme.INSTANCE, cinemaPanel.getUi(), z, 0, 4, null) : null);
                linearLayout.setSelected(item.getSelected());
                return linearLayout;
            }
        });
        list2.setOnItemClickListener(new AdapterView.OnItemClickListener() { // from class: com.zcplay.ext.cinema.CinemaPanelKt$$ExternalSyntheticLambda0
            @Override // android.widget.AdapterView.OnItemClickListener
            public final void onItemClick(AdapterView adapterView, View view, int i2, long j) {
                CinemaPanelKt.showCinemaSpeedPicker$lambda$8$lambda$6(listFpFetchPresets, cinemaPanel, adapterView, view, i2, j);
            }
        });
        Iterator it2 = arrayList2.iterator();
        while (true) {
            if (!it2.hasNext()) {
                i = -1;
                break;
            }
            if (((CinemaPanelOption) it2.next()).getSelected()) {
                break;
            }
            i++;
        }
        if (i >= 0) {
            list2.setSelection(i);
        }
        cinemaPanel.getContent().addView(list2, new LinearLayout.LayoutParams(-1, -1));
        if (!CinemaPlaybackSpeed.INSTANCE.isDefault(fSanitize)) {
            cinemaPanel.fpAppendBottom(zFpTheaterChinese ? "恢复 1.0×" : "Reset 1.0×", true, new Function0() { // from class: com.zcplay.ext.cinema.CinemaPanelKt$$ExternalSyntheticLambda1
                public final Object invoke() {
                    return CinemaPanelKt.showCinemaSpeedPicker$lambda$9(cinemaPanel);
                }
            });
        }
        CinemaPanel.addFooter$default(cinemaPanel, zFpTheaterChinese ? "取消" : "Cancel", false, new Function0() { // from class: com.zcplay.ext.cinema.CinemaPanelKt$$ExternalSyntheticLambda2
            public final Object invoke() {
                return CinemaPanelKt.showCinemaSpeedPicker$lambda$10(cinemaPanel);
            }
        }, 2, null);
        return cinemaPanel.show(function0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showCinemaSpeedPicker$lambda$8$lambda$6(List list, CinemaPanel cinemaPanel, AdapterView adapterView, View view, int i, long j) {
        CinemaSessionController.setPlaybackSpeed$default(CinemaSessionController.INSTANCE, ((Number) list.get(i)).floatValue(), false, 2, null);
        cinemaPanel.dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit showCinemaSpeedPicker$lambda$9(CinemaPanel cinemaPanel) {
        CinemaSessionController.INSTANCE.fpRewindPlaybackVel();
        cinemaPanel.dismiss();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit showCinemaSpeedPicker$lambda$10(CinemaPanel cinemaPanel) {
        cinemaPanel.dismiss();
        return Unit.INSTANCE;
    }
}
