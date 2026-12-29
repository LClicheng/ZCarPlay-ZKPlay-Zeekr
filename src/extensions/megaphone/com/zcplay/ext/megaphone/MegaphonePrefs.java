package com.zcplay.ext.megaphone;

import android.content.Context;
import android.content.SharedPreferences;
import com.zcplay.plugin.sdk.PluginRegistry;
import com.zcplay.plugin.sdk.PluginRuntimeHost;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: MegaphonePrefs.kt */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0019\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\r\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\u001e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000e\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020(J\u000e\u0010)\u001a\u00020*2\u0006\u0010'\u001a\u00020(J\u0016\u0010+\u001a\u00020,2\u0006\u0010'\u001a\u00020(2\u0006\u0010-\u001a\u00020*J\u000e\u0010.\u001a\u00020*2\u0006\u0010'\u001a\u00020(J\u0016\u0010/\u001a\u00020,2\u0006\u0010'\u001a\u00020(2\u0006\u0010-\u001a\u00020*J\u000e\u00100\u001a\u00020*2\u0006\u0010'\u001a\u00020(J\u000e\u00101\u001a\u00020\u001f2\u0006\u00102\u001a\u00020\u001fJ\u000e\u00103\u001a\u00020\u001f2\u0006\u0010'\u001a\u00020(J\u0016\u00104\u001a\u00020,2\u0006\u0010'\u001a\u00020(2\u0006\u00102\u001a\u00020\u001fJ\u000e\u00105\u001a\u00020\u001f2\u0006\u00106\u001a\u00020\u001fJ\u000e\u00107\u001a\u00020\u001f2\u0006\u0010'\u001a\u00020(J\u0016\u00108\u001a\u00020,2\u0006\u0010'\u001a\u00020(2\u0006\u00106\u001a\u00020\u001fJ\u0016\u00109\u001a\b\u0012\u0004\u0012\u00020\u00050:2\b\u0010;\u001a\u0004\u0018\u00010\u0005J\u0016\u0010<\u001a\u00020\u00052\u000e\u0010=\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010>J\u000e\u0010?\u001a\u00020*2\u0006\u0010'\u001a\u00020(J\u0014\u0010@\u001a\b\u0012\u0004\u0012\u00020\u00050:2\u0006\u0010'\u001a\u00020(J&\u0010A\u001a\u00020,2\u0006\u0010'\u001a\u00020(2\f\u0010=\u001a\b\u0012\u0004\u0012\u00020\u00050>2\b\b\u0002\u0010B\u001a\u00020*J\u000e\u0010C\u001a\u00020,2\u0006\u0010'\u001a\u00020(J\u0010\u0010D\u001a\u0004\u0018\u00010E2\u0006\u0010'\u001a\u00020(J>\u0010F\u001a\u00020,2\u0006\u0010'\u001a\u00020(2\u0006\u0010G\u001a\u00020\u001f2\u0006\u0010H\u001a\u00020\u001f2\u0006\u0010I\u001a\u00020\u001f2\u0006\u0010J\u001a\u00020\u001f2\u0006\u0010K\u001a\u00020\u001f2\u0006\u0010L\u001a\u00020\u001fJ\u000e\u0010M\u001a\u00020,2\u0006\u0010'\u001a\u00020(J\u0010\u0010N\u001a\u0004\u0018\u00010E2\u0006\u0010'\u001a\u00020(J>\u0010O\u001a\u00020,2\u0006\u0010'\u001a\u00020(2\u0006\u0010G\u001a\u00020\u001f2\u0006\u0010H\u001a\u00020\u001f2\u0006\u0010I\u001a\u00020\u001f2\u0006\u0010J\u001a\u00020\u001f2\u0006\u0010P\u001a\u00020\u001f2\u0006\u0010Q\u001a\u00020\u001fJ\u000e\u0010R\u001a\u00020,2\u0006\u0010'\u001a\u00020(R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u001fX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020\u001fX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\u001fX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020\u001fX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020\u001fX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020\u001fX\u0086T¢\u0006\u0002\n\u0000¨\u0006S"}, d2 = {"Lcom/zcplay/ext/megaphone/MegaphonePrefs;", "", "<init>", "()V", "FALLBACK_PREFS", "", "KEY_ENABLED", "KEY_FLOATING_BUTTON", "KEY_VOLUME", "KEY_BOOST", "KEY_SPEAKERS", "KEY_SPEAKERS_CUSTOMIZED", "KEY_POS_SET", "KEY_POS_LEFT", "KEY_POS_TOP", "KEY_POS_VIEW_W", "KEY_POS_VIEW_H", "KEY_POS_RIGHT_DIST", "KEY_POS_BOTTOM_DIST", "KEY_POS_NORM_X", "KEY_POS_NORM_Y", "KEY_POPUP_SET", "KEY_POPUP_LEFT", "KEY_POPUP_TOP", "KEY_POPUP_VIEW_W", "KEY_POPUP_VIEW_H", "KEY_POPUP_RIGHT_DIST", "KEY_POPUP_BOTTOM_DIST", "KEY_POPUP_NORM_X", "KEY_POPUP_NORM_Y", "DEFAULT_VOLUME", "", "MIN_VOLUME", "MAX_VOLUME", "BOOST_NORMAL", "BOOST_HIGH", "BOOST_MAX", "prefs", "Landroid/content/SharedPreferences;", "context", "Landroid/content/Context;", "loadEnabled", "", "saveEnabled", "", "enabled", "loadFloatingButtonEnabled", "saveFloatingButtonEnabled", "shouldShowFloatingButton", "clampVolume", "volume", "loadVolume", "saveVolume", "clampBoost", "boost", "loadBoost", "saveBoost", "parseSpeakers", "", "saved", "joinSpeakers", "addresses", "", "isSpeakersCustomized", "loadSpeakers", "saveSpeakers", "customized", "resetSpeakersToDefault", "loadCustomPosition", "Lcom/zcplay/ext/megaphone/RememberedMegaphoneButtonPosition;", "saveCustomPosition", "leftPx", "topPx", "viewWidthPx", "viewHeightPx", "buttonWidthPx", "buttonHeightPx", "clearCustomPosition", "loadPopupPosition", "savePopupPosition", "panelWidthPx", "panelHeightPx", "clearPopupPosition", "ext-megaphone"}, k = MegaphonePrefs.BOOST_NORMAL, mv = {MegaphonePrefs.BOOST_HIGH, MegaphonePrefs.BOOST_HIGH, 0}, xi = 48)
public final class MegaphonePrefs {
    public static final int BOOST_HIGH = 2;
    public static final int BOOST_MAX = 3;
    public static final int BOOST_NORMAL = 1;
    public static final int DEFAULT_VOLUME = 100;
    private static final String FALLBACK_PREFS = "zcplay_plugin_megaphone";
    public static final MegaphonePrefs INSTANCE = new MegaphonePrefs();
    private static final String KEY_BOOST = "megaphone_boost";
    private static final String KEY_ENABLED = "megaphone_enabled";
    private static final String KEY_FLOATING_BUTTON = "megaphone_floating_button";
    private static final String KEY_POPUP_BOTTOM_DIST = "megaphone_popup_pos_bottom_dist";
    private static final String KEY_POPUP_LEFT = "megaphone_popup_pos_left";
    private static final String KEY_POPUP_NORM_X = "megaphone_popup_pos_norm_x";
    private static final String KEY_POPUP_NORM_Y = "megaphone_popup_pos_norm_y";
    private static final String KEY_POPUP_RIGHT_DIST = "megaphone_popup_pos_right_dist";
    private static final String KEY_POPUP_SET = "megaphone_popup_pos_set";
    private static final String KEY_POPUP_TOP = "megaphone_popup_pos_top";
    private static final String KEY_POPUP_VIEW_H = "megaphone_popup_pos_view_h";
    private static final String KEY_POPUP_VIEW_W = "megaphone_popup_pos_view_w";
    private static final String KEY_POS_BOTTOM_DIST = "megaphone_float_pos_bottom_dist";
    private static final String KEY_POS_LEFT = "megaphone_float_pos_left";
    private static final String KEY_POS_NORM_X = "megaphone_float_pos_norm_x";
    private static final String KEY_POS_NORM_Y = "megaphone_float_pos_norm_y";
    private static final String KEY_POS_RIGHT_DIST = "megaphone_float_pos_right_dist";
    private static final String KEY_POS_SET = "megaphone_float_pos_set";
    private static final String KEY_POS_TOP = "megaphone_float_pos_top";
    private static final String KEY_POS_VIEW_H = "megaphone_float_pos_view_h";
    private static final String KEY_POS_VIEW_W = "megaphone_float_pos_view_w";
    private static final String KEY_SPEAKERS = "megaphone_speakers";
    private static final String KEY_SPEAKERS_CUSTOMIZED = "megaphone_speakers_customized";
    private static final String KEY_VOLUME = "megaphone_volume";
    public static final int MAX_VOLUME = 100;
    public static final int MIN_VOLUME = 10;

    private MegaphonePrefs() {
    }

    public final SharedPreferences prefs(Context context) {
        SharedPreferences sharedPreferencesPluginPreferences;
        Intrinsics.checkNotNullParameter(context, "context");
        PluginRuntimeHost runtimeHost = PluginRegistry.INSTANCE.getRuntimeHost();
        if (runtimeHost != null) {
            try {
                sharedPreferencesPluginPreferences = runtimeHost.pluginPreferences("megaphone");
            } catch (Throwable unused) {
                sharedPreferencesPluginPreferences = null;
            }
            if (sharedPreferencesPluginPreferences != null) {
                return sharedPreferencesPluginPreferences;
            }
        }
        SharedPreferences sharedPreferences = context.getApplicationContext().getSharedPreferences(FALLBACK_PREFS, 0);
        Intrinsics.checkNotNullExpressionValue(sharedPreferences, "getSharedPreferences(...)");
        return sharedPreferences;
    }

    public final boolean loadEnabled(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return prefs(context).getBoolean(KEY_ENABLED, false);
    }

    public final void saveEnabled(Context context, boolean enabled) {
        Intrinsics.checkNotNullParameter(context, "context");
        prefs(context).edit().putBoolean(KEY_ENABLED, enabled).apply();
    }

    public final boolean fpPullFloatCtrlEnabled(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return prefs(context).getBoolean(KEY_FLOATING_BUTTON, true);
    }

    public final void fpStoreFloatCtrlEnabled(Context context, boolean z) {
        Intrinsics.checkNotNullParameter(context, "context");
        prefs(context).edit().putBoolean(KEY_FLOATING_BUTTON, z).apply();
    }

    public final boolean fpShouldPresentFloatCtrl(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return loadEnabled(context) && fpPullFloatCtrlEnabled(context);
    }

    public final int fpBoundGain(int i) {
        return RangesKt.coerceIn(i, 0, 100);
    }

    public final int fpPullGain(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return fpBoundGain(prefs(context).getInt(KEY_VOLUME, 100));
    }

    public final void fpStoreGain(Context context, int i) {
        Intrinsics.checkNotNullParameter(context, "context");
        prefs(context).edit().putInt(KEY_VOLUME, fpBoundGain(i)).apply();
    }

    public final int fpBoundBoost(int i) {
        return RangesKt.coerceIn(i, 1, 3);
    }

    public final int fpPullBoost(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return fpBoundBoost(prefs(context).getInt(KEY_BOOST, 1));
    }

    public final void fpStoreBoost(Context context, int i) {
        Intrinsics.checkNotNullParameter(context, "context");
        prefs(context).edit().putInt(KEY_BOOST, fpBoundBoost(i)).apply();
    }

    public final List<String> fpDecodeSpeakers(String str) {
        ArrayList arrayList = new ArrayList();
        String str2 = str;
        if (str2 != null && !StringsKt.isBlank(str2)) {
            Iterator it = StringsKt.split$default(str2, new char[]{','}, false, 0, 6, (Object) null).iterator();
            while (it.hasNext()) {
                String string = StringsKt.trim((String) it.next()).toString();
                if (string.length() > 0 && !arrayList.contains(string)) {
                    arrayList.add(string);
                }
            }
        }
        if (arrayList.isEmpty()) {
            arrayList.add(MegaphonePrefsKt.DEFAULT_OUTER_BUS_ADDRESS);
        }
        return arrayList;
    }

    public final String fpOpJoinSpeakers(Collection<String> collection) {
        return CollectionsKt.joinToString$default(fpDecodeSpeakers(collection != null ? CollectionsKt.joinToString$default(collection, ",", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null) : null), ",", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null);
    }

    public final boolean fpVerifySpeakersCustomized(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return prefs(context).getBoolean(KEY_SPEAKERS_CUSTOMIZED, false);
    }

    public final List<String> fpPullSpeakers(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return fpDecodeSpeakers(prefs(context).getString(KEY_SPEAKERS, null));
    }

    public static /* synthetic */ void saveSpeakers$default(MegaphonePrefs megaphonePrefs, Context context, Collection collection, boolean z, int i, Object obj) {
        if ((i & 4) != 0) {
            z = true;
        }
        megaphonePrefs.fpStoreSpeakers(context, collection, z);
    }

    public final void fpStoreSpeakers(Context context, Collection<String> collection, boolean z) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(collection, "addresses");
        prefs(context).edit().putString(KEY_SPEAKERS, fpOpJoinSpeakers(collection)).putBoolean(KEY_SPEAKERS_CUSTOMIZED, z).apply();
    }

    public final void fpRewindSpeakersToBase(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        prefs(context).edit().putString(KEY_SPEAKERS, MegaphonePrefsKt.DEFAULT_OUTER_BUS_ADDRESS).putBoolean(KEY_SPEAKERS_CUSTOMIZED, false).apply();
    }

    public final RememberedMegaphoneButtonPosition loadCustomPosition(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        SharedPreferences sharedPreferencesPrefs = prefs(context);
        if (sharedPreferencesPrefs.getBoolean(KEY_POS_SET, false)) {
            return new RememberedMegaphoneButtonPosition(sharedPreferencesPrefs.getInt(KEY_POS_LEFT, 0), sharedPreferencesPrefs.getInt(KEY_POS_TOP, 0), sharedPreferencesPrefs.getInt(KEY_POS_VIEW_W, 0), sharedPreferencesPrefs.getInt(KEY_POS_VIEW_H, 0), sharedPreferencesPrefs.getInt(KEY_POS_RIGHT_DIST, 0), sharedPreferencesPrefs.getInt(KEY_POS_BOTTOM_DIST, 0), sharedPreferencesPrefs.getFloat(KEY_POS_NORM_X, 0.0f), sharedPreferencesPrefs.getFloat(KEY_POS_NORM_Y, 0.0f));
        }
        return null;
    }

    public final void saveCustomPosition(Context context, int leftPx, int topPx, int viewWidthPx, int viewHeightPx, int buttonWidthPx, int buttonHeightPx) {
        Intrinsics.checkNotNullParameter(context, "context");
        int iCoerceAtLeast = RangesKt.coerceAtLeast(leftPx, 0);
        int iCoerceAtLeast2 = RangesKt.coerceAtLeast(topPx, 0);
        int iCoerceAtLeast3 = RangesKt.coerceAtLeast(viewWidthPx - buttonWidthPx, 0);
        int iCoerceAtLeast4 = RangesKt.coerceAtLeast(viewHeightPx - buttonHeightPx, 0);
        int iCoerceAtLeast5 = viewWidthPx > 0 ? RangesKt.coerceAtLeast(iCoerceAtLeast3 - iCoerceAtLeast, 0) : 0;
        prefs(context).edit().putBoolean(KEY_POS_SET, true).putInt(KEY_POS_LEFT, iCoerceAtLeast).putInt(KEY_POS_TOP, iCoerceAtLeast2).putInt(KEY_POS_VIEW_W, RangesKt.coerceAtLeast(viewWidthPx, 0)).putInt(KEY_POS_VIEW_H, RangesKt.coerceAtLeast(viewHeightPx, 0)).putInt(KEY_POS_RIGHT_DIST, iCoerceAtLeast5).putInt(KEY_POS_BOTTOM_DIST, viewHeightPx > 0 ? RangesKt.coerceAtLeast(iCoerceAtLeast4 - iCoerceAtLeast2, 0) : 0).putFloat(KEY_POS_NORM_X, iCoerceAtLeast3 > 0 ? RangesKt.coerceIn(iCoerceAtLeast / iCoerceAtLeast3, 0.0f, 1.0f) : 0.0f).putFloat(KEY_POS_NORM_Y, iCoerceAtLeast4 > 0 ? RangesKt.coerceIn(iCoerceAtLeast2 / iCoerceAtLeast4, 0.0f, 1.0f) : 0.0f).apply();
    }

    public final void fpPurgeCustomPos(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        prefs(context).edit().putBoolean(KEY_POS_SET, false).remove(KEY_POS_LEFT).remove(KEY_POS_TOP).remove(KEY_POS_VIEW_W).remove(KEY_POS_VIEW_H).remove(KEY_POS_RIGHT_DIST).remove(KEY_POS_BOTTOM_DIST).remove(KEY_POS_NORM_X).remove(KEY_POS_NORM_Y).apply();
    }

    public final RememberedMegaphoneButtonPosition fpPullPopupPos(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        SharedPreferences sharedPreferencesPrefs = prefs(context);
        if (sharedPreferencesPrefs.getBoolean(KEY_POPUP_SET, false)) {
            return new RememberedMegaphoneButtonPosition(sharedPreferencesPrefs.getInt(KEY_POPUP_LEFT, 0), sharedPreferencesPrefs.getInt(KEY_POPUP_TOP, 0), sharedPreferencesPrefs.getInt(KEY_POPUP_VIEW_W, 0), sharedPreferencesPrefs.getInt(KEY_POPUP_VIEW_H, 0), sharedPreferencesPrefs.getInt(KEY_POPUP_RIGHT_DIST, 0), sharedPreferencesPrefs.getInt(KEY_POPUP_BOTTOM_DIST, 0), sharedPreferencesPrefs.getFloat(KEY_POPUP_NORM_X, 0.0f), sharedPreferencesPrefs.getFloat(KEY_POPUP_NORM_Y, 0.0f));
        }
        return null;
    }

    public final void fpStorePopupPos(Context context, int i, int i2, int i3, int i4, int i5, int i6) {
        Intrinsics.checkNotNullParameter(context, "context");
        int iCoerceAtLeast = RangesKt.coerceAtLeast(i, 0);
        int iCoerceAtLeast2 = RangesKt.coerceAtLeast(i2, 0);
        int iCoerceAtLeast3 = RangesKt.coerceAtLeast(i3 - i5, 0);
        int iCoerceAtLeast4 = RangesKt.coerceAtLeast(i4 - i6, 0);
        int iCoerceAtLeast5 = i3 > 0 ? RangesKt.coerceAtLeast(iCoerceAtLeast3 - iCoerceAtLeast, 0) : 0;
        prefs(context).edit().putBoolean(KEY_POPUP_SET, true).putInt(KEY_POPUP_LEFT, iCoerceAtLeast).putInt(KEY_POPUP_TOP, iCoerceAtLeast2).putInt(KEY_POPUP_VIEW_W, RangesKt.coerceAtLeast(i3, 0)).putInt(KEY_POPUP_VIEW_H, RangesKt.coerceAtLeast(i4, 0)).putInt(KEY_POPUP_RIGHT_DIST, iCoerceAtLeast5).putInt(KEY_POPUP_BOTTOM_DIST, i4 > 0 ? RangesKt.coerceAtLeast(iCoerceAtLeast4 - iCoerceAtLeast2, 0) : 0).putFloat(KEY_POPUP_NORM_X, iCoerceAtLeast3 > 0 ? RangesKt.coerceIn(iCoerceAtLeast / iCoerceAtLeast3, 0.0f, 1.0f) : 0.0f).putFloat(KEY_POPUP_NORM_Y, iCoerceAtLeast4 > 0 ? RangesKt.coerceIn(iCoerceAtLeast2 / iCoerceAtLeast4, 0.0f, 1.0f) : 0.0f).apply();
    }

    public final void fpPurgePopupPos(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        prefs(context).edit().putBoolean(KEY_POPUP_SET, false).remove(KEY_POPUP_LEFT).remove(KEY_POPUP_TOP).remove(KEY_POPUP_VIEW_W).remove(KEY_POPUP_VIEW_H).remove(KEY_POPUP_RIGHT_DIST).remove(KEY_POPUP_BOTTOM_DIST).remove(KEY_POPUP_NORM_X).remove(KEY_POPUP_NORM_Y).apply();
    }
}
