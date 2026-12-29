package com.shilapi.xcertplay;

import android.content.Context;
import android.content.SharedPreferences;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: WheelKeyService.kt */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001:\u0002CDB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001fJ\u0016\u0010 \u001a\u00020!2\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010\u001c\u001a\u00020\u001dJ\u000e\u0010\"\u001a\u00020#2\u0006\u0010\u001e\u001a\u00020\u001fJ\u0016\u0010$\u001a\u00020!2\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010\"\u001a\u00020#J\u000e\u0010%\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001fJ\u0016\u0010&\u001a\u00020!2\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010\u001c\u001a\u00020\u001dJ\u000e\u0010'\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001fJ\u0016\u0010(\u001a\u00020!2\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010\u001c\u001a\u00020\u001dJ\u000e\u0010)\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001fJ\u000e\u0010*\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001fJ\u0016\u0010+\u001a\u00020!2\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010\u001c\u001a\u00020\u001dJ\u000e\u0010,\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001fJ\u0016\u0010-\u001a\u00020!2\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010\u001c\u001a\u00020\u001dJ\u0016\u0010.\u001a\u00020!2\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010\u001c\u001a\u00020\u001dJ\u000e\u0010/\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001fJ\u0016\u00100\u001a\u00020!2\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010\u001c\u001a\u00020\u001dJ\u000e\u00101\u001a\u00020\u00152\u0006\u0010\u001e\u001a\u00020\u001fJ\u0016\u00102\u001a\u00020!2\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u00103\u001a\u00020\u0015J\u000e\u00104\u001a\u00020\u00152\u0006\u0010\u001e\u001a\u00020\u001fJ\u0016\u00105\u001a\u00020!2\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u00103\u001a\u00020\u0015J\u000e\u00106\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001fJ\u0016\u00107\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u00108\u001a\u000209J\u0016\u0010:\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u00108\u001a\u000209J \u0010;\u001a\u0004\u0018\u00010<2\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010=\u001a\u00020<2\u0006\u00108\u001a\u000209J\u0018\u00108\u001a\u0004\u0018\u0001092\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010=\u001a\u00020<J\u001e\u0010>\u001a\u00020!2\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010=\u001a\u00020<2\u0006\u00108\u001a\u000209J\u0018\u0010?\u001a\u0004\u0018\u00010<2\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u00108\u001a\u000209J\u0018\u0010@\u001a\n B*\u0004\u0018\u00010A0A2\u0006\u0010\u001e\u001a\u00020\u001fH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0011X\u0086T¢\u0006\u0002\n\u0000R\u0017\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00150\u0014¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00150\u0014¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0017R\u000e\u0010\u001a\u001a\u00020\u0015X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u0015X\u0086T¢\u0006\u0002\n\u0000¨\u0006E"}, d2 = {"Lcom/shilapi/xcertplay/WheelZoomSettings;", "", "<init>", "()V", "PREFS", "", "KEY_ENABLED", "KEY_BEHAVIOUR", "KEY_JOYSTICK", "KEY_JOYSTICK_AUTO_OFF", "KEY_SIRI", "KEY_MEDIA_PLAY_PAUSE", "KEY_SIRI_DOUBLE_PRESS", "KEY_SIRI_DOUBLE_PRESS_INTERVAL", "KEY_SIRI_TRIGGER_DELAY", "KEY_SIRI_LONG_ONLY", "TIMED_MODE_MILLIS", "", "JOYSTICK_IDLE_MILLIS", "SIRI_DOUBLE_PRESS_INTERVALS", "", "", "getSIRI_DOUBLE_PRESS_INTERVALS", "()Ljava/util/List;", "SIRI_TRIGGER_DELAYS", "getSIRI_TRIGGER_DELAYS", "DEFAULT_SIRI_DOUBLE_PRESS_INTERVAL_MILLIS", "DEFAULT_SIRI_TRIGGER_DELAY_MILLIS", WheelZoomSettings.KEY_ENABLED, "", "context", "Landroid/content/Context;", "setEnabled", "", WheelZoomSettings.KEY_BEHAVIOUR, "Lcom/shilapi/xcertplay/WheelZoomSettings$Behaviour;", "setBehaviour", WheelZoomSettings.KEY_JOYSTICK, "setJoystick", "joystickAutoOff", "setJoystickAutoOff", "siriKey", "mediaPlayPause", "setMediaPlayPause", "siriLongPressOnly", "setSiriLongPressOnly", "setSiriKey", "siriDoublePress", "setSiriDoublePress", "siriDoublePressIntervalMillis", "setSiriDoublePressIntervalMillis", "value", "siriTriggerDelayMillis", "setSiriTriggerDelayMillis", "anyEnabled", "isSiriKey", "key", "Lcom/shilapi/xcertplay/WheelKey;", "isMediaPlayPauseKey", "conflict", "Lcom/shilapi/xcertplay/WheelZoomSettings$Role;", "role", "assign", "roleOf", "prefs", "Landroid/content/SharedPreferences;", "kotlin.jvm.PlatformType", "Role", "Behaviour", "common"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class WheelZoomSettings {
    public static final int DEFAULT_SIRI_DOUBLE_PRESS_INTERVAL_MILLIS = 600;
    public static final int DEFAULT_SIRI_TRIGGER_DELAY_MILLIS = 300;
    public static final WheelZoomSettings INSTANCE = new WheelZoomSettings();
    public static final long JOYSTICK_IDLE_MILLIS = 15000;
    private static final String KEY_BEHAVIOUR = "behaviour";
    private static final String KEY_ENABLED = "enabled";
    private static final String KEY_JOYSTICK = "joystick";
    private static final String KEY_JOYSTICK_AUTO_OFF = "joystick_auto_off";
    private static final String KEY_MEDIA_PLAY_PAUSE = "media_play_pause";
    private static final String KEY_SIRI = "siri_key";
    private static final String KEY_SIRI_DOUBLE_PRESS = "siri_double_press";
    private static final String KEY_SIRI_DOUBLE_PRESS_INTERVAL = "siri_double_press_interval";
    private static final String KEY_SIRI_LONG_ONLY = "siri_long_press_only";
    private static final String KEY_SIRI_TRIGGER_DELAY = "siri_trigger_delay";
    private static final String PREFS = "diplay_wheel_map_zoom";
    private static final List<Integer> SIRI_DOUBLE_PRESS_INTERVALS;
    private static final List<Integer> SIRI_TRIGGER_DELAYS;
    public static final long TIMED_MODE_MILLIS = 5000;

    /* JADX INFO: compiled from: WheelKeyService.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/shilapi/xcertplay/WheelZoomSettings$Behaviour;", "", "<init>", "(Ljava/lang/String;I)V", "TOGGLE", "TIMED", "common"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum Behaviour {
        TOGGLE,
        TIMED;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries<Behaviour> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: compiled from: WheelKeyService.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[Role.values().length];
            try {
                iArr[Role.SIRI.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Role.MEDIA_PLAY_PAUSE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[Role.MODE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[Role.ZOOM_IN.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[Role.ZOOM_OUT.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private WheelZoomSettings() {
    }

    static {
        Integer numValueOf = Integer.valueOf(DEFAULT_SIRI_TRIGGER_DELAY_MILLIS);
        SIRI_DOUBLE_PRESS_INTERVALS = CollectionsKt.listOf(new Integer[]{numValueOf, 400, 500, Integer.valueOf(DEFAULT_SIRI_DOUBLE_PRESS_INTERVAL_MILLIS), 800, 1000});
        SIRI_TRIGGER_DELAYS = CollectionsKt.listOf(new Integer[]{0, 100, 200, numValueOf, 500, 800, 1000, 1500});
    }

    public final List<Integer> getSIRI_DOUBLE_PRESS_INTERVALS() {
        return SIRI_DOUBLE_PRESS_INTERVALS;
    }

    public final List<Integer> getSIRI_TRIGGER_DELAYS() {
        return SIRI_TRIGGER_DELAYS;
    }

    /* JADX INFO: compiled from: WheelKeyService.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0013\b\u0002\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010¨\u0006\u0011"}, d2 = {"Lcom/shilapi/xcertplay/WheelZoomSettings$Role;", "", "defaultKey", "Lcom/shilapi/xcertplay/WheelKey;", "<init>", "(Ljava/lang/String;ILcom/shilapi/xcertplay/WheelKey;)V", "getDefaultKey", "()Lcom/shilapi/xcertplay/WheelKey;", "MODE", "ZOOM_IN", "ZOOM_OUT", "JOYSTICK", "PREVIOUS", "NEXT", "SELECT", "SIRI", "MEDIA_PLAY_PAUSE", "common"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum Role {
        MODE(null),
        ZOOM_IN(null),
        ZOOM_OUT(null),
        JOYSTICK(null),
        PREVIOUS(null),
        NEXT(null),
        SELECT(null),
        SIRI(null),
        MEDIA_PLAY_PAUSE(null);

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
        private final WheelKey defaultKey;

        public static EnumEntries<Role> getEntries() {
            return $ENTRIES;
        }

        Role(WheelKey wheelKey) {
            this.defaultKey = wheelKey;
        }

        public final WheelKey getDefaultKey() {
            return this.defaultKey;
        }
    }

    public final boolean enabled(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return prefs(context).getBoolean(KEY_ENABLED, false);
    }

    public final void setEnabled(Context context, boolean enabled) {
        Intrinsics.checkNotNullParameter(context, "context");
        prefs(context).edit().putBoolean(KEY_ENABLED, enabled).apply();
        WheelKeyService.INSTANCE.settingsChanged();
    }

    public final Behaviour behaviour(Context context) {
        Object obj;
        Intrinsics.checkNotNullParameter(context, "context");
        Iterator it = Behaviour.getEntries().iterator();
        while (true) {
            obj = null;
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (Intrinsics.areEqual(((Behaviour) next).name(), INSTANCE.prefs(context).getString(KEY_BEHAVIOUR, null))) {
                obj = next;
                break;
            }
        }
        Behaviour behaviour = (Behaviour) obj;
        return behaviour == null ? Behaviour.TOGGLE : behaviour;
    }

    public final void fpAssignBehaviour(Context context, Behaviour behaviour) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(behaviour, KEY_BEHAVIOUR);
        prefs(context).edit().putString(KEY_BEHAVIOUR, behaviour.name()).apply();
        WheelKeyService.INSTANCE.settingsChanged();
    }

    public final boolean joystick(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return prefs(context).getBoolean(KEY_JOYSTICK, false);
    }

    public final void setJoystick(Context context, boolean enabled) {
        Intrinsics.checkNotNullParameter(context, "context");
        prefs(context).edit().putBoolean(KEY_JOYSTICK, enabled).apply();
        WheelKeyService.INSTANCE.settingsChanged();
    }

    public final boolean joystickAutoOff(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return prefs(context).getBoolean(KEY_JOYSTICK_AUTO_OFF, true);
    }

    public final void setJoystickAutoOff(Context context, boolean enabled) {
        Intrinsics.checkNotNullParameter(context, "context");
        prefs(context).edit().putBoolean(KEY_JOYSTICK_AUTO_OFF, enabled).apply();
        WheelKeyService.INSTANCE.settingsChanged();
    }

    public final boolean siriKey(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return prefs(context).getBoolean(KEY_SIRI, false);
    }

    public final boolean mediaPlayPause(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return prefs(context).getBoolean(KEY_MEDIA_PLAY_PAUSE, false);
    }

    public final void setMediaPlayPause(Context context, boolean enabled) {
        Intrinsics.checkNotNullParameter(context, "context");
        prefs(context).edit().putBoolean(KEY_MEDIA_PLAY_PAUSE, enabled).apply();
        WheelKeyService.INSTANCE.settingsChanged();
    }

    public final boolean siriLongPressOnly(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return prefs(context).getBoolean(KEY_SIRI_LONG_ONLY, false);
    }

    public final void setSiriLongPressOnly(Context context, boolean enabled) {
        Intrinsics.checkNotNullParameter(context, "context");
        prefs(context).edit().putBoolean(KEY_SIRI_LONG_ONLY, enabled).apply();
    }

    public final void setSiriKey(Context context, boolean enabled) {
        Intrinsics.checkNotNullParameter(context, "context");
        prefs(context).edit().putBoolean(KEY_SIRI, enabled).apply();
        WheelKeyService.INSTANCE.settingsChanged();
    }

    public final boolean siriDoublePress(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return prefs(context).getBoolean(KEY_SIRI_DOUBLE_PRESS, false);
    }

    public final void setSiriDoublePress(Context context, boolean enabled) {
        Intrinsics.checkNotNullParameter(context, "context");
        prefs(context).edit().putBoolean(KEY_SIRI_DOUBLE_PRESS, enabled).apply();
        WheelKeyService.INSTANCE.settingsChanged();
    }

    public final int siriDoublePressIntervalMillis(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Integer numValueOf = Integer.valueOf(prefs(context).getInt(KEY_SIRI_DOUBLE_PRESS_INTERVAL, DEFAULT_SIRI_DOUBLE_PRESS_INTERVAL_MILLIS));
        if (!SIRI_DOUBLE_PRESS_INTERVALS.contains(Integer.valueOf(numValueOf.intValue()))) {
            numValueOf = null;
        }
        return numValueOf != null ? numValueOf.intValue() : DEFAULT_SIRI_DOUBLE_PRESS_INTERVAL_MILLIS;
    }

    public final void setSiriDoublePressIntervalMillis(Context context, int value) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (!SIRI_DOUBLE_PRESS_INTERVALS.contains(Integer.valueOf(value))) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        prefs(context).edit().putInt(KEY_SIRI_DOUBLE_PRESS_INTERVAL, value).apply();
        WheelKeyService.INSTANCE.settingsChanged();
    }

    public final int siriTriggerDelayMillis(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Integer numValueOf = Integer.valueOf(prefs(context).getInt(KEY_SIRI_TRIGGER_DELAY, DEFAULT_SIRI_TRIGGER_DELAY_MILLIS));
        if (!SIRI_TRIGGER_DELAYS.contains(Integer.valueOf(numValueOf.intValue()))) {
            numValueOf = null;
        }
        return numValueOf != null ? numValueOf.intValue() : DEFAULT_SIRI_TRIGGER_DELAY_MILLIS;
    }

    public final void setSiriTriggerDelayMillis(Context context, int value) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (!SIRI_TRIGGER_DELAYS.contains(Integer.valueOf(value))) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        prefs(context).edit().putInt(KEY_SIRI_TRIGGER_DELAY, value).apply();
        WheelKeyService.INSTANCE.settingsChanged();
    }

    public final boolean fpOpAnyEnabled(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return enabled(context) || joystick(context) || siriKey(context) || mediaPlayPause(context);
    }

    public final boolean isSiriKey(Context context, WheelKey key) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(key, "key");
        return siriKey(context) && Intrinsics.areEqual(key(context, Role.SIRI), key);
    }

    public final boolean isMediaPlayPauseKey(Context context, WheelKey key) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(key, "key");
        return mediaPlayPause(context) && !CarPlayRemoteKeys.INSTANCE.isProtectedNavigationKey(key.getCode()) && Intrinsics.areEqual(key(context, Role.MEDIA_PLAY_PAUSE), key);
    }

    public final Role conflict(Context context, Role role, WheelKey key) {
        Object next;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(role, "role");
        Intrinsics.checkNotNullParameter(key, "key");
        boolean zEnabled = enabled(context);
        boolean zJoystick = joystick(context);
        Iterable entries = Role.getEntries();
        ArrayList arrayList = new ArrayList();
        Iterator it = entries.iterator();
        while (true) {
            boolean zSiriKey = false;
            if (!it.hasNext()) {
                break;
            }
            Object next2 = it.next();
            int i = WhenMappings.$EnumSwitchMapping$0[((Role) next2).ordinal()];
            if (i == 1) {
                zSiriKey = INSTANCE.siriKey(context);
            } else if (i == 2) {
                zSiriKey = INSTANCE.mediaPlayPause(context);
            } else if (i != 3 && i != 4 && i != 5) {
                zSiriKey = zJoystick;
            } else if (zEnabled || zJoystick) {
                zSiriKey = true;
            }
            if (zSiriKey) {
                arrayList.add(next2);
            }
        }
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            next = it2.next();
            Role role2 = (Role) next;
            if (role2 != role && (role2 == Role.SIRI || role == Role.SIRI || role2 == Role.MEDIA_PLAY_PAUSE || role == Role.MEDIA_PLAY_PAUSE) && Intrinsics.areEqual(INSTANCE.key(context, role2), key)) {
                return (Role) next;
            }
        }
        next = null;
        return (Role) next;
    }

    public final WheelKey key(Context context, Role role) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(role, "role");
        WheelKey wheelKeyDecode = WheelKey.INSTANCE.decode(prefs(context).getString("key_" + role.name(), null));
        return wheelKeyDecode == null ? role.getDefaultKey() : wheelKeyDecode;
    }

    public final void assign(Context context, Role role, WheelKey key) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(role, "role");
        Intrinsics.checkNotNullParameter(key, "key");
        prefs(context).edit().putString("key_" + role.name(), key.encode()).apply();
        WheelKeyService.INSTANCE.settingsChanged();
    }

    public final Role fpOpRoleOf(Context context, WheelKey wheelKey) {
        Object next;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(wheelKey, "key");
        Iterator it = Role.getEntries().iterator();
        while (it.hasNext()) {
            next = it.next();
            Role role = (Role) next;
            if (role != Role.SIRI && role != Role.MEDIA_PLAY_PAUSE && Intrinsics.areEqual(INSTANCE.key(context, role), wheelKey)) {
                return (Role) next;
            }
        }
        next = null;
        return (Role) next;
    }

    private final SharedPreferences prefs(Context context) {
        return context.getSharedPreferences(PREFS, 0);
    }
}
