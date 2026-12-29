package com.zcplay.ext.blindspot;

import android.content.Context;
import android.content.SharedPreferences;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.SortedSet;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: BlindSpotPrefs.kt */
@Metadata(d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0012\n\u0002\u0010\u0016\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\"\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b.\n\u0002\u0018\u0002\n\u0002\b\u000f\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010)\u001a\u00020*2\u0006\u0010+\u001a\u00020,H\u0002J\u0010\u0010-\u001a\u00020*2\u0006\u0010+\u001a\u00020,H\u0002J\u000e\u0010.\u001a\u00020/2\u0006\u0010+\u001a\u00020,J\u0016\u00100\u001a\u0002012\u0006\u0010+\u001a\u00020,2\u0006\u00102\u001a\u00020/J\u000e\u00103\u001a\u00020\"2\u0006\u0010+\u001a\u00020,J\u000e\u00104\u001a\u00020/2\u0006\u0010+\u001a\u00020,J\"\u00105\u001a\b\u0012\u0004\u0012\u00020\"062\u0006\u0010+\u001a\u00020,2\f\u00107\u001a\b\u0012\u0004\u0012\u00020\"08J\u000e\u00109\u001a\u00020:2\u0006\u0010+\u001a\u00020,J\u001e\u0010;\u001a\u00020<2\u0006\u0010+\u001a\u00020,2\u0006\u0010=\u001a\u00020>2\u0006\u0010?\u001a\u00020/J0\u0010@\u001a\u0002012\u0006\u0010+\u001a\u00020,2\u0006\u0010=\u001a\u00020>2\u0006\u0010?\u001a\u00020<2\u0006\u0010A\u001a\u00020<2\b\b\u0002\u0010B\u001a\u00020:J\u000e\u0010C\u001a\u00020/2\u0006\u0010+\u001a\u00020,J'\u0010D\u001a\u0002012\u0006\u0010+\u001a\u00020,2\u0006\u0010E\u001a\u00020\"2\n\b\u0002\u0010F\u001a\u0004\u0018\u00010/¢\u0006\u0002\u0010GJ7\u0010H\u001a\u0002012\u0006\u0010+\u001a\u00020,2\f\u0010I\u001a\b\u0012\u0004\u0012\u00020\"062\n\b\u0002\u0010F\u001a\u0004\u0018\u00010/2\b\b\u0002\u0010J\u001a\u00020/¢\u0006\u0002\u0010KJ\u000e\u0010L\u001a\u00020\u00052\u0006\u0010+\u001a\u00020,J\u0016\u0010M\u001a\u0002012\u0006\u0010+\u001a\u00020,2\u0006\u0010N\u001a\u00020\u0005J\u000e\u0010O\u001a\u00020\u00052\u0006\u0010+\u001a\u00020,J\u0016\u0010P\u001a\u0002012\u0006\u0010+\u001a\u00020,2\u0006\u0010N\u001a\u00020\u0005J\u0016\u0010Q\u001a\u00020\u00052\u0006\u0010+\u001a\u00020,2\u0006\u0010R\u001a\u00020/J\u001e\u0010S\u001a\u0002012\u0006\u0010+\u001a\u00020,2\u0006\u0010R\u001a\u00020/2\u0006\u0010N\u001a\u00020\u0005J\u000e\u0010T\u001a\u00020/2\u0006\u0010+\u001a\u00020,J\u0016\u0010U\u001a\u0002012\u0006\u0010+\u001a\u00020,2\u0006\u00102\u001a\u00020/J\u000e\u0010V\u001a\u00020/2\u0006\u0010+\u001a\u00020,J\u0016\u0010W\u001a\u0002012\u0006\u0010+\u001a\u00020,2\u0006\u00102\u001a\u00020/J\u000e\u0010X\u001a\u00020\"2\u0006\u0010+\u001a\u00020,J\u0016\u0010Y\u001a\u0002012\u0006\u0010+\u001a\u00020,2\u0006\u0010Z\u001a\u00020\"J\u000e\u0010[\u001a\u00020/2\u0006\u0010+\u001a\u00020,J\u0016\u0010\\\u001a\u0002012\u0006\u0010+\u001a\u00020,2\u0006\u00102\u001a\u00020/J\u000e\u0010]\u001a\u00020/2\u0006\u0010+\u001a\u00020,J\u0016\u0010^\u001a\u0002012\u0006\u0010+\u001a\u00020,2\u0006\u00102\u001a\u00020/J\u000e\u0010_\u001a\u00020\u001c2\u0006\u0010+\u001a\u00020,J\u0016\u0010`\u001a\u0002012\u0006\u0010+\u001a\u00020,2\u0006\u0010a\u001a\u00020\u001cJ\u000e\u0010b\u001a\u00020/2\u0006\u0010+\u001a\u00020,J\u0016\u0010c\u001a\u0002012\u0006\u0010+\u001a\u00020,2\u0006\u00102\u001a\u00020/J\u0010\u0010d\u001a\u00020\u00052\u0006\u0010R\u001a\u00020/H\u0002J\u0016\u0010e\u001a\u00020\"2\u0006\u0010+\u001a\u00020,2\u0006\u0010R\u001a\u00020/J\u0016\u0010f\u001a\u00020/2\u0006\u0010+\u001a\u00020,2\u0006\u0010R\u001a\u00020/J\u0016\u0010g\u001a\u00020&2\u0006\u0010+\u001a\u00020,2\u0006\u0010R\u001a\u00020/J\u0016\u0010h\u001a\u00020&2\u0006\u0010+\u001a\u00020,2\u0006\u0010R\u001a\u00020/J\u0016\u0010i\u001a\u00020&2\u0006\u0010+\u001a\u00020,2\u0006\u0010R\u001a\u00020/J\u0016\u0010j\u001a\u00020&2\u0006\u0010+\u001a\u00020,2\u0006\u0010R\u001a\u00020/J\u0016\u0010k\u001a\u00020&2\u0006\u0010+\u001a\u00020,2\u0006\u0010R\u001a\u00020/J\u0016\u0010l\u001a\u00020m2\u0006\u0010+\u001a\u00020,2\u0006\u0010R\u001a\u00020/J\u001e\u0010n\u001a\u0002012\u0006\u0010+\u001a\u00020,2\u0006\u0010R\u001a\u00020/2\u0006\u0010o\u001a\u00020mJ\u000e\u0010p\u001a\u00020m2\u0006\u0010R\u001a\u00020/J\u0016\u0010q\u001a\u00020\u00052\u0006\u0010+\u001a\u00020,2\u0006\u0010N\u001a\u00020\u0005J\u001e\u0010r\u001a\u0002012\u0006\u0010+\u001a\u00020,2\u0006\u0010N\u001a\u00020\u00052\u0006\u0010s\u001a\u00020\u0005J\u0016\u0010t\u001a\u00020\u00052\u0006\u0010+\u001a\u00020,2\u0006\u0010E\u001a\u00020\"J\u001e\u0010u\u001a\u0002012\u0006\u0010+\u001a\u00020,2\u0006\u0010E\u001a\u00020\"2\u0006\u0010s\u001a\u00020\u0005J\u000e\u0010v\u001a\u00020\u00052\u0006\u0010+\u001a\u00020,J\u000e\u0010w\u001a\u00020\"2\u0006\u0010+\u001a\u00020,J$\u0010x\u001a\u00020\"2\u0006\u0010y\u001a\u00020\"2\u0006\u0010z\u001a\u00020\"2\f\u0010{\u001a\b\u0012\u0004\u0012\u00020\"08R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u0011\u0010\u0017\u001a\u00020\u0018¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u000e\u0010\u001b\u001a\u00020\u001cX\u0086T¢\u0006\u0002\n\u0000R\u0011\u0010\u001d\u001a\u00020\u001e¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u000e\u0010!\u001a\u00020\"X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020\"X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020\"X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010%\u001a\u00020&X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010'\u001a\u00020&X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010(\u001a\u00020&X\u0086T¢\u0006\u0002\n\u0000¨\u0006|"}, d2 = {"Lcom/zcplay/ext/blindspot/BlindSpotPrefs;", "", "<init>", "()V", "PREFS", "", "SHARED_NOTES_PREFS", "KEY_ENABLED", "KEY_DISPLAY_ID", "KEY_DISPLAYS", "KEY_MULTIPLE", "KEY_HUD_CONTRAST", "KEY_HUD_SATURATION", "KEY_HUD_FOLLOW_TURN", "KEY_LEFT_CAM", "KEY_RIGHT_CAM", "KEY_FISHEYE_DEWARP", "KEY_LOW_SPEED_PIP", "KEY_PIP_MAX_SPEED_KMH", "KEY_SHOW_CAMERA_LABELS", "KEY_CLUSTER_FIT_169", "KEY_HOLD_MS", "KEY_HAZARD_SHIELD", "HOLD_PRESETS_MS", "", "getHOLD_PRESETS_MS", "()[J", "DEFAULT_HOLD_MS", "", "PIP_SPEED_PRESETS_KMH", "", "getPIP_SPEED_PRESETS_KMH", "()[I", "DEFAULT_PIP_MAX_SPEED_KMH", "", "MIN_PIP_MAX_SPEED_KMH", "MAX_PIP_MAX_SPEED_KMH", "DEFAULT_PIP_WIDTH_FRACTION", "", "MIN_PIP_WIDTH_FRACTION", "MAX_PIP_WIDTH_FRACTION", "sp", "Landroid/content/SharedPreferences;", "context", "Landroid/content/Context;", "sharedSp", "loadEnabled", "", "saveEnabled", "", "enabled", "loadDisplayId", "multiDisplayEnabled", "displayIds", "", "available", "", "hudTone", "Lcom/zcplay/ext/blindspot/HudTone;", "loadHudFrame", "Lcom/zcplay/ext/blindspot/BlindSpotViewportRect;", "plane", "Lcom/zcplay/ext/blindspot/BlindSpotHudPlane;", "left", "saveHudFrames", "right", "tone", "loadHudFollowTurn", "saveDisplayId", "displayId", "hudFollowTurn", "(Landroid/content/Context;ILjava/lang/Boolean;)V", "saveDisplays", "ids", "multiple", "(Landroid/content/Context;Ljava/util/Set;Ljava/lang/Boolean;Z)V", "loadLeftCameraId", "saveLeftCameraId", "cameraId", "loadRightCameraId", "saveRightCameraId", "loadCameraId", "isRight", "saveCameraId", "loadFisheyeDewarp", "saveFisheyeDewarp", "loadLowSpeedPip", "saveLowSpeedPip", "loadPipMaxSpeedKmh", "savePipMaxSpeedKmh", "speedKmh", "loadShowCameraLabels", "saveShowCameraLabels", "loadClusterFit169", "saveClusterFit169", "loadHoldMs", "saveHoldMs", "holdMs", "loadHazardShield", "saveHazardShield", "sideKey", "loadRotation", "loadFlip", "loadZoom", "loadPitchDeg", "loadPipNormX", "loadPipNormY", "loadPipWidthFraction", "loadSideCalibration", "Lcom/zcplay/ext/blindspot/BlindSpotSideCalibration;", "saveSideCalibration", "cal", "defaultSideCalibration", "loadCameraNote", "saveCameraNote", "note", "loadDisplayNote", "saveDisplayNote", "loadMirrorSavedCameraId", "loadMirrorSavedDisplayId", "resolveTargetDisplayId", "savedDisplayId", "mirrorSavedDisplayId", "secondaryDisplayIds", BlindSpotExtensionPlugin.MODULE_ID}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class BlindSpotPrefs {
    public static final int DEFAULT_PIP_MAX_SPEED_KMH = 10;
    public static final float DEFAULT_PIP_WIDTH_FRACTION = 0.3f;
    private static final String KEY_CLUSTER_FIT_169 = "blind_spot_cluster_fit_169";
    private static final String KEY_DISPLAYS = "blind_spot_displays";
    private static final String KEY_DISPLAY_ID = "blind_spot_display_id";
    private static final String KEY_ENABLED = "blind_spot_enabled";
    private static final String KEY_FISHEYE_DEWARP = "blind_spot_fisheye_dewarp";
    private static final String KEY_HAZARD_SHIELD = "blind_spot_hazard_shield";
    private static final String KEY_HOLD_MS = "blind_spot_hold_ms";
    private static final String KEY_HUD_CONTRAST = "hud_contrast";
    private static final String KEY_HUD_FOLLOW_TURN = "blind_spot_hud_follow_turn";
    private static final String KEY_HUD_SATURATION = "hud_saturation";
    private static final String KEY_LEFT_CAM = "blind_spot_left_camera_id";
    private static final String KEY_LOW_SPEED_PIP = "blind_spot_low_speed_pip";
    private static final String KEY_MULTIPLE = "blind_spot_multi_display";
    private static final String KEY_PIP_MAX_SPEED_KMH = "blind_spot_pip_max_speed_kmh";
    private static final String KEY_RIGHT_CAM = "blind_spot_right_camera_id";
    private static final String KEY_SHOW_CAMERA_LABELS = "blind_spot_show_camera_labels";
    public static final int MAX_PIP_MAX_SPEED_KMH = 60;
    public static final float MAX_PIP_WIDTH_FRACTION = 0.52f;
    public static final int MIN_PIP_MAX_SPEED_KMH = 5;
    public static final float MIN_PIP_WIDTH_FRACTION = 0.22f;
    private static final String PREFS = "zcplay_blind_spot_assist";
    private static final String SHARED_NOTES_PREFS = "xcertplay_airplay";
    public static final BlindSpotPrefs INSTANCE = new BlindSpotPrefs();
    public static final long DEFAULT_HOLD_MS = 2000;
    private static final long[] HOLD_PRESETS_MS = {1000, DEFAULT_HOLD_MS, 3000, 5000};
    private static final int[] PIP_SPEED_PRESETS_KMH = {5, 10, 15, 20, 30};

    private BlindSpotPrefs() {
    }

    public final long[] fpFetchMs() {
        return HOLD_PRESETS_MS;
    }

    public final int[] fpFetchKmh() {
        return PIP_SPEED_PRESETS_KMH;
    }

    private final SharedPreferences sp(Context context) {
        SharedPreferences sharedPreferences = context.getApplicationContext().getSharedPreferences(PREFS, 0);
        Intrinsics.checkNotNullExpressionValue(sharedPreferences, "getSharedPreferences(...)");
        return sharedPreferences;
    }

    private final SharedPreferences fpOpSharedSp(Context context) {
        SharedPreferences sharedPreferences = context.getApplicationContext().getSharedPreferences(SHARED_NOTES_PREFS, 0);
        Intrinsics.checkNotNullExpressionValue(sharedPreferences, "getSharedPreferences(...)");
        return sharedPreferences;
    }

    public final boolean loadEnabled(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return sp(context).getBoolean(KEY_ENABLED, false);
    }

    public final void saveEnabled(Context context, boolean enabled) {
        Intrinsics.checkNotNullParameter(context, "context");
        sp(context).edit().putBoolean(KEY_ENABLED, enabled).apply();
    }

    public final int loadDisplayId(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return sp(context).getInt(KEY_DISPLAY_ID, -1);
    }

    public final boolean fpMultiPanelEnabled(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return sp(context).getBoolean(KEY_MULTIPLE, false);
    }

    public final Set<Integer> fpPanelIds(Context context, List<Integer> list) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(list, "available");
        if (fpMultiPanelEnabled(context)) {
            Set<String> stringSet = sp(context).getStringSet(KEY_DISPLAYS, null);
            if (stringSet == null) {
                stringSet = SetsKt.emptySet();
            }
            ArrayList arrayList = new ArrayList();
            for (String str : stringSet) {
                Intrinsics.checkNotNull(str);
                Integer intOrNull = StringsKt.toIntOrNull(str);
                if (intOrNull == null || intOrNull.intValue() < 0) {
                    intOrNull = null;
                }
                if (intOrNull != null) {
                    arrayList.add(intOrNull);
                }
            }
            SortedSet sortedSet = CollectionsKt.toSortedSet(arrayList);
            if (!sortedSet.isEmpty()) {
                return sortedSet;
            }
        }
        int iLoadDisplayId = loadDisplayId(context);
        if (iLoadDisplayId >= 0) {
            return SetsKt.setOf(Integer.valueOf(iLoadDisplayId));
        }
        return SetsKt.setOf(Integer.valueOf(fpLocateDestPanelUid(iLoadDisplayId, fpPullFlipSavedPanelUid(context), list)));
    }

    public final HudTone hudTone(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new HudTone(RangesKt.coerceIn(sp(context).getInt(KEY_HUD_CONTRAST, 100), 50, 150), RangesKt.coerceIn(sp(context).getInt(KEY_HUD_SATURATION, 100), 0, 200));
    }

    public final BlindSpotViewportRect fpPullHudSlice(Context context, BlindSpotHudPlane blindSpotHudPlane, boolean z) {
        Object obj;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(blindSpotHudPlane, "plane");
        try {
            Result.Companion companion = Result.Companion;
            BlindSpotPrefs blindSpotPrefs = this;
            obj = Result.constructor-impl(sp(context).getString(blindSpotHudPlane.key(z), null));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
        return blindSpotHudPlane.decode((String) (Result.isFailure-impl(obj) ? null : obj), z);
    }

    public static /* synthetic */ void saveHudFrames$default(BlindSpotPrefs blindSpotPrefs, Context context, BlindSpotHudPlane blindSpotHudPlane, BlindSpotViewportRect blindSpotViewportRect, BlindSpotViewportRect blindSpotViewportRect2, HudTone hudTone, int i, Object obj) {
        if ((i & 16) != 0) {
            hudTone = blindSpotPrefs.hudTone(context);
        }
        blindSpotPrefs.fpStoreHudFrames(context, blindSpotHudPlane, blindSpotViewportRect, blindSpotViewportRect2, hudTone);
    }

    public final void fpStoreHudFrames(Context context, BlindSpotHudPlane blindSpotHudPlane, BlindSpotViewportRect blindSpotViewportRect, BlindSpotViewportRect blindSpotViewportRect2, HudTone hudTone) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(blindSpotHudPlane, "plane");
        Intrinsics.checkNotNullParameter(blindSpotViewportRect, "left");
        Intrinsics.checkNotNullParameter(blindSpotViewportRect2, "right");
        Intrinsics.checkNotNullParameter(hudTone, "tone");
        sp(context).edit().putInt(KEY_HUD_CONTRAST, hudTone.fpFetchContrast()).putInt(KEY_HUD_SATURATION, hudTone.fpFetchSaturation()).putString(blindSpotHudPlane.key(true), BlindSpotHudPlaneKt.fpPackHudSlice(blindSpotViewportRect)).putString(blindSpotHudPlane.key(false), BlindSpotHudPlaneKt.fpPackHudSlice(blindSpotViewportRect2)).apply();
    }

    public final boolean fpPullHudFollowTurn(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return sp(context).getBoolean(KEY_HUD_FOLLOW_TURN, false);
    }

    public static /* synthetic */ void saveDisplayId$default(BlindSpotPrefs blindSpotPrefs, Context context, int i, Boolean bool, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            bool = null;
        }
        blindSpotPrefs.saveDisplayId(context, i, bool);
    }

    public final void saveDisplayId(Context context, int displayId, Boolean hudFollowTurn) {
        Intrinsics.checkNotNullParameter(context, "context");
        saveDisplays$default(this, context, SetsKt.setOf(Integer.valueOf(displayId)), hudFollowTurn, false, 8, null);
    }

    public static /* synthetic */ void saveDisplays$default(BlindSpotPrefs blindSpotPrefs, Context context, Set set, Boolean bool, boolean z, int i, Object obj) {
        if ((i & 4) != 0) {
            bool = null;
        }
        if ((i & 8) != 0) {
            z = set.size() > 1;
        }
        blindSpotPrefs.fpStoreDisplays(context, set, bool, z);
    }

    public final void fpStoreDisplays(Context context, Set<Integer> set, Boolean bool, boolean z) {
        int iIntValue;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(set, "ids");
        if (set.isEmpty()) {
            return;
        }
        Set<Integer> set2 = set;
        if (!(set2 instanceof Collection) || !set2.isEmpty()) {
            Iterator<T> it = set2.iterator();
            while (it.hasNext()) {
                if (((Number) it.next()).intValue() < 0) {
                    return;
                }
            }
        }
        if (z || set.size() == 1) {
            Integer numValueOf = Integer.valueOf(loadDisplayId(context));
            if (!set.contains(Integer.valueOf(numValueOf.intValue()))) {
                numValueOf = null;
            }
            if (numValueOf != null) {
                iIntValue = numValueOf.intValue();
            } else {
                ArrayList arrayList = new ArrayList();
                for (Object obj : set2) {
                    if (((Number) obj).intValue() > 0) {
                        arrayList.add(obj);
                    }
                }
                Integer num = (Integer) CollectionsKt.minOrNull(arrayList);
                iIntValue = num != null ? num.intValue() : 0;
            }
            SharedPreferences.Editor editorPutInt = sp(context).edit().putBoolean(KEY_MULTIPLE, z).putInt(KEY_DISPLAY_ID, iIntValue);
            if (!z) {
                editorPutInt.remove(KEY_DISPLAYS);
            } else {
                ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(set2, 10));
                Iterator<T> it2 = set2.iterator();
                while (it2.hasNext()) {
                    arrayList2.add(String.valueOf(((Number) it2.next()).intValue()));
                }
                editorPutInt.putStringSet(KEY_DISPLAYS, CollectionsKt.toSet(arrayList2));
            }
            if (bool != null) {
                editorPutInt.putBoolean(KEY_HUD_FOLLOW_TURN, bool.booleanValue());
            }
            editorPutInt.apply();
        }
    }

    public final String fpPullLhLensUid(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        String string = sp(context).getString(KEY_LEFT_CAM, "");
        return StringsKt.trim(string != null ? string : "").toString();
    }

    public final void fpStoreLhLensUid(Context context, String str) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(str, "cameraId");
        sp(context).edit().putString(KEY_LEFT_CAM, StringsKt.trim(str).toString()).apply();
    }

    public final String fpPullRhLensUid(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        String string = sp(context).getString(KEY_RIGHT_CAM, "");
        return StringsKt.trim(string != null ? string : "").toString();
    }

    public final void fpStoreRhLensUid(Context context, String str) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(str, "cameraId");
        sp(context).edit().putString(KEY_RIGHT_CAM, StringsKt.trim(str).toString()).apply();
    }

    public final String fpPullLensUid(Context context, boolean z) {
        Intrinsics.checkNotNullParameter(context, "context");
        return z ? fpPullRhLensUid(context) : fpPullLhLensUid(context);
    }

    public final void fpStoreLensUid(Context context, boolean z, String str) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(str, "cameraId");
        if (z) {
            fpStoreRhLensUid(context, str);
        } else {
            fpStoreLhLensUid(context, str);
        }
    }

    public final boolean fpPullFisheyeDewarp(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return sp(context).getBoolean(KEY_FISHEYE_DEWARP, true);
    }

    public final void fpStoreFisheyeDewarp(Context context, boolean z) {
        Intrinsics.checkNotNullParameter(context, "context");
        sp(context).edit().putBoolean(KEY_FISHEYE_DEWARP, z).apply();
    }

    public final boolean fpPullLowVelPip(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return sp(context).getBoolean(KEY_LOW_SPEED_PIP, true);
    }

    public final void fpStoreLowVelPip(Context context, boolean z) {
        Intrinsics.checkNotNullParameter(context, "context");
        sp(context).edit().putBoolean(KEY_LOW_SPEED_PIP, z).apply();
    }

    public final int fpPullPipMaxVelKmh(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return RangesKt.coerceIn(sp(context).getInt(KEY_PIP_MAX_SPEED_KMH, 10), 5, 60);
    }

    public final void fpStorePipMaxVelKmh(Context context, int i) {
        Intrinsics.checkNotNullParameter(context, "context");
        sp(context).edit().putInt(KEY_PIP_MAX_SPEED_KMH, RangesKt.coerceIn(i, 5, 60)).apply();
    }

    public final boolean fpPullPresentLensLabels(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return sp(context).getBoolean(KEY_SHOW_CAMERA_LABELS, false);
    }

    public final void fpStorePresentLensLabels(Context context, boolean z) {
        Intrinsics.checkNotNullParameter(context, "context");
        sp(context).edit().putBoolean(KEY_SHOW_CAMERA_LABELS, z).apply();
    }

    public final boolean fpPullDashFit169(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return sp(context).getBoolean(KEY_CLUSTER_FIT_169, true);
    }

    public final void fpStoreDashFit169(Context context, boolean z) {
        Intrinsics.checkNotNullParameter(context, "context");
        sp(context).edit().putBoolean(KEY_CLUSTER_FIT_169, z).apply();
    }

    public final long fpPullHoldMs(Context context) {
        Long lValueOf;
        Intrinsics.checkNotNullParameter(context, "context");
        long j = sp(context).getLong(KEY_HOLD_MS, DEFAULT_HOLD_MS);
        long[] jArr = HOLD_PRESETS_MS;
        if (jArr.length == 0) {
            lValueOf = null;
        } else {
            long j2 = jArr[0];
            int lastIndex = ArraysKt.getLastIndex(jArr);
            if (lastIndex == 0) {
                lValueOf = Long.valueOf(j2);
            } else {
                long jAbs = Math.abs(j2 - j);
                int i = 1;
                if (1 <= lastIndex) {
                    while (true) {
                        long j3 = jArr[i];
                        long jAbs2 = Math.abs(j3 - j);
                        if (jAbs > jAbs2) {
                            j2 = j3;
                            jAbs = jAbs2;
                        }
                        if (i == lastIndex) {
                            break;
                        }
                        i++;
                    }
                }
                lValueOf = Long.valueOf(j2);
            }
        }
        return lValueOf != null ? lValueOf.longValue() : DEFAULT_HOLD_MS;
    }

    public final void fpStoreHoldMs(Context context, long j) {
        Long lValueOf;
        Intrinsics.checkNotNullParameter(context, "context");
        long[] jArr = HOLD_PRESETS_MS;
        if (jArr.length == 0) {
            lValueOf = null;
        } else {
            long j2 = jArr[0];
            int lastIndex = ArraysKt.getLastIndex(jArr);
            if (lastIndex == 0) {
                lValueOf = Long.valueOf(j2);
            } else {
                long jAbs = Math.abs(j2 - j);
                int i = 1;
                if (1 <= lastIndex) {
                    while (true) {
                        long j3 = jArr[i];
                        long jAbs2 = Math.abs(j3 - j);
                        if (jAbs > jAbs2) {
                            j2 = j3;
                            jAbs = jAbs2;
                        }
                        if (i == lastIndex) {
                            break;
                        } else {
                            i++;
                        }
                    }
                }
                lValueOf = Long.valueOf(j2);
            }
        }
        sp(context).edit().putLong(KEY_HOLD_MS, lValueOf != null ? lValueOf.longValue() : DEFAULT_HOLD_MS).apply();
    }

    public final boolean fpPullHazardShield(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return sp(context).getBoolean(KEY_HAZARD_SHIELD, true);
    }

    public final void fpStoreHazardShield(Context context, boolean z) {
        Intrinsics.checkNotNullParameter(context, "context");
        sp(context).edit().putBoolean(KEY_HAZARD_SHIELD, z).apply();
    }

    private final String fpSideTok(boolean z) {
        return z ? "right" : "left";
    }

    public final int fpPullRotation(Context context, boolean z) {
        Intrinsics.checkNotNullParameter(context, "context");
        return BlindSpotPrefsKt.fpCanonSideZoneRotationDegrees(sp(context).getInt("blind_spot_" + fpSideTok(z) + "_rot", 0));
    }

    public final boolean fpPullFlip(Context context, boolean z) {
        Intrinsics.checkNotNullParameter(context, "context");
        return sp(context).getBoolean("blind_spot_" + fpSideTok(z) + "_flip", false);
    }

    public final float fpPullZoom(Context context, boolean z) {
        Intrinsics.checkNotNullParameter(context, "context");
        return RangesKt.coerceIn(sp(context).getFloat("blind_spot_" + fpSideTok(z) + "_zoom", 1.0f), 0.75f, 1.6f);
    }

    public final float fpPullPitchDeg(Context context, boolean z) {
        Intrinsics.checkNotNullParameter(context, "context");
        return RangesKt.coerceIn(sp(context).getFloat("blind_spot_" + fpSideTok(z) + "_pitch", 0.0f), -18.0f, 18.0f);
    }

    public final float fpPullPipNormX(Context context, boolean z) {
        Intrinsics.checkNotNullParameter(context, "context");
        float fFloatValue = ((Number) BlindSpotPrefsKt.fpBaseSideZonePipNormPos(z).getFirst()).floatValue();
        return RangesKt.coerceIn(sp(context).getFloat("blind_spot_" + fpSideTok(z) + "_pip_nx", fFloatValue), 0.0f, 1.0f);
    }

    public final float fpPullPipNormY(Context context, boolean z) {
        Intrinsics.checkNotNullParameter(context, "context");
        float fFloatValue = ((Number) BlindSpotPrefsKt.fpBaseSideZonePipNormPos(z).getSecond()).floatValue();
        return RangesKt.coerceIn(sp(context).getFloat("blind_spot_" + fpSideTok(z) + "_pip_ny", fFloatValue), 0.0f, 1.0f);
    }

    public final float fpPullPipSpanFraction(Context context, boolean z) {
        Intrinsics.checkNotNullParameter(context, "context");
        return RangesKt.coerceIn(sp(context).getFloat("blind_spot_" + fpSideTok(z) + "_pip_wf", 0.3f), 0.22f, 0.52f);
    }

    public final BlindSpotSideCalibration fpPullSideCalibration(Context context, boolean z) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new BlindSpotSideCalibration(fpPullRotation(context, z), fpPullFlip(context, z), fpPullZoom(context, z), fpPullPitchDeg(context, z), fpPullPipNormX(context, z), fpPullPipNormY(context, z), fpPullPipSpanFraction(context, z));
    }

    public final void fpStoreSideCalibration(Context context, boolean z, BlindSpotSideCalibration blindSpotSideCalibration) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(blindSpotSideCalibration, "cal");
        String strFpSideTok = fpSideTok(z);
        sp(context).edit().putInt("blind_spot_" + strFpSideTok + "_rot", BlindSpotPrefsKt.fpCanonSideZoneRotationDegrees(blindSpotSideCalibration.getRotationDegrees())).putBoolean("blind_spot_" + strFpSideTok + "_flip", blindSpotSideCalibration.fpFetchHorizontalFlip()).putFloat("blind_spot_" + strFpSideTok + "_zoom", RangesKt.coerceIn(blindSpotSideCalibration.getZoom(), 0.75f, 1.6f)).putFloat("blind_spot_" + strFpSideTok + "_pitch", RangesKt.coerceIn(blindSpotSideCalibration.fpFetchPitchDeg(), -18.0f, 18.0f)).putFloat("blind_spot_" + strFpSideTok + "_pip_nx", RangesKt.coerceIn(blindSpotSideCalibration.fpFetchPipNormX(), 0.0f, 1.0f)).putFloat("blind_spot_" + strFpSideTok + "_pip_ny", RangesKt.coerceIn(blindSpotSideCalibration.fpFetchPipNormY(), 0.0f, 1.0f)).putFloat("blind_spot_" + strFpSideTok + "_pip_wf", RangesKt.coerceIn(blindSpotSideCalibration.fpFetchPipSpanFraction(), 0.22f, 0.52f)).apply();
    }

    public final BlindSpotSideCalibration fpBaseSideCalibration(boolean z) {
        Pair<Float, Float> pairFpBaseSideZonePipNormPos = BlindSpotPrefsKt.fpBaseSideZonePipNormPos(z);
        return new BlindSpotSideCalibration(0, false, 1.0f, 0.0f, ((Number) pairFpBaseSideZonePipNormPos.component1()).floatValue(), ((Number) pairFpBaseSideZonePipNormPos.component2()).floatValue(), 0.3f);
    }

    public final String fpPullLensNote(Context context, String str) {
        Object obj;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(str, "cameraId");
        try {
            Result.Companion companion = Result.Companion;
            BlindSpotPrefs blindSpotPrefs = this;
            String string = fpOpSharedSp(context).getString("streaming_mirror_camera_note_" + str, "");
            if (string == null) {
                string = "";
            }
            obj = Result.constructor-impl(StringsKt.trim(string).toString());
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
        return (String) (Result.isFailure-impl(obj) ? "" : obj);
    }

    public final void fpStoreLensNote(Context context, String str, String str2) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(str, "cameraId");
        Intrinsics.checkNotNullParameter(str2, "note");
        String strTake = StringsKt.take(StringsKt.trim(str2).toString(), 24);
        try {
            Result.Companion companion = Result.Companion;
            BlindSpotPrefs blindSpotPrefs = this;
            SharedPreferences.Editor editorEdit = fpOpSharedSp(context).edit();
            if (strTake.length() == 0) {
                editorEdit.remove("streaming_mirror_camera_note_" + str);
            } else {
                editorEdit.putString("streaming_mirror_camera_note_" + str, strTake);
            }
            editorEdit.apply();
            Result.constructor-impl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            Result.constructor-impl(ResultKt.createFailure(th));
        }
    }

    public final String fpPullPanelNote(Context context, int i) {
        Object obj;
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            Result.Companion companion = Result.Companion;
            BlindSpotPrefs blindSpotPrefs = this;
            String string = fpOpSharedSp(context).getString("streaming_mirror_display_note_" + i, "");
            if (string == null) {
                string = "";
            }
            obj = Result.constructor-impl(StringsKt.trim(string).toString());
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
        return (String) (Result.isFailure-impl(obj) ? "" : obj);
    }

    public final void fpStorePanelNote(Context context, int i, String str) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(str, "note");
        String strTake = StringsKt.take(StringsKt.trim(str).toString(), 24);
        try {
            Result.Companion companion = Result.Companion;
            BlindSpotPrefs blindSpotPrefs = this;
            SharedPreferences.Editor editorEdit = fpOpSharedSp(context).edit();
            if (strTake.length() == 0) {
                editorEdit.remove("streaming_mirror_display_note_" + i);
            } else {
                editorEdit.putString("streaming_mirror_display_note_" + i, strTake);
            }
            editorEdit.apply();
            Result.constructor-impl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            Result.constructor-impl(ResultKt.createFailure(th));
        }
    }

    public final String fpPullFlipSavedLensUid(Context context) {
        Object obj;
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            Result.Companion companion = Result.Companion;
            BlindSpotPrefs blindSpotPrefs = this;
            String string = fpOpSharedSp(context).getString("streaming_mirror_camera_id", "");
            if (string == null) {
                string = "";
            }
            obj = Result.constructor-impl(StringsKt.trim(string).toString());
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
        return (String) (Result.isFailure-impl(obj) ? "" : obj);
    }

    public final int fpPullFlipSavedPanelUid(Context context) {
        Object obj;
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            Result.Companion companion = Result.Companion;
            BlindSpotPrefs blindSpotPrefs = this;
            obj = Result.constructor-impl(Integer.valueOf(fpOpSharedSp(context).getInt("streaming_mirror_display_id", -1)));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
        if (Result.isFailure-impl(obj)) {
            obj = -1;
        }
        return ((Number) obj).intValue();
    }

    public final int fpLocateDestPanelUid(int i, int i2, List<Integer> list) {
        Intrinsics.checkNotNullParameter(list, "secondaryDisplayIds");
        if (i == 0) {
            return 0;
        }
        if (i > 0 && list.contains(Integer.valueOf(i))) {
            return i;
        }
        if (i2 == 0) {
            return 0;
        }
        if (i2 > 0 && list.contains(Integer.valueOf(i2))) {
            return i2;
        }
        if (list.isEmpty()) {
            return 0;
        }
        return ((Number) CollectionsKt.first(list)).intValue();
    }
}
