package com.zcplay.ext.cast;

import android.content.SharedPreferences;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: CastPrefs.kt */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\f\b\u0000\u0018\u0000 12\u00020\u0001:\u00011B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016J6\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\r2\u0006\u0010\u001a\u001a\u00020\r2\u0006\u0010\u001b\u001a\u00020\r2\u0006\u0010\u001c\u001a\u00020\r2\u0006\u0010\u001d\u001a\u00020\r2\u0006\u0010\u001e\u001a\u00020\rJ\u0006\u0010\u001f\u001a\u00020\u0018J\u000e\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020#J\f\u0010$\u001a\b\u0012\u0004\u0012\u00020&0%J\u0014\u0010'\u001a\b\u0012\u0004\u0012\u00020&0%2\u0006\u0010(\u001a\u00020\rJ\u000e\u0010)\u001a\u00020\u00182\u0006\u0010*\u001a\u00020&J\u0016\u0010+\u001a\u00020\u00182\u0006\u0010,\u001a\u00020!2\u0006\u0010(\u001a\u00020\rJ\u0014\u0010-\u001a\b\u0012\u0004\u0012\u00020&0%2\u0006\u0010(\u001a\u00020\rJ\u0006\u0010.\u001a\u00020\u0018J\u0016\u0010/\u001a\u00020\u00182\f\u00100\u001a\b\u0012\u0004\u0012\u00020&0%H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R$\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u00078F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR$\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0006\u001a\u00020\r8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0013\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\b\u0014\u0010\n¨\u00062"}, d2 = {"Lcom/zcplay/ext/cast/CastPrefs;", "", "sp", "Landroid/content/SharedPreferences;", "<init>", "(Landroid/content/SharedPreferences;)V", "value", "", "overlayEnabled", "getOverlayEnabled", "()Z", "setOverlayEnabled", "(Z)V", "", "selectedDisplayId", "getSelectedDisplayId", "()I", "setSelectedDisplayId", "(I)V", "hasCustomPosition", "getHasCustomPosition", "loadCustomPosition", "Lcom/zcplay/ext/cast/RememberedFloatingPosition;", "saveCustomPosition", "", "leftPx", "topPx", "viewWidthPx", "viewHeightPx", "buttonWidthPx", "buttonHeightPx", "clearCustomPosition", "labelFor", "", "info", "Lcom/zcplay/ext/cast/CastDisplayInfo;", "castRecords", "", "Lcom/zcplay/ext/cast/CastRecord;", "castRecordsFor", "displayId", "recordCast", "record", "removeCast", "packageName", "clearCastsFor", "clearAllCasts", "saveCastRecords", "records", "Companion", SecondaryCastExtensionPlugin.MODULE_ID}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class CastPrefs {
    private static final String KEY_CAST_RECORDS = "cast_records";
    private static final String KEY_CUSTOM_POS_BOTTOM_DIST = "floating_custom_pos_bottom_dist";
    private static final String KEY_CUSTOM_POS_LEFT = "floating_custom_pos_left";
    private static final String KEY_CUSTOM_POS_NORM_X = "floating_custom_pos_norm_x";
    private static final String KEY_CUSTOM_POS_NORM_Y = "floating_custom_pos_norm_y";
    private static final String KEY_CUSTOM_POS_RIGHT_DIST = "floating_custom_pos_right_dist";
    private static final String KEY_CUSTOM_POS_SET = "floating_custom_pos_set";
    private static final String KEY_CUSTOM_POS_TOP = "floating_custom_pos_top";
    private static final String KEY_CUSTOM_POS_VIEW_H = "floating_custom_pos_view_h";
    private static final String KEY_CUSTOM_POS_VIEW_W = "floating_custom_pos_view_w";
    private static final String KEY_OVERLAY_ENABLED = "overlay_enabled";
    private static final String KEY_SELECTED_DISPLAY = "selected_display_id";
    private static final int MAX_CAST_RECORDS = 16;
    private final SharedPreferences sp;

    public CastPrefs(SharedPreferences sharedPreferences) {
        Intrinsics.checkNotNullParameter(sharedPreferences, "sp");
        this.sp = sharedPreferences;
    }

    public final boolean getOverlayEnabled() {
        return this.sp.getBoolean(KEY_OVERLAY_ENABLED, true);
    }

    public final void setOverlayEnabled(boolean z) {
        this.sp.edit().putBoolean(KEY_OVERLAY_ENABLED, z).apply();
    }

    public final int fpFetchSelectedPanelUid() {
        return this.sp.getInt(KEY_SELECTED_DISPLAY, -1);
    }

    public final void fpAssignSelectedPanelUid(int i) {
        this.sp.edit().putInt(KEY_SELECTED_DISPLAY, i).apply();
    }

    public final boolean getHasCustomPosition() {
        return this.sp.getBoolean(KEY_CUSTOM_POS_SET, false);
    }

    public final RememberedFloatingPosition loadCustomPosition() {
        if (getHasCustomPosition()) {
            return new RememberedFloatingPosition(this.sp.getInt(KEY_CUSTOM_POS_LEFT, 0), this.sp.getInt(KEY_CUSTOM_POS_TOP, 0), this.sp.getInt(KEY_CUSTOM_POS_VIEW_W, 0), this.sp.getInt(KEY_CUSTOM_POS_VIEW_H, 0), this.sp.getInt(KEY_CUSTOM_POS_RIGHT_DIST, 0), this.sp.getInt(KEY_CUSTOM_POS_BOTTOM_DIST, 0), this.sp.getFloat(KEY_CUSTOM_POS_NORM_X, 0.0f), this.sp.getFloat(KEY_CUSTOM_POS_NORM_Y, 0.0f));
        }
        return null;
    }

    public final void saveCustomPosition(int leftPx, int topPx, int viewWidthPx, int viewHeightPx, int buttonWidthPx, int buttonHeightPx) {
        int iCoerceAtLeast = RangesKt.coerceAtLeast(leftPx, 0);
        int iCoerceAtLeast2 = RangesKt.coerceAtLeast(topPx, 0);
        int iCoerceAtLeast3 = RangesKt.coerceAtLeast(viewWidthPx - buttonWidthPx, 0);
        int iCoerceAtLeast4 = RangesKt.coerceAtLeast(viewHeightPx - buttonHeightPx, 0);
        int iCoerceAtLeast5 = viewWidthPx > 0 ? RangesKt.coerceAtLeast(iCoerceAtLeast3 - iCoerceAtLeast, 0) : 0;
        this.sp.edit().putBoolean(KEY_CUSTOM_POS_SET, true).putInt(KEY_CUSTOM_POS_LEFT, iCoerceAtLeast).putInt(KEY_CUSTOM_POS_TOP, iCoerceAtLeast2).putInt(KEY_CUSTOM_POS_VIEW_W, RangesKt.coerceAtLeast(viewWidthPx, 0)).putInt(KEY_CUSTOM_POS_VIEW_H, RangesKt.coerceAtLeast(viewHeightPx, 0)).putInt(KEY_CUSTOM_POS_RIGHT_DIST, iCoerceAtLeast5).putInt(KEY_CUSTOM_POS_BOTTOM_DIST, viewHeightPx > 0 ? RangesKt.coerceAtLeast(iCoerceAtLeast4 - iCoerceAtLeast2, 0) : 0).putFloat(KEY_CUSTOM_POS_NORM_X, iCoerceAtLeast3 > 0 ? RangesKt.coerceIn(iCoerceAtLeast / iCoerceAtLeast3, 0.0f, 1.0f) : 0.0f).putFloat(KEY_CUSTOM_POS_NORM_Y, iCoerceAtLeast4 > 0 ? RangesKt.coerceIn(iCoerceAtLeast2 / iCoerceAtLeast4, 0.0f, 1.0f) : 0.0f).apply();
    }

    public final void clearCustomPosition() {
        this.sp.edit().remove(KEY_CUSTOM_POS_SET).remove(KEY_CUSTOM_POS_LEFT).remove(KEY_CUSTOM_POS_TOP).remove(KEY_CUSTOM_POS_VIEW_W).remove(KEY_CUSTOM_POS_VIEW_H).remove(KEY_CUSTOM_POS_RIGHT_DIST).remove(KEY_CUSTOM_POS_BOTTOM_DIST).remove(KEY_CUSTOM_POS_NORM_X).remove(KEY_CUSTOM_POS_NORM_Y).apply();
    }

    public final String labelFor(CastDisplayInfo info) {
        Intrinsics.checkNotNullParameter(info, "info");
        String string = this.sp.getString("display_name_" + info.getId(), null);
        String string2 = string != null ? StringsKt.trim(string).toString() : null;
        String str = string2;
        return (str == null || str.length() == 0) ? info.fpBaseCaption() : string2;
    }

    public final List<CastRecord> fpMirrorRecords() {
        Integer intOrNull;
        String string = this.sp.getString(KEY_CAST_RECORDS, null);
        if (string == null) {
            string = "";
        }
        String str = string;
        if (StringsKt.isBlank(str)) {
            return CollectionsKt.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        for (String str2 : StringsKt.split$default(str, new char[]{'\n'}, false, 0, 6, (Object) null)) {
            if (!StringsKt.isBlank(str2)) {
                List listSplit$default = StringsKt.split$default(str2, new char[]{'\t'}, false, 4, 2, (Object) null);
                if (listSplit$default.size() >= 4 && (intOrNull = StringsKt.toIntOrNull((String) listSplit$default.get(0))) != null) {
                    int iIntValue = intOrNull.intValue();
                    String string2 = StringsKt.trim((String) listSplit$default.get(1)).toString();
                    Long longOrNull = StringsKt.toLongOrNull((String) listSplit$default.get(2));
                    long jLongValue = longOrNull != null ? longOrNull.longValue() : 0L;
                    String string3 = StringsKt.trim((String) listSplit$default.get(3)).toString();
                    if (iIntValue > 0 && string2.length() > 0) {
                        ArrayList arrayList2 = arrayList;
                        String str3 = string3;
                        if (str3.length() == 0) {
                            str3 = string2;
                        }
                        arrayList2.add(new CastRecord(string2, str3, iIntValue, jLongValue));
                    }
                }
            }
        }
        return arrayList;
    }

    public final List<CastRecord> fpMirrorRecordsFor(int i) {
        List<CastRecord> listFpMirrorRecords = fpMirrorRecords();
        ArrayList arrayList = new ArrayList();
        for (Object obj : listFpMirrorRecords) {
            if (((CastRecord) obj).getDisplayId() == i) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public final void fpCaptureMirror(CastRecord castRecord) {
        Intrinsics.checkNotNullParameter(castRecord, "record");
        if (castRecord.getDisplayId() <= 0 || StringsKt.isBlank(castRecord.getPackageName())) {
            return;
        }
        List<CastRecord> listFpMirrorRecords = fpMirrorRecords();
        ArrayList arrayList = new ArrayList();
        for (Object obj : listFpMirrorRecords) {
            CastRecord castRecord2 = (CastRecord) obj;
            if (castRecord2.getDisplayId() != castRecord.getDisplayId() || !Intrinsics.areEqual(castRecord2.getPackageName(), castRecord.getPackageName())) {
                arrayList.add(obj);
            }
        }
        List mutableList = CollectionsKt.toMutableList(arrayList);
        mutableList.add(0, castRecord);
        fpStoreMirrorRecords(CollectionsKt.take(mutableList, MAX_CAST_RECORDS));
    }

    public final void fpDropMirror(String str, int i) {
        Intrinsics.checkNotNullParameter(str, "packageName");
        List<CastRecord> listFpMirrorRecords = fpMirrorRecords();
        ArrayList arrayList = new ArrayList();
        for (Object obj : listFpMirrorRecords) {
            CastRecord castRecord = (CastRecord) obj;
            if (castRecord.getDisplayId() != i || !Intrinsics.areEqual(castRecord.getPackageName(), str)) {
                arrayList.add(obj);
            }
        }
        fpStoreMirrorRecords(arrayList);
    }

    public final List<CastRecord> fpPurgeCastsFor(int i) {
        List<CastRecord> listFpMirrorRecords = fpMirrorRecords();
        ArrayList arrayList = new ArrayList();
        for (Object obj : listFpMirrorRecords) {
            if (((CastRecord) obj).getDisplayId() == i) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = arrayList;
        if (!arrayList2.isEmpty()) {
            ArrayList arrayList3 = new ArrayList();
            for (Object obj2 : listFpMirrorRecords) {
                if (((CastRecord) obj2).getDisplayId() != i) {
                    arrayList3.add(obj2);
                }
            }
            fpStoreMirrorRecords(arrayList3);
        }
        return arrayList2;
    }

    public final void fpPurgeEveryCasts() {
        this.sp.edit().remove(KEY_CAST_RECORDS).apply();
    }

    private final void fpStoreMirrorRecords(List<CastRecord> list) {
        if (list.isEmpty()) {
            this.sp.edit().remove(KEY_CAST_RECORDS).apply();
        } else {
            this.sp.edit().putString(KEY_CAST_RECORDS, CollectionsKt.joinToString$default(list, "\n", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1() { // from class: com.zcplay.ext.cast.CastPrefs$$ExternalSyntheticLambda0
                public final Object invoke(Object obj) {
                    return CastPrefs.saveCastRecords$lambda$6((CastRecord) obj);
                }
            }, 30, (Object) null)).apply();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence saveCastRecords$lambda$6(CastRecord castRecord) {
        Intrinsics.checkNotNullParameter(castRecord, "r");
        String string = StringsKt.trim(StringsKt.replace$default(StringsKt.replace$default(castRecord.getPackageName(), '\t', ' ', false, 4, (Object) null), '\n', ' ', false, 4, (Object) null)).toString();
        String string2 = StringsKt.trim(StringsKt.replace$default(StringsKt.replace$default(castRecord.getLabel(), '\t', ' ', false, 4, (Object) null), '\n', ' ', false, 4, (Object) null)).toString();
        return castRecord.getDisplayId() + "\t" + string + "\t" + castRecord.fpFetchTimestampMs() + "\t" + string2;
    }
}
