package com.shilapi.xcertplay;

import android.accessibilityservice.AccessibilityService;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.media.AudioManager;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.provider.Settings;
import android.view.KeyEvent;
import android.view.accessibility.AccessibilityEvent;
import android.widget.Toast;
import com.shilapi.xcertplay.adb.AdbKeys;
import com.shilapi.xcertplay.adb.LocalAdb;
import com.shilapi.xcertplay.airplay.AirPlayKnobState;
import com.shilapi.xcertplay.airplay.CarPlayMediaButton;
import com.shilapi.xcertplay.glance.CarPlayGlance;
import com.shilapi.xcertplay.host.R;
import com.shilapi.xcertplay.hud.CarAudioSettings;
import com.shilapi.xcertplay.media.NavigationPlayback;
import com.shilapi.xcertplay.media.NavigationPlaybackSnapshot;
import com.shilapi.xcertplay.orchestration.CarPlayController;
import com.shilapi.xcertplay.telecom.PhoneAudioRoute;
import com.zcplay.plugin.sdk.PluginRegistry;
import java.io.Closeable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: WheelKeyService.kt */
@Metadata(d1 = {"\u0000Ú\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\b\u0003\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0002GJ\u0018\u0000 \u007f2\u00020\u0001:\u0002~\u007fB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010L\u001a\u00020'H\u0014J\u0012\u0010M\u001a\u00020\u00152\b\u0010N\u001a\u0004\u0018\u00010OH\u0016J\b\u0010P\u001a\u00020'H\u0016J\u0012\u0010Q\u001a\u00020'2\b\u0010R\u001a\u0004\u0018\u00010SH\u0016J\b\u0010T\u001a\u00020'H\u0016J\u0010\u0010U\u001a\u00020\u00152\u0006\u0010R\u001a\u00020VH\u0014J\u0018\u0010W\u001a\u00020'2\u0006\u0010R\u001a\u00020V2\u0006\u0010X\u001a\u00020\u0015H\u0002J\u0010\u0010Y\u001a\u00020\u00152\u0006\u0010R\u001a\u00020VH\u0002J\u0010\u0010Z\u001a\u00020\u00152\u0006\u0010R\u001a\u00020VH\u0002J\u000f\u0010[\u001a\u0004\u0018\u00010\u0014H\u0002¢\u0006\u0002\u0010\\J\b\u0010]\u001a\u00020^H\u0002J\u0010\u0010_\u001a\u00020\u00152\u0006\u0010`\u001a\u00020\u0014H\u0002J\n\u0010a\u001a\u0004\u0018\u000104H\u0002J\b\u0010b\u001a\u00020'H\u0002J$\u0010c\u001a\u0004\u0018\u00010d2\b\u0010e\u001a\u0004\u0018\u00010#2\u0006\u0010f\u001a\u00020\u00152\u0006\u0010g\u001a\u00020hH\u0002J\u001c\u0010i\u001a\u0004\u0018\u00010d2\b\u0010e\u001a\u0004\u0018\u00010#2\u0006\u0010f\u001a\u00020\u0015H\u0002J\u001c\u0010j\u001a\u0004\u0018\u00010d2\b\u0010e\u001a\u0004\u0018\u00010#2\u0006\u0010f\u001a\u00020\u0015H\u0002J\u0010\u0010k\u001a\u00020;2\u0006\u0010l\u001a\u00020mH\u0002J\b\u0010n\u001a\u00020'H\u0002J\b\u0010o\u001a\u00020'H\u0002J\b\u0010p\u001a\u00020'H\u0002J\b\u0010q\u001a\u00020'H\u0002J\u0010\u0010r\u001a\u00020'2\u0006\u0010s\u001a\u00020\u0015H\u0002J\u0012\u0010t\u001a\u00020'2\b\b\u0002\u0010u\u001a\u00020\u0015H\u0002J\b\u0010v\u001a\u00020'H\u0002J\b\u0010w\u001a\u00020'H\u0002J\b\u0010x\u001a\u00020'H\u0002J\u0010\u0010y\u001a\u00020'2\u0006\u0010z\u001a\u00020\u0015H\u0002J!\u0010{\u001a\u00020'2\u0017\u0010|\u001a\u0013\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020'0\u0013¢\u0006\u0002\b}H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010\f\u001a\u0012\u0012\u0004\u0012\u00020\u000e0\rj\b\u0012\u0004\u0012\u00020\u000e`\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010\u0010\u001a\u0012\u0012\u0004\u0012\u00020\u000e0\rj\b\u0012\u0004\u0012\u00020\u000e`\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010\u0011\u001a\u0012\u0012\u0004\u0012\u00020\u000e0\rj\b\u0012\u0004\u0012\u00020\u000e`\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R&\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00150\u0013X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\u000e\u0010\u001a\u001a\u00020\u001bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001d\u001a\u0004\u0018\u00010\u001eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001f\u001a\u0004\u0018\u00010\u001eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020!X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\"\u001a\u0004\u0018\u00010#X\u0082\u000e¢\u0006\u0002\n\u0000R\"\u0010$\u001a\u0016\u0012\u0004\u0012\u00020#\u0012\u0004\u0012\u00020&\u0012\u0004\u0012\u00020'\u0018\u00010%X\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010(\u001a\n\u0012\u0004\u0012\u00020'\u0018\u00010)X\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010*\u001a\u0010\u0012\u0004\u0012\u00020#\u0012\u0004\u0012\u00020'\u0018\u00010\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010+\u001a\u00020!X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010,\u001a\u00020!X\u0082\u0004¢\u0006\u0002\n\u0000R \u0010-\u001a\b\u0012\u0004\u0012\u00020.0)X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b/\u00100\"\u0004\b1\u00102R\"\u00103\u001a\n\u0012\u0006\u0012\u0004\u0018\u0001040)X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b5\u00100\"\u0004\b6\u00102R\"\u00107\u001a\n\u0012\u0006\u0012\u0004\u0018\u0001040)X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b8\u00100\"\u0004\b9\u00102R&\u0010:\u001a\u000e\u0012\u0004\u0012\u00020;\u0012\u0004\u0012\u00020\u00150\u0013X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b<\u0010\u0017\"\u0004\b=\u0010\u0019R \u0010>\u001a\b\u0012\u0004\u0012\u00020\u00150)X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b?\u00100\"\u0004\b@\u00102R \u0010A\u001a\b\u0012\u0004\u0012\u00020\u00150)X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bB\u00100\"\u0004\bC\u00102R\u000e\u0010D\u001a\u00020!X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010E\u001a\u00020\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010F\u001a\u00020GX\u0082\u0004¢\u0006\u0004\n\u0002\u0010HR\u0010\u0010I\u001a\u00020JX\u0082\u0004¢\u0006\u0004\n\u0002\u0010K¨\u0006\u0080\u0001"}, d2 = {"Lcom/shilapi/xcertplay/WheelKeyService;", "Landroid/accessibilityservice/AccessibilityService;", "<init>", "()V", "keys", "Lcom/shilapi/xcertplay/WheelZoomKeys;", "navigationKeys", "Lcom/shilapi/xcertplay/NavigationWheelKeyPolicy;", "joystick", "Lcom/shilapi/xcertplay/WheelJoystick;", "siriKey", "Lcom/shilapi/xcertplay/WheelSiriKey;", "pluginConsumedPresses", "Ljava/util/HashSet;", "Lcom/shilapi/xcertplay/PhysicalWheelKey;", "Lkotlin/collections/HashSet;", "pluginLongPressNotified", "pluginLongPressSwallowRepeats", "sendMedia", "Lkotlin/Function1;", "", "", "getSendMedia$common", "()Lkotlin/jvm/functions/Function1;", "setSendMedia$common", "(Lkotlin/jvm/functions/Function1;)V", "handler", "Landroid/os/Handler;", "doubleSiriFirstPressWasInCall", "pendingDoubleSiri", "Lcom/shilapi/xcertplay/PendingServiceSiriDoublePress;", "delayedDoubleSiri", "requestDelayedSiri", "Ljava/lang/Runnable;", "learning", "Lcom/shilapi/xcertplay/WheelZoomSettings$Role;", "learnt", "Lkotlin/Function2;", "Lcom/shilapi/xcertplay/WheelKey;", "", "learningCancelled", "Lkotlin/Function0;", "learningRefused", "endLearning", "endTimedMode", "navigationPlayback", "Lcom/shilapi/xcertplay/media/NavigationPlaybackSnapshot;", "getNavigationPlayback$common", "()Lkotlin/jvm/functions/Function0;", "setNavigationPlayback$common", "(Lkotlin/jvm/functions/Function0;)V", "mapRoute", "", "getMapRoute$common", "setMapRoute$common", "session", "getSession$common", "setSession$common", "knob", "Lcom/shilapi/xcertplay/airplay/AirPlayKnobState;", "getKnob$common", "setKnob$common", "routeActive", "getRouteActive$common", "setRouteActive$common", "requestSiri", "getRequestSiri$common", "setRequestSiri$common", "joystickIdle", "routeSeen", "watchRoute", "com/shilapi/xcertplay/WheelKeyService$watchRoute$1", "Lcom/shilapi/xcertplay/WheelKeyService$watchRoute$1;", "pollEligibility", "com/shilapi/xcertplay/WheelKeyService$pollEligibility$1", "Lcom/shilapi/xcertplay/WheelKeyService$pollEligibility$1;", "onServiceConnected", "onUnbind", "intent", "Landroid/content/Intent;", "onDestroy", "onAccessibilityEvent", "event", "Landroid/view/accessibility/AccessibilityEvent;", "onInterrupt", "onKeyEvent", "Landroid/view/KeyEvent;", "recordPress", "kept", "handleKey", "navigationKey", "navigationStream", "()Ljava/lang/Integer;", "navigationGate", "Lcom/shilapi/xcertplay/WheelKeyService$NavigationGate;", "adjustNavigation", "delta", "eligibleRoute", "refreshEligibility", "siriPress", "Lcom/shilapi/xcertplay/WheelZoomKeys$Action;", "role", "calling", "eventTime", "", "mediaPress", "joystickPress", "knobState", "move", "Lcom/shilapi/xcertplay/WheelJoystick$Action;", "joystickEnded", "armJoystickTimers", "armJoystickIdle", "stopJoystickTimers", "announceJoystick", "on", "clearLearning", "notify", "settingsChanged", "clearDoubleSiri", "rearmTimedMode", "announce", "zoomOn", "onMain", "action", "Lkotlin/ExtensionFunctionType;", "NavigationGate", "Companion", "common"}, k = WheelKeyService.CRASH_RESET_PAUSE_SECONDS, mv = {2, 2, 0}, xi = 48)
public final class WheelKeyService extends AccessibilityService {
    private static final int CRASH_RESET_PAUSE_SECONDS = 1;
    private static final long ELIGIBILITY_POLL_MILLIS = 250;
    private static final String GRANT_EXIT = "DIPLAY_WHEEL_EXIT";
    public static final long LEARNING_TIMEOUT_MILLIS = 10000;
    private static final int RESTORE_ATTEMPTS = 6;
    private static final long RESTORE_GRACE_MILLIS = 4000;
    private static final String RESTORE_PREFS = "wheel_key_restore";
    private static final long RESTORE_RETRY_MILLIS = 10000;
    private static final long ROUTE_CHECK_MILLIS = 1000;
    public static final String TAG = "DiPlay-WheelKeys";
    private static final int ZOOM_NOTE_SOURCE = 6;
    private static volatile WheelKeyEventFingerprint lastObservedDoubleSiriEvent;
    private static volatile WheelKeyService running;
    private PendingServiceSiriDoublePress delayedDoubleSiri;
    private boolean doubleSiriFirstPressWasInCall;
    private WheelZoomSettings.Role learning;
    private Function0<Unit> learningCancelled;
    private Function1<? super WheelZoomSettings.Role, Unit> learningRefused;
    private Function2<? super WheelZoomSettings.Role, ? super WheelKey, Unit> learnt;
    private PendingServiceSiriDoublePress pendingDoubleSiri;
    private boolean routeSeen;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final AtomicBoolean restoring = new AtomicBoolean(false);
    private final WheelZoomKeys keys = new WheelZoomKeys();
    private final NavigationWheelKeyPolicy navigationKeys = new NavigationWheelKeyPolicy();
    private final WheelJoystick joystick = new WheelJoystick();
    private final WheelSiriKey siriKey = new WheelSiriKey();
    private final HashSet<PhysicalWheelKey> pluginConsumedPresses = new HashSet<>();
    private final HashSet<PhysicalWheelKey> pluginLongPressNotified = new HashSet<>();
    private final HashSet<PhysicalWheelKey> pluginLongPressSwallowRepeats = new HashSet<>();
    private Function1<? super Integer, Boolean> sendMedia = new Function1() { // from class: com.shilapi.xcertplay.WheelKeyService$$ExternalSyntheticLambda5
        public final Object invoke(Object obj) {
            return Boolean.valueOf(WheelKeyService.sendMedia$lambda$0(((Integer) obj).intValue()));
        }
    };
    private final Handler handler = new Handler(Looper.getMainLooper());
    private final Runnable requestDelayedSiri = new Runnable() { // from class: com.shilapi.xcertplay.WheelKeyService$$ExternalSyntheticLambda7
        @Override // java.lang.Runnable
        public final void run() {
            WheelKeyService.requestDelayedSiri$lambda$1(this.f$0);
        }
    };
    private final Runnable endLearning = new Runnable() { // from class: com.shilapi.xcertplay.WheelKeyService$$ExternalSyntheticLambda8
        @Override // java.lang.Runnable
        public final void run() {
            WheelKeyService.clearLearning$default(this.f$0, false, WheelKeyService.CRASH_RESET_PAUSE_SECONDS, null);
        }
    };
    private final Runnable endTimedMode = new Runnable() { // from class: com.shilapi.xcertplay.WheelKeyService$$ExternalSyntheticLambda9
        @Override // java.lang.Runnable
        public final void run() {
            WheelKeyService.endTimedMode$lambda$3(this.f$0);
        }
    };
    private Function0<NavigationPlaybackSnapshot> navigationPlayback = new Function0() { // from class: com.shilapi.xcertplay.WheelKeyService$$ExternalSyntheticLambda10
        public final Object invoke() {
            return WheelKeyService.navigationPlayback$lambda$4();
        }
    };
    private Function0<? extends Object> mapRoute = new Function0() { // from class: com.shilapi.xcertplay.WheelKeyService$$ExternalSyntheticLambda11
        public final Object invoke() {
            return WheelKeyService.mapRoute$lambda$5();
        }
    };
    private Function0<? extends Object> session = new Function0() { // from class: com.shilapi.xcertplay.WheelKeyService$$ExternalSyntheticLambda12
        public final Object invoke() {
            return WheelKeyService.session$lambda$6();
        }
    };
    private Function1<? super AirPlayKnobState, Boolean> knob = new Function1() { // from class: com.shilapi.xcertplay.WheelKeyService$$ExternalSyntheticLambda13
        public final Object invoke(Object obj) {
            return Boolean.valueOf(WheelKeyService.knob$lambda$7((AirPlayKnobState) obj));
        }
    };
    private Function0<Boolean> routeActive = new Function0() { // from class: com.shilapi.xcertplay.WheelKeyService$$ExternalSyntheticLambda14
        public final Object invoke() {
            return Boolean.valueOf(WheelKeyService.routeActive$lambda$8());
        }
    };
    private Function0<Boolean> requestSiri = new Function0() { // from class: com.shilapi.xcertplay.WheelKeyService$$ExternalSyntheticLambda15
        public final Object invoke() {
            return Boolean.valueOf(WheelKeyService.requestSiri$lambda$9());
        }
    };
    private final Runnable joystickIdle = new Runnable() { // from class: com.shilapi.xcertplay.WheelKeyService$$ExternalSyntheticLambda6
        @Override // java.lang.Runnable
        public final void run() {
            WheelKeyService.joystickIdle$lambda$10(this.f$0);
        }
    };
    private final WheelKeyService$watchRoute$1 watchRoute = new Runnable() { // from class: com.shilapi.xcertplay.WheelKeyService$watchRoute$1
        @Override // java.lang.Runnable
        public void run() {
            if (this.this$0.joystick.getOn()) {
                boolean zBooleanValue = ((Boolean) this.this$0.getRouteActive$common().invoke()).booleanValue();
                if (!zBooleanValue || this.this$0.routeSeen) {
                    this.this$0.routeSeen = zBooleanValue;
                    this.this$0.handler.postDelayed(this, 1000L);
                } else if (this.this$0.joystick.end()) {
                    this.this$0.fpOpJoystickEnded();
                }
            }
        }
    };
    private final WheelKeyService$pollEligibility$1 pollEligibility = new Runnable() { // from class: com.shilapi.xcertplay.WheelKeyService$pollEligibility$1
        @Override // java.lang.Runnable
        public void run() {
            WheelKeyService wheelKeyService = WheelKeyService.running;
            WheelKeyService wheelKeyService2 = this.this$0;
            if (wheelKeyService != wheelKeyService2) {
                return;
            }
            wheelKeyService2.fpSyncEligibility();
            this.this$0.handler.postDelayed(this, 250L);
        }
    };

    /* JADX INFO: compiled from: WheelKeyService.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[WheelZoomKeys.Action.values().length];
            try {
                iArr[WheelZoomKeys.Action.PASS.ordinal()] = WheelKeyService.CRASH_RESET_PAUSE_SECONDS;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[WheelZoomKeys.Action.CONSUME.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[WheelZoomKeys.Action.MODE_ON.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[WheelZoomKeys.Action.MODE_OFF.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[WheelZoomKeys.Action.ZOOM_IN.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[WheelZoomKeys.Action.ZOOM_OUT.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[WheelJoystick.Action.values().length];
            try {
                iArr2[WheelJoystick.Action.PASS.ordinal()] = WheelKeyService.CRASH_RESET_PAUSE_SECONDS;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr2[WheelJoystick.Action.ON.ordinal()] = 2;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr2[WheelJoystick.Action.OFF.ordinal()] = 3;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr2[WheelJoystick.Action.PREVIOUS.ordinal()] = 4;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr2[WheelJoystick.Action.NEXT.ordinal()] = 5;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr2[WheelJoystick.Action.SELECT.ordinal()] = 6;
            } catch (NoSuchFieldError unused12) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    @Override // android.accessibilityservice.AccessibilityService
    public void onAccessibilityEvent(AccessibilityEvent event) {
    }

    public final Function1<Integer, Boolean> getSendMedia$common() {
        return this.sendMedia;
    }

    public final void setSendMedia$common(Function1<? super Integer, Boolean> function1) {
        Intrinsics.checkNotNullParameter(function1, "<set-?>");
        this.sendMedia = function1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean sendMedia$lambda$0(int i) {
        CarPlayController controller;
        CarPlayBackgroundSession.Snapshot snapshot = CarPlayBackgroundSession.INSTANCE.snapshot();
        return (snapshot == null || (controller = snapshot.getController()) == null || controller.sendMediaButton(i) != CRASH_RESET_PAUSE_SECONDS) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void requestDelayedSiri$lambda$1(WheelKeyService wheelKeyService) {
        PendingServiceSiriDoublePress pendingServiceSiriDoublePress = wheelKeyService.delayedDoubleSiri;
        wheelKeyService.delayedDoubleSiri = null;
        if (running == wheelKeyService && pendingServiceSiriDoublePress != null && wheelKeyService.session.invoke() == pendingServiceSiriDoublePress.getSession()) {
            WheelKeyService wheelKeyService2 = wheelKeyService;
            if (WheelZoomSettings.INSTANCE.siriDoublePress(wheelKeyService2) && WheelZoomSettings.INSTANCE.isSiriKey(wheelKeyService2, pendingServiceSiriDoublePress.getAssignedKey()) && !WheelKeyServiceKt.inCall(wheelKeyService2)) {
                WheelKeyServiceKt.note("Siri double key sent=" + wheelKeyService.requestSiri.invoke() + " intervalMs=" + pendingServiceSiriDoublePress.getIntervalMillis() + " delayMs=" + pendingServiceSiriDoublePress.getTriggerDelayMillis());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void endTimedMode$lambda$3(WheelKeyService wheelKeyService) {
        wheelKeyService.fpSyncEligibility();
        if (!wheelKeyService.keys.timeOut() || wheelKeyService.fpEligibleCourse() == null) {
            return;
        }
        wheelKeyService.fpOpAnnounce(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final NavigationPlaybackSnapshot navigationPlayback$lambda$4() {
        return NavigationPlayback.INSTANCE.snapshot();
    }

    public final Function0<NavigationPlaybackSnapshot> getNavigationPlayback$common() {
        return this.navigationPlayback;
    }

    public final void setNavigationPlayback$common(Function0<NavigationPlaybackSnapshot> function0) {
        Intrinsics.checkNotNullParameter(function0, "<set-?>");
        this.navigationPlayback = function0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object mapRoute$lambda$5() {
        CarPlayController controller;
        CarPlayBackgroundSession.Snapshot snapshot = CarPlayBackgroundSession.INSTANCE.snapshot();
        if (snapshot == null || (controller = snapshot.getController()) == null) {
            return null;
        }
        return controller.dashboardMapRoute();
    }

    public final Function0<Object> getMapRoute$common() {
        return this.mapRoute;
    }

    public final void setMapRoute$common(Function0<? extends Object> function0) {
        Intrinsics.checkNotNullParameter(function0, "<set-?>");
        this.mapRoute = function0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object session$lambda$6() {
        CarPlayController controller;
        CarPlayBackgroundSession.Snapshot snapshot = CarPlayBackgroundSession.INSTANCE.snapshot();
        if (snapshot == null || (controller = snapshot.getController()) == null) {
            return null;
        }
        return controller.activeAirPlaySessionToken();
    }

    public final Function0<Object> getSession$common() {
        return this.session;
    }

    public final void setSession$common(Function0<? extends Object> function0) {
        Intrinsics.checkNotNullParameter(function0, "<set-?>");
        this.session = function0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean knob$lambda$7(AirPlayKnobState airPlayKnobState) {
        CarPlayController controller;
        Intrinsics.checkNotNullParameter(airPlayKnobState, "it");
        CarPlayBackgroundSession.Snapshot snapshot = CarPlayBackgroundSession.INSTANCE.snapshot();
        return (snapshot == null || (controller = snapshot.getController()) == null || CarPlayController.sendKnob$default(controller, airPlayKnobState, false, 2, (Object) null) != CRASH_RESET_PAUSE_SECONDS) ? false : true;
    }

    public final Function1<AirPlayKnobState, Boolean> getKnob$common() {
        return this.knob;
    }

    public final void setKnob$common(Function1<? super AirPlayKnobState, Boolean> function1) {
        Intrinsics.checkNotNullParameter(function1, "<set-?>");
        this.knob = function1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean routeActive$lambda$8() {
        return CarPlayGlance.INSTANCE.snapshot().getManeuverType() != null;
    }

    public final Function0<Boolean> getRouteActive$common() {
        return this.routeActive;
    }

    public final void setRouteActive$common(Function0<Boolean> function0) {
        Intrinsics.checkNotNullParameter(function0, "<set-?>");
        this.routeActive = function0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean requestSiri$lambda$9() {
        CarPlayController controller;
        CarPlayBackgroundSession.Snapshot snapshot = CarPlayBackgroundSession.INSTANCE.snapshot();
        return (snapshot == null || (controller = snapshot.getController()) == null || controller.requestSiri() != CRASH_RESET_PAUSE_SECONDS) ? false : true;
    }

    public final Function0<Boolean> getRequestSiri$common() {
        return this.requestSiri;
    }

    public final void setRequestSiri$common(Function0<Boolean> function0) {
        Intrinsics.checkNotNullParameter(function0, "<set-?>");
        this.requestSiri = function0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void joystickIdle$lambda$10(WheelKeyService wheelKeyService) {
        if (wheelKeyService.joystick.end()) {
            wheelKeyService.fpOpJoystickEnded();
        }
    }

    @Override // android.accessibilityservice.AccessibilityService
    protected void onServiceConnected() {
        lastObservedDoubleSiriEvent = null;
        running = this;
        WheelKeyService wheelKeyService = this;
        NavigationWheelSettings.INSTANCE.recordAuthorization$common(wheelKeyService);
        PhoneAudioRoute.INSTANCE.attach(wheelKeyService);
        fpSyncEligibility();
        this.handler.removeCallbacks(this.pollEligibility);
        this.handler.postDelayed(this.pollEligibility, ELIGIBILITY_POLL_MILLIS);
        WheelKeyLog.bound$default(WheelKeyLog.INSTANCE, 0L, CRASH_RESET_PAUSE_SECONDS, null);
        WheelKeyServiceKt.note("wheel key service connected");
    }

    @Override // android.app.Service
    public boolean onUnbind(Intent intent) {
        if (running == this) {
            running = null;
            lastObservedDoubleSiriEvent = null;
            WheelKeyServiceKt.note("wheel key service unbound");
        }
        clearLearning$default(this, false, CRASH_RESET_PAUSE_SECONDS, null);
        this.pluginConsumedPresses.clear();
        this.pluginLongPressNotified.clear();
        this.pluginLongPressSwallowRepeats.clear();
        this.keys.fpPatchEligibility(null);
        this.joystick.end();
        fpHaltJoystickTimers();
        this.handler.removeCallbacks(this.pollEligibility);
        this.handler.removeCallbacks(this.endTimedMode);
        fpPurgeDoubleSiri();
        return super.onUnbind(intent);
    }

    @Override // android.app.Service
    public void onDestroy() {
        if (running == this) {
            running = null;
            lastObservedDoubleSiriEvent = null;
            WheelKeyServiceKt.note("wheel key service destroyed");
        }
        clearLearning$default(this, false, CRASH_RESET_PAUSE_SECONDS, null);
        this.pluginConsumedPresses.clear();
        this.pluginLongPressNotified.clear();
        this.pluginLongPressSwallowRepeats.clear();
        this.keys.timeOut();
        this.joystick.end();
        fpPurgeDoubleSiri();
        this.handler.removeCallbacksAndMessages(null);
        super.onDestroy();
    }

    @Override // android.accessibilityservice.AccessibilityService
    public void onInterrupt() {
        settingsChanged();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // android.accessibilityservice.AccessibilityService
    protected boolean onKeyEvent(KeyEvent event) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(event, "event");
        lastObservedDoubleSiriEvent = null;
        boolean zFpProcessTok = fpProcessTok(event);
        if (event.getAction() == 0 && event.getRepeatCount() == 0) {
            fpCapturePress(event, zFpProcessTok);
        }
        return zFpProcessTok;
    }

    private final void fpCapturePress(KeyEvent keyEvent, boolean z) {
        Object obj;
        try {
            Result.Companion companion = Result.Companion;
            WheelKeyService wheelKeyService = this;
            boolean z2 = true;
            if (!WheelKeyLog.INSTANCE.fpWritesCopy(keyEvent.getKeyCode())) {
                try {
                    Result.Companion companion2 = Result.Companion;
                    obj = Result.constructor-impl(Boolean.valueOf(keyEvent.isPrintingKey()));
                } catch (Throwable th) {
                    Result.Companion companion3 = Result.Companion;
                    obj = Result.constructor-impl(ResultKt.createFailure(th));
                }
                if (Result.isFailure-impl(obj)) {
                    obj = true;
                }
                if (!((Boolean) obj).booleanValue()) {
                    z2 = false;
                }
            }
            boolean z3 = z2;
            String str = null;
            if (!z3) {
                if (this.navigationKeys.owns(keyEvent.getKeyCode(), keyEvent.getDeviceId(), keyEvent.getDownTime())) {
                    str = "navigation volume";
                } else if (!z && NavigationWheelKeyPolicy.Companion.volumeStep(keyEvent.getKeyCode()) != null) {
                    NavigationGate navigationGateFpNavGate = fpNavGate();
                    String closedBy = navigationGateFpNavGate.getClosedBy();
                    if (closedBy == null) {
                        closedBy = "stream " + navigationGateFpNavGate.getStream() + " did not take the change";
                    }
                    str = "navigation volume not used: " + closedBy;
                }
            }
            WheelKeyLog.INSTANCE.fpOpPress(keyEvent.getKeyCode(), keyEvent.getScanCode(), keyEvent.getDeviceId(), z, str, z3, (64 & 64) != 0 ? System.currentTimeMillis() : 0L);
            Result.constructor-impl(Unit.INSTANCE);
        } catch (Throwable th2) {
            Result.Companion companion4 = Result.Companion;
            Result.constructor-impl(ResultKt.createFailure(th2));
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:168:0x02a2  */
    private final boolean fpProcessTok(final KeyEvent keyEvent) throws NoWhenBranchMatchedException {
        WheelZoomSettings.Role roleFpOpRoleOf;
        boolean z;
        PhysicalWheelKey physicalWheelKey;
        PendingServiceSiriDoublePress pendingServiceSiriDoublePress;
        CarPlayBackgroundSession.Snapshot snapshot;
        CarPlayController controller;
        boolean z2 = false;
        if (keyEvent.getAction() != 0 && keyEvent.getAction() != CRASH_RESET_PAUSE_SECONDS) {
            return false;
        }
        boolean z3 = keyEvent.getAction() == 0 ? CRASH_RESET_PAUSE_SECONDS : false;
        PhysicalWheelKey physicalWheelKey2 = new PhysicalWheelKey(keyEvent.getDeviceId(), keyEvent.getKeyCode(), keyEvent.getScanCode());
        if (this.pluginConsumedPresses.contains(physicalWheelKey2)) {
            if (!z3) {
                this.pluginConsumedPresses.remove(physicalWheelKey2);
                this.pluginLongPressNotified.remove(physicalWheelKey2);
                this.pluginLongPressSwallowRepeats.remove(physicalWheelKey2);
            }
            return true;
        }
        if (this.pluginLongPressSwallowRepeats.contains(physicalWheelKey2)) {
            if (z3) {
                return true;
            }
            this.pluginLongPressSwallowRepeats.remove(physicalWheelKey2);
            this.pluginLongPressNotified.remove(physicalWheelKey2);
            return false;
        }
        if (!z3) {
            this.pluginLongPressNotified.remove(physicalWheelKey2);
        }
        if (this.keys.hasConsumedPress$common(physicalWheelKey2)) {
            fpSyncEligibility();
            boolean zInCall = WheelKeyServiceKt.inCall(this);
            if (zInCall) {
                clearLearning$default(this, false, CRASH_RESET_PAUSE_SECONDS, null);
            }
            WheelZoomKeys.onKey$default(this.keys, null, z3, keyEvent.getRepeatCount() == 0 ? CRASH_RESET_PAUSE_SECONDS : false, fpEligibleCourse() != null ? CRASH_RESET_PAUSE_SECONDS : false, zInCall, physicalWheelKey2, null, 64, null);
            fpRearmTimedProfile();
            return true;
        }
        if (this.navigationKeys.owns(keyEvent.getKeyCode(), keyEvent.getDeviceId(), keyEvent.getDownTime())) {
            return fpNavTok(keyEvent);
        }
        WheelKeyService wheelKeyService = this;
        boolean z4 = z3;
        if (CarPlayCallKeys.onKey$default(CarPlayCallKeys.INSTANCE, wheelKeyService, keyEvent.getKeyCode(), z4, (CarPlayController) null, 8, (Object) null)) {
            return true;
        }
        if (z4 && this.learning == null && !WheelKeyServiceKt.inCall(wheelKeyService)) {
            boolean z5 = (keyEvent.getFlags() & 128) != 0 ? CRASH_RESET_PAUSE_SECONDS : false;
            if (keyEvent.getRepeatCount() == 0) {
                if (PluginRegistry.INSTANCE.dispatchWheelKey(keyEvent.getKeyCode(), false)) {
                    this.pluginConsumedPresses.add(physicalWheelKey2);
                    return true;
                }
            } else if (z5 && this.pluginLongPressNotified.add(physicalWheelKey2) && PluginRegistry.INSTANCE.dispatchWheelKey(keyEvent.getKeyCode(), true)) {
                this.pluginLongPressSwallowRepeats.add(physicalWheelKey2);
                return true;
            }
        }
        final WheelKey wheelKeyOf = WheelKey.INSTANCE.of(keyEvent);
        if (CarAudioSettings.INSTANCE.callControls(wheelKeyService) && CarPlayMediaButton.INSTANCE.opensSiriWhileCarPlay(keyEvent.getKeyCode()) && ((!WheelZoomSettings.INSTANCE.siriDoublePress(wheelKeyService) || !WheelZoomSettings.INSTANCE.isSiriKey(wheelKeyService, wheelKeyOf)) && this.session.invoke() != null)) {
            if (!z4) {
                if ((!WheelZoomSettings.INSTANCE.siriLongPressOnly(wheelKeyService) || !CarPlayMediaButton.INSTANCE.isShortVoiceKey(keyEvent.getKeyCode())) && VoiceKeyPair.INSTANCE.getShared().fpAllowAutoStreamTok(keyEvent.getEventTime()) && (snapshot = CarPlayBackgroundSession.INSTANCE.snapshot()) != null && (controller = snapshot.getController()) != null && controller.requestSiri() == CRASH_RESET_PAUSE_SECONDS) {
                    z2 = CRASH_RESET_PAUSE_SECONDS;
                }
                WheelKeyServiceKt.note("CarPlay voice key " + keyEvent.getKeyCode() + ": Siri sent=" + z2);
            }
            return true;
        }
        fpSyncEligibility();
        final boolean zInCall2 = WheelKeyServiceKt.inCall(wheelKeyService);
        if (zInCall2) {
            clearLearning$default(this, false, CRASH_RESET_PAUSE_SECONDS, null);
        }
        boolean zEnabled = WheelZoomSettings.INSTANCE.enabled(wheelKeyService);
        if (WheelZoomSettings.INSTANCE.isSiriKey(wheelKeyService, wheelKeyOf)) {
            roleFpOpRoleOf = WheelZoomSettings.Role.SIRI;
        } else if (WheelZoomSettings.INSTANCE.isMediaPlayPauseKey(wheelKeyService, wheelKeyOf)) {
            roleFpOpRoleOf = WheelZoomSettings.Role.MEDIA_PLAY_PAUSE;
        } else {
            roleFpOpRoleOf = WheelZoomSettings.INSTANCE.fpOpAnyEnabled(wheelKeyService) ? WheelZoomSettings.INSTANCE.fpOpRoleOf(wheelKeyService, wheelKeyOf) : null;
        }
        Object objInvoke = this.session.invoke();
        if (roleFpOpRoleOf == WheelZoomSettings.Role.SIRI && WheelZoomSettings.INSTANCE.siriDoublePress(wheelKeyService) && objInvoke == null) {
            fpPurgeDoubleSiri();
        }
        if (roleFpOpRoleOf == WheelZoomSettings.Role.SIRI && WheelZoomSettings.INSTANCE.siriDoublePress(wheelKeyService) && this.learning == null && objInvoke != null) {
            lastObservedDoubleSiriEvent = WheelKeyEventFingerprint.INSTANCE.of(keyEvent);
            if (z4 && keyEvent.getRepeatCount() == 0) {
                PendingServiceSiriDoublePress pendingServiceSiriDoublePress2 = this.pendingDoubleSiri;
                if (Intrinsics.areEqual(pendingServiceSiriDoublePress2 != null ? pendingServiceSiriDoublePress2.getPhysicalKey() : null, physicalWheelKey2)) {
                    this.pendingDoubleSiri = null;
                }
            }
            int iSiriDoublePressIntervalMillis = WheelZoomSettings.INSTANCE.siriDoublePressIntervalMillis(wheelKeyService);
            WheelSiriKey.DoublePressAction doublePressActionOnDoublePress = (z4 && keyEvent.getRepeatCount() == 0) ? this.siriKey.onDoublePress(keyEvent.getEventTime(), iSiriDoublePressIntervalMillis) : null;
            if (doublePressActionOnDoublePress == WheelSiriKey.DoublePressAction.FIRST) {
                this.doubleSiriFirstPressWasInCall = zInCall2;
            }
            boolean z6 = doublePressActionOnDoublePress == WheelSiriKey.DoublePressAction.CONFIRMED;
            boolean z7 = z6 && !this.doubleSiriFirstPressWasInCall;
            if (z6) {
                this.doubleSiriFirstPressWasInCall = false;
            }
            if (z7) {
                PendingServiceSiriDoublePress pendingServiceSiriDoublePress3 = new PendingServiceSiriDoublePress(physicalWheelKey2, wheelKeyOf, objInvoke, keyEvent.getEventTime(), iSiriDoublePressIntervalMillis, WheelZoomSettings.INSTANCE.siriTriggerDelayMillis(wheelKeyService));
                physicalWheelKey = physicalWheelKey2;
                this.pendingDoubleSiri = pendingServiceSiriDoublePress3;
            } else {
                physicalWheelKey = physicalWheelKey2;
            }
            PendingServiceSiriDoublePress pendingServiceSiriDoublePress4 = this.pendingDoubleSiri;
            if (pendingServiceSiriDoublePress4 == null || z4 || !Intrinsics.areEqual(pendingServiceSiriDoublePress4.getPhysicalKey(), physicalWheelKey)) {
                pendingServiceSiriDoublePress4 = null;
            }
            if (pendingServiceSiriDoublePress4 != null) {
                long eventTime = keyEvent.getEventTime() - pendingServiceSiriDoublePress4.getConfirmedAtMillis();
                if (0 > eventTime || eventTime >= 1501) {
                    pendingServiceSiriDoublePress = null;
                } else {
                    pendingServiceSiriDoublePress = pendingServiceSiriDoublePress4;
                }
            } else {
                pendingServiceSiriDoublePress = null;
            }
            if (pendingServiceSiriDoublePress4 != null) {
                this.pendingDoubleSiri = null;
            }
            if (pendingServiceSiriDoublePress == null) {
                return false;
            }
            this.delayedDoubleSiri = pendingServiceSiriDoublePress;
            this.handler.removeCallbacks(this.requestDelayedSiri);
            this.handler.postDelayed(this.requestDelayedSiri, pendingServiceSiriDoublePress.getTriggerDelayMillis());
            return false;
        }
        CarPlayBackgroundSession.Snapshot snapshot2 = CarPlayBackgroundSession.INSTANCE.snapshot();
        CarPlayController controller2 = snapshot2 != null ? snapshot2.getController() : null;
        final WheelZoomSettings.Role role = roleFpOpRoleOf;
        WheelZoomKeys.Action actionOnKey = this.keys.onKey(zEnabled ? roleFpOpRoleOf : null, z4, keyEvent.getRepeatCount() == 0, fpEligibleCourse() != null, zInCall2, physicalWheelKey2, new Function0() { // from class: com.shilapi.xcertplay.WheelKeyService$$ExternalSyntheticLambda3
            public final Object invoke() {
                return WheelKeyService.handleKey$lambda$18(this.f$0, role, zInCall2, keyEvent, wheelKeyOf);
            }
        });
        switch (WhenMappings.$EnumSwitchMapping$0[actionOnKey.ordinal()]) {
            case CRASH_RESET_PAUSE_SECONDS /* 1 */:
                return fpNavTok(keyEvent);
            case 2:
                z = true;
                fpRearmTimedProfile();
                return z;
            case 3:
                z = true;
                fpOpAnnounce(true);
                fpRearmTimedProfile();
                return z;
            case 4:
                fpOpAnnounce(false);
                z = true;
                fpRearmTimedProfile();
                return z;
            case 5:
            case 6:
                if (controller2 != null) {
                    controller2.zoomDashboardMap(actionOnKey == WheelZoomKeys.Action.ZOOM_IN);
                }
                z = true;
                fpRearmTimedProfile();
                return z;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final WheelZoomKeys.Action handleKey$lambda$18(WheelKeyService wheelKeyService, WheelZoomSettings.Role role, boolean z, KeyEvent keyEvent, WheelKey wheelKey) {
        WheelZoomKeys.Action action;
        WheelZoomSettings.Role role2 = wheelKeyService.learning;
        if (role2 != null) {
            if (role2 == WheelZoomSettings.Role.MEDIA_PLAY_PAUSE && CarPlayRemoteKeys.INSTANCE.isProtectedNavigationKey(keyEvent.getKeyCode())) {
                WheelKeyServiceKt.note("Wheel media key not assigned: navigation key " + keyEvent.getKeyCode() + " is reserved");
                Toast.makeText(wheelKeyService, R.string.wheel_media_navigation_reserved, 0).show();
                action = WheelZoomKeys.Action.CONSUME;
            } else {
                Function2<? super WheelZoomSettings.Role, ? super WheelKey, Unit> function2 = wheelKeyService.learnt;
                Function1<? super WheelZoomSettings.Role, Unit> function1 = wheelKeyService.learningRefused;
                wheelKeyService.fpPurgeLearning(false);
                WheelKeyService wheelKeyService2 = wheelKeyService;
                WheelZoomSettings.Role roleConflict = WheelZoomSettings.INSTANCE.conflict(wheelKeyService2, role2, wheelKey);
                if (roleConflict != null) {
                    WheelKeyServiceKt.note(role2 + " key " + wheelKey + " refused: it is the " + roleConflict + " key");
                    if (function1 != null) {
                        function1.invoke(roleConflict);
                    }
                } else {
                    WheelZoomSettings.INSTANCE.assign(wheelKeyService2, role2, wheelKey);
                    WheelKeyServiceKt.note(role2 + " key is now " + wheelKey);
                    if (function2 != null) {
                        function2.invoke(role2, wheelKey);
                    }
                }
                action = WheelZoomKeys.Action.CONSUME;
            }
            if (action != null) {
                return action;
            }
        }
        WheelZoomKeys.Action actionFpOpMediaPress = wheelKeyService.fpOpMediaPress(role, z);
        if (actionFpOpMediaPress != null) {
            return actionFpOpMediaPress;
        }
        WheelZoomKeys.Action actionFpOpSiriPress = wheelKeyService.fpOpSiriPress(role, z, keyEvent.getEventTime());
        return actionFpOpSiriPress == null ? wheelKeyService.fpOpJoystickPress(role, z) : actionFpOpSiriPress;
    }

    private final boolean fpNavTok(KeyEvent keyEvent) {
        return this.navigationKeys.onKey(keyEvent.getAction(), keyEvent.getKeyCode(), keyEvent.getDeviceId(), keyEvent.getDownTime(), keyEvent.getRepeatCount(), fpNavStream() != null, new Function1() { // from class: com.shilapi.xcertplay.WheelKeyService$$ExternalSyntheticLambda0
            public final Object invoke(Object obj) {
                return Boolean.valueOf(this.f$0.fpAdjustNav(((Integer) obj).intValue()));
            }
        });
    }

    private final Integer fpNavStream() {
        return fpNavGate().getStream();
    }

    /* JADX INFO: compiled from: WheelKeyService.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\b\b\u0002\u0018\u00002\u00020\u0001B\u001d\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\n\u0010\u000b¨\u0006\r"}, d2 = {"Lcom/shilapi/xcertplay/WheelKeyService$NavigationGate;", "", "closedBy", "", "stream", "", "<init>", "(Ljava/lang/String;Ljava/lang/Integer;)V", "getClosedBy", "()Ljava/lang/String;", "getStream", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "common"}, k = WheelKeyService.CRASH_RESET_PAUSE_SECONDS, mv = {2, 2, 0}, xi = 48)
    private static final class NavigationGate {
        private final String closedBy;
        private final Integer stream;

        public NavigationGate(String str, Integer num) {
            this.closedBy = str;
            this.stream = num;
        }

        public /* synthetic */ NavigationGate(String str, Integer num, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, (i & 2) != 0 ? null : num);
        }

        /* JADX INFO: renamed from: fpFetchClosedBy, reason: from getter */
        public final String getClosedBy() {
            return this.closedBy;
        }

        public final Integer getStream() {
            return this.stream;
        }
    }

    private final NavigationGate fpNavGate() {
        WheelKeyService wheelKeyService = this;
        int i = 2;
        Integer num = null;
        if (!NavigationWheelSettings.INSTANCE.enabled(wheelKeyService)) {
            return new NavigationGate("its setting is off", num, i, num);
        }
        if (running != this) {
            return new NavigationGate("the service is not bound", num, i, num);
        }
        if (WheelKeyServiceKt.inCall(wheelKeyService)) {
            return new NavigationGate("a call is active", num, i, num);
        }
        if (this.session.invoke() == null) {
            return new NavigationGate("no CarPlay session", num, i, num);
        }
        NavigationPlaybackSnapshot navigationPlaybackSnapshot = (NavigationPlaybackSnapshot) this.navigationPlayback.invoke();
        if (!navigationPlaybackSnapshot.getActive()) {
            return new NavigationGate("no guidance is speaking", num, i, num);
        }
        if (navigationPlaybackSnapshot.getPriorityVoiceActive()) {
            return new NavigationGate("Siri or a call is speaking", num, i, num);
        }
        Integer legacyStreamType = navigationPlaybackSnapshot.getLegacyStreamType();
        if (legacyStreamType != null) {
            int iIntValue = legacyStreamType.intValue();
            if (CRASH_RESET_PAUSE_SECONDS > iIntValue || iIntValue >= 21 || iIntValue == 3) {
                legacyStreamType = null;
            }
            if (legacyStreamType != null) {
                legacyStreamType.intValue();
                return new NavigationGate(null, legacyStreamType);
            }
        }
        Object legacyStreamType2 = navigationPlaybackSnapshot.getLegacyStreamType();
        if (legacyStreamType2 == null) {
            legacyStreamType2 = "automatic";
        }
        return new NavigationGate("navigation audio stream " + legacyStreamType2 + " has no volume of its own", num, i, num);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean fpAdjustNav(int i) {
        Integer numFpNavStream = fpNavStream();
        if (numFpNavStream != null) {
            int iIntValue = numFpNavStream.intValue();
            Object systemService = getSystemService("audio");
            final AudioManager audioManager = systemService instanceof AudioManager ? (AudioManager) systemService : null;
            if (audioManager == null) {
                return false;
            }
            try {
                Integer numNavigationWheelTarget = NavigationWheelKeyPolicyKt.navigationWheelTarget(audioManager.getStreamVolume(iIntValue), NavigationWheelKeyPolicyKt.navigationWheelMinimum(iIntValue, Build.VERSION.SDK_INT, new Function1() { // from class: com.shilapi.xcertplay.WheelKeyService$$ExternalSyntheticLambda4
                    public final Object invoke(Object obj) {
                        return Integer.valueOf(WheelKeyService.adjustNavigation$lambda$21(audioManager, ((Integer) obj).intValue()));
                    }
                }), audioManager.getStreamMaxVolume(iIntValue), i);
                if (numNavigationWheelTarget != null) {
                    int iIntValue2 = numNavigationWheelTarget.intValue();
                    Integer numFpNavStream2 = fpNavStream();
                    if (numFpNavStream2 != null && numFpNavStream2.intValue() == iIntValue) {
                        audioManager.setStreamVolume(iIntValue, iIntValue2, CRASH_RESET_PAUSE_SECONDS);
                        if (audioManager.getStreamVolume(iIntValue) == iIntValue2) {
                            return true;
                        }
                    }
                    return false;
                }
                return false;
            } catch (Exception e) {
                DiagnosticLog.w(TAG, "navigation volume unavailable for stream " + iIntValue, e);
                WheelKeyLog.note$default(WheelKeyLog.INSTANCE, "navigation volume unavailable for stream " + iIntValue + ": " + e.getClass().getSimpleName(), 0L, 2, null);
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int adjustNavigation$lambda$21(AudioManager audioManager, int i) {
        if (Build.VERSION.SDK_INT >= 28) {
            return audioManager.getStreamMinVolume(i);
        }
        return 0;
    }

    private final Object fpEligibleCourse() {
        if (WheelZoomSettings.INSTANCE.enabled(this)) {
            return this.mapRoute.invoke();
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void fpSyncEligibility() {
        WheelKeyService wheelKeyService = this;
        boolean zJoystick = WheelZoomSettings.INSTANCE.joystick(wheelKeyService);
        if (!WheelZoomSettings.INSTANCE.fpOpAnyEnabled(wheelKeyService)) {
            clearLearning$default(this, false, CRASH_RESET_PAUSE_SECONDS, null);
        }
        if (this.keys.fpPatchEligibility(fpEligibleCourse())) {
            this.handler.removeCallbacks(this.endTimedMode);
        }
        if (this.joystick.fpPatchSess(this.session.invoke()) || (!zJoystick && this.joystick.end())) {
            fpHaltJoystickTimers();
        }
    }

    private final WheelZoomKeys.Action fpOpSiriPress(WheelZoomSettings.Role role, boolean z, long j) {
        if (role != WheelZoomSettings.Role.SIRI || z || this.session.invoke() == null) {
            return null;
        }
        if (this.siriKey.opens(j)) {
            WheelKeyServiceKt.note("Siri key sent=" + this.requestSiri.invoke());
        }
        return WheelZoomKeys.Action.CONSUME;
    }

    private final WheelZoomKeys.Action fpOpMediaPress(WheelZoomSettings.Role role, boolean z) {
        if (role != WheelZoomSettings.Role.MEDIA_PLAY_PAUSE || z || this.session.invoke() == null) {
            return null;
        }
        WheelKeyServiceKt.note("Remapped wheel media play/pause sent=" + this.sendMedia.invoke(3));
        return WheelZoomKeys.Action.CONSUME;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final WheelZoomKeys.Action fpOpJoystickPress(WheelZoomSettings.Role role, boolean z) throws NoWhenBranchMatchedException {
        WheelKeyService wheelKeyService = this;
        if (!WheelZoomSettings.INSTANCE.joystick(wheelKeyService)) {
            return null;
        }
        WheelJoystick.Action actionOnKey = this.joystick.onKey(role, this.session.invoke() != null ? CRASH_RESET_PAUSE_SECONDS : false, z);
        int i = WhenMappings.$EnumSwitchMapping$1[actionOnKey.ordinal()];
        if (i == CRASH_RESET_PAUSE_SECONDS) {
            return null;
        }
        if (i == 2) {
            if (this.keys.timeOut()) {
                this.handler.removeCallbacks(this.endTimedMode);
            }
            fpOpAnnounceJoystick(true);
            fpOpArmJoystickTimers();
        } else if (i == 3) {
            fpOpJoystickEnded();
        } else {
            this.knob.invoke(fpKnobPhase(actionOnKey));
            if (WheelZoomSettings.INSTANCE.joystickAutoOff(wheelKeyService)) {
                fpOpArmJoystickIdle();
            }
        }
        return WheelZoomKeys.Action.CONSUME;
    }

    private final AirPlayKnobState fpKnobPhase(WheelJoystick.Action action) {
        int i = WhenMappings.$EnumSwitchMapping$1[action.ordinal()];
        if (i == 4) {
            return new AirPlayKnobState(false, false, false, 0, 0, -1, 31, (DefaultConstructorMarker) null);
        }
        if (i == 5) {
            return new AirPlayKnobState(false, false, false, 0, 0, CRASH_RESET_PAUSE_SECONDS, 31, (DefaultConstructorMarker) null);
        }
        if (i == 6) {
            return new AirPlayKnobState(true, false, false, 0, 0, 0, 62, (DefaultConstructorMarker) null);
        }
        return new AirPlayKnobState(false, false, true, 0, 0, 0, 59, (DefaultConstructorMarker) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void fpOpJoystickEnded() {
        fpHaltJoystickTimers();
        fpOpAnnounceJoystick(false);
    }

    private final void fpOpArmJoystickTimers() {
        fpHaltJoystickTimers();
        if (this.joystick.getOn() && WheelZoomSettings.INSTANCE.joystickAutoOff(this)) {
            fpOpArmJoystickIdle();
            this.routeSeen = ((Boolean) this.routeActive.invoke()).booleanValue();
            this.handler.postDelayed(this.watchRoute, ROUTE_CHECK_MILLIS);
        }
    }

    private final void fpOpArmJoystickIdle() {
        this.handler.removeCallbacks(this.joystickIdle);
        this.handler.postDelayed(this.joystickIdle, WheelZoomSettings.JOYSTICK_IDLE_MILLIS);
    }

    private final void fpHaltJoystickTimers() {
        this.handler.removeCallbacks(this.joystickIdle);
        this.handler.removeCallbacks(this.watchRoute);
    }

    private final void fpOpAnnounceJoystick(final boolean z) {
        WheelKeyServiceKt.note("joystick ".concat(z ? "on" : "off"));
        final String string = getString(z ? R.string.wheel_joystick_on : R.string.wheel_joystick_off);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        this.handler.post(new Runnable() { // from class: com.shilapi.xcertplay.WheelKeyService$$ExternalSyntheticLambda2
            @Override // java.lang.Runnable
            public final void run() {
                WheelKeyService.announceJoystick$lambda$22(z, this, string);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void announceJoystick$lambda$22(boolean z, WheelKeyService wheelKeyService, String str) {
        if (z) {
            Toast.makeText(wheelKeyService, str + "\n" + wheelKeyService.getString(R.string.wheel_joystick_hint), CRASH_RESET_PAUSE_SECONDS).show();
            return;
        }
        Toast.makeText(wheelKeyService, str, 0).show();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ void clearLearning$default(WheelKeyService wheelKeyService, boolean z, int i, Object obj) {
        if ((i & CRASH_RESET_PAUSE_SECONDS) != 0) {
            z = CRASH_RESET_PAUSE_SECONDS;
        }
        wheelKeyService.fpPurgeLearning(z);
    }

    private final void fpPurgeLearning(boolean z) {
        Function0<Unit> function0 = this.learningCancelled;
        if (this.learning == null || !z) {
            function0 = null;
        }
        this.learning = null;
        this.learnt = null;
        this.learningCancelled = null;
        this.learningRefused = null;
        this.handler.removeCallbacks(this.endLearning);
        if (function0 != null) {
            function0.invoke();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void settingsChanged() {
        clearLearning$default(this, false, CRASH_RESET_PAUSE_SECONDS, null);
        this.pluginConsumedPresses.clear();
        this.pluginLongPressNotified.clear();
        this.pluginLongPressSwallowRepeats.clear();
        this.keys.timeOut();
        this.handler.removeCallbacks(this.endTimedMode);
        fpPurgeDoubleSiri();
        fpSyncEligibility();
        fpOpArmJoystickTimers();
    }

    private final void fpPurgeDoubleSiri() {
        this.handler.removeCallbacks(this.requestDelayedSiri);
        this.pendingDoubleSiri = null;
        this.delayedDoubleSiri = null;
        this.doubleSiriFirstPressWasInCall = false;
        this.siriKey.reset();
    }

    private final void fpRearmTimedProfile() {
        this.handler.removeCallbacks(this.endTimedMode);
        if (this.keys.getZoomMode() && WheelZoomSettings.INSTANCE.behaviour(this) == WheelZoomSettings.Behaviour.TIMED) {
            this.handler.postDelayed(this.endTimedMode, WheelZoomSettings.TIMED_MODE_MILLIS);
        }
    }

    private final void fpOpAnnounce(final boolean z) {
        WheelKeyServiceKt.note("zoom mode ".concat(z ? "on" : "off"));
        this.handler.post(new Runnable() { // from class: com.shilapi.xcertplay.WheelKeyService$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                WheelKeyService.announce$lambda$24(this.f$0, z);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void announce$lambda$24(WheelKeyService wheelKeyService, boolean z) {
        Toast.makeText(wheelKeyService, z ? R.string.wheel_zoom_mode_on : R.string.wheel_zoom_mode_off, 0).show();
    }

    /* JADX INFO: compiled from: WheelKeyService.kt */
    @Metadata(d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0016\u001a\u00020\u0017J\u0015\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0019\u001a\u00020\u001aH\u0000¢\u0006\u0002\b\u001bJN\u0010\u001c\u001a\u00020\u00172\u0006\u0010\u001d\u001a\u00020\u001e2\u000e\b\u0002\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020!0 2\u0014\b\u0002\u0010\"\u001a\u000e\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020!0#2\u0018\u0010$\u001a\u0014\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020&\u0012\u0004\u0012\u00020!0%J\u0006\u0010'\u001a\u00020!J\u0006\u0010(\u001a\u00020\u0017J\u0006\u0010)\u001a\u00020!J\u000e\u0010*\u001a\u00020\u00172\u0006\u0010+\u001a\u00020,J\u0018\u0010-\u001a\u00020.2\u0006\u0010+\u001a\u00020,2\b\b\u0002\u0010/\u001a\u00020\u0017J(\u00102\u001a\u0004\u0018\u00010\u00052\u0006\u00103\u001a\u00020\u00052\u0014\u00104\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00050#H\u0002J;\u00105\u001a\u00020\u00172\u0006\u0010+\u001a\u00020,2\u0014\u00104\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00050#2\u000e\b\u0002\u00106\u001a\b\u0012\u0004\u0012\u00020\u00170 H\u0000¢\u0006\u0002\b7J4\u00108\u001a\u00020\u00172\u0006\u0010+\u001a\u00020,2\u0014\u00104\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00050#2\f\u00106\u001a\b\u0012\u0004\u0012\u00020\u00170 H\u0002J\u0015\u00109\u001a\u00020\u00172\u0006\u0010+\u001a\u00020,H\u0000¢\u0006\u0002\b:J\u0015\u0010;\u001a\u00020\u00172\u0006\u0010+\u001a\u00020,H\u0000¢\u0006\u0002\b<J\u000e\u0010=\u001a\u00020!2\u0006\u0010+\u001a\u00020,Ja\u0010>\u001a\u00020!2\f\u00109\u001a\b\u0012\u0004\u0012\u00020\u00170 2\f\u0010?\u001a\b\u0012\u0004\u0012\u00020.0 2\u0012\u0010@\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020!0#2\b\b\u0002\u0010A\u001a\u00020\u00072\u0018\u0010B\u001a\u0014\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020.\u0012\u0004\u0012\u00020!0%H\u0000¢\u0006\u0002\bCJ \u0010D\u001a\u00020!2\u0006\u0010+\u001a\u00020,2\u0006\u0010E\u001a\u00020\u00072\u0006\u0010F\u001a\u00020.H\u0002J\u000e\u0010G\u001a\u00020\u00052\u0006\u0010+\u001a\u00020,J/\u0010H\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0012\u0004\u0012\u00020\u0005\u0018\u00010I2\b\u0010J\u001a\u0004\u0018\u00010\u00052\u0006\u0010K\u001a\u00020\u0005H\u0000¢\u0006\u0002\bLJ\u0010\u0010M\u001a\u00020N2\u0006\u0010+\u001a\u00020,H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\tX\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00100\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u00101\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000¨\u0006O"}, d2 = {"Lcom/shilapi/xcertplay/WheelKeyService$Companion;", "", "<init>", "()V", "TAG", "", "ZOOM_NOTE_SOURCE", "", "ELIGIBILITY_POLL_MILLIS", "", "ROUTE_CHECK_MILLIS", "LEARNING_TIMEOUT_MILLIS", "RESTORE_GRACE_MILLIS", "RESTORE_RETRY_MILLIS", "RESTORE_ATTEMPTS", "RESTORE_PREFS", "running", "Lcom/shilapi/xcertplay/WheelKeyService;", "lastObservedDoubleSiriEvent", "Lcom/shilapi/xcertplay/WheelKeyEventFingerprint;", "restoring", "Ljava/util/concurrent/atomic/AtomicBoolean;", "connected", "", "observedDoubleSiri", "event", "Landroid/view/KeyEvent;", "observedDoubleSiri$common", "learn", "role", "Lcom/shilapi/xcertplay/WheelZoomSettings$Role;", "cancelled", "Lkotlin/Function0;", "", "refused", "Lkotlin/Function1;", "done", "Lkotlin/Function2;", "Lcom/shilapi/xcertplay/WheelKey;", "cancelLearning", "isLearning", "settingsChanged", "enabledInSettings", "context", "Landroid/content/Context;", "enableOverAdb", "Lcom/shilapi/xcertplay/adb/LocalAdb$Access;", "mayAsk", "GRANT_EXIT", "CRASH_RESET_PAUSE_SECONDS", "checkedShell", "command", "shell", "applyServiceSettings", "shouldContinue", "applyServiceSettings$common", "applyServiceSettingsLocked", "needsRestore", "needsRestore$common", "wanted", "wanted$common", "restoreIfNeeded", "restoreWithRetries", "restore", "sleep", "attempts", "onAttempt", "restoreWithRetries$common", "recordRestore", "attempt", "access", "report", "allowedServices", "Lkotlin/Pair;", "current", "ours", "allowedServices$common", "component", "Landroid/content/ComponentName;", "common"}, k = WheelKeyService.CRASH_RESET_PAUSE_SECONDS, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final boolean applyServiceSettings$lambda$6() {
            return true;
        }

        private Companion() {
        }

        public final boolean connected() {
            return WheelKeyService.running != null;
        }

        public final boolean observedDoubleSiri$common(KeyEvent event) {
            Intrinsics.checkNotNullParameter(event, "event");
            return WheelKeyService.running != null && Intrinsics.areEqual(WheelKeyService.lastObservedDoubleSiriEvent, WheelKeyEventFingerprint.INSTANCE.of(event));
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ boolean learn$default(Companion companion, WheelZoomSettings.Role role, Function0 function0, Function1 function1, Function2 function2, int i, Object obj) {
            if ((i & 2) != 0) {
                function0 = new Function0() { // from class: com.shilapi.xcertplay.WheelKeyService$Companion$$ExternalSyntheticLambda2
                    public final Object invoke() {
                        return Unit.INSTANCE;
                    }
                };
            }
            if ((i & 4) != 0) {
                function1 = new Function1() { // from class: com.shilapi.xcertplay.WheelKeyService$Companion$$ExternalSyntheticLambda3
                    public final Object invoke(Object obj2) {
                        return WheelKeyService.Companion.learn$lambda$1((WheelZoomSettings.Role) obj2);
                    }
                };
            }
            return companion.learn(role, function0, function1, function2);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit learn$lambda$1(WheelZoomSettings.Role role) {
            Intrinsics.checkNotNullParameter(role, "it");
            return Unit.INSTANCE;
        }

        public final boolean learn(WheelZoomSettings.Role role, Function0<Unit> cancelled, Function1<? super WheelZoomSettings.Role, Unit> refused, Function2<? super WheelZoomSettings.Role, ? super WheelKey, Unit> done) {
            Intrinsics.checkNotNullParameter(role, "role");
            Intrinsics.checkNotNullParameter(cancelled, "cancelled");
            Intrinsics.checkNotNullParameter(refused, "refused");
            Intrinsics.checkNotNullParameter(done, "done");
            WheelKeyService wheelKeyService = WheelKeyService.running;
            if (wheelKeyService == null || !WheelZoomSettings.INSTANCE.fpOpAnyEnabled(wheelKeyService)) {
                return false;
            }
            WheelKeyService.clearLearning$default(wheelKeyService, false, WheelKeyService.CRASH_RESET_PAUSE_SECONDS, null);
            wheelKeyService.learnt = done;
            wheelKeyService.learningCancelled = cancelled;
            wheelKeyService.learningRefused = refused;
            wheelKeyService.learning = role;
            wheelKeyService.handler.postDelayed(wheelKeyService.endLearning, 10000L);
            return true;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit cancelLearning$lambda$2(WheelKeyService wheelKeyService) {
            Intrinsics.checkNotNullParameter(wheelKeyService, "$this$onMain");
            WheelKeyService.clearLearning$default(wheelKeyService, false, WheelKeyService.CRASH_RESET_PAUSE_SECONDS, null);
            return Unit.INSTANCE;
        }

        public final void cancelLearning() {
            WheelKeyService wheelKeyService = WheelKeyService.running;
            if (wheelKeyService != null) {
                wheelKeyService.fpOpOnMain(new Function1() { // from class: com.shilapi.xcertplay.WheelKeyService$Companion$$ExternalSyntheticLambda4
                    public final Object invoke(Object obj) {
                        return WheelKeyService.Companion.cancelLearning$lambda$2((WheelKeyService) obj);
                    }
                });
            }
        }

        public final boolean isLearning() {
            WheelKeyService wheelKeyService = WheelKeyService.running;
            return (wheelKeyService != null ? wheelKeyService.learning : null) != null;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit settingsChanged$lambda$3(WheelKeyService wheelKeyService) {
            Intrinsics.checkNotNullParameter(wheelKeyService, "$this$onMain");
            wheelKeyService.settingsChanged();
            return Unit.INSTANCE;
        }

        public final void settingsChanged() {
            WheelKeyService wheelKeyService = WheelKeyService.running;
            if (wheelKeyService != null) {
                wheelKeyService.fpOpOnMain(new Function1() { // from class: com.shilapi.xcertplay.WheelKeyService$Companion$$ExternalSyntheticLambda0
                    public final Object invoke(Object obj) {
                        return WheelKeyService.Companion.settingsChanged$lambda$3((WheelKeyService) obj);
                    }
                });
            }
        }

        public final boolean enabledInSettings(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            String string = Settings.Secure.getString(context.getContentResolver(), "enabled_accessibility_services");
            if (string == null) {
                string = "";
            }
            return StringsKt.split$default(string, new char[]{':'}, false, 0, 6, (Object) null).contains(fpOpComponent(context).flattenToString());
        }

        public static /* synthetic */ LocalAdb.Access enableOverAdb$default(Companion companion, Context context, boolean z, int i, Object obj) {
            if ((i & 2) != 0) {
                z = true;
            }
            return companion.fpActivateOverDbg(context, z);
        }

        public final LocalAdb.Access fpActivateOverDbg(final Context context, final boolean z) {
            Intrinsics.checkNotNullParameter(context, "context");
            LocalAdb localAdb = (Closeable) new LocalAdb(AdbKeys.INSTANCE.load(context), (String) null, 0, 6, (DefaultConstructorMarker) null);
            try {
                LocalAdb localAdb2 = localAdb;
                LocalAdb.Access accessConnect = localAdb2.connect(z);
                if (accessConnect == LocalAdb.Access.READY) {
                    if (z || WheelKeyService.INSTANCE.needsRestore$common(context)) {
                        boolean zApplyServiceSettings$common = WheelKeyService.INSTANCE.applyServiceSettings$common(context, new WheelKeyService$Companion$enableOverAdb$1$allowed$1(localAdb2), new Function0() { // from class: com.shilapi.xcertplay.WheelKeyService$Companion$$ExternalSyntheticLambda6
                            public final Object invoke() {
                                return Boolean.valueOf(WheelKeyService.Companion.enableOverAdb$lambda$5$lambda$4(z, context));
                            }
                        });
                        if (zApplyServiceSettings$common && z) {
                            NavigationWheelSettings.INSTANCE.recordAuthorization$common(context);
                        }
                        if (zApplyServiceSettings$common) {
                            WheelKeyServiceKt.note("wheel key service allowed over adb");
                        }
                        if (!zApplyServiceSettings$common) {
                            accessConnect = LocalAdb.Access.UNREACHABLE;
                        }
                    } else if (!WheelKeyService.INSTANCE.connected()) {
                        accessConnect = LocalAdb.Access.UNREACHABLE;
                    }
                }
                CloseableKt.closeFinally(localAdb, (Throwable) null);
                return accessConnect;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    CloseableKt.closeFinally(localAdb, th);
                    throw th2;
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final boolean enableOverAdb$lambda$5$lambda$4(boolean z, Context context) {
            return z || WheelKeyService.INSTANCE.wanted$common(context);
        }

        private final String fpCheckedHost(String str, Function1<? super String, String> function1) {
            String string;
            List listLines;
            String str2 = (String) function1.invoke("( " + str + " ); result=$?; printf '\\nDIPLAY_WHEEL_EXIT:%s\\n' \"$result\"");
            if (str2 == null || (string = StringsKt.trimEnd(str2).toString()) == null || (listLines = StringsKt.lines(string)) == null || !Intrinsics.areEqual(CollectionsKt.lastOrNull(listLines), "DIPLAY_WHEEL_EXIT:0")) {
                return null;
            }
            return StringsKt.trim(CollectionsKt.joinToString$default(CollectionsKt.dropLast(listLines, WheelKeyService.CRASH_RESET_PAUSE_SECONDS), "\n", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null)).toString();
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ boolean applyServiceSettings$common$default(Companion companion, Context context, Function1 function1, Function0 function0, int i, Object obj) {
            if ((i & 4) != 0) {
                function0 = new Function0() { // from class: com.shilapi.xcertplay.WheelKeyService$Companion$$ExternalSyntheticLambda5
                    public final Object invoke() {
                        return Boolean.valueOf(WheelKeyService.Companion.applyServiceSettings$lambda$6());
                    }
                };
            }
            return companion.applyServiceSettings$common(context, function1, function0);
        }

        public final boolean applyServiceSettings$common(Context context, Function1<? super String, String> shell, Function0<Boolean> shouldContinue) {
            boolean zFpCommitSvcPrefsLocked;
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(shell, "shell");
            Intrinsics.checkNotNullParameter(shouldContinue, "shouldContinue");
            synchronized (UsbPermissionSetup.INSTANCE.getAccessibilityLock$common()) {
                zFpCommitSvcPrefsLocked = WheelKeyService.INSTANCE.fpCommitSvcPrefsLocked(context, shell, shouldContinue);
            }
            return zFpCommitSvcPrefsLocked;
        }

        private final boolean fpCommitSvcPrefsLocked(Context context, Function1<? super String, String> function1, Function0<Boolean> function0) {
            String strFpCheckedHost;
            if (!((Boolean) function0.invoke()).booleanValue() || (strFpCheckedHost = fpCheckedHost("settings get secure enabled_accessibility_services", function1)) == null) {
                return false;
            }
            String strFlattenToString = fpOpComponent(context).flattenToString();
            Intrinsics.checkNotNullExpressionValue(strFlattenToString, "flattenToString(...)");
            Pair<String, String> pairAllowedServices$common = allowedServices$common(strFpCheckedHost, strFlattenToString);
            if (pairAllowedServices$common == null) {
                return false;
            }
            String str = (String) pairAllowedServices$common.getFirst();
            if (str != null) {
                if (!((Boolean) function0.invoke()).booleanValue()) {
                    return false;
                }
                if (!WheelKeyService.INSTANCE.connected()) {
                    if (WheelKeyService.INSTANCE.fpCheckedHost("settings put secure enabled_accessibility_services '" + str + "' && sleep 1", function1) == null) {
                        return false;
                    }
                }
            }
            for (String str2 : CollectionsKt.listOf(new String[]{"settings put secure enabled_accessibility_services '" + pairAllowedServices$common.getSecond() + "'", "settings put secure accessibility_enabled 1"})) {
                if (!((Boolean) function0.invoke()).booleanValue() || fpCheckedHost(str2, function1) == null) {
                    return false;
                }
            }
            return enabledInSettings(context) && Settings.Secure.getInt(context.getContentResolver(), "accessibility_enabled", 0) == WheelKeyService.CRASH_RESET_PAUSE_SECONDS;
        }

        public final boolean needsRestore$common(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            return !connected() && wanted$common(context);
        }

        public final boolean wanted$common(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            return WheelZoomSettings.INSTANCE.fpOpAnyEnabled(context) || CarAudioSettings.INSTANCE.callControls(context) || NavigationWheelSettings.INSTANCE.restoreAllowed$common(context) || CarAudioSettings.INSTANCE.phoneAudioRouteApps(context);
        }

        public final void restoreIfNeeded(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            final Context applicationContext = context.getApplicationContext();
            Intrinsics.checkNotNull(applicationContext);
            if (needsRestore$common(applicationContext) && WheelKeyService.restoring.compareAndSet(false, true)) {
                new Thread(new Runnable() { // from class: com.shilapi.xcertplay.WheelKeyService$Companion$$ExternalSyntheticLambda1
                    @Override // java.lang.Runnable
                    public final void run() {
                        WheelKeyService.Companion.restoreIfNeeded$lambda$12(applicationContext);
                    }
                }, "diplay-wheel-keys-restore").start();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void restoreIfNeeded$lambda$12(final Context context) {
            try {
                restoreWithRetries$common$default(WheelKeyService.INSTANCE, new Function0() { // from class: com.shilapi.xcertplay.WheelKeyService$Companion$$ExternalSyntheticLambda7
                    public final Object invoke() {
                        return Boolean.valueOf(WheelKeyService.Companion.restoreIfNeeded$lambda$12$lambda$9(context));
                    }
                }, new Function0() { // from class: com.shilapi.xcertplay.WheelKeyService$Companion$$ExternalSyntheticLambda8
                    public final Object invoke() {
                        return WheelKeyService.Companion.restoreIfNeeded$lambda$12$lambda$10(context);
                    }
                }, WheelKeyService$Companion$restoreIfNeeded$1$3.INSTANCE, 0, new Function2() { // from class: com.shilapi.xcertplay.WheelKeyService$Companion$$ExternalSyntheticLambda9
                    public final Object invoke(Object obj, Object obj2) {
                        return WheelKeyService.Companion.restoreIfNeeded$lambda$12$lambda$11(context, ((Integer) obj).intValue(), (LocalAdb.Access) obj2);
                    }
                }, 8, null);
            } catch (Exception e) {
                DiagnosticLog.w(WheelKeyService.TAG, "wheel key service restore failed", e);
                WheelKeyLog.note$default(WheelKeyLog.INSTANCE, "wheel key service restore failed: " + e.getClass().getSimpleName(), 0L, 2, null);
            } finally {
                WheelKeyService.restoring.set(false);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final boolean restoreIfNeeded$lambda$12$lambda$9(Context context) {
            Companion companion = WheelKeyService.INSTANCE;
            Intrinsics.checkNotNull(context);
            return companion.needsRestore$common(context);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final LocalAdb.Access restoreIfNeeded$lambda$12$lambda$10(Context context) {
            Companion companion = WheelKeyService.INSTANCE;
            Intrinsics.checkNotNull(context);
            return companion.fpActivateOverDbg(context, false);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit restoreIfNeeded$lambda$12$lambda$11(Context context, int i, LocalAdb.Access access) {
            Intrinsics.checkNotNullParameter(access, "access");
            DiagnosticLog.i(WheelKeyService.TAG, "wheel key service restore attempt=" + i + " adb=" + access + " bound=" + WheelKeyService.INSTANCE.connected());
            WheelKeyLog.note$default(WheelKeyLog.INSTANCE, "wheel key service restore attempt adb=" + access + " bound=" + WheelKeyService.INSTANCE.connected(), 0L, 2, null);
            Companion companion = WheelKeyService.INSTANCE;
            Intrinsics.checkNotNull(context);
            companion.fpCaptureRecover(context, i, access);
            return Unit.INSTANCE;
        }

        public static /* synthetic */ void restoreWithRetries$common$default(Companion companion, Function0 function0, Function0 function1, Function1 function2, int i, Function2 function3, int i2, Object obj) {
            if ((i2 & 8) != 0) {
                i = 6;
            }
            companion.restoreWithRetries$common(function0, function1, function2, i, function3);
        }

        public final void restoreWithRetries$common(Function0<Boolean> needsRestore, Function0<? extends LocalAdb.Access> restore, Function1<? super Long, Unit> sleep, int attempts, Function2<? super Integer, ? super LocalAdb.Access, Unit> onAttempt) {
            Intrinsics.checkNotNullParameter(needsRestore, "needsRestore");
            Intrinsics.checkNotNullParameter(restore, "restore");
            Intrinsics.checkNotNullParameter(sleep, "sleep");
            Intrinsics.checkNotNullParameter(onAttempt, "onAttempt");
            if (WheelKeyService.CRASH_RESET_PAUSE_SECONDS > attempts) {
                return;
            }
            int i = WheelKeyService.CRASH_RESET_PAUSE_SECONDS;
            while (true) {
                sleep.invoke(Long.valueOf(i == WheelKeyService.CRASH_RESET_PAUSE_SECONDS ? WheelKeyService.RESTORE_GRACE_MILLIS : 10000L));
                if (!((Boolean) needsRestore.invoke()).booleanValue()) {
                    return;
                }
                LocalAdb.Access access = (LocalAdb.Access) restore.invoke();
                onAttempt.invoke(Integer.valueOf(i), access);
                if (access == LocalAdb.Access.NOT_APPROVED || access == LocalAdb.Access.UNSUPPORTED || i == attempts) {
                    return;
                } else {
                    i += WheelKeyService.CRASH_RESET_PAUSE_SECONDS;
                }
            }
        }

        private final void fpCaptureRecover(Context context, int i, LocalAdb.Access access) {
            context.getSharedPreferences(WheelKeyService.RESTORE_PREFS, 0).edit().putLong("at", System.currentTimeMillis()).putInt("attempt", i).putString("adb", access.name()).apply();
        }

        public final String report(Context context) {
            String str;
            Intrinsics.checkNotNullParameter(context, "context");
            SharedPreferences sharedPreferences = context.getSharedPreferences(WheelKeyService.RESTORE_PREFS, 0);
            long j = sharedPreferences.getLong("at", 0L);
            if (j == 0) {
                str = "none";
            } else {
                str = "attempt=" + sharedPreferences.getInt("attempt", 0) + " adb=" + sharedPreferences.getString("adb", null) + " ageMs=" + (System.currentTimeMillis() - j);
            }
            return "Wheel key service: wanted=" + wanted$common(context) + " allowedInSettings=" + enabledInSettings(context) + " bound=" + connected() + " lastRestore=" + str + " siriDoublePress=" + WheelZoomSettings.INSTANCE.siriDoublePress(context) + " siriDoubleIntervalMs=" + WheelZoomSettings.INSTANCE.siriDoublePressIntervalMillis(context) + " siriTriggerDelayMs=" + WheelZoomSettings.INSTANCE.siriTriggerDelayMillis(context);
        }

        public final Pair<String, String> allowedServices$common(String current, String ours) {
            String string;
            Intrinsics.checkNotNullParameter(ours, "ours");
            if (current == null || (string = StringsKt.trim(current).toString()) == null) {
                return null;
            }
            Regex regex = new Regex("[A-Za-z0-9_.]+/[A-Za-z0-9_.$]+");
            if (!regex.matches(ours)) {
                return null;
            }
            if (string.length() == 0 || Intrinsics.areEqual(string, "null")) {
                string = null;
            }
            List listSplit$default = string != null ? StringsKt.split$default(string, new char[]{':'}, false, 0, 6, (Object) null) : null;
            if (listSplit$default == null) {
                listSplit$default = CollectionsKt.emptyList();
            }
            List list = listSplit$default;
            if (!(list instanceof Collection) || !list.isEmpty()) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    if (!regex.matches((String) it.next())) {
                        return null;
                    }
                }
            }
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                if (!Intrinsics.areEqual((String) obj, ours)) {
                    arrayList.add(obj);
                }
            }
            ArrayList arrayList2 = arrayList;
            return TuplesKt.to(listSplit$default.contains(ours) ? CollectionsKt.joinToString$default(arrayList2, ":", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null) : null, CollectionsKt.joinToString$default(CollectionsKt.plus(arrayList2, ours), ":", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null));
        }

        private final ComponentName fpOpComponent(Context context) {
            return new ComponentName(context, (Class<?>) WheelKeyService.class);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void fpOpOnMain(final Function1<? super WheelKeyService, Unit> function1) {
        if (Intrinsics.areEqual(Looper.myLooper(), Looper.getMainLooper())) {
            function1.invoke(this);
        } else {
            this.handler.post(new Runnable() { // from class: com.shilapi.xcertplay.WheelKeyService$$ExternalSyntheticLambda16
                @Override // java.lang.Runnable
                public final void run() {
                    function1.invoke(this);
                }
            });
        }
    }
}
