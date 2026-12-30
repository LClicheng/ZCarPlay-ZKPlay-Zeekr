package com.zcplay.ext.cardsp;

import android.app.Activity;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Color;
import android.graphics.Insets;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.os.Build;
import android.os.Handler;
import android.os.LocaleList;
import android.os.Looper;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import android.view.WindowInsets;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.SeekBar;
import android.widget.TextView;
import com.zcplay.plugin.sdk.PluginRuntimeHost;
import java.lang.ref.WeakReference;
import java.lang.reflect.InvocationTargetException;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.math.MathKt;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: CarDspConsoleActivityDelegate.kt */
@Metadata(d1 = {"\u0000¹\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001b\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0007\n\u0002\b\u0007*\u0001d\b\u0000\u0018\u0000 \u008e\u00012\u00020\u0001:\u0004\u008d\u0001\u008e\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010f\u001a\u00020\u00172\u0006\u0010g\u001a\u00020\u0017H\u0002J\u0006\u0010h\u001a\u00020iJ \u0010j\u001a\u00020\b2\u0006\u0010k\u001a\u00020\u00172\u0006\u0010l\u001a\u00020\u00172\u0006\u0010m\u001a\u00020\u000eH\u0002J\u0006\u0010n\u001a\u00020\bJ\u0006\u0010o\u001a\u00020\bJ\u0006\u0010p\u001a\u00020\bJ\b\u0010q\u001a\u00020TH\u0002J\b\u0010r\u001a\u00020bH\u0002J\u001c\u0010s\u001a\u00020T2\u0006\u0010t\u001a\u00020u2\n\b\u0002\u0010v\u001a\u0004\u0018\u00010(H\u0002J\b\u0010w\u001a\u00020TH\u0002J\b\u0010x\u001a\u00020TH\u0002J\b\u0010y\u001a\u00020\bH\u0002J\b\u0010z\u001a\u00020\bH\u0002J\b\u0010{\u001a\u00020\bH\u0002J\b\u0010|\u001a\u00020TH\u0002JU\u0010}\u001a\u0014\u0012\u0004\u0012\u00020T\u0012\u0004\u0012\u000208\u0012\u0004\u0012\u00020(0~2\u0006\u0010t\u001a\u00020u2\u0006\u0010\u007f\u001a\u00020\u00172\u001a\u0010\u0080\u0001\u001a\u0015\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\b0\u0081\u00012\r\u0010\u0082\u0001\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u0002JA\u0010\u0083\u0001\u001a\u00020(2\u0007\u0010\u0084\u0001\u001a\u00020u2\u0007\u0010\u0085\u0001\u001a\u00020\u000e2\t\b\u0002\u0010\u0086\u0001\u001a\u00020\u00172\n\b\u0002\u0010\u0087\u0001\u001a\u00030\u0088\u00012\r\u0010\u0089\u0001\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u0002J1\u0010\u008a\u0001\u001a\u00020\b2\u0007\u0010\u008b\u0001\u001a\u00020(2\u0007\u0010\u0085\u0001\u001a\u00020\u000e2\t\b\u0002\u0010\u008c\u0001\u001a\u00020\u000e2\t\b\u0002\u0010\u0086\u0001\u001a\u00020\u0017H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u001d\u0010\u0010\u001a\u0004\u0018\u00010\u00118BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0012\u0010\u0013R\u000e\u0010\u0016\u001a\u00020\u0017X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0017X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0017X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u0017X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u0017X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u0017X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u0017X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u0017X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020\u0017X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020\u0017X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\"X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010#\u001a\u0004\u0018\u00010$X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010%\u001a\u0004\u0018\u00010&X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010'\u001a\u0004\u0018\u00010(X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010)\u001a\u0004\u0018\u00010(X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010*\u001a\u0004\u0018\u00010(X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010+\u001a\u0004\u0018\u00010(X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010,\u001a\u0004\u0018\u00010(X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010-\u001a\u0004\u0018\u00010(X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010.\u001a\u0004\u0018\u00010(X\u0082\u000e¢\u0006\u0002\n\u0000R*\u0010/\u001a\u001e\u0012\u0004\u0012\u000201\u0012\u0004\u0012\u00020(00j\u000e\u0012\u0004\u0012\u000201\u0012\u0004\u0012\u00020(`2X\u0082\u0004¢\u0006\u0002\n\u0000R*\u00103\u001a\u001e\u0012\u0004\u0012\u000204\u0012\u0004\u0012\u00020(00j\u000e\u0012\u0004\u0012\u000204\u0012\u0004\u0012\u00020(`2X\u0082\u0004¢\u0006\u0002\n\u0000R*\u00105\u001a\u001e\u0012\u0004\u0012\u000206\u0012\u0004\u0012\u00020(00j\u000e\u0012\u0004\u0012\u000206\u0012\u0004\u0012\u00020(`2X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u00107\u001a\u0004\u0018\u000108X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u00109\u001a\u0004\u0018\u00010(X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010:\u001a\u0004\u0018\u000108X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010;\u001a\u0004\u0018\u00010(X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010<\u001a\u0004\u0018\u000108X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010=\u001a\u0004\u0018\u00010(X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010>\u001a\u0004\u0018\u000108X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010?\u001a\u0004\u0018\u00010(X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010@\u001a\u0004\u0018\u000108X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010A\u001a\u0004\u0018\u00010(X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010B\u001a\u0004\u0018\u000108X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010C\u001a\u0004\u0018\u00010(X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010D\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010E\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010F\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010G\u001a\u00020\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010H\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0004\n\u0002\u0010IR\u0012\u0010J\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0004\n\u0002\u0010IR\u000e\u0010K\u001a\u00020\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010L\u001a\u00020\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010M\u001a\u00020\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010N\u001a\u00020\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010O\u001a\u00020\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010P\u001a\u00020\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010Q\u001a\u00020\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010R\u001a\u00020\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010S\u001a\u0004\u0018\u00010TX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010U\u001a\u0004\u0018\u00010TX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010V\u001a\u0004\u0018\u00010TX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010W\u001a\u0004\u0018\u00010TX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010X\u001a\u0004\u0018\u00010TX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010Y\u001a\u0004\u0018\u00010TX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010Z\u001a\u0004\u0018\u00010TX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010[\u001a\u0004\u0018\u00010TX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\\\u001a\u0004\u0018\u00010TX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010]\u001a\u0004\u0018\u00010TX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010^\u001a\u0004\u0018\u00010TX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010_\u001a\u0004\u0018\u00010TX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010`\u001a\u0004\u0018\u00010TX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010a\u001a\u0004\u0018\u00010bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010c\u001a\u00020dX\u0082\u0004¢\u0006\u0004\n\u0002\u0010e¨\u0006\u008f\u0001"}, d2 = {"Lcom/zcplay/ext/cardsp/CarDspConsoleController;", "", "activity", "Landroid/app/Activity;", "host", "Lcom/zcplay/plugin/sdk/PluginRuntimeHost;", "onRequestClose", "Lkotlin/Function0;", "", "<init>", "(Landroid/app/Activity;Lcom/zcplay/plugin/sdk/PluginRuntimeHost;Lkotlin/jvm/functions/Function0;)V", "prefs", "Lcom/zcplay/ext/cardsp/CarDspPrefs;", "isZh", "", "night", "uiHandler", "Landroid/os/Handler;", "getUiHandler", "()Landroid/os/Handler;", "uiHandler$delegate", "Lkotlin/Lazy;", "pageBgTop", "", "pageBgBot", "cardFill", "cardStroke", "textPrimary", "textMuted", "accentGold", "accentCyan", "warnAmber", "primaryTextDark", "config", "Lcom/zcplay/ext/cardsp/CarDspConfig;", "curveView", "Lcom/zcplay/ext/cardsp/CarDspCurveView;", "cabinView", "Lcom/zcplay/ext/cardsp/CarDspCabinStageView;", "streamBadgeTv", "Landroid/widget/TextView;", "meterStatusTv", "svcStatusTv", "abBtn", "enableBtn", "limiterBtn", "lfeGuardBtn", "presetChips", "Ljava/util/LinkedHashMap;", "Lcom/zcplay/ext/cardsp/CarDspPreset;", "Lkotlin/collections/LinkedHashMap;", "seatChips", "Lcom/zcplay/ext/cardsp/ListeningSeatMode;", "svcChips", "Lcom/zcplay/ext/cardsp/SvcMode;", "subBassSeek", "Landroid/widget/SeekBar;", "subBassValTv", "vocalSeek", "vocalValTv", "widthSeek", "widthValTv", "hallSeek", "hallValTv", "preampSeek", "preampValTv", "delaySeek", "delayValTv", "syncingSliders", "meterRunning", "dirtyForHostSettings", "lastCabinChannels", "lastAppliedWide", "Ljava/lang/Boolean;", "lastAppliedCompact", "lastViewportW", "lastViewportH", "lastAppliedCurveH", "lastAppliedCabinH", "safeInsetLeft", "safeInsetTop", "safeInsetRight", "safeInsetBottom", "rootLayoutView", "Landroid/widget/LinearLayout;", "topBarContainer", "topLeftHeaderView", "topActionRow", "workspaceLayout", "leftPaneView", "rightPaneView", "contourRowA", "contourRowB", "subBoxView", "vocBoxView", "widBoxView", "hallBoxView", "presetStripScroll", "Landroid/widget/HorizontalScrollView;", "meterTicker", "com/zcplay/ext/cardsp/CarDspConsoleController$meterTicker$1", "Lcom/zcplay/ext/cardsp/CarDspConsoleController$meterTicker$1;", "dp", "v", "buildRootView", "Landroid/view/View;", "applyResponsiveLayout", "viewportW", "viewportH", "forceHeightSync", "startLiveMeters", "pauseLiveMeters", "destroy", "buildTopBar", "buildPresetStrip", "buildSectionHeader", "title", "", "rightTv", "buildLeftEqPane", "buildRightStagePane", "refreshAllControls", "refreshPresetHighlights", "refreshLiveMeters", "cardContainer", "buildSliderCell", "Lkotlin/Triple;", "max", "onProgress", "Lkotlin/Function2;", "onStop", "pillButton", "label", "active", "radiusDp", "textSp", "", "onClick", "styleChip", "tv", "useWarnColor", "ConsoleOverlayContainer", "Companion", CarDspExtensionPlugin.MODULE_ID}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class CarDspConsoleController {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final String MODAL_BACK_TRIGGER_TAG = "zcplay_modal_back_trigger";
    private static Function0<Unit> activeDismissAction;
    private static WeakReference<View> activeOverlayRef;
    private TextView abBtn;
    private final int accentCyan;
    private final int accentGold;
    private final Activity activity;
    private CarDspCabinStageView cabinView;
    private final int cardFill;
    private final int cardStroke;
    private CarDspConfig config;
    private LinearLayout contourRowA;
    private LinearLayout contourRowB;
    private CarDspCurveView curveView;
    private SeekBar delaySeek;
    private TextView delayValTv;
    private boolean dirtyForHostSettings;
    private TextView enableBtn;
    private LinearLayout hallBoxView;
    private SeekBar hallSeek;
    private TextView hallValTv;
    private final PluginRuntimeHost host;
    private final boolean isZh;
    private int lastAppliedCabinH;
    private Boolean lastAppliedCompact;
    private int lastAppliedCurveH;
    private Boolean lastAppliedWide;
    private int lastCabinChannels;
    private int lastViewportH;
    private int lastViewportW;
    private LinearLayout leftPaneView;
    private TextView lfeGuardBtn;
    private TextView limiterBtn;
    private boolean meterRunning;
    private TextView meterStatusTv;
    private final CarDspConsoleController$meterTicker$1 meterTicker;
    private final boolean night;
    private final Function0<Unit> onRequestClose;
    private final int pageBgBot;
    private final int pageBgTop;
    private SeekBar preampSeek;
    private TextView preampValTv;
    private final CarDspPrefs prefs;
    private final LinkedHashMap<CarDspPreset, TextView> presetChips;
    private HorizontalScrollView presetStripScroll;
    private final int primaryTextDark;
    private LinearLayout rightPaneView;
    private LinearLayout rootLayoutView;
    private int safeInsetBottom;
    private int safeInsetLeft;
    private int safeInsetRight;
    private int safeInsetTop;
    private final LinkedHashMap<ListeningSeatMode, TextView> seatChips;
    private TextView streamBadgeTv;
    private SeekBar subBassSeek;
    private TextView subBassValTv;
    private LinearLayout subBoxView;
    private final LinkedHashMap<SvcMode, TextView> svcChips;
    private TextView svcStatusTv;
    private boolean syncingSliders;
    private final int textMuted;
    private final int textPrimary;
    private LinearLayout topActionRow;
    private LinearLayout topBarContainer;
    private LinearLayout topLeftHeaderView;

    /* JADX INFO: renamed from: uiHandler$delegate, reason: from kotlin metadata */
    private final Lazy uiHandler;
    private LinearLayout vocBoxView;
    private SeekBar vocalSeek;
    private TextView vocalValTv;
    private final int warnAmber;
    private LinearLayout widBoxView;
    private SeekBar widthSeek;
    private TextView widthValTv;
    private LinearLayout workspaceLayout;

    /* JADX INFO: compiled from: CarDspConsoleActivityDelegate.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[SvcMode.values().length];
            try {
                iArr[SvcMode.OFF.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[SvcMode.LOW.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[SvcMode.MEDIUM.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[SvcMode.HIGH.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: Type inference failed for: r3v14, types: [com.zcplay.ext.cardsp.CarDspConsoleController$meterTicker$1] */
    public CarDspConsoleController(Activity activity, PluginRuntimeHost pluginRuntimeHost, Function0<Unit> function0) {
        Object obj;
        Object obj2;
        Configuration configuration;
        LocaleList locales;
        Locale locale;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(pluginRuntimeHost, "host");
        Intrinsics.checkNotNullParameter(function0, "onRequestClose");
        this.activity = activity;
        this.host = pluginRuntimeHost;
        this.onRequestClose = function0;
        this.prefs = new CarDspPrefs(pluginRuntimeHost.pluginPreferences(CarDspExtensionPlugin.EXTENSION_ID));
        try {
            Result.Companion companion = Result.Companion;
            CarDspConsoleController carDspConsoleController = this;
            Resources resources = this.activity.getResources();
            obj = Result.constructor-impl(Boolean.valueOf(StringsKt.equals(((resources == null || (configuration = resources.getConfiguration()) == null || (locales = configuration.getLocales()) == null || (locale = locales.get(0)) == null) ? Locale.getDefault() : locale).getLanguage(), "zh", true)));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
        this.isZh = ((Boolean) (Result.isFailure-impl(obj) ? Boolean.valueOf(StringsKt.equals(Locale.getDefault().getLanguage(), "zh", true)) : obj)).booleanValue();
        try {
            Result.Companion companion3 = Result.Companion;
            CarDspConsoleController carDspConsoleController2 = this;
            obj2 = Result.constructor-impl(Boolean.valueOf(INSTANCE.resolveHostNightMode$ext_car_dsp_eq(this.activity)));
        } catch (Throwable th2) {
            Result.Companion companion4 = Result.Companion;
            obj2 = Result.constructor-impl(ResultKt.createFailure(th2));
        }
        boolean zBooleanValue = ((Boolean) (Result.isFailure-impl(obj2) ? true : obj2)).booleanValue();
        this.night = zBooleanValue;
        this.uiHandler = LazyKt.lazy(new Function0() { // from class: com.zcplay.ext.cardsp.CarDspConsoleController$$ExternalSyntheticLambda29
            public final Object invoke() {
                return CarDspConsoleController.uiHandler_delegate$lambda$4(this.f$0);
            }
        });
        this.pageBgTop = zBooleanValue ? -15986408 : -1314570;
        this.pageBgBot = zBooleanValue ? -15525340 : -2103312;
        this.cardFill = zBooleanValue ? -434692052 : -167772161;
        this.cardStroke = zBooleanValue ? 617931764 : 712544166;
        this.textPrimary = zBooleanValue ? -788742 : -15327188;
        this.textMuted = zBooleanValue ? -6838600 : -10654338;
        this.accentGold = zBooleanValue ? -1658752 : -4751787;
        this.accentCyan = zBooleanValue ? -13058568 : -16612153;
        this.warnAmber = zBooleanValue ? -680437 : -2525434;
        this.primaryTextDark = -12899037;
        this.config = this.prefs.fpPullSpec();
        this.presetChips = new LinkedHashMap<>();
        this.seatChips = new LinkedHashMap<>();
        this.svcChips = new LinkedHashMap<>();
        this.lastCabinChannels = -1;
        this.meterTicker = new Runnable() { // from class: com.zcplay.ext.cardsp.CarDspConsoleController$meterTicker$1
            @Override // java.lang.Runnable
            public void run() {
                if (this.this$0.meterRunning) {
                    CarDspConsoleController carDspConsoleController3 = this.this$0;
                    try {
                        Result.Companion companion5 = Result.Companion;
                        CarDspConsoleController$meterTicker$1 carDspConsoleController$meterTicker$1 = this;
                        carDspConsoleController3.fpSyncLiveMeters();
                        Result.constructor-impl(Unit.INSTANCE);
                    } catch (Throwable th3) {
                        Result.Companion companion6 = Result.Companion;
                        Result.constructor-impl(ResultKt.createFailure(th3));
                    }
                    Handler uiHandler = this.this$0.getUiHandler();
                    if (uiHandler != null) {
                        uiHandler.postDelayed(this, 33L);
                    }
                }
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Handler getUiHandler() {
        return (Handler) this.uiHandler.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Handler uiHandler_delegate$lambda$4(CarDspConsoleController carDspConsoleController) {
        Object obj;
        try {
            Result.Companion companion = Result.Companion;
            Looper mainLooper = Looper.getMainLooper();
            obj = Result.constructor-impl(mainLooper != null ? new Handler(mainLooper) : null);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
        return (Handler) (Result.isFailure-impl(obj) ? null : obj);
    }

    private final int dp(int v) {
        return MathKt.roundToInt(v * this.activity.getResources().getDisplayMetrics().density);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:13:0x009e  */
    /* JADX WARN: Code duplicated, block: B:20:0x00c5  */
    public final View fpComposeRootWidget() throws NoWhenBranchMatchedException {
        int iIntValue;
        int iIntValue2;
        CarDspLiveState.INSTANCE.fpAssignBypassPreview(false);
        CarDspLiveState.INSTANCE.publishConfig(this.config);
        final int iDp = dp(22);
        final int iDp2 = dp(12);
        LinearLayout linearLayout = new LinearLayout(this.activity);
        linearLayout.setOrientation(1);
        linearLayout.setBackground(new GradientDrawable(GradientDrawable.Orientation.TL_BR, new int[]{this.pageBgTop, this.pageBgBot}));
        linearLayout.setPadding(iDp, iDp2, iDp, iDp2);
        linearLayout.setOnApplyWindowInsetsListener(new View.OnApplyWindowInsetsListener() { // from class: com.zcplay.ext.cardsp.CarDspConsoleController$$ExternalSyntheticLambda1
            @Override // android.view.View.OnApplyWindowInsetsListener
            public final WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
                return CarDspConsoleController.buildRootView$lambda$8$lambda$7(this.f$0, iDp, iDp2, view, windowInsets);
            }
        });
        this.rootLayoutView = linearLayout;
        linearLayout.addView(fpComposeTopStrip(), new LinearLayout.LayoutParams(-1, -2));
        HorizontalScrollView horizontalScrollViewFpComposeTuneStrip = fpComposeTuneStrip();
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        layoutParams.topMargin = dp(10);
        Unit unit = Unit.INSTANCE;
        linearLayout.addView(horizontalScrollViewFpComposeTuneStrip, layoutParams);
        Window window = this.activity.getWindow();
        View decorView = window != null ? window.getDecorView() : null;
        if (decorView != null) {
            Integer numValueOf = Integer.valueOf(decorView.getWidth());
            if (numValueOf.intValue() <= 0) {
                numValueOf = null;
            }
            if (numValueOf != null) {
                iIntValue = numValueOf.intValue();
            } else {
                iIntValue = this.activity.getResources().getDisplayMetrics().widthPixels;
            }
        } else {
            iIntValue = this.activity.getResources().getDisplayMetrics().widthPixels;
        }
        if (decorView != null) {
            Integer numValueOf2 = Integer.valueOf(decorView.getHeight());
            Integer num = numValueOf2.intValue() > 0 ? numValueOf2 : null;
            if (num != null) {
                iIntValue2 = num.intValue();
            } else {
                iIntValue2 = this.activity.getResources().getDisplayMetrics().heightPixels;
            }
        } else {
            iIntValue2 = this.activity.getResources().getDisplayMetrics().heightPixels;
        }
        this.lastViewportW = iIntValue;
        this.lastViewportH = iIntValue2;
        int i = iIntValue >= dp(1040) ? 1 : 0;
        LinearLayout linearLayout2 = new LinearLayout(this.activity);
        linearLayout2.setOrientation(i ^ 1);
        this.workspaceLayout = linearLayout2;
        LinearLayout linearLayoutFpComposeLhFilterPane = fpComposeLhFilterPane();
        LinearLayout linearLayoutFpComposeRhStagePane = fpComposeRhStagePane();
        this.leftPaneView = linearLayoutFpComposeLhFilterPane;
        this.rightPaneView = linearLayoutFpComposeRhStagePane;
        linearLayout2.addView(linearLayoutFpComposeLhFilterPane);
        linearLayout2.addView(linearLayoutFpComposeRhStagePane);
        fpCommitResponsiveGrid(iIntValue, iIntValue2, true);
        ScrollView scrollView = new ScrollView(this.activity);
        scrollView.setFillViewport(true);
        scrollView.setVerticalScrollBarEnabled(false);
        scrollView.addView(linearLayout2, new LinearLayout.LayoutParams(-1, -2));
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, 0, 1.0f);
        layoutParams2.topMargin = dp(10);
        Unit unit2 = Unit.INSTANCE;
        linearLayout.addView(scrollView, layoutParams2);
        linearLayout.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: com.zcplay.ext.cardsp.CarDspConsoleController$$ExternalSyntheticLambda2
            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(View view, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9) {
                CarDspConsoleController.buildRootView$lambda$16(this.f$0, view, i2, i3, i4, i5, i6, i7, i8, i9);
            }
        });
        fpSyncEveryControls();
        return linearLayout;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final WindowInsets buildRootView$lambda$8$lambda$7(CarDspConsoleController carDspConsoleController, int i, int i2, View view, WindowInsets windowInsets) {
        Intrinsics.checkNotNullParameter(view, "v");
        Intrinsics.checkNotNullParameter(windowInsets, "insets");
        if (Build.VERSION.SDK_INT >= 30) {
            Insets insets = windowInsets.getInsets(WindowInsets.Type.systemBars() | WindowInsets.Type.displayCutout());
            Intrinsics.checkNotNullExpressionValue(insets, "getInsets(...)");
            carDspConsoleController.safeInsetLeft = insets.left;
            carDspConsoleController.safeInsetTop = insets.top;
            carDspConsoleController.safeInsetRight = insets.right;
            carDspConsoleController.safeInsetBottom = insets.bottom;
        } else {
            carDspConsoleController.safeInsetLeft = windowInsets.getSystemWindowInsetLeft();
            carDspConsoleController.safeInsetTop = windowInsets.getSystemWindowInsetTop();
            carDspConsoleController.safeInsetRight = windowInsets.getSystemWindowInsetRight();
            carDspConsoleController.safeInsetBottom = windowInsets.getSystemWindowInsetBottom();
        }
        view.setPadding(carDspConsoleController.safeInsetLeft + i, carDspConsoleController.safeInsetTop + i2, i + carDspConsoleController.safeInsetRight, i2 + carDspConsoleController.safeInsetBottom);
        Integer numValueOf = Integer.valueOf(view.getWidth());
        if (numValueOf.intValue() <= 0) {
            numValueOf = null;
        }
        int iIntValue = numValueOf != null ? numValueOf.intValue() : carDspConsoleController.lastViewportW;
        Integer numValueOf2 = Integer.valueOf(view.getHeight());
        Integer num = numValueOf2.intValue() > 0 ? numValueOf2 : null;
        int iIntValue2 = num != null ? num.intValue() : carDspConsoleController.lastViewportH;
        if (iIntValue > 0 && iIntValue2 > 0) {
            carDspConsoleController.fpCommitResponsiveGrid(iIntValue, iIntValue2, true);
        }
        return windowInsets;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void buildRootView$lambda$16(final CarDspConsoleController carDspConsoleController, View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        final int i9 = i3 - i;
        final int i10 = i4 - i2;
        int i11 = i7 - i5;
        int i12 = i8 - i6;
        if (i9 <= 0 || i10 <= 0) {
            return;
        }
        if (i9 == i11 && i10 == i12) {
            return;
        }
        view.post(new Runnable() { // from class: com.zcplay.ext.cardsp.CarDspConsoleController$$ExternalSyntheticLambda31
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.fpCommitResponsiveGrid(i9, i10, false);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r1v19 */
    public final void fpOnViewportChanged() {
        int[] sz = CarDspViewportHelper.fpLiveWindowSize(this.activity);
        if (sz[0] > 0 && sz[1] > 0) {
            fpCommitResponsiveGrid(sz[0], sz[1], false);
        }
    }

    public final void fpCommitResponsiveGrid(int i, int i2, boolean z) {
        LinearLayout.LayoutParams layoutParams;
        LinearLayout.LayoutParams layoutParams2;
        LinearLayout.LayoutParams layoutParams3;
        LinearLayout.LayoutParams layoutParams4;
        LinearLayout.LayoutParams layoutParams5;
        LinearLayout.LayoutParams layoutParams6;
        LinearLayout.LayoutParams layoutParams7;
        int iDp;
        int iDp2;
        this.lastViewportW = i;
        this.lastViewportH = i2;
        boolean z2 = i >= dp(1040) ? 1 : 0;
        ?? r1 = i >= dp(620) ? 0 : 1;
        if (!Intrinsics.areEqual(this.lastAppliedWide, Boolean.valueOf(z2)) || !Intrinsics.areEqual(this.lastAppliedCompact, Boolean.valueOf((boolean) r1))) {
            this.lastAppliedWide = Boolean.valueOf(z2);
            this.lastAppliedCompact = Boolean.valueOf((boolean) r1);
            LinearLayout linearLayout = this.topBarContainer;
            if (linearLayout != null) {
                linearLayout.setOrientation(!z2);
            }
            LinearLayout linearLayout2 = this.topLeftHeaderView;
            if (linearLayout2 != null) {
                if (z2 != 0) {
                    LinearLayout.LayoutParams layoutParams8 = new LinearLayout.LayoutParams(0, -2, 1.0f);
                    layoutParams8.setMarginEnd(dp(12));
                    layoutParams7 = layoutParams8;
                } else {
                    layoutParams7 = new LinearLayout.LayoutParams(-1, -2);
                }
                linearLayout2.setLayoutParams(layoutParams7);
            }
            LinearLayout linearLayout3 = this.topActionRow;
            if (linearLayout3 != null) {
                LinearLayout.LayoutParams layoutParams9 = new LinearLayout.LayoutParams(z2 != 0 ? -2 : -1, -2);
                layoutParams9.topMargin = z2 != 0 ? 0 : dp(8);
                linearLayout3.setLayoutParams(layoutParams9);
            }
            LinearLayout linearLayout4 = this.workspaceLayout;
            if (linearLayout4 != null) {
                linearLayout4.setOrientation(!z2);
            }
            LinearLayout linearLayout5 = this.leftPaneView;
            if (linearLayout5 != null) {
                if (z2 != 0) {
                    LinearLayout.LayoutParams layoutParams10 = new LinearLayout.LayoutParams(0, -2, 1.52f);
                    layoutParams10.setMarginEnd(dp(14));
                    layoutParams6 = layoutParams10;
                } else {
                    layoutParams6 = new LinearLayout.LayoutParams(-1, -2);
                }
                linearLayout5.setLayoutParams(layoutParams6);
            }
            LinearLayout linearLayout6 = this.rightPaneView;
            if (linearLayout6 != null) {
                if (z2 != 0) {
                    layoutParams5 = new LinearLayout.LayoutParams(0, -2, 1.0f);
                } else {
                    LinearLayout.LayoutParams layoutParams11 = new LinearLayout.LayoutParams(-1, -2);
                    layoutParams11.topMargin = dp(12);
                    layoutParams5 = layoutParams11;
                }
                linearLayout6.setLayoutParams(layoutParams5);
            }
            LinearLayout linearLayout7 = this.contourRowA;
            if (linearLayout7 != 0) {
                linearLayout7.setOrientation(r1);
            }
            LinearLayout linearLayout8 = this.subBoxView;
            if (linearLayout8 != null) {
                if (r1 != 0) {
                    layoutParams4 = new LinearLayout.LayoutParams(-1, -2);
                } else {
                    LinearLayout.LayoutParams layoutParams12 = new LinearLayout.LayoutParams(0, -2, 1.0f);
                    layoutParams12.setMarginEnd(dp(16));
                    layoutParams4 = layoutParams12;
                }
                linearLayout8.setLayoutParams(layoutParams4);
            }
            LinearLayout linearLayout9 = this.vocBoxView;
            if (linearLayout9 != null) {
                if (r1 != 0) {
                    LinearLayout.LayoutParams layoutParams13 = new LinearLayout.LayoutParams(-1, -2);
                    layoutParams13.topMargin = dp(8);
                    layoutParams3 = layoutParams13;
                } else {
                    layoutParams3 = new LinearLayout.LayoutParams(0, -2, 1.0f);
                }
                linearLayout9.setLayoutParams(layoutParams3);
            }
            LinearLayout linearLayout10 = this.contourRowB;
            if (linearLayout10 != 0) {
                linearLayout10.setOrientation(r1);
            }
            LinearLayout linearLayout11 = this.widBoxView;
            if (linearLayout11 != null) {
                if (r1 != 0) {
                    layoutParams2 = new LinearLayout.LayoutParams(-1, -2);
                } else {
                    LinearLayout.LayoutParams layoutParams14 = new LinearLayout.LayoutParams(0, -2, 1.0f);
                    layoutParams14.setMarginEnd(dp(16));
                    layoutParams2 = layoutParams14;
                }
                linearLayout11.setLayoutParams(layoutParams2);
            }
            LinearLayout linearLayout12 = this.hallBoxView;
            if (linearLayout12 != null) {
                if (r1 != 0) {
                    LinearLayout.LayoutParams layoutParams15 = new LinearLayout.LayoutParams(-1, -2);
                    layoutParams15.topMargin = dp(8);
                    layoutParams = layoutParams15;
                } else {
                    layoutParams = new LinearLayout.LayoutParams(0, -2, 1.0f);
                }
                linearLayout12.setLayoutParams(layoutParams);
            }
        }
        if (z2 != 0 && i2 > 0) {
            int iCoerceIn = RangesKt.coerceIn(RangesKt.coerceAtLeast(RangesKt.coerceAtLeast(((i2 - dp(24)) - this.safeInsetTop) - this.safeInsetBottom, dp(420)) - dp(110), dp(380)), dp(412), dp(556));
            iDp = RangesKt.coerceIn(iCoerceIn - dp(242), dp(168), dp(310));
            iDp2 = RangesKt.coerceIn(iCoerceIn - dp(280), dp(136), dp(272));
        } else {
            iDp = dp(215);
            iDp2 = dp(180);
        }
        int iCoerceAtLeast = RangesKt.coerceAtLeast(dp(2), 2);
        if (z || Math.abs(iDp - this.lastAppliedCurveH) >= iCoerceAtLeast) {
            this.lastAppliedCurveH = iDp;
            CarDspCurveView carDspCurveView = this.curveView;
            if (carDspCurveView != null) {
                ViewGroup.LayoutParams layoutParams16 = carDspCurveView.getLayoutParams();
                LinearLayout.LayoutParams layoutParams17 = layoutParams16 instanceof LinearLayout.LayoutParams ? (LinearLayout.LayoutParams) layoutParams16 : null;
                if (layoutParams17 == null) {
                    layoutParams17 = new LinearLayout.LayoutParams(-1, iDp);
                }
                if (layoutParams17.height != iDp) {
                    layoutParams17.height = iDp;
                    carDspCurveView.setLayoutParams(layoutParams17);
                }
            }
        }
        if (z || Math.abs(iDp2 - this.lastAppliedCabinH) >= iCoerceAtLeast) {
            this.lastAppliedCabinH = iDp2;
            CarDspCabinStageView carDspCabinStageView = this.cabinView;
            if (carDspCabinStageView != null) {
                ViewGroup.LayoutParams layoutParams18 = carDspCabinStageView.getLayoutParams();
                LinearLayout.LayoutParams layoutParams19 = layoutParams18 instanceof LinearLayout.LayoutParams ? (LinearLayout.LayoutParams) layoutParams18 : null;
                if (layoutParams19 == null) {
                    layoutParams19 = new LinearLayout.LayoutParams(-1, iDp2);
                }
                if (layoutParams19.height != iDp2) {
                    layoutParams19.height = iDp2;
                    carDspCabinStageView.setLayoutParams(layoutParams19);
                }
            }
        }
    }

    public final void fpLaunchLiveMeters() {
        this.config = this.prefs.fpPullSpec();
        CarDspLiveState.INSTANCE.publishConfig(this.config);
        CarDspLiveState.INSTANCE.fpAssignConsoleVisible(true);
        fpSyncEveryControls();
        this.meterRunning = true;
        Handler uiHandler = getUiHandler();
        if (uiHandler != null) {
            uiHandler.removeCallbacks(this.meterTicker);
        }
        Handler uiHandler2 = getUiHandler();
        if (uiHandler2 != null) {
            uiHandler2.post(this.meterTicker);
        }
    }

    public final void fpHoldLiveMeters() {
        this.meterRunning = false;
        CarDspLiveState.INSTANCE.fpAssignConsoleVisible(false);
        Handler uiHandler = getUiHandler();
        if (uiHandler != null) {
            uiHandler.removeCallbacks(this.meterTicker);
        }
    }

    public final void destroy() {
        this.meterRunning = false;
        CarDspLiveState.INSTANCE.fpAssignConsoleVisible(false);
        Handler uiHandler = getUiHandler();
        if (uiHandler != null) {
            uiHandler.removeCallbacks(this.meterTicker);
        }
        CarDspLiveState.INSTANCE.fpAssignBypassPreview(false);
        if (this.dirtyForHostSettings) {
            this.dirtyForHostSettings = false;
            try {
                Result.Companion companion = Result.Companion;
                CarDspConsoleController carDspConsoleController = this;
                this.host.notifySettingsChanged();
                Result.constructor-impl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                Result.constructor-impl(ResultKt.createFailure(th));
            }
        }
    }

    private final LinearLayout fpComposeTopStrip() {
        LinearLayout linearLayout = new LinearLayout(this.activity);
        linearLayout.setOrientation(0);
        linearLayout.setGravity(16);
        this.topBarContainer = linearLayout;
        LinearLayout linearLayout2 = new LinearLayout(this.activity);
        linearLayout2.setOrientation(0);
        linearLayout2.setGravity(16);
        TextView textViewFpPillCtrl = fpPillCtrl(this.isZh ? "←  返回" : "←  Back", false, 12, 14.0f, new Function0() { // from class: com.zcplay.ext.cardsp.CarDspConsoleController$$ExternalSyntheticLambda25
            public final Object invoke() {
                return CarDspConsoleController.buildTopBar$lambda$30(this.f$0);
            }
        });
        textViewFpPillCtrl.setTag(MODAL_BACK_TRIGGER_TAG);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, dp(40));
        layoutParams.setMarginEnd(dp(12));
        Unit unit = Unit.INSTANCE;
        linearLayout2.addView(textViewFpPillCtrl, layoutParams);
        LinearLayout linearLayout3 = new LinearLayout(this.activity);
        linearLayout3.setOrientation(1);
        TextView textView = new TextView(this.activity);
        textView.setText(this.isZh ? "声学调音台" : "Acoustic Console");
        textView.setTextColor(this.textPrimary);
        textView.setTextSize(2, 18.5f);
        textView.setSingleLine(true);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setTypeface(Typeface.create("sans-serif-medium", 1));
        linearLayout3.addView(textView);
        TextView textView2 = new TextView(this.activity);
        textView2.setTextColor(this.accentCyan);
        textView2.setTextSize(2, 12.5f);
        textView2.setSingleLine(true);
        textView2.setEllipsize(TextUtils.TruncateAt.END);
        textView2.setTypeface(Typeface.create("sans-serif-medium", 0));
        this.streamBadgeTv = textView2;
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams2.topMargin = dp(1);
        Unit unit2 = Unit.INSTANCE;
        linearLayout3.addView(textView2, layoutParams2);
        linearLayout2.addView(linearLayout3, new LinearLayout.LayoutParams(0, -2, 1.0f));
        this.topLeftHeaderView = linearLayout2;
        linearLayout.addView(linearLayout2, new LinearLayout.LayoutParams(0, -2, 1.0f));
        LinearLayout linearLayout4 = new LinearLayout(this.activity);
        linearLayout4.setOrientation(0);
        linearLayout4.setGravity(16);
        this.topActionRow = linearLayout4;
        TextView textViewFpPillCtrl2 = fpPillCtrl(this.isZh ? "A/B 调音生效" : "A/B Active", false, 12, 13.5f, new Function0() { // from class: com.zcplay.ext.cardsp.CarDspConsoleController$$ExternalSyntheticLambda26
            public final Object invoke() {
                return CarDspConsoleController.buildTopBar$lambda$38(this.f$0);
            }
        });
        this.abBtn = textViewFpPillCtrl2;
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-2, dp(40));
        layoutParams3.setMarginEnd(dp(8));
        Unit unit3 = Unit.INSTANCE;
        linearLayout4.addView(textViewFpPillCtrl2, layoutParams3);
        TextView textViewFpPillCtrl3 = fpPillCtrl(this.isZh ? "复位平直" : "Reset", false, 12, 13.5f, new Function0() { // from class: com.zcplay.ext.cardsp.CarDspConsoleController$$ExternalSyntheticLambda27
            public final Object invoke() {
                return CarDspConsoleController.buildTopBar$lambda$40(this.f$0);
            }
        });
        LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(-2, dp(40));
        layoutParams4.setMarginEnd(dp(8));
        Unit unit4 = Unit.INSTANCE;
        linearLayout4.addView(textViewFpPillCtrl3, layoutParams4);
        TextView textViewFpPillCtrl4 = fpPillCtrl(this.isZh ? "声学引擎 开" : "Engine ON", true, 12, 13.5f, new Function0() { // from class: com.zcplay.ext.cardsp.CarDspConsoleController$$ExternalSyntheticLambda28
            public final Object invoke() {
                return CarDspConsoleController.buildTopBar$lambda$42(this.f$0);
            }
        });
        this.enableBtn = textViewFpPillCtrl4;
        linearLayout4.addView(textViewFpPillCtrl4, new LinearLayout.LayoutParams(-2, dp(40)));
        linearLayout.addView(linearLayout4, new LinearLayout.LayoutParams(-2, -2));
        return linearLayout;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit buildTopBar$lambda$30(CarDspConsoleController carDspConsoleController) {
        carDspConsoleController.onRequestClose.invoke();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit buildTopBar$lambda$38(CarDspConsoleController carDspConsoleController) {
        CarDspLiveState.INSTANCE.fpAssignBypassPreview(!CarDspLiveState.INSTANCE.fpFetchBypassPreview());
        carDspConsoleController.fpSyncEveryControls();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit buildTopBar$lambda$40(CarDspConsoleController carDspConsoleController) {
        CarDspLiveState.INSTANCE.fpAssignBypassPreview(false);
        carDspConsoleController.config = carDspConsoleController.prefs.fpRewindToFlat();
        carDspConsoleController.dirtyForHostSettings = true;
        carDspConsoleController.fpSyncEveryControls();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit buildTopBar$lambda$42(CarDspConsoleController carDspConsoleController) {
        CarDspLiveState.INSTANCE.fpAssignBypassPreview(false);
        CarDspPrefs carDspPrefs = carDspConsoleController.prefs;
        CarDspConfig carDspConfig = carDspConsoleController.config;
        carDspConsoleController.config = carDspPrefs.fpStoreSpec(CarDspConfig.copy$default(carDspConfig, !carDspConfig.getEnabled(), null, null, 0.0f, 0, 0, 0, 0, 0, 0, 0, 0, null, 0.0f, 0, 0, null, false, false, false, 0, null, 4194302, null));
        carDspConsoleController.dirtyForHostSettings = true;
        carDspConsoleController.fpSyncEveryControls();
        return Unit.INSTANCE;
    }

    private final HorizontalScrollView fpComposeTuneStrip() {
        LinearLayout linearLayout = new LinearLayout(this.activity);
        linearLayout.setOrientation(0);
        linearLayout.setGravity(16);
        for (final CarDspPreset carDspPreset : CarDspPreset.getEntries()) {
            TextView textViewFpPillCtrl = fpPillCtrl(carDspPreset.label(this.isZh), carDspPreset == this.config.getPreset(), 12, 13.5f, new Function0() { // from class: com.zcplay.ext.cardsp.CarDspConsoleController$$ExternalSyntheticLambda0
                public final Object invoke() {
                    return CarDspConsoleController.buildPresetStrip$lambda$44(this.f$0, carDspPreset);
                }
            });
            this.presetChips.put(carDspPreset, textViewFpPillCtrl);
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, dp(38));
            layoutParams.setMarginEnd(dp(8));
            Unit unit = Unit.INSTANCE;
            linearLayout.addView(textViewFpPillCtrl, layoutParams);
        }
        HorizontalScrollView horizontalScrollView = new HorizontalScrollView(this.activity);
        horizontalScrollView.setHorizontalScrollBarEnabled(false);
        horizontalScrollView.setOverScrollMode(2);
        horizontalScrollView.addView(linearLayout, new LinearLayout.LayoutParams(-2, -2));
        this.presetStripScroll = horizontalScrollView;
        return horizontalScrollView;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit buildPresetStrip$lambda$44(CarDspConsoleController carDspConsoleController, CarDspPreset carDspPreset) {
        CarDspLiveState.INSTANCE.fpAssignBypassPreview(false);
        carDspConsoleController.config = carDspConsoleController.prefs.fpCommitTune(carDspPreset);
        carDspConsoleController.dirtyForHostSettings = true;
        carDspConsoleController.fpSyncEveryControls();
        return Unit.INSTANCE;
    }

    static /* synthetic */ LinearLayout buildSectionHeader$default(CarDspConsoleController carDspConsoleController, String str, TextView textView, int i, Object obj) {
        if ((i & 2) != 0) {
            textView = null;
        }
        return carDspConsoleController.fpComposeGroupTop(str, textView);
    }

    private final LinearLayout fpComposeGroupTop(String str, TextView textView) {
        LinearLayout linearLayout = new LinearLayout(this.activity);
        linearLayout.setOrientation(0);
        linearLayout.setGravity(16);
        View view = new View(this.activity);
        GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, this.night ? new int[]{-2707062, -6522023} : new int[]{-3765675, -6925272});
        gradientDrawable.setCornerRadius(dp(2));
        view.setBackground(gradientDrawable);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(dp(4), dp(16));
        layoutParams.setMarginEnd(dp(8));
        Unit unit = Unit.INSTANCE;
        linearLayout.addView(view, layoutParams);
        TextView textView2 = new TextView(this.activity);
        textView2.setText(str);
        textView2.setTextColor(this.textPrimary);
        textView2.setTextSize(2, 15.5f);
        textView2.setTypeface(Typeface.create("sans-serif-medium", 1));
        linearLayout.addView(textView2, new LinearLayout.LayoutParams(0, -2, 1.0f));
        if (textView != null) {
            linearLayout.addView(textView);
        }
        return linearLayout;
    }

    private final LinearLayout fpComposeLhFilterPane() {
        LinearLayout linearLayoutFpTileContainer = fpTileContainer();
        TextView textView = new TextView(this.activity);
        textView.setTextColor(this.accentCyan);
        textView.setTextSize(2, 12.5f);
        textView.setTypeface(Typeface.create("sans-serif-medium", 1));
        this.meterStatusTv = textView;
        LinearLayout linearLayoutFpComposeGroupTop = fpComposeGroupTop(this.isZh ? "10 段参数均衡器（拖动调音 · 双击回零）" : "10-Band Parametric EQ (Drag · Double-tap zero)", textView);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        layoutParams.bottomMargin = dp(8);
        Unit unit = Unit.INSTANCE;
        linearLayoutFpTileContainer.addView(linearLayoutFpComposeGroupTop, layoutParams);
        CarDspCurveView carDspCurveView = new CarDspCurveView(this.activity, this.night, new Function2() { // from class: com.zcplay.ext.cardsp.CarDspConsoleController$$ExternalSyntheticLambda3
            public final Object invoke(Object obj, Object obj2) {
                return CarDspConsoleController.buildLeftEqPane$lambda$54(this.f$0, ((Integer) obj).intValue(), ((Float) obj2).floatValue());
            }
        }, new Function0() { // from class: com.zcplay.ext.cardsp.CarDspConsoleController$$ExternalSyntheticLambda6
            public final Object invoke() {
                return CarDspConsoleController.buildLeftEqPane$lambda$55(this.f$0);
            }
        });
        this.curveView = carDspCurveView;
        linearLayoutFpTileContainer.addView(carDspCurveView, new LinearLayout.LayoutParams(-1, dp(220)));
        LinearLayout linearLayout = new LinearLayout(this.activity);
        linearLayout.setOrientation(0);
        Triple<LinearLayout, SeekBar, TextView> tripleFpComposeSliderCell = fpComposeSliderCell(this.isZh ? "低音下潜" : "Sub-Bass Depth", 100, new Function2() { // from class: com.zcplay.ext.cardsp.CarDspConsoleController$$ExternalSyntheticLambda7
            public final Object invoke(Object obj, Object obj2) {
                return CarDspConsoleController.buildLeftEqPane$lambda$57(this.f$0, ((Integer) obj).intValue(), ((Boolean) obj2).booleanValue());
            }
        }, new Function0() { // from class: com.zcplay.ext.cardsp.CarDspConsoleController$$ExternalSyntheticLambda8
            public final Object invoke() {
                return CarDspConsoleController.buildLeftEqPane$lambda$58(this.f$0);
            }
        });
        LinearLayout linearLayout2 = (LinearLayout) tripleFpComposeSliderCell.component1();
        SeekBar seekBar = (SeekBar) tripleFpComposeSliderCell.component2();
        TextView textView2 = (TextView) tripleFpComposeSliderCell.component3();
        this.subBassSeek = seekBar;
        this.subBassValTv = textView2;
        Triple<LinearLayout, SeekBar, TextView> tripleFpComposeSliderCell2 = fpComposeSliderCell(this.isZh ? "人声通透" : "Vocal Clarity", 100, new Function2() { // from class: com.zcplay.ext.cardsp.CarDspConsoleController$$ExternalSyntheticLambda9
            public final Object invoke(Object obj, Object obj2) {
                return CarDspConsoleController.buildLeftEqPane$lambda$59(this.f$0, ((Integer) obj).intValue(), ((Boolean) obj2).booleanValue());
            }
        }, new Function0() { // from class: com.zcplay.ext.cardsp.CarDspConsoleController$$ExternalSyntheticLambda10
            public final Object invoke() {
                return CarDspConsoleController.buildLeftEqPane$lambda$60(this.f$0);
            }
        });
        LinearLayout linearLayout3 = (LinearLayout) tripleFpComposeSliderCell2.component1();
        SeekBar seekBar2 = (SeekBar) tripleFpComposeSliderCell2.component2();
        TextView textView3 = (TextView) tripleFpComposeSliderCell2.component3();
        this.vocalSeek = seekBar2;
        this.vocalValTv = textView3;
        this.contourRowA = linearLayout;
        this.subBoxView = linearLayout2;
        this.vocBoxView = linearLayout3;
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(0, -2, 1.0f);
        layoutParams2.setMarginEnd(dp(16));
        Unit unit2 = Unit.INSTANCE;
        linearLayout.addView(linearLayout2, layoutParams2);
        linearLayout.addView(linearLayout3, new LinearLayout.LayoutParams(0, -2, 1.0f));
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams3.topMargin = dp(10);
        Unit unit3 = Unit.INSTANCE;
        linearLayoutFpTileContainer.addView(linearLayout, layoutParams3);
        LinearLayout linearLayout4 = new LinearLayout(this.activity);
        linearLayout4.setOrientation(0);
        Triple<LinearLayout, SeekBar, TextView> tripleFpComposeSliderCell3 = fpComposeSliderCell(this.isZh ? "声场宽度" : "Soundstage Width", 80, new Function2() { // from class: com.zcplay.ext.cardsp.CarDspConsoleController$$ExternalSyntheticLambda11
            public final Object invoke(Object obj, Object obj2) {
                return CarDspConsoleController.buildLeftEqPane$lambda$64(this.f$0, ((Integer) obj).intValue(), ((Boolean) obj2).booleanValue());
            }
        }, new Function0() { // from class: com.zcplay.ext.cardsp.CarDspConsoleController$$ExternalSyntheticLambda12
            public final Object invoke() {
                return CarDspConsoleController.buildLeftEqPane$lambda$65(this.f$0);
            }
        });
        LinearLayout linearLayout5 = (LinearLayout) tripleFpComposeSliderCell3.component1();
        SeekBar seekBar3 = (SeekBar) tripleFpComposeSliderCell3.component2();
        TextView textView4 = (TextView) tripleFpComposeSliderCell3.component3();
        this.widthSeek = seekBar3;
        this.widthValTv = textView4;
        Triple<LinearLayout, SeekBar, TextView> tripleFpComposeSliderCell4 = fpComposeSliderCell(this.isZh ? "厅堂空间感" : "Hall Ambience", 100, new Function2() { // from class: com.zcplay.ext.cardsp.CarDspConsoleController$$ExternalSyntheticLambda13
            public final Object invoke(Object obj, Object obj2) {
                return CarDspConsoleController.buildLeftEqPane$lambda$66(this.f$0, ((Integer) obj).intValue(), ((Boolean) obj2).booleanValue());
            }
        }, new Function0() { // from class: com.zcplay.ext.cardsp.CarDspConsoleController$$ExternalSyntheticLambda14
            public final Object invoke() {
                return CarDspConsoleController.buildLeftEqPane$lambda$67(this.f$0);
            }
        });
        LinearLayout linearLayout6 = (LinearLayout) tripleFpComposeSliderCell4.component1();
        SeekBar seekBar4 = (SeekBar) tripleFpComposeSliderCell4.component2();
        TextView textView5 = (TextView) tripleFpComposeSliderCell4.component3();
        this.hallSeek = seekBar4;
        this.hallValTv = textView5;
        this.contourRowB = linearLayout4;
        this.widBoxView = linearLayout5;
        this.hallBoxView = linearLayout6;
        LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(0, -2, 1.0f);
        layoutParams4.setMarginEnd(dp(16));
        Unit unit4 = Unit.INSTANCE;
        linearLayout4.addView(linearLayout5, layoutParams4);
        linearLayout4.addView(linearLayout6, new LinearLayout.LayoutParams(0, -2, 1.0f));
        LinearLayout.LayoutParams layoutParams5 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams5.topMargin = dp(6);
        Unit unit5 = Unit.INSTANCE;
        linearLayoutFpTileContainer.addView(linearLayout4, layoutParams5);
        Triple<LinearLayout, SeekBar, TextView> tripleFpComposeSliderCell5 = fpComposeSliderCell(this.isZh ? "前置总增益" : "Master Preamp", 24, new Function2() { // from class: com.zcplay.ext.cardsp.CarDspConsoleController$$ExternalSyntheticLambda4
            public final Object invoke(Object obj, Object obj2) {
                return CarDspConsoleController.buildLeftEqPane$lambda$70(this.f$0, ((Integer) obj).intValue(), ((Boolean) obj2).booleanValue());
            }
        }, new Function0() { // from class: com.zcplay.ext.cardsp.CarDspConsoleController$$ExternalSyntheticLambda5
            public final Object invoke() {
                return CarDspConsoleController.buildLeftEqPane$lambda$71(this.f$0);
            }
        });
        LinearLayout linearLayout7 = (LinearLayout) tripleFpComposeSliderCell5.component1();
        SeekBar seekBar5 = (SeekBar) tripleFpComposeSliderCell5.component2();
        TextView textView6 = (TextView) tripleFpComposeSliderCell5.component3();
        this.preampSeek = seekBar5;
        this.preampValTv = textView6;
        LinearLayout.LayoutParams layoutParams6 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams6.topMargin = dp(6);
        Unit unit6 = Unit.INSTANCE;
        linearLayoutFpTileContainer.addView(linearLayout7, layoutParams6);
        return linearLayoutFpTileContainer;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit buildLeftEqPane$lambda$54(CarDspConsoleController carDspConsoleController, int i, float f) {
        float[] fArrFpFetchFreqGainsDb = carDspConsoleController.config.fpFetchFreqGainsDb();
        float[] fArrCopyOf = Arrays.copyOf(fArrFpFetchFreqGainsDb, fArrFpFetchFreqGainsDb.length);
        Intrinsics.checkNotNullExpressionValue(fArrCopyOf, "copyOf(...)");
        fArrCopyOf[i] = f;
        carDspConsoleController.config = CarDspConfig.copy$default(carDspConsoleController.config, false, CarDspPreset.CUSTOM, fArrCopyOf, 0.0f, 0, 0, 0, 0, 0, 0, 0, 0, null, 0.0f, 0, 0, null, false, false, false, CarDspConfig.INSTANCE.fpUpcomingRevision(), null, 3145721, null);
        CarDspLiveState.INSTANCE.publishConfig(carDspConsoleController.config);
        CarDspCurveView carDspCurveView = carDspConsoleController.curveView;
        if (carDspCurveView != null) {
            carDspCurveView.updateState(carDspConsoleController.config, CarDspLiveState.INSTANCE.fpFetchBypassPreview());
        }
        carDspConsoleController.fpSyncTuneHighlights();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit buildLeftEqPane$lambda$55(CarDspConsoleController carDspConsoleController) {
        carDspConsoleController.config = carDspConsoleController.prefs.fpStoreCustomCurve(carDspConsoleController.config);
        carDspConsoleController.dirtyForHostSettings = true;
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit buildLeftEqPane$lambda$57(CarDspConsoleController carDspConsoleController, int i, boolean z) {
        if (!z || carDspConsoleController.syncingSliders) {
            return Unit.INSTANCE;
        }
        carDspConsoleController.config = CarDspConfig.copy$default(carDspConsoleController.config, false, CarDspPreset.CUSTOM, null, 0.0f, i, 0, 0, 0, 0, 0, 0, 0, null, 0.0f, 0, 0, null, false, false, false, CarDspConfig.INSTANCE.fpUpcomingRevision(), null, 3145709, null);
        CarDspLiveState.INSTANCE.publishConfig(carDspConsoleController.config);
        CarDspCurveView carDspCurveView = carDspConsoleController.curveView;
        if (carDspCurveView != null) {
            carDspCurveView.updateState(carDspConsoleController.config, CarDspLiveState.INSTANCE.fpFetchBypassPreview());
        }
        TextView textView = carDspConsoleController.subBassValTv;
        if (textView != null) {
            textView.setText(i + "%");
        }
        carDspConsoleController.fpSyncTuneHighlights();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit buildLeftEqPane$lambda$58(CarDspConsoleController carDspConsoleController) {
        carDspConsoleController.config = carDspConsoleController.prefs.fpStoreCustomProfile(carDspConsoleController.config);
        carDspConsoleController.dirtyForHostSettings = true;
        carDspConsoleController.fpSyncTuneHighlights();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit buildLeftEqPane$lambda$59(CarDspConsoleController carDspConsoleController, int i, boolean z) {
        if (!z || carDspConsoleController.syncingSliders) {
            return Unit.INSTANCE;
        }
        carDspConsoleController.config = CarDspConfig.copy$default(carDspConsoleController.config, false, CarDspPreset.CUSTOM, null, 0.0f, 0, i, 0, 0, 0, 0, 0, 0, null, 0.0f, 0, 0, null, false, false, false, CarDspConfig.INSTANCE.fpUpcomingRevision(), null, 3145693, null);
        CarDspLiveState.INSTANCE.publishConfig(carDspConsoleController.config);
        CarDspCurveView carDspCurveView = carDspConsoleController.curveView;
        if (carDspCurveView != null) {
            carDspCurveView.updateState(carDspConsoleController.config, CarDspLiveState.INSTANCE.fpFetchBypassPreview());
        }
        TextView textView = carDspConsoleController.vocalValTv;
        if (textView != null) {
            textView.setText(i + "%");
        }
        carDspConsoleController.fpSyncTuneHighlights();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit buildLeftEqPane$lambda$60(CarDspConsoleController carDspConsoleController) {
        carDspConsoleController.config = carDspConsoleController.prefs.fpStoreCustomProfile(carDspConsoleController.config);
        carDspConsoleController.dirtyForHostSettings = true;
        carDspConsoleController.fpSyncTuneHighlights();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit buildLeftEqPane$lambda$64(CarDspConsoleController carDspConsoleController, int i, boolean z) {
        if (!z || carDspConsoleController.syncingSliders) {
            return Unit.INSTANCE;
        }
        int i2 = i + 60;
        carDspConsoleController.config = CarDspConfig.copy$default(carDspConsoleController.config, false, CarDspPreset.CUSTOM, null, 0.0f, 0, 0, i2, 0, 0, 0, 0, 0, null, 0.0f, 0, 0, null, false, false, false, CarDspConfig.INSTANCE.fpUpcomingRevision(), null, 3145661, null);
        CarDspLiveState.INSTANCE.publishConfig(carDspConsoleController.config);
        TextView textView = carDspConsoleController.widthValTv;
        if (textView != null) {
            textView.setText(i2 + "%");
        }
        carDspConsoleController.fpSyncTuneHighlights();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit buildLeftEqPane$lambda$65(CarDspConsoleController carDspConsoleController) {
        carDspConsoleController.config = carDspConsoleController.prefs.fpStoreCustomProfile(carDspConsoleController.config);
        carDspConsoleController.dirtyForHostSettings = true;
        carDspConsoleController.fpSyncTuneHighlights();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit buildLeftEqPane$lambda$66(CarDspConsoleController carDspConsoleController, int i, boolean z) {
        if (!z || carDspConsoleController.syncingSliders) {
            return Unit.INSTANCE;
        }
        carDspConsoleController.config = CarDspConfig.copy$default(carDspConsoleController.config, false, CarDspPreset.CUSTOM, null, 0.0f, 0, 0, 0, i, 0, 0, 0, 0, null, 0.0f, 0, 0, null, false, false, false, CarDspConfig.INSTANCE.fpUpcomingRevision(), null, 3145597, null);
        CarDspLiveState.INSTANCE.publishConfig(carDspConsoleController.config);
        TextView textView = carDspConsoleController.hallValTv;
        if (textView != null) {
            textView.setText(i + "%");
        }
        carDspConsoleController.fpSyncTuneHighlights();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit buildLeftEqPane$lambda$67(CarDspConsoleController carDspConsoleController) {
        carDspConsoleController.config = carDspConsoleController.prefs.fpStoreCustomProfile(carDspConsoleController.config);
        carDspConsoleController.dirtyForHostSettings = true;
        carDspConsoleController.fpSyncTuneHighlights();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit buildLeftEqPane$lambda$70(CarDspConsoleController carDspConsoleController, int i, boolean z) {
        if (!z || carDspConsoleController.syncingSliders) {
            return Unit.INSTANCE;
        }
        float f = (i - 12) * 0.5f;
        carDspConsoleController.config = CarDspConfig.copy$default(carDspConsoleController.config, false, CarDspPreset.CUSTOM, null, f, 0, 0, 0, 0, 0, 0, 0, 0, null, 0.0f, 0, 0, null, false, false, false, CarDspConfig.INSTANCE.fpUpcomingRevision(), null, 3145717, null);
        CarDspLiveState.INSTANCE.publishConfig(carDspConsoleController.config);
        TextView textView = carDspConsoleController.preampValTv;
        if (textView != null) {
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            String str = String.format(Locale.US, "%+.1f dB", Arrays.copyOf(new Object[]{Float.valueOf(f)}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            textView.setText(str);
        }
        carDspConsoleController.fpSyncTuneHighlights();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit buildLeftEqPane$lambda$71(CarDspConsoleController carDspConsoleController) {
        carDspConsoleController.config = carDspConsoleController.prefs.fpStoreCustomProfile(carDspConsoleController.config);
        carDspConsoleController.dirtyForHostSettings = true;
        carDspConsoleController.fpSyncTuneHighlights();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final LinearLayout fpComposeRhStagePane() throws NoWhenBranchMatchedException {
        boolean z;
        char c;
        String str;
        LinearLayout linearLayoutFpTileContainer = fpTileContainer();
        LinearLayout linearLayoutBuildSectionHeader$default = buildSectionHeader$default(this, this.isZh ? "座舱声场聚焦（点击座位 / 拖动焦点）" : "Cabin Soundstage Focus", null, 2, null);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        layoutParams.bottomMargin = dp(8);
        Unit unit = Unit.INSTANCE;
        linearLayoutFpTileContainer.addView(linearLayoutBuildSectionHeader$default, layoutParams);
        CarDspCabinStageView carDspCabinStageView = new CarDspCabinStageView(this.activity, this.night, this.isZh, new Function1() { // from class: com.zcplay.ext.cardsp.CarDspConsoleController$$ExternalSyntheticLambda16
            public final Object invoke(Object obj) {
                return CarDspConsoleController.buildRightStagePane$lambda$74(this.f$0, (ListeningSeatMode) obj);
            }
        }, new Function2() { // from class: com.zcplay.ext.cardsp.CarDspConsoleController$$ExternalSyntheticLambda17
            public final Object invoke(Object obj, Object obj2) {
                return CarDspConsoleController.buildRightStagePane$lambda$75(this.f$0, ((Integer) obj).intValue(), ((Integer) obj2).intValue());
            }
        }, new Function0() { // from class: com.zcplay.ext.cardsp.CarDspConsoleController$$ExternalSyntheticLambda18
            public final Object invoke() {
                return CarDspConsoleController.buildRightStagePane$lambda$76(this.f$0);
            }
        });
        this.cabinView = carDspCabinStageView;
        linearLayoutFpTileContainer.addView(carDspCabinStageView, new LinearLayout.LayoutParams(-1, dp(180)));
        LinearLayout linearLayout = new LinearLayout(this.activity);
        linearLayout.setOrientation(0);
        linearLayout.setGravity(16);
        Iterator it = ListeningSeatMode.getEntries().iterator();
        while (true) {
            z = true;
            if (!it.hasNext()) {
                break;
            }
            final ListeningSeatMode listeningSeatMode = (ListeningSeatMode) it.next();
            TextView textViewFpPillCtrl = fpPillCtrl(listeningSeatMode.label(this.isZh), listeningSeatMode == this.config.fpFetchSeatProfile(), 10, 13.0f, new Function0() { // from class: com.zcplay.ext.cardsp.CarDspConsoleController$$ExternalSyntheticLambda19
                public final Object invoke() {
                    return CarDspConsoleController.buildRightStagePane$lambda$78(this.f$0, listeningSeatMode);
                }
            });
            this.seatChips.put(listeningSeatMode, textViewFpPillCtrl);
            TextView textView = textViewFpPillCtrl;
            LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(0, dp(36), 1.0f);
            if (listeningSeatMode != CollectionsKt.last(ListeningSeatMode.getEntries())) {
                layoutParams2.setMarginEnd(dp(6));
            }
            Unit unit2 = Unit.INSTANCE;
            linearLayout.addView(textView, layoutParams2);
        }
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams3.topMargin = dp(8);
        Unit unit3 = Unit.INSTANCE;
        linearLayoutFpTileContainer.addView(linearLayout, layoutParams3);
        Triple<LinearLayout, SeekBar, TextView> tripleFpComposeSliderCell = fpComposeSliderCell(this.isZh ? "声程差延时微调（左/右门对齐）" : "Time-Alignment Delay", 70, new Function2() { // from class: com.zcplay.ext.cardsp.CarDspConsoleController$$ExternalSyntheticLambda20
            public final Object invoke(Object obj, Object obj2) {
                return CarDspConsoleController.buildRightStagePane$lambda$81(this.f$0, ((Integer) obj).intValue(), ((Boolean) obj2).booleanValue());
            }
        }, new Function0() { // from class: com.zcplay.ext.cardsp.CarDspConsoleController$$ExternalSyntheticLambda21
            public final Object invoke() {
                return CarDspConsoleController.buildRightStagePane$lambda$82(this.f$0);
            }
        });
        LinearLayout linearLayout2 = (LinearLayout) tripleFpComposeSliderCell.component1();
        SeekBar seekBar = (SeekBar) tripleFpComposeSliderCell.component2();
        TextView textView2 = (TextView) tripleFpComposeSliderCell.component3();
        this.delaySeek = seekBar;
        this.delayValTv = textView2;
        LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams4.topMargin = dp(8);
        Unit unit4 = Unit.INSTANCE;
        linearLayoutFpTileContainer.addView(linearLayout2, layoutParams4);
        LinearLayout linearLayout3 = new LinearLayout(this.activity);
        linearLayout3.setOrientation(0);
        linearLayout3.setGravity(16);
        TextView textView3 = new TextView(this.activity);
        textView3.setText(this.isZh ? "随速音量补偿" : "Speed Volume Compensation");
        textView3.setTextColor(this.textPrimary);
        textView3.setTextSize(2, 14.0f);
        textView3.setTypeface(Typeface.create("sans-serif-medium", 1));
        linearLayout3.addView(textView3, new LinearLayout.LayoutParams(0, -2, 1.0f));
        TextView textView4 = new TextView(this.activity);
        textView4.setTextColor(this.accentCyan);
        textView4.setTextSize(2, 12.5f);
        this.svcStatusTv = textView4;
        linearLayout3.addView(textView4);
        LinearLayout.LayoutParams layoutParams5 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams5.topMargin = dp(8);
        Unit unit5 = Unit.INSTANCE;
        linearLayoutFpTileContainer.addView(linearLayout3, layoutParams5);
        LinearLayout linearLayout4 = new LinearLayout(this.activity);
        linearLayout4.setOrientation(0);
        for (final SvcMode svcMode : SvcMode.getEntries()) {
            int i = WhenMappings.$EnumSwitchMapping$0[svcMode.ordinal()];
            if (i != z) {
                c = 2;
                if (i == 2) {
                    str = this.isZh ? "轻度" : "Low";
                } else if (i == 3) {
                    str = this.isZh ? "标准" : "Med";
                } else {
                    if (i != 4) {
                        throw new NoWhenBranchMatchedException();
                    }
                    str = this.isZh ? "强劲" : "High";
                }
            } else {
                c = 2;
                str = this.isZh ? "关" : "Off";
            }
            boolean z2 = z;
            TextView textViewFpPillCtrl2 = fpPillCtrl(str, svcMode == this.config.fpFetchSvcProfile() ? z : false, 10, 13.0f, new Function0() { // from class: com.zcplay.ext.cardsp.CarDspConsoleController$$ExternalSyntheticLambda22
                public final Object invoke() {
                    return CarDspConsoleController.buildRightStagePane$lambda$89(this.f$0, svcMode);
                }
            });
            this.svcChips.put(svcMode, textViewFpPillCtrl2);
            TextView textView5 = textViewFpPillCtrl2;
            LinearLayout.LayoutParams layoutParams6 = new LinearLayout.LayoutParams(0, dp(34), 1.0f);
            if (svcMode != CollectionsKt.last(SvcMode.getEntries())) {
                layoutParams6.setMarginEnd(dp(6));
            }
            Unit unit6 = Unit.INSTANCE;
            linearLayout4.addView(textView5, layoutParams6);
            z = z2;
        }
        LinearLayout.LayoutParams layoutParams7 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams7.topMargin = dp(6);
        Unit unit7 = Unit.INSTANCE;
        linearLayoutFpTileContainer.addView(linearLayout4, layoutParams7);
        TextView textViewFpPillCtrl3 = fpPillCtrl("", this.config.fpFetchSoftLimiterEnabled(), 12, 13.5f, new Function0() { // from class: com.zcplay.ext.cardsp.CarDspConsoleController$$ExternalSyntheticLambda23
            public final Object invoke() {
                return CarDspConsoleController.buildRightStagePane$lambda$92(this.f$0);
            }
        });
        this.limiterBtn = textViewFpPillCtrl3;
        LinearLayout.LayoutParams layoutParams8 = new LinearLayout.LayoutParams(-1, dp(38));
        layoutParams8.topMargin = dp(8);
        Unit unit8 = Unit.INSTANCE;
        linearLayoutFpTileContainer.addView(textViewFpPillCtrl3, layoutParams8);
        TextView textViewFpPillCtrl4 = fpPillCtrl("", this.config.fpFetchLfeStackGuardEnabled(), 12, 13.5f, new Function0() { // from class: com.zcplay.ext.cardsp.CarDspConsoleController$$ExternalSyntheticLambda24
            public final Object invoke() {
                return CarDspConsoleController.buildRightStagePane$lambda$94(this.f$0);
            }
        });
        this.lfeGuardBtn = textViewFpPillCtrl4;
        LinearLayout.LayoutParams layoutParams9 = new LinearLayout.LayoutParams(-1, dp(38));
        layoutParams9.topMargin = dp(6);
        Unit unit9 = Unit.INSTANCE;
        linearLayoutFpTileContainer.addView(textViewFpPillCtrl4, layoutParams9);
        return linearLayoutFpTileContainer;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit buildRightStagePane$lambda$74(CarDspConsoleController carDspConsoleController, ListeningSeatMode listeningSeatMode) {
        Intrinsics.checkNotNullParameter(listeningSeatMode, "seat");
        carDspConsoleController.config = carDspConsoleController.prefs.fpStoreSpec(CarDspConfig.copy$default(carDspConsoleController.config, false, null, null, 0.0f, 0, 0, 0, 0, 0, 0, 0, 0, listeningSeatMode, 0.0f, 0, 0, null, false, false, false, 0, null, 4141055, null));
        carDspConsoleController.dirtyForHostSettings = true;
        carDspConsoleController.fpSyncEveryControls();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit buildRightStagePane$lambda$75(CarDspConsoleController carDspConsoleController, int i, int i2) {
        carDspConsoleController.config = CarDspConfig.copy$default(carDspConsoleController.config, false, null, null, 0.0f, 0, 0, 0, 0, 0, 0, 0, 0, null, 0.0f, i, i2, null, false, false, false, CarDspConfig.INSTANCE.fpUpcomingRevision(), null, 3096575, null);
        CarDspLiveState.INSTANCE.publishConfig(carDspConsoleController.config);
        CarDspCabinStageView carDspCabinStageView = carDspConsoleController.cabinView;
        if (carDspCabinStageView != null) {
            carDspCabinStageView.updateConfig(carDspConsoleController.config);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit buildRightStagePane$lambda$76(CarDspConsoleController carDspConsoleController) {
        carDspConsoleController.config = carDspConsoleController.prefs.fpStoreSpec(carDspConsoleController.config);
        carDspConsoleController.dirtyForHostSettings = true;
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit buildRightStagePane$lambda$78(CarDspConsoleController carDspConsoleController, ListeningSeatMode listeningSeatMode) {
        carDspConsoleController.config = carDspConsoleController.prefs.fpStoreSpec(CarDspConfig.copy$default(carDspConsoleController.config, false, null, null, 0.0f, 0, 0, 0, 0, 0, 0, 0, 0, listeningSeatMode, 0.0f, 0, 0, null, false, false, false, 0, null, 4141055, null));
        carDspConsoleController.dirtyForHostSettings = true;
        carDspConsoleController.fpSyncEveryControls();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit buildRightStagePane$lambda$81(CarDspConsoleController carDspConsoleController, int i, boolean z) {
        if (!z || carDspConsoleController.syncingSliders) {
            return Unit.INSTANCE;
        }
        float f = i * 0.05f;
        carDspConsoleController.config = CarDspConfig.copy$default(carDspConsoleController.config, false, null, null, 0.0f, 0, 0, 0, 0, 0, 0, 0, 0, null, f, 0, 0, null, false, false, false, CarDspConfig.INSTANCE.fpUpcomingRevision(), null, 3137535, null);
        CarDspLiveState.INSTANCE.publishConfig(carDspConsoleController.config);
        TextView textView = carDspConsoleController.delayValTv;
        if (textView != null) {
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            String str = String.format(Locale.US, "%.2f ms", Arrays.copyOf(new Object[]{Float.valueOf(f)}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            textView.setText(str);
        }
        CarDspCabinStageView carDspCabinStageView = carDspConsoleController.cabinView;
        if (carDspCabinStageView != null) {
            carDspCabinStageView.updateConfig(carDspConsoleController.config);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit buildRightStagePane$lambda$82(CarDspConsoleController carDspConsoleController) {
        carDspConsoleController.config = carDspConsoleController.prefs.fpStoreSpec(carDspConsoleController.config);
        carDspConsoleController.dirtyForHostSettings = true;
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit buildRightStagePane$lambda$89(CarDspConsoleController carDspConsoleController, SvcMode svcMode) {
        carDspConsoleController.config = carDspConsoleController.prefs.fpStoreSpec(CarDspConfig.copy$default(carDspConsoleController.config, false, null, null, 0.0f, 0, 0, 0, 0, 0, 0, 0, 0, null, 0.0f, 0, 0, svcMode, false, false, false, 0, null, 4128767, null));
        carDspConsoleController.dirtyForHostSettings = true;
        carDspConsoleController.fpSyncEveryControls();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit buildRightStagePane$lambda$92(CarDspConsoleController carDspConsoleController) {
        CarDspPrefs carDspPrefs = carDspConsoleController.prefs;
        CarDspConfig carDspConfig = carDspConsoleController.config;
        carDspConsoleController.config = carDspPrefs.fpStoreSpec(CarDspConfig.copy$default(carDspConfig, false, null, null, 0.0f, 0, 0, 0, 0, 0, 0, 0, 0, null, 0.0f, 0, 0, null, !carDspConfig.fpFetchSoftLimiterEnabled(), false, false, 0, null, 4063231, null));
        carDspConsoleController.dirtyForHostSettings = true;
        carDspConsoleController.fpSyncEveryControls();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit buildRightStagePane$lambda$94(CarDspConsoleController carDspConsoleController) {
        CarDspPrefs carDspPrefs = carDspConsoleController.prefs;
        CarDspConfig carDspConfig = carDspConsoleController.config;
        carDspConsoleController.config = carDspPrefs.fpStoreSpec(CarDspConfig.copy$default(carDspConfig, false, null, null, 0.0f, 0, 0, 0, 0, 0, 0, 0, 0, null, 0.0f, 0, 0, null, false, !carDspConfig.fpFetchLfeStackGuardEnabled(), false, 0, null, 3932159, null));
        carDspConsoleController.dirtyForHostSettings = true;
        carDspConsoleController.fpSyncEveryControls();
        return Unit.INSTANCE;
    }

    private final void fpSyncEveryControls() {
        String str;
        String str2;
        String str3;
        String str4;
        this.syncingSliders = true;
        try {
            boolean zFpFetchBypassPreview = CarDspLiveState.INSTANCE.fpFetchBypassPreview();
            CarDspCurveView carDspCurveView = this.curveView;
            if (carDspCurveView != null) {
                carDspCurveView.updateState(this.config, zFpFetchBypassPreview);
            }
            CarDspCabinStageView carDspCabinStageView = this.cabinView;
            if (carDspCabinStageView != null) {
                carDspCabinStageView.updateConfig(this.config);
            }
            fpSyncTuneHighlights();
            for (Map.Entry<ListeningSeatMode, TextView> entry : this.seatChips.entrySet()) {
                styleChip$default(this, entry.getValue(), entry.getKey() == this.config.fpFetchSeatProfile(), false, 10, 4, null);
            }
            for (Map.Entry<SvcMode, TextView> entry2 : this.svcChips.entrySet()) {
                styleChip$default(this, entry2.getValue(), entry2.getKey() == this.config.fpFetchSvcProfile(), false, 10, 4, null);
            }
            TextView textView = this.abBtn;
            if (textView != null) {
                if (zFpFetchBypassPreview) {
                    str4 = this.isZh ? "A/B 原声直通中" : "A/B Bypassed";
                } else {
                    str4 = this.isZh ? "A/B 调音生效" : "A/B Active";
                }
                textView.setText(str4);
                fpOpStyleChip(textView, zFpFetchBypassPreview, zFpFetchBypassPreview, 12);
            }
            TextView textView2 = this.enableBtn;
            if (textView2 != null) {
                if (this.config.getEnabled()) {
                    str3 = this.isZh ? "声学引擎 开" : "Engine ON";
                } else {
                    str3 = this.isZh ? "声学引擎 关" : "Engine OFF";
                }
                textView2.setText(str3);
                styleChip$default(this, textView2, this.config.getEnabled(), false, 12, 4, null);
            }
            TextView textView3 = this.limiterBtn;
            if (textView3 != null) {
                if (this.config.fpFetchSoftLimiterEnabled()) {
                    str2 = this.isZh ? "防破音保护：已开启（大动态零失真）" : "Distortion Protection: ON";
                } else {
                    str2 = this.isZh ? "防破音保护：已关闭" : "Distortion Protection: OFF";
                }
                textView3.setText(str2);
                styleChip$default(this, textView3, this.config.fpFetchSoftLimiterEnabled(), false, 12, 4, null);
            }
            TextView textView4 = this.lfeGuardBtn;
            if (textView4 != null) {
                if (this.config.fpFetchLfeStackGuardEnabled()) {
                    str = this.isZh ? "多声道低频防叠加 · 已开启" : "Multichannel LFE Guard: ON";
                } else {
                    str = this.isZh ? "多声道低频防叠加 · 已关闭" : "Multichannel LFE Guard: OFF";
                }
                textView4.setText(str);
                styleChip$default(this, textView4, this.config.fpFetchLfeStackGuardEnabled(), false, 12, 4, null);
            }
            SeekBar seekBar = this.subBassSeek;
            if (seekBar != null) {
                seekBar.setProgress(this.config.fpFetchSubBassPercent());
            }
            TextView textView5 = this.subBassValTv;
            if (textView5 != null) {
                textView5.setText(this.config.fpFetchSubBassPercent() + "%");
            }
            SeekBar seekBar2 = this.vocalSeek;
            if (seekBar2 != null) {
                seekBar2.setProgress(this.config.fpFetchVocalClarityPercent());
            }
            TextView textView6 = this.vocalValTv;
            if (textView6 != null) {
                textView6.setText(this.config.fpFetchVocalClarityPercent() + "%");
            }
            SeekBar seekBar3 = this.widthSeek;
            if (seekBar3 != null) {
                seekBar3.setProgress(RangesKt.coerceIn(this.config.fpFetchStageSpanPercent() - 60, 0, 80));
            }
            TextView textView7 = this.widthValTv;
            if (textView7 != null) {
                textView7.setText(this.config.fpFetchStageSpanPercent() + "%");
            }
            SeekBar seekBar4 = this.hallSeek;
            if (seekBar4 != null) {
                seekBar4.setProgress(RangesKt.coerceIn(this.config.fpFetchHallAmbiencePercent(), 0, 100));
            }
            TextView textView8 = this.hallValTv;
            if (textView8 != null) {
                textView8.setText(this.config.fpFetchHallAmbiencePercent() + "%");
            }
            SeekBar seekBar5 = this.preampSeek;
            if (seekBar5 != null) {
                seekBar5.setProgress(RangesKt.coerceIn(MathKt.roundToInt(this.config.fpFetchPreampDb() * 2.0f) + 12, 0, 24));
            }
            TextView textView9 = this.preampValTv;
            if (textView9 != null) {
                StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                String str5 = String.format(Locale.US, "%+.1f dB", Arrays.copyOf(new Object[]{Float.valueOf(this.config.fpFetchPreampDb())}, 1));
                Intrinsics.checkNotNullExpressionValue(str5, "format(...)");
                textView9.setText(str5);
            }
            SeekBar seekBar6 = this.delaySeek;
            if (seekBar6 != null) {
                seekBar6.setProgress(RangesKt.coerceIn(MathKt.roundToInt(this.config.fpFetchDriverWaitMs() / 0.05f), 0, 70));
            }
            TextView textView10 = this.delayValTv;
            if (textView10 != null) {
                StringCompanionObject stringCompanionObject2 = StringCompanionObject.INSTANCE;
                String str6 = String.format(Locale.US, "%.2f ms", Arrays.copyOf(new Object[]{Float.valueOf(this.config.fpFetchDriverWaitMs())}, 1));
                Intrinsics.checkNotNullExpressionValue(str6, "format(...)");
                textView10.setText(str6);
            }
            this.syncingSliders = false;
            fpSyncLiveMeters();
        } catch (Throwable th) {
            this.syncingSliders = false;
            throw th;
        }
    }

    private final void fpSyncTuneHighlights() {
        final TextView textView;
        for (Map.Entry<CarDspPreset, TextView> entry : this.presetChips.entrySet()) {
            styleChip$default(this, entry.getValue(), entry.getKey() == this.config.getPreset(), false, 12, 4, null);
        }
        final HorizontalScrollView horizontalScrollView = this.presetStripScroll;
        if (horizontalScrollView == null || (textView = this.presetChips.get(this.config.getPreset())) == null) {
            return;
        }
        horizontalScrollView.post(new Runnable() { // from class: com.zcplay.ext.cardsp.CarDspConsoleController$$ExternalSyntheticLambda30
            @Override // java.lang.Runnable
            public final void run() {
                CarDspConsoleController.refreshPresetHighlights$lambda$100(horizontalScrollView, textView);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void refreshPresetHighlights$lambda$100(HorizontalScrollView horizontalScrollView, TextView textView) {
        int width = horizontalScrollView.getWidth();
        if (width <= 0) {
            return;
        }
        horizontalScrollView.smoothScrollTo(RangesKt.coerceAtLeast(textView.getLeft() - ((width - textView.getWidth()) / 2), 0), 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void fpSyncLiveMeters() {
        String str;
        String str2;
        TextView textView;
        String str3;
        String str4;
        String str5;
        CarDspLiveTelemetry carDspLiveTelemetryFpFetchTelemetry = CarDspLiveState.INSTANCE.fpFetchTelemetry();
        boolean zIsAudioActive$default = CarDspLiveTelemetry.isAudioActive$default(carDspLiveTelemetryFpFetchTelemetry, 0L, 1, null);
        int activeChannels = carDspLiveTelemetryFpFetchTelemetry.getActiveChannels();
        if (activeChannels == 0) {
            str = "--";
        } else if (activeChannels == 2) {
            str = "2.0";
        } else if (activeChannels == 6) {
            str = "5.1";
        } else if (activeChannels == 8) {
            str = "7.1";
        } else if (activeChannels == 12) {
            str = "7.1.4";
        } else {
            str = carDspLiveTelemetryFpFetchTelemetry.getActiveChannels() + "ch";
        }
        if (!this.config.getEnabled()) {
            str2 = this.isZh ? "已关闭" : "Off";
        } else if (CarDspLiveState.INSTANCE.fpFetchBypassPreview()) {
            str2 = this.isZh ? "A/B 原声对比中" : "A/B Bypass";
        } else if (zIsAudioActive$default) {
            str2 = this.isZh ? "实时声学处理中" : "Active";
        } else {
            str2 = this.isZh ? "待机（播放音乐自动激活）" : "Idle";
        }
        TextView textView2 = this.streamBadgeTv;
        if (textView2 != null) {
            if (zIsAudioActive$default) {
                str5 = (carDspLiveTelemetryFpFetchTelemetry.getSampleRateHz() / 1000) + "kHz · " + str + " · " + str2;
            } else {
                str5 = str2;
            }
            textView2.setText(str5);
        }
        float limiterGainReductionDb = carDspLiveTelemetryFpFetchTelemetry.getLimiterGainReductionDb();
        TextView textView3 = this.meterStatusTv;
        if (textView3 != null) {
            textView3.setTextColor((!zIsAudioActive$default || limiterGainReductionDb < 4.0f) ? this.accentCyan : this.warnAmber);
        }
        TextView textView4 = this.meterStatusTv;
        if (textView4 != null) {
            if (zIsAudioActive$default) {
                String str6 = str + " · " + (carDspLiveTelemetryFpFetchTelemetry.getSampleRateHz() / 1000) + "kHz";
                StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                String str7 = String.format(Locale.US, "%s · IN %.1f → OUT %.1f dBFS", Arrays.copyOf(new Object[]{str6, Float.valueOf(carDspLiveTelemetryFpFetchTelemetry.getInputPeakDb()), Float.valueOf(carDspLiveTelemetryFpFetchTelemetry.getOutputPeakDb())}, 3));
                Intrinsics.checkNotNullExpressionValue(str7, "format(...)");
                if (limiterGainReductionDb >= 0.2f) {
                    String str8 = this.isZh ? "防破音" : "GR";
                    StringCompanionObject stringCompanionObject2 = StringCompanionObject.INSTANCE;
                    String str9 = String.format(Locale.US, "%.1f", Arrays.copyOf(new Object[]{Float.valueOf(limiterGainReductionDb)}, 1));
                    Intrinsics.checkNotNullExpressionValue(str9, "format(...)");
                    str7 = str7 + " · " + str8 + " -" + str9 + " dB";
                }
                str4 = str7;
            } else {
                str4 = this.isZh ? "播放音乐后显示声道与实时频谱" : "Play audio for channel info & spectrum";
            }
            textView4.setText(str4);
        }
        if (zIsAudioActive$default && this.config.fpFetchLfeStackGuardEnabled() && carDspLiveTelemetryFpFetchTelemetry.getBassGuardActive()) {
            TextView textView5 = this.lfeGuardBtn;
            if (textView5 != null) {
                StringCompanionObject stringCompanionObject3 = StringCompanionObject.INSTANCE;
                String str10 = String.format(Locale.US, this.isZh ? "防叠加 · 58 / 115 Hz 衰减 %.1f / %.1f dB" : "Bass guard · 58 / 115 Hz cut %.1f / %.1f dB", Arrays.copyOf(new Object[]{Float.valueOf(carDspLiveTelemetryFpFetchTelemetry.getCut58Db()), Float.valueOf(carDspLiveTelemetryFpFetchTelemetry.getCut115Db())}, 2));
                Intrinsics.checkNotNullExpressionValue(str10, "format(...)");
                textView5.setText(str10);
            }
        } else if (this.config.fpFetchLfeStackGuardEnabled() && (textView = this.lfeGuardBtn) != null) {
            textView.setText(this.isZh ? "多声道低频防叠加 · 已开启" : "Multichannel LFE Guard: ON");
        }
        int iRoundToInt = MathKt.roundToInt(CarDspLiveState.INSTANCE.fpFetchLiveVelKmh());
        TextView textView6 = this.svcStatusTv;
        if (textView6 != null) {
            if (this.config.fpFetchSvcProfile() == SvcMode.OFF) {
                str3 = this.isZh ? "未启用" : "Off";
            } else if (CarDspLiveState.INSTANCE.fpFetchLiveVelReceived() || iRoundToInt > 0) {
                StringCompanionObject stringCompanionObject4 = StringCompanionObject.INSTANCE;
                String str11 = String.format(Locale.US, "%d km/h · %+.1f dB", Arrays.copyOf(new Object[]{Integer.valueOf(iRoundToInt), Float.valueOf(carDspLiveTelemetryFpFetchTelemetry.getActiveSvcBoostDb())}, 2));
                Intrinsics.checkNotNullExpressionValue(str11, "format(...)");
                str3 = str11;
            } else {
                str3 = this.isZh ? "等待车速遥测" : "Awaiting speed";
            }
            textView6.setText(str3);
        }
        CarDspCurveView carDspCurveView = this.curveView;
        if (carDspCurveView != null) {
            carDspCurveView.invalidate();
        }
        if (carDspLiveTelemetryFpFetchTelemetry.getActiveChannels() != this.lastCabinChannels) {
            this.lastCabinChannels = carDspLiveTelemetryFpFetchTelemetry.getActiveChannels();
            CarDspCabinStageView carDspCabinStageView = this.cabinView;
            if (carDspCabinStageView != null) {
                carDspCabinStageView.invalidate();
            }
        }
    }

    private final LinearLayout fpTileContainer() {
        LinearLayout linearLayout = new LinearLayout(this.activity);
        linearLayout.setOrientation(1);
        linearLayout.setPadding(dp(18), dp(12), dp(18), dp(12));
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(this.cardFill);
        gradientDrawable.setStroke(RangesKt.coerceAtLeast(dp(1), 1), this.cardStroke);
        gradientDrawable.setCornerRadius(dp(20));
        linearLayout.setBackground(gradientDrawable);
        return linearLayout;
    }

    private final Triple<LinearLayout, SeekBar, TextView> fpComposeSliderCell(String str, int i, final Function2<? super Integer, ? super Boolean, Unit> function2, final Function0<Unit> function0) {
        LinearLayout linearLayout = new LinearLayout(this.activity);
        linearLayout.setOrientation(1);
        LinearLayout linearLayout2 = new LinearLayout(this.activity);
        linearLayout2.setOrientation(0);
        linearLayout2.setGravity(16);
        TextView textView = new TextView(this.activity);
        textView.setText(str);
        textView.setTextColor(this.textMuted);
        textView.setTextSize(2, 13.5f);
        textView.setTypeface(Typeface.create("sans-serif-medium", 0));
        linearLayout2.addView(textView, new LinearLayout.LayoutParams(0, -2, 1.0f));
        TextView textView2 = new TextView(this.activity);
        textView2.setTextColor(this.accentGold);
        textView2.setTextSize(2, 14.0f);
        textView2.setTypeface(Typeface.create("sans-serif-medium", 1));
        linearLayout2.addView(textView2);
        linearLayout.addView(linearLayout2, new LinearLayout.LayoutParams(-1, -2));
        SeekBar seekBar = new SeekBar(this.activity);
        seekBar.setMax(i);
        seekBar.setProgressTintList(ColorStateList.valueOf(this.accentGold));
        seekBar.setThumbTintList(ColorStateList.valueOf(this.night ? -865890 : this.accentGold));
        seekBar.setProgressBackgroundTintList(ColorStateList.valueOf(this.night ? 987030516 : 979925648));
        seekBar.setPadding(dp(8), dp(2), dp(8), dp(2));
        seekBar.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() { // from class: com.zcplay.ext.cardsp.CarDspConsoleController$buildSliderCell$seek$1$1
            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onStartTrackingTouch(SeekBar seekBar2) {
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onProgressChanged(SeekBar seekBar2, int progress, boolean fromUser) {
                function2.invoke(Integer.valueOf(progress), Boolean.valueOf(fromUser));
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onStopTrackingTouch(SeekBar seekBar2) {
                function0.invoke();
            }
        });
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        layoutParams.topMargin = dp(2);
        Unit unit = Unit.INSTANCE;
        linearLayout.addView(seekBar, layoutParams);
        return new Triple<>(linearLayout, seekBar, textView2);
    }

    static /* synthetic */ TextView pillButton$default(CarDspConsoleController carDspConsoleController, String str, boolean z, int i, float f, Function0 function0, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            i = 12;
        }
        int i3 = i;
        if ((i2 & 8) != 0) {
            f = 14.0f;
        }
        return carDspConsoleController.fpPillCtrl(str, z, i3, f, function0);
    }

    private final TextView fpPillCtrl(String str, boolean z, int i, float f, final Function0<Unit> function0) {
        TextView textView = new TextView(this.activity);
        textView.setText(str);
        textView.setTextSize(2, f);
        textView.setTypeface(Typeface.create("sans-serif-medium", 1));
        textView.setGravity(17);
        textView.setSingleLine(true);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setPadding(dp(14), 0, dp(14), 0);
        textView.setClickable(true);
        textView.setFocusable(true);
        styleChip$default(this, textView, z, false, i, 4, null);
        textView.setOnClickListener(new View.OnClickListener() { // from class: com.zcplay.ext.cardsp.CarDspConsoleController$$ExternalSyntheticLambda15
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                function0.invoke();
            }
        });
        return textView;
    }

    static /* synthetic */ void styleChip$default(CarDspConsoleController carDspConsoleController, TextView textView, boolean z, boolean z2, int i, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            z2 = false;
        }
        if ((i2 & 8) != 0) {
            i = 14;
        }
        carDspConsoleController.fpOpStyleChip(textView, z, z2, i);
    }

    private final void fpOpStyleChip(TextView textView, boolean z, boolean z2, int i) {
        float fDp = dp(i);
        int iCoerceAtLeast = RangesKt.coerceAtLeast(dp(1), 1);
        if (z && z2) {
            textView.setTextColor(Color.parseColor("#1A1209"));
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setColor(this.warnAmber);
            gradientDrawable.setStroke(iCoerceAtLeast, -2130844022);
            gradientDrawable.setCornerRadius(fDp);
            textView.setBackground(gradientDrawable);
            return;
        }
        if (z) {
            textView.setTextColor(this.primaryTextDark);
            GradientDrawable gradientDrawable2 = new GradientDrawable(GradientDrawable.Orientation.TL_BR, new int[]{-996961, -1658752, -2383762});
            gradientDrawable2.setStroke(iCoerceAtLeast, 1509941951);
            gradientDrawable2.setCornerRadius(fDp);
            textView.setBackground(gradientDrawable2);
            return;
        }
        textView.setTextColor(this.textPrimary);
        GradientDrawable gradientDrawable3 = new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, this.night ? new int[]{-701877699, -702470094} : new int[]{-553648129, -991170314});
        gradientDrawable3.setStroke(iCoerceAtLeast, this.night ? 584377332 : 814325944);
        gradientDrawable3.setCornerRadius(fDp);
        textView.setBackground(gradientDrawable3);
    }

    /* JADX INFO: compiled from: CarDspConsoleActivityDelegate.kt */
    @Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0002\u0018\u00002\u00020\u0001B?\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00060\b\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\u000fH\u0016J\u0010\u0010\u0010\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\u0011H\u0016J\u0010\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u0014H\u0014J\b\u0010\u0015\u001a\u00020\u0006H\u0014R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00060\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lcom/zcplay/ext/cardsp/CarDspConsoleController$ConsoleOverlayContainer;", "Landroid/widget/FrameLayout;", "context", "Landroid/content/Context;", "onBackRequested", "Lkotlin/Function0;", "", "onWindowVisibleChanged", "Lkotlin/Function1;", "", "onDetached", "<init>", "(Landroid/content/Context;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;)V", "onTouchEvent", "event", "Landroid/view/MotionEvent;", "dispatchKeyEvent", "Landroid/view/KeyEvent;", "onWindowVisibilityChanged", "visibility", "", "onDetachedFromWindow", CarDspExtensionPlugin.MODULE_ID}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final class ConsoleOverlayContainer extends FrameLayout {
        private final Function0<Unit> onBackRequested;
        private final Function0<Unit> onDetached;
        private final Function1<Boolean, Unit> onWindowVisibleChanged;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public ConsoleOverlayContainer(Context context, Function0<Unit> function0, Function1<? super Boolean, Unit> function1, Function0<Unit> function2) {
            super(context);
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(function0, "onBackRequested");
            Intrinsics.checkNotNullParameter(function1, "onWindowVisibleChanged");
            Intrinsics.checkNotNullParameter(function2, "onDetached");
            this.onBackRequested = function0;
            this.onWindowVisibleChanged = function1;
            this.onDetached = function2;
            setClickable(true);
            setFocusable(true);
            setFocusableInTouchMode(true);
            setElevation(context.getResources().getDisplayMetrics().density * 32.0f);
        }

        @Override // android.view.View
        public boolean onTouchEvent(MotionEvent event) {
            Intrinsics.checkNotNullParameter(event, "event");
            if (hasFocus()) {
                return true;
            }
            requestFocus();
            return true;
        }

        @Override // android.view.ViewGroup, android.view.View
        public boolean dispatchKeyEvent(KeyEvent event) {
            Intrinsics.checkNotNullParameter(event, "event");
            if (event.getKeyCode() == 4) {
                if (event.getAction() == 0 && event.getRepeatCount() == 0) {
                    return true;
                }
                if (event.getAction() == 1) {
                    this.onBackRequested.invoke();
                    return true;
                }
            }
            return super.dispatchKeyEvent(event);
        }

        @Override // android.view.View
        protected void onWindowVisibilityChanged(int visibility) {
            super.onWindowVisibilityChanged(visibility);
            this.onWindowVisibleChanged.invoke(Boolean.valueOf(visibility == 0));
        }

        @Override // android.view.ViewGroup, android.view.View
        protected void onDetachedFromWindow() {
            super.onDetachedFromWindow();
            this.onDetached.invoke();
        }
    }

    /* JADX INFO: compiled from: CarDspConsoleActivityDelegate.kt */
    @Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0000¢\u0006\u0002\b\u0010J'\u0010\u0011\u001a\u00020\u000b2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0015H\u0000¢\u0006\u0002\b\u0017J\u001d\u0010\u0018\u001a\u00020\r2\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001cH\u0000¢\u0006\u0002\b\u001dJ\r\u0010\u001e\u001a\u00020\u000bH\u0000¢\u0006\u0002\b\u001fR\u000e\u0010\u0004\u001a\u00020\u0005X\u0080T¢\u0006\u0002\n\u0000R\u0016\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006 "}, d2 = {"Lcom/zcplay/ext/cardsp/CarDspConsoleController$Companion;", "", "<init>", "()V", "MODAL_BACK_TRIGGER_TAG", "", "activeOverlayRef", "Ljava/lang/ref/WeakReference;", "Landroid/view/View;", "activeDismissAction", "Lkotlin/Function0;", "", "resolveHostNightMode", "", "context", "Landroid/content/Context;", "resolveHostNightMode$ext_car_dsp_eq", "applyImmersiveWindow", "window", "Landroid/view/Window;", "bgTop", "", "bgBot", "applyImmersiveWindow$ext_car_dsp_eq", "showModalDialog", "hostActivity", "Landroid/app/Activity;", "host", "Lcom/zcplay/plugin/sdk/PluginRuntimeHost;", "showModalDialog$ext_car_dsp_eq", "dismissModalDialog", "dismissModalDialog$ext_car_dsp_eq", CarDspExtensionPlugin.MODULE_ID}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final boolean resolveHostNightMode$ext_car_dsp_eq(Context context) throws IllegalAccessException, NoSuchMethodException, InvocationTargetException {
            Intrinsics.checkNotNullParameter(context, "context");
            try {
                Result.Companion companion = Result.Companion;
                Companion companion2 = this;
                Object objInvoke = context.getClass().getMethod("getCurrentAppNight", null).invoke(context, null);
                if (objInvoke instanceof Boolean) {
                    return ((Boolean) objInvoke).booleanValue();
                }
                Result.constructor-impl(Unit.INSTANCE);
                return (context.getResources().getConfiguration().uiMode & 48) == 32;
            } catch (Throwable th) {
                Result.Companion companion3 = Result.Companion;
                Result.constructor-impl(ResultKt.createFailure(th));
            }
        }

        public final void applyImmersiveWindow$ext_car_dsp_eq(Window window, int bgTop, int bgBot) {
            Unit insetsController;
            if (window == null) {
                return;
            }
            try {
                Result.Companion companion = Result.Companion;
                Companion companion2 = this;
                if (Build.VERSION.SDK_INT >= 28) {
                    WindowManager.LayoutParams attributes = window.getAttributes();
                    attributes.layoutInDisplayCutoutMode = 1;
                    window.setAttributes(attributes);
                }
                window.addFlags(Integer.MIN_VALUE);
                window.setStatusBarColor(bgTop);
                window.setNavigationBarColor(bgBot);
                if (Build.VERSION.SDK_INT >= 30) {
                    window.setDecorFitsSystemWindows(false);
                    insetsController = window.getInsetsController();
                    if (insetsController != null) {
                        insetsController.setSystemBarsBehavior(2);
                        insetsController.hide(WindowInsets.Type.statusBars() | WindowInsets.Type.navigationBars());
                    } else {
                        insetsController = null;
                    }
                } else {
                    window.getDecorView().setSystemUiVisibility(5894);
                    insetsController = Unit.INSTANCE;
                }
                Result.constructor-impl(insetsController);
            } catch (Throwable th) {
                Result.Companion companion3 = Result.Companion;
                Result.constructor-impl(ResultKt.createFailure(th));
            }
        }

        public final boolean showModalDialog$ext_car_dsp_eq(Activity hostActivity, PluginRuntimeHost host) {
            Object obj;
            CarDspConsoleController carDspConsoleController;
            ConsoleOverlayContainer consoleOverlayContainer;
            ConsoleOverlayContainer consoleOverlayContainer2;
            ConsoleOverlayContainer consoleOverlayContainer3;
            ConsoleOverlayContainer consoleOverlayContainer4;
            View view;
            Intrinsics.checkNotNullParameter(hostActivity, "hostActivity");
            Intrinsics.checkNotNullParameter(host, "host");
            if (hostActivity.isFinishing() || hostActivity.isDestroyed()) {
                return false;
            }
            Window window = hostActivity.getWindow();
            CarDspConsoleController carDspConsoleController2 = null;
            View decorView = window != null ? window.getDecorView() : null;
            ViewGroup viewGroup = decorView instanceof ViewGroup ? (ViewGroup) decorView : null;
            if (viewGroup == null) {
                return false;
            }
            WeakReference weakReference = CarDspConsoleController.activeOverlayRef;
            if (weakReference != null && (view = (View) weakReference.get()) != null && view.isAttachedToWindow()) {
                return true;
            }
            try {
                Result.Companion companion = Result.Companion;
                Companion companion2 = this;
                final AtomicBoolean atomicBoolean = new AtomicBoolean(false);
                final Ref.ObjectRef objectRef = new Ref.ObjectRef();
                final Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
                Function0 function0 = new Function0() { // from class: com.zcplay.ext.cardsp.CarDspConsoleController$Companion$$ExternalSyntheticLambda0
                    public final Object invoke() {
                        return CarDspConsoleController.Companion.showModalDialog$lambda$12$lambda$7(atomicBoolean, objectRef2, this, objectRef);
                    }
                };
                objectRef.element = new CarDspConsoleController(hostActivity, host, function0);
                if (objectRef.element == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("controller");
                    carDspConsoleController = null;
                } else {
                    carDspConsoleController = (CarDspConsoleController) objectRef.element;
                }
                View viewFpComposeRootWidget = carDspConsoleController.fpComposeRootWidget();
                objectRef2.element = new ConsoleOverlayContainer(hostActivity, function0, new Function1() { // from class: com.zcplay.ext.cardsp.CarDspConsoleController$Companion$$ExternalSyntheticLambda1
                    public final Object invoke(Object obj2) {
                        return CarDspConsoleController.Companion.showModalDialog$lambda$12$lambda$9(atomicBoolean, this, objectRef, ((Boolean) obj2).booleanValue());
                    }
                }, new Function0() { // from class: com.zcplay.ext.cardsp.CarDspConsoleController$Companion$$ExternalSyntheticLambda2
                    public final Object invoke() {
                        return CarDspConsoleController.Companion.showModalDialog$lambda$12$lambda$11(atomicBoolean, objectRef2, this, objectRef);
                    }
                });
                if (objectRef2.element == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("overlay");
                    consoleOverlayContainer = null;
                } else {
                    consoleOverlayContainer = (ConsoleOverlayContainer) objectRef2.element;
                }
                consoleOverlayContainer.addView(viewFpComposeRootWidget, new FrameLayout.LayoutParams(-1, -1));
                if (objectRef2.element == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("overlay");
                    consoleOverlayContainer2 = null;
                } else {
                    consoleOverlayContainer2 = (ConsoleOverlayContainer) objectRef2.element;
                }
                viewGroup.addView(consoleOverlayContainer2, new ViewGroup.LayoutParams(-1, -1));
                if (objectRef2.element == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("overlay");
                    consoleOverlayContainer3 = null;
                } else {
                    consoleOverlayContainer3 = (ConsoleOverlayContainer) objectRef2.element;
                }
                CarDspConsoleController.activeOverlayRef = new WeakReference(consoleOverlayContainer3);
                CarDspConsoleController.activeDismissAction = function0;
                viewFpComposeRootWidget.requestApplyInsets();
                if (objectRef2.element == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("overlay");
                    consoleOverlayContainer4 = null;
                } else {
                    consoleOverlayContainer4 = (ConsoleOverlayContainer) objectRef2.element;
                }
                consoleOverlayContainer4.requestFocus();
                if (objectRef.element == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("controller");
                } else {
                    carDspConsoleController2 = (CarDspConsoleController) objectRef.element;
                }
                carDspConsoleController2.fpLaunchLiveMeters();
                obj = Result.constructor-impl(true);
            } catch (Throwable th) {
                Result.Companion companion3 = Result.Companion;
                obj = Result.constructor-impl(ResultKt.createFailure(th));
            }
            Throwable th2 = Result.exceptionOrNull-impl(obj);
            if (th2 != null) {
                host.log("CarDsp", "open modal console failed: " + th2.getClass().getSimpleName() + ": " + th2.getMessage());
            }
            if (Result.isFailure-impl(obj)) {
                obj = false;
            }
            return ((Boolean) obj).booleanValue();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit showModalDialog$lambda$12$lambda$7(AtomicBoolean atomicBoolean, Ref.ObjectRef objectRef, Companion companion, Ref.ObjectRef objectRef2) {
            ConsoleOverlayContainer consoleOverlayContainer;
            ConsoleOverlayContainer consoleOverlayContainer2;
            CarDspConsoleController carDspConsoleController;
            if (atomicBoolean.compareAndSet(false, true)) {
                WeakReference weakReference = CarDspConsoleController.activeOverlayRef;
                Unit unit = null;
                View view = weakReference != null ? (View) weakReference.get() : null;
                if (objectRef.element == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("overlay");
                    consoleOverlayContainer = null;
                } else {
                    consoleOverlayContainer = (ConsoleOverlayContainer) objectRef.element;
                }
                if (view == consoleOverlayContainer) {
                    CarDspConsoleController.activeOverlayRef = null;
                    CarDspConsoleController.activeDismissAction = null;
                }
                try {
                    Result.Companion companion2 = Result.Companion;
                    if (objectRef2.element == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("controller");
                        carDspConsoleController = null;
                    } else {
                        carDspConsoleController = (CarDspConsoleController) objectRef2.element;
                    }
                    carDspConsoleController.destroy();
                    Result.constructor-impl(Unit.INSTANCE);
                } catch (Throwable th) {
                    Result.Companion companion3 = Result.Companion;
                    Result.constructor-impl(ResultKt.createFailure(th));
                }
                try {
                    Result.Companion companion4 = Result.Companion;
                    if (objectRef.element == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("overlay");
                        consoleOverlayContainer2 = null;
                    } else {
                        consoleOverlayContainer2 = (ConsoleOverlayContainer) objectRef.element;
                    }
                    ViewParent parent = consoleOverlayContainer2.getParent();
                    ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
                    if (viewGroup != null) {
                        if (objectRef.element == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("overlay");
                        } else {
                            unit = (ConsoleOverlayContainer) objectRef.element;
                        }
                        viewGroup.removeView((View) unit);
                        unit = Unit.INSTANCE;
                    }
                    Result.constructor-impl(unit);
                } catch (Throwable th2) {
                    Result.Companion companion5 = Result.Companion;
                    Result.constructor-impl(ResultKt.createFailure(th2));
                }
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit showModalDialog$lambda$12$lambda$9(AtomicBoolean atomicBoolean, Companion companion, Ref.ObjectRef objectRef, boolean z) {
            if (!atomicBoolean.get()) {
                try {
                    Result.Companion companion2 = Result.Companion;
                    CarDspConsoleController carDspConsoleController = null;
                    if (z) {
                        if (objectRef.element == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("controller");
                        } else {
                            carDspConsoleController = (CarDspConsoleController) objectRef.element;
                        }
                        carDspConsoleController.fpLaunchLiveMeters();
                    } else {
                        if (objectRef.element == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("controller");
                        } else {
                            carDspConsoleController = (CarDspConsoleController) objectRef.element;
                        }
                        carDspConsoleController.fpHoldLiveMeters();
                    }
                    Result.constructor-impl(Unit.INSTANCE);
                } catch (Throwable th) {
                    Result.Companion companion3 = Result.Companion;
                    Result.constructor-impl(ResultKt.createFailure(th));
                }
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit showModalDialog$lambda$12$lambda$11(AtomicBoolean atomicBoolean, Ref.ObjectRef objectRef, Companion companion, Ref.ObjectRef objectRef2) {
            ConsoleOverlayContainer consoleOverlayContainer;
            if (atomicBoolean.compareAndSet(false, true)) {
                WeakReference weakReference = CarDspConsoleController.activeOverlayRef;
                CarDspConsoleController carDspConsoleController = null;
                View view = weakReference != null ? (View) weakReference.get() : null;
                if (objectRef.element == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("overlay");
                    consoleOverlayContainer = null;
                } else {
                    consoleOverlayContainer = (ConsoleOverlayContainer) objectRef.element;
                }
                if (view == consoleOverlayContainer) {
                    CarDspConsoleController.activeOverlayRef = null;
                    CarDspConsoleController.activeDismissAction = null;
                }
                try {
                    Result.Companion companion2 = Result.Companion;
                    if (objectRef2.element == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("controller");
                    } else {
                        carDspConsoleController = (CarDspConsoleController) objectRef2.element;
                    }
                    carDspConsoleController.destroy();
                    Result.constructor-impl(Unit.INSTANCE);
                } catch (Throwable th) {
                    Result.Companion companion3 = Result.Companion;
                    Result.constructor-impl(ResultKt.createFailure(th));
                }
            }
            return Unit.INSTANCE;
        }

        public final void dismissModalDialog$ext_car_dsp_eq() {
            Object obj;
            View view;
            Object obj2;
            Unit unit;
            Function0 function0 = CarDspConsoleController.activeDismissAction;
            CarDspConsoleController.activeDismissAction = null;
            if (function0 == null) {
                WeakReference weakReference = CarDspConsoleController.activeOverlayRef;
                if (weakReference != null && (view = (View) weakReference.get()) != null) {
                    Companion companion = CarDspConsoleController.INSTANCE;
                    try {
                        Result.Companion companion2 = Result.Companion;
                        ViewParent parent = view.getParent();
                        ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
                        if (viewGroup != null) {
                            viewGroup.removeView(view);
                            unit = Unit.INSTANCE;
                        } else {
                            unit = null;
                        }
                        obj2 = Result.constructor-impl(unit);
                    } catch (Throwable th) {
                        Result.Companion companion3 = Result.Companion;
                        obj2 = Result.constructor-impl(ResultKt.createFailure(th));
                    }
                    Result.box-impl(obj2);
                }
                CarDspConsoleController.activeOverlayRef = null;
                return;
            }
            try {
                Result.Companion companion4 = Result.Companion;
                Companion companion5 = this;
                function0.invoke();
                obj = Result.constructor-impl(Unit.INSTANCE);
            } catch (Throwable th2) {
                Result.Companion companion6 = Result.Companion;
                obj = Result.constructor-impl(ResultKt.createFailure(th2));
            }
            Result.box-impl(obj);
        }
    }
}
