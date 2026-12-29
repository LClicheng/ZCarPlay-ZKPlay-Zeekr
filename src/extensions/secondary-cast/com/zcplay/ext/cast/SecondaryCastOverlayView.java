package com.zcplay.ext.cast;

import android.app.Activity;
import android.graphics.Color;
import android.graphics.Insets;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.WindowInsets;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import android.widget.Toast;
import com.zcplay.plugin.sdk.PluginRuntimeHost;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: SecondaryCastOverlayHandle.kt */
@Metadata(d1 = {"\u0000\u0099\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u001e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u001d\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0019*\u0001>\b\u0000\u0018\u0000 \u009c\u00012\u00020\u0001:\u0004\u009b\u0001\u009c\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\b\u0010\u000e\u001a\u00020\u000fH\u0002J(\u0010W\u001a\u00020V2\u0006\u0010X\u001a\u00020\u00122\u0006\u0010Y\u001a\u00020\u00122\u0006\u0010Z\u001a\u00020\u00122\u0006\u0010[\u001a\u00020\u0012H\u0014J.\u0010\\\u001a\u00020V2\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u00122\u0006\u0010\u0010\u001a\u00020\u00072\u0006\u0010\u001c\u001a\u00020\u0007J\u001e\u0010]\u001a\u00020V2\u0006\u0010\u0015\u001a\u00020\u00122\u0006\u0010^\u001a\u00020\u00072\u0006\u0010_\u001a\u00020\u0012J&\u0010]\u001a\u00020V2\u0006\u0010\u0015\u001a\u00020\u00122\u0006\u0010^\u001a\u00020\u00072\u0006\u0010_\u001a\u00020\u00122\u0006\u0010`\u001a\u00020\u0012J.\u0010]\u001a\u00020V2\u0006\u0010\u0015\u001a\u00020\u00122\u0006\u0010^\u001a\u00020\u00072\u0006\u0010_\u001a\u00020\u00122\u0006\u0010`\u001a\u00020\u00122\u0006\u0010a\u001a\u00020\u0012J\u001c\u0010b\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00120c2\u0006\u0010d\u001a\u00020\u0012H\u0002J\u0006\u0010e\u001a\u00020\u0012J\u0006\u0010f\u001a\u00020\u0012J\u0014\u0010g\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00120cH\u0002J\u0014\u0010h\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00070cH\u0002JD\u0010i\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00120c2\u0006\u0010d\u001a\u00020\u00122\u0006\u0010j\u001a\u00020\u00072\u0006\u0010k\u001a\u00020\u00122\u0006\u0010l\u001a\u00020\u00122\u0006\u0010m\u001a\u00020\u00122\u0006\u0010n\u001a\u00020\u0012H\u0002J\b\u0010o\u001a\u00020\u0007H\u0002J\u0006\u0010p\u001a\u00020VJ\u0006\u0010q\u001a\u00020VJ\u0006\u0010r\u001a\u00020\u0007J\u0006\u0010s\u001a\u00020VJ\b\u0010t\u001a\u00020VH\u0014J\b\u0010u\u001a\u00020VH\u0002J\b\u0010v\u001a\u00020VH\u0002J\u0010\u0010w\u001a\u00020V2\u0006\u0010x\u001a\u00020\u0007H\u0002J(\u0010y\u001a\u00020V2\u0006\u0010m\u001a\u00020\u00122\u0006\u0010n\u001a\u00020\u00122\u0006\u0010z\u001a\u00020\u00122\u0006\u0010{\u001a\u00020\u0012H\u0002J\b\u0010|\u001a\u00020VH\u0002J\b\u0010}\u001a\u00020VH\u0002J\u001a\u0010~\u001a\u00020V2\u0006\u0010\u007f\u001a\u00020A2\b\u0010\u0080\u0001\u001a\u00030\u0081\u0001H\u0002J\u0015\u0010\u0082\u0001\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00120cH\u0002J\n\u0010\u0083\u0001\u001a\u00030\u0084\u0001H\u0002J\t\u0010\u0085\u0001\u001a\u00020VH\u0002J\t\u0010\u0086\u0001\u001a\u00020\u0012H\u0002J\u0014\u0010\u0087\u0001\u001a\u00020V2\t\b\u0002\u0010\u0088\u0001\u001a\u00020\u0007H\u0002J\u0012\u0010\u0089\u0001\u001a\u00020V2\u0007\u0010\u008a\u0001\u001a\u00020\u0007H\u0002J\u0015\u0010\u008b\u0001\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00070cH\u0002J\t\u0010\u008c\u0001\u001a\u00020VH\u0002J\t\u0010\u008d\u0001\u001a\u00020VH\u0002J\t\u0010\u008e\u0001\u001a\u00020VH\u0002J\u0014\u0010\u008f\u0001\u001a\u00020V2\t\b\u0002\u0010\u0090\u0001\u001a\u00020\u0007H\u0002J\u000b\u0010\u0091\u0001\u001a\u0004\u0018\u000104H\u0002J\t\u0010\u0092\u0001\u001a\u00020VH\u0002J\t\u0010\u0093\u0001\u001a\u00020VH\u0002J\t\u0010\u0094\u0001\u001a\u00020VH\u0002J\u0012\u0010\u0095\u0001\u001a\u00020V2\u0007\u0010\u0096\u0001\u001a\u000206H\u0002J\t\u0010\u0097\u0001\u001a\u00020VH\u0002J\t\u0010\u0098\u0001\u001a\u00020VH\u0002J\u0012\u0010\u0099\u0001\u001a\u00020\u00122\u0007\u0010\u009a\u0001\u001a\u00020\u0012H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\"\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0004\n\u0002\u0010#R\u000e\u0010$\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010%\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010&\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010'\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010(\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010)\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010*\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010+\u001a\u00020\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010,\u001a\u00020\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010-\u001a\u00020\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010.\u001a\u00020\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010/\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00100\u001a\u000201X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u00102\u001a\b\u0012\u0004\u0012\u00020403X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u00105\u001a\b\u0012\u0004\u0012\u00020603X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00107\u001a\u00020\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00108\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00109\u001a\u00020:X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010;\u001a\u00020<X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010=\u001a\u00020>X\u0082\u0004¢\u0006\u0004\n\u0002\u0010?R\u0010\u0010@\u001a\u0004\u0018\u00010AX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010B\u001a\u0004\u0018\u00010AX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010C\u001a\u0004\u0018\u00010<X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010D\u001a\u0004\u0018\u00010EX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010F\u001a\u0004\u0018\u00010<X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010G\u001a\u0004\u0018\u00010AX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010H\u001a\u0004\u0018\u00010AX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010I\u001a\u0004\u0018\u00010AX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010J\u001a\u0004\u0018\u00010AX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010K\u001a\u0004\u0018\u00010AX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010L\u001a\u0004\u0018\u00010AX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010M\u001a\u0004\u0018\u00010<X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010N\u001a\u0004\u0018\u00010<X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010O\u001a\u0004\u0018\u00010AX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010P\u001a\u0004\u0018\u00010AX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010Q\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010R\u001a\u0004\u0018\u00010<X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010S\u001a\u0004\u0018\u00010AX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010T\u001a\b\u0012\u0004\u0012\u00020V0UX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u009d\u0001"}, d2 = {"Lcom/zcplay/ext/cast/SecondaryCastOverlayView;", "Landroid/widget/FrameLayout;", "activity", "Landroid/app/Activity;", "host", "Lcom/zcplay/plugin/sdk/PluginRuntimeHost;", "initialDarkMode", "", "<init>", "(Landroid/app/Activity;Lcom/zcplay/plugin/sdk/PluginRuntimeHost;Z)V", "prefs", "Lcom/zcplay/ext/cast/CastPrefs;", "uiHandler", "Landroid/os/Handler;", "currentDensity", "", "darkMode", "viewportWidth", "", "viewportHeight", "reservedTopPx", "dockEdgeGravity", "dockRightHandDrive", "dockStackOffsetPx", "dockEdgeInsetPx", "dockButtonSizePx", "hostAnchorProvided", "hostDockSlotProvided", "sessionVisible", "expanded", "destroyed", "recalling", "measuredPanelWidthPx", "lastSyncedPanelWidthPx", "compactHeaderApplied", "Ljava/lang/Boolean;", "isDraggingButton", "downRawX", "downRawY", "lastRawX", "lastRawY", "dragStartRawX", "dragStartRawY", "dragStartLeftPx", "dragStartTopPx", "currentDragLeftPx", "currentDragTopPx", "movedBeforeLongPress", "longPressDragRunnable", "Ljava/lang/Runnable;", "displays", "", "Lcom/zcplay/ext/cast/CastDisplayInfo;", "apps", "Lcom/zcplay/ext/cast/CastAppEntry;", "selectedDisplayId", "scanning", "floatingButton", "Lcom/zcplay/ext/cast/CastFloatingButtonView;", "panelCard", "Landroid/widget/LinearLayout;", "scrim", "com/zcplay/ext/cast/SecondaryCastOverlayView$scrim$1", "Lcom/zcplay/ext/cast/SecondaryCastOverlayView$scrim$1;", "headerTitleView", "Landroid/widget/TextView;", "headerScreenBadge", "headerWideActions", "headerCompactActionsScroll", "Landroid/widget/HorizontalScrollView;", "headerCompactActions", "boardButton", "recallButton", "refreshButton", "minimizeButton", "screenSectionLabel", "appSectionLabel", "screenRow", "activeCastBanner", "activeCastText", "activeCastAction", "appTray", "appGridBox", "emptyAppsLabel", "boardStateListener", "Lkotlin/Function0;", "", "onSizeChanged", "w", "h", "oldw", "oldh", "onHostLayoutChanged", "onHostDockAnchorChanged", "rightHandDrive", "stackOffsetPx", "edgeInsetPx", "buttonSizePx", "resolvedButtonSizePx", "Lkotlin/Pair;", "edge", "floatingButtonWidthPx", "floatingButtonHeightPx", "liveOverlaySizePx", "resolveActiveDockAnchor", "computeDefaultButtonTopLeft", "rhd", "liveW", "liveH", "btnW", "btnH", "occupiesDefaultDockSlot", "onHostResume", "onHostPause", "onBackPressed", "onHostDestroy", "onDetachedFromWindow", "installFloatingButtonDragHandler", "enterButtonDragMode", "finishButtonDrag", "savePosition", "applyAbsoluteButtonPosition", "leftPx", "topPx", "buildOverlayViews", "applyPanelTheme", "stylePill", "button", "style", "Lcom/zcplay/ext/cast/SecondaryCastOverlayView$PillStyle;", "effectiveViewportSizePx", "buildPanelLayoutParams", "Landroid/widget/FrameLayout$LayoutParams;", "updatePanelLayoutParams", "resolveActivePanelWidthPx", "syncResponsivePanelContent", "forceGrid", "applyResponsiveHeaderMode", "compact", "resolveFallbackDockAnchor", "applyVisibilityAndPosition", "expandOverlay", "collapseToFloatingButton", "refreshDevicesAndApps", "showToast", "selectedDisplay", "updateHeaderActions", "renderScreenCards", "renderAppGrid", "onAppSelected", "entry", "recallSelectedDisplay", "toggleSecondaryBoard", "dp", "value", "PillStyle", "Companion", SecondaryCastExtensionPlugin.MODULE_ID}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class SecondaryCastOverlayView extends FrameLayout {
    private static final Companion Companion = new Companion(null);

    @Deprecated
    public static final long LONG_PRESS_DRAG_MS = 350;
    private TextView activeCastAction;
    private LinearLayout activeCastBanner;
    private TextView activeCastText;
    private final Activity activity;
    private LinearLayout appGridBox;
    private TextView appSectionLabel;
    private FrameLayout appTray;
    private List<CastAppEntry> apps;
    private TextView boardButton;
    private final Function0<Unit> boardStateListener;
    private Boolean compactHeaderApplied;
    private int currentDragLeftPx;
    private int currentDragTopPx;
    private boolean darkMode;
    private boolean destroyed;
    private List<CastDisplayInfo> displays;
    private int dockButtonSizePx;
    private int dockEdgeGravity;
    private int dockEdgeInsetPx;
    private boolean dockRightHandDrive;
    private int dockStackOffsetPx;
    private float downRawX;
    private float downRawY;
    private int dragStartLeftPx;
    private float dragStartRawX;
    private float dragStartRawY;
    private int dragStartTopPx;
    private TextView emptyAppsLabel;
    private boolean expanded;
    private final CastFloatingButtonView floatingButton;
    private LinearLayout headerCompactActions;
    private HorizontalScrollView headerCompactActionsScroll;
    private TextView headerScreenBadge;
    private TextView headerTitleView;
    private LinearLayout headerWideActions;
    private final PluginRuntimeHost host;
    private boolean hostAnchorProvided;
    private boolean hostDockSlotProvided;
    private boolean isDraggingButton;
    private float lastRawX;
    private float lastRawY;
    private int lastSyncedPanelWidthPx;
    private final Runnable longPressDragRunnable;
    private int measuredPanelWidthPx;
    private TextView minimizeButton;
    private boolean movedBeforeLongPress;
    private final LinearLayout panelCard;
    private final CastPrefs prefs;
    private TextView recallButton;
    private boolean recalling;
    private TextView refreshButton;
    private int reservedTopPx;
    private boolean scanning;
    private LinearLayout screenRow;
    private TextView screenSectionLabel;
    private final SecondaryCastOverlayView$scrim$1 scrim;
    private int selectedDisplayId;
    private boolean sessionVisible;
    private final Handler uiHandler;
    private int viewportHeight;
    private int viewportWidth;

    /* JADX INFO: compiled from: SecondaryCastOverlayHandle.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0082\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/zcplay/ext/cast/SecondaryCastOverlayView$PillStyle;", "", "<init>", "(Ljava/lang/String;I)V", "NEUTRAL", "ACCENT", "DANGER", SecondaryCastExtensionPlugin.MODULE_ID}, k = 1, mv = {2, 2, 0}, xi = 48)
    private enum PillStyle {
        NEUTRAL,
        ACCENT,
        DANGER;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries<PillStyle> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: compiled from: SecondaryCastOverlayHandle.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[PillStyle.values().length];
            try {
                iArr[PillStyle.ACCENT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[PillStyle.DANGER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[PillStyle.NEUTRAL.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public final void onHostPause() {
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SecondaryCastOverlayView(Activity activity, PluginRuntimeHost pluginRuntimeHost, boolean z) throws NoWhenBranchMatchedException {
        super(activity);
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(pluginRuntimeHost, "host");
        this.activity = activity;
        this.host = pluginRuntimeHost;
        CastPrefs castPrefs = new CastPrefs(pluginRuntimeHost.pluginPreferences(SecondaryCastExtensionPlugin.EXTENSION_ID));
        this.prefs = castPrefs;
        this.uiHandler = new Handler(Looper.getMainLooper());
        this.darkMode = z;
        this.reservedTopPx = dp(12);
        this.dockEdgeGravity = 3;
        this.dockStackOffsetPx = dp(129);
        this.sessionVisible = true;
        this.lastSyncedPanelWidthPx = -1;
        this.longPressDragRunnable = new Runnable() { // from class: com.zcplay.ext.cast.SecondaryCastOverlayView$$ExternalSyntheticLambda3
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.enterButtonDragMode();
            }
        };
        this.displays = CollectionsKt.emptyList();
        this.apps = CollectionsKt.emptyList();
        this.selectedDisplayId = castPrefs.fpFetchSelectedPanelUid();
        this.floatingButton = new CastFloatingButtonView(activity);
        this.panelCard = new LinearLayout(activity);
        this.scrim = new SecondaryCastOverlayView$scrim$1(this, activity);
        Function0<Unit> function0 = new Function0() { // from class: com.zcplay.ext.cast.SecondaryCastOverlayView$$ExternalSyntheticLambda4
            public final Object invoke() {
                return SecondaryCastOverlayView.boardStateListener$lambda$2(this.f$0);
            }
        };
        this.boardStateListener = function0;
        setClipChildren(false);
        setClipToPadding(false);
        SecondaryBoardManager.INSTANCE.fpPatchPeerActivity(activity);
        fpComposeLayerViews();
        SecondaryBoardManager.INSTANCE.addStateListener(function0);
        applyVisibilityAndPosition();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final float currentDensity() {
        return RangesKt.coerceAtLeast(getResources().getDisplayMetrics().density, 0.75f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit boardStateListener$lambda$2(final SecondaryCastOverlayView secondaryCastOverlayView) {
        secondaryCastOverlayView.uiHandler.post(new Runnable() { // from class: com.zcplay.ext.cast.SecondaryCastOverlayView$$ExternalSyntheticLambda7
            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
            @Override // java.lang.Runnable
            public final void run() throws NoWhenBranchMatchedException {
                SecondaryCastOverlayView.boardStateListener$lambda$2$lambda$1(this.f$0);
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final void boardStateListener$lambda$2$lambda$1(SecondaryCastOverlayView secondaryCastOverlayView) throws NoWhenBranchMatchedException {
        if (secondaryCastOverlayView.destroyed || !secondaryCastOverlayView.expanded) {
            return;
        }
        secondaryCastOverlayView.fpPaintSurfaceCards();
        secondaryCastOverlayView.fpPatchTopActions();
    }

    @Override // android.view.View
    protected void onSizeChanged(int w, int h, int oldw, int oldh) {
        super.onSizeChanged(w, h, oldw, oldh);
        if (!(w == oldw && h == oldh) && w > 0 && h > 0) {
            this.viewportWidth = w;
            this.viewportHeight = h;
            post(new Runnable() { // from class: com.zcplay.ext.cast.SecondaryCastOverlayView$$ExternalSyntheticLambda18
                @Override // java.lang.Runnable
                public final void run() {
                    SecondaryCastOverlayView.onSizeChanged$lambda$3(this.f$0);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onSizeChanged$lambda$3(SecondaryCastOverlayView secondaryCastOverlayView) {
        if (secondaryCastOverlayView.destroyed) {
            return;
        }
        secondaryCastOverlayView.applyVisibilityAndPosition();
        if (secondaryCastOverlayView.expanded) {
            secondaryCastOverlayView.fpPatchPanelGridParams();
            secondaryCastOverlayView.fpReconcileResponsivePanelContent(true);
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void onHostLayoutChanged(int viewportWidth, int viewportHeight, int reservedTopPx, boolean darkMode, boolean sessionVisible) throws NoWhenBranchMatchedException {
        if (this.destroyed) {
            return;
        }
        boolean z = true;
        boolean z2 = this.darkMode != darkMode;
        if (this.viewportWidth == viewportWidth && this.viewportHeight == viewportHeight) {
            z = false;
        }
        if (viewportWidth > 0) {
            this.viewportWidth = viewportWidth;
        }
        if (viewportHeight > 0) {
            this.viewportHeight = viewportHeight;
        }
        this.reservedTopPx = reservedTopPx;
        this.darkMode = darkMode;
        this.sessionVisible = sessionVisible;
        if (z2) {
            fpCommitPanelPalette();
            if (this.expanded) {
                fpPaintSurfaceCards();
                fpPaintClientGrid();
            }
        }
        if (z && this.expanded) {
            post(new Runnable() { // from class: com.zcplay.ext.cast.SecondaryCastOverlayView$$ExternalSyntheticLambda8
                @Override // java.lang.Runnable
                public final void run() {
                    SecondaryCastOverlayView.onHostLayoutChanged$lambda$4(this.f$0);
                }
            });
        }
        applyVisibilityAndPosition();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onHostLayoutChanged$lambda$4(SecondaryCastOverlayView secondaryCastOverlayView) {
        if (secondaryCastOverlayView.destroyed || !secondaryCastOverlayView.expanded) {
            return;
        }
        secondaryCastOverlayView.fpPatchPanelGridParams();
        secondaryCastOverlayView.fpReconcileResponsivePanelContent(true);
    }

    public final void onHostDockAnchorChanged(int dockEdgeGravity, boolean rightHandDrive, int stackOffsetPx) {
        onHostDockAnchorChanged(dockEdgeGravity, rightHandDrive, stackOffsetPx, 0, 0);
    }

    public final void onHostDockAnchorChanged(int dockEdgeGravity, boolean rightHandDrive, int stackOffsetPx, int edgeInsetPx) {
        onHostDockAnchorChanged(dockEdgeGravity, rightHandDrive, stackOffsetPx, edgeInsetPx, 0);
    }

    public final void onHostDockAnchorChanged(int dockEdgeGravity, boolean rightHandDrive, int stackOffsetPx, int edgeInsetPx, int buttonSizePx) {
        if (this.destroyed) {
            return;
        }
        boolean z = true;
        this.hostAnchorProvided = true;
        if (buttonSizePx <= 0 && dockEdgeGravity != 80) {
            z = false;
        }
        this.hostDockSlotProvided = z;
        this.dockEdgeGravity = dockEdgeGravity;
        this.dockRightHandDrive = rightHandDrive;
        this.dockStackOffsetPx = stackOffsetPx;
        this.dockEdgeInsetPx = edgeInsetPx;
        this.dockButtonSizePx = buttonSizePx;
        applyVisibilityAndPosition();
    }

    private final Pair<Integer, Integer> resolvedButtonSizePx(int edge) {
        int i = this.dockButtonSizePx;
        if (i > 0) {
            return TuplesKt.to(Integer.valueOf(i), Integer.valueOf(this.dockButtonSizePx));
        }
        if (edge != 80) {
            int iDp = dp(70);
            return TuplesKt.to(Integer.valueOf(iDp), Integer.valueOf(iDp));
        }
        return this.floatingButton.preferredSizePx();
    }

    public final int floatingButtonWidthPx() {
        if (occupiesDefaultDockSlot()) {
            return ((Number) resolvedButtonSizePx(this.dockEdgeGravity).getFirst()).intValue();
        }
        return 0;
    }

    public final int floatingButtonHeightPx() {
        if (occupiesDefaultDockSlot()) {
            return ((Number) resolvedButtonSizePx(this.dockEdgeGravity).getSecond()).intValue();
        }
        return 0;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x001e A[PHI: r1
      0x001e: PHI (r1v10 java.lang.Integer) = (r1v2 java.lang.Integer), (r1v5 java.lang.Integer) binds: [B:6:0x001c, B:12:0x0034] A[DONT_GENERATE, DONT_INLINE]] */
    private final Pair<Integer, Integer> liveOverlaySizePx() {
        int iIntValue;
        int iIntValue2;
        DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
        Integer numValueOf = Integer.valueOf(getWidth());
        if (numValueOf.intValue() <= 0) {
            numValueOf = null;
        }
        if (numValueOf != null) {
            iIntValue = numValueOf.intValue();
        } else {
            numValueOf = Integer.valueOf(this.viewportWidth);
            if (numValueOf.intValue() <= 0) {
                numValueOf = null;
            }
            if (numValueOf != null) {
                iIntValue = numValueOf.intValue();
            } else {
                iIntValue = displayMetrics.widthPixels;
            }
        }
        Integer numValueOf2 = Integer.valueOf(getHeight());
        if (numValueOf2.intValue() <= 0) {
            numValueOf2 = null;
        }
        if (numValueOf2 != null) {
            iIntValue2 = numValueOf2.intValue();
        } else {
            Integer numValueOf3 = Integer.valueOf(this.viewportHeight);
            Integer num = numValueOf3.intValue() > 0 ? numValueOf3 : null;
            iIntValue2 = num != null ? num.intValue() : displayMetrics.heightPixels;
        }
        return TuplesKt.to(Integer.valueOf(iIntValue), Integer.valueOf(iIntValue2));
    }

    private final Pair<Integer, Boolean> resolveActiveDockAnchor() {
        if (this.hostAnchorProvided) {
            return TuplesKt.to(Integer.valueOf(this.dockEdgeGravity), Boolean.valueOf(this.dockRightHandDrive));
        }
        return resolveFallbackDockAnchor();
    }

    private final Pair<Integer, Integer> computeDefaultButtonTopLeft(int edge, boolean rhd, int liveW, int liveH, int btnW, int btnH) {
        int iDp;
        int iDp2;
        Integer numValueOf;
        int iDp3 = dp(4);
        if (this.hostDockSlotProvided) {
            iDp = this.dockStackOffsetPx;
        } else if (edge == 80) {
            iDp = this.hostAnchorProvided ? this.dockStackOffsetPx : this.reservedTopPx;
        } else {
            iDp = (this.hostAnchorProvided ? this.dockStackOffsetPx : this.reservedTopPx) + dp(117);
        }
        if (!this.hostDockSlotProvided || (iDp2 = this.dockEdgeInsetPx) <= 0) {
            if (edge == 80) {
                iDp2 = dp(98);
            } else {
                iDp2 = dp(16);
            }
        }
        if (edge == 5) {
            Integer numValueOf2 = Integer.valueOf(liveH - btnH);
            numValueOf2.intValue();
            if (liveH <= 0) {
                numValueOf2 = null;
            }
            Integer numValueOf3 = numValueOf2 != null ? Integer.valueOf(RangesKt.coerceAtLeast(numValueOf2.intValue(), 0)) : null;
            if (numValueOf3 != null) {
                iDp = RangesKt.coerceIn(iDp, 0, numValueOf3.intValue());
            }
            int i = liveW - btnW;
            Integer numValueOf4 = Integer.valueOf(i - iDp3);
            numValueOf4.intValue();
            if (liveW <= 0) {
                numValueOf4 = null;
            }
            numValueOf = numValueOf4 != null ? Integer.valueOf(RangesKt.coerceAtLeast(numValueOf4.intValue(), iDp3)) : null;
            if (numValueOf != null) {
                iDp2 = RangesKt.coerceIn(iDp2, iDp3, numValueOf.intValue());
            }
            return TuplesKt.to(Integer.valueOf(liveW > 0 ? RangesKt.coerceAtLeast(i - iDp2, 0) : 0), Integer.valueOf(iDp));
        }
        if (edge == 80) {
            int i2 = liveW - btnW;
            Integer numValueOf5 = Integer.valueOf(i2);
            numValueOf5.intValue();
            if (liveW <= 0) {
                numValueOf5 = null;
            }
            Integer numValueOf6 = numValueOf5 != null ? Integer.valueOf(RangesKt.coerceAtLeast(numValueOf5.intValue(), 0)) : null;
            if (numValueOf6 != null) {
                iDp = RangesKt.coerceIn(iDp, 0, numValueOf6.intValue());
            }
            int i3 = liveH - btnH;
            Integer numValueOf7 = Integer.valueOf(i3 - iDp3);
            numValueOf7.intValue();
            if (liveH <= 0) {
                numValueOf7 = null;
            }
            numValueOf = numValueOf7 != null ? Integer.valueOf(RangesKt.coerceAtLeast(numValueOf7.intValue(), iDp3)) : null;
            if (numValueOf != null) {
                iDp2 = RangesKt.coerceIn(iDp2, iDp3, numValueOf.intValue());
            }
            if (rhd && liveW > 0) {
                iDp = RangesKt.coerceAtLeast(i2 - iDp, 0);
            }
            return TuplesKt.to(Integer.valueOf(iDp), Integer.valueOf(liveH > 0 ? RangesKt.coerceAtLeast(i3 - iDp2, 0) : 0));
        }
        Integer numValueOf8 = Integer.valueOf(liveH - btnH);
        numValueOf8.intValue();
        if (liveH <= 0) {
            numValueOf8 = null;
        }
        Integer numValueOf9 = numValueOf8 != null ? Integer.valueOf(RangesKt.coerceAtLeast(numValueOf8.intValue(), 0)) : null;
        if (numValueOf9 != null) {
            iDp = RangesKt.coerceIn(iDp, 0, numValueOf9.intValue());
        }
        Integer numValueOf10 = Integer.valueOf((liveW - btnW) - iDp3);
        numValueOf10.intValue();
        if (liveW <= 0) {
            numValueOf10 = null;
        }
        numValueOf = numValueOf10 != null ? Integer.valueOf(RangesKt.coerceAtLeast(numValueOf10.intValue(), iDp3)) : null;
        if (numValueOf != null) {
            iDp2 = RangesKt.coerceIn(iDp2, iDp3, numValueOf.intValue());
        }
        return TuplesKt.to(Integer.valueOf(iDp2), Integer.valueOf(iDp));
    }

    private final boolean occupiesDefaultDockSlot() {
        if (this.prefs.getOverlayEnabled() && this.sessionVisible && !this.destroyed) {
            RememberedFloatingPosition rememberedFloatingPositionLoadCustomPosition = this.prefs.loadCustomPosition();
            if (rememberedFloatingPositionLoadCustomPosition == null) {
                return true;
            }
            Pair<Integer, Boolean> pairResolveActiveDockAnchor = resolveActiveDockAnchor();
            int iIntValue = ((Number) pairResolveActiveDockAnchor.component1()).intValue();
            boolean zBooleanValue = ((Boolean) pairResolveActiveDockAnchor.component2()).booleanValue();
            Pair<Integer, Integer> pairResolvedButtonSizePx = resolvedButtonSizePx(iIntValue);
            int iIntValue2 = ((Number) pairResolvedButtonSizePx.component1()).intValue();
            int iIntValue3 = ((Number) pairResolvedButtonSizePx.component2()).intValue();
            Integer numValueOf = Integer.valueOf(getWidth());
            if (numValueOf.intValue() <= 0) {
                numValueOf = null;
            }
            int iIntValue4 = numValueOf != null ? numValueOf.intValue() : this.viewportWidth;
            Integer numValueOf2 = Integer.valueOf(getHeight());
            Integer num = numValueOf2.intValue() > 0 ? numValueOf2 : null;
            int iIntValue5 = num != null ? num.intValue() : this.viewportHeight;
            if (iIntValue4 > 0 && iIntValue5 > 0) {
                Pair<Integer, Integer> pairFpLocateRememberedFloatPos = CastPrefsKt.fpLocateRememberedFloatPos(rememberedFloatingPositionLoadCustomPosition, iIntValue4, iIntValue5, iIntValue2, iIntValue3);
                int iIntValue6 = ((Number) pairFpLocateRememberedFloatPos.component1()).intValue();
                int iIntValue7 = ((Number) pairFpLocateRememberedFloatPos.component2()).intValue();
                Pair<Integer, Integer> pairComputeDefaultButtonTopLeft = computeDefaultButtonTopLeft(iIntValue, zBooleanValue, iIntValue4, iIntValue5, iIntValue2, iIntValue3);
                return CastPrefsKt.fpFloatRectOverlaps(iIntValue6, iIntValue7, iIntValue2, iIntValue3, ((Number) pairComputeDefaultButtonTopLeft.component1()).intValue(), ((Number) pairComputeDefaultButtonTopLeft.component2()).intValue(), iIntValue2, iIntValue3, dp(8));
            }
        }
        return false;
    }

    public final void onHostResume() {
        if (this.destroyed) {
            return;
        }
        SecondaryBoardManager.INSTANCE.fpPatchPeerActivity(this.activity);
        applyVisibilityAndPosition();
        if (this.expanded && this.prefs.getOverlayEnabled()) {
            refreshDevicesAndApps$default(this, false, 1, null);
        }
    }

    public final boolean onBackPressed() {
        if (!this.expanded) {
            return false;
        }
        fpCollapseToFloatCtrl();
        return true;
    }

    public final void onHostDestroy() {
        this.destroyed = true;
        this.isDraggingButton = false;
        SecondaryBoardManager.INSTANCE.removeStateListener(this.boardStateListener);
        this.uiHandler.removeCallbacksAndMessages(null);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.uiHandler.removeCallbacks(this.longPressDragRunnable);
        this.isDraggingButton = false;
        this.floatingButton.setDragging(false);
        if (this.destroyed) {
            SecondaryBoardManager.INSTANCE.removeStateListener(this.boardStateListener);
            this.uiHandler.removeCallbacksAndMessages(null);
        }
    }

    private final void fpDeployFloatCtrlDragProc() {
        this.floatingButton.setOnTouchListener(new View.OnTouchListener() { // from class: com.zcplay.ext.cast.SecondaryCastOverlayView$$ExternalSyntheticLambda6
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return SecondaryCastOverlayView.installFloatingButtonDragHandler$lambda$20(this.f$0, view, motionEvent);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean installFloatingButtonDragHandler$lambda$20(SecondaryCastOverlayView secondaryCastOverlayView, View view, MotionEvent motionEvent) {
        int iDp;
        Integer num;
        int iDp2;
        if (secondaryCastOverlayView.destroyed || secondaryCastOverlayView.expanded) {
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            secondaryCastOverlayView.downRawX = motionEvent.getRawX();
            float rawY = motionEvent.getRawY();
            secondaryCastOverlayView.downRawY = rawY;
            secondaryCastOverlayView.lastRawX = secondaryCastOverlayView.downRawX;
            secondaryCastOverlayView.lastRawY = rawY;
            secondaryCastOverlayView.movedBeforeLongPress = false;
            secondaryCastOverlayView.isDraggingButton = false;
            view.setPressed(true);
            secondaryCastOverlayView.uiHandler.removeCallbacks(secondaryCastOverlayView.longPressDragRunnable);
            secondaryCastOverlayView.uiHandler.postDelayed(secondaryCastOverlayView.longPressDragRunnable, 350L);
            return true;
        }
        if (actionMasked == 1) {
            secondaryCastOverlayView.uiHandler.removeCallbacks(secondaryCastOverlayView.longPressDragRunnable);
            view.setPressed(false);
            if (secondaryCastOverlayView.isDraggingButton) {
                secondaryCastOverlayView.finishButtonDrag(true);
            } else if (!secondaryCastOverlayView.movedBeforeLongPress) {
                view.performClick();
            }
            return true;
        }
        if (actionMasked != 2) {
            if (actionMasked != 3) {
                return false;
            }
            secondaryCastOverlayView.uiHandler.removeCallbacks(secondaryCastOverlayView.longPressDragRunnable);
            view.setPressed(false);
            if (secondaryCastOverlayView.isDraggingButton) {
                secondaryCastOverlayView.finishButtonDrag(false);
            }
            return true;
        }
        secondaryCastOverlayView.lastRawX = motionEvent.getRawX();
        secondaryCastOverlayView.lastRawY = motionEvent.getRawY();
        if (!secondaryCastOverlayView.isDraggingButton) {
            Integer numValueOf = Integer.valueOf(view.getWidth());
            num = numValueOf.intValue() > 0 ? numValueOf : null;
            if (((float) Math.hypot(secondaryCastOverlayView.lastRawX - secondaryCastOverlayView.downRawX, secondaryCastOverlayView.lastRawY - secondaryCastOverlayView.downRawY)) > Math.max(ViewConfiguration.get(secondaryCastOverlayView.activity).getScaledTouchSlop(), Math.max((num != null ? num.intValue() : secondaryCastOverlayView.dp(70)) * 0.14f, 18.0f))) {
                secondaryCastOverlayView.movedBeforeLongPress = true;
                secondaryCastOverlayView.uiHandler.removeCallbacks(secondaryCastOverlayView.longPressDragRunnable);
                view.setPressed(false);
            }
            return true;
        }
        int iRoundToInt = MathKt.roundToInt(secondaryCastOverlayView.lastRawX - secondaryCastOverlayView.dragStartRawX);
        int iRoundToInt2 = MathKt.roundToInt(secondaryCastOverlayView.lastRawY - secondaryCastOverlayView.dragStartRawY);
        Pair<Integer, Integer> pairLiveOverlaySizePx = secondaryCastOverlayView.liveOverlaySizePx();
        int iIntValue = ((Number) pairLiveOverlaySizePx.component1()).intValue();
        int iIntValue2 = ((Number) pairLiveOverlaySizePx.component2()).intValue();
        Integer numValueOf2 = Integer.valueOf(view.getWidth());
        if (numValueOf2.intValue() <= 0) {
            numValueOf2 = null;
        }
        if (numValueOf2 != null) {
            iDp = numValueOf2.intValue();
        } else {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            iDp = layoutParams != null ? layoutParams.width : secondaryCastOverlayView.dp(70);
        }
        Integer numValueOf3 = Integer.valueOf(view.getHeight());
        num = numValueOf3.intValue() > 0 ? numValueOf3 : null;
        if (num != null) {
            iDp2 = num.intValue();
        } else {
            ViewGroup.LayoutParams layoutParams2 = view.getLayoutParams();
            iDp2 = layoutParams2 != null ? layoutParams2.height : secondaryCastOverlayView.dp(70);
        }
        int iCoerceAtLeast = RangesKt.coerceAtLeast(iIntValue - iDp, 0);
        int iCoerceAtLeast2 = RangesKt.coerceAtLeast(iIntValue2 - iDp2, 0);
        int iCoerceIn = RangesKt.coerceIn(secondaryCastOverlayView.dragStartLeftPx + iRoundToInt, 0, iCoerceAtLeast);
        int iCoerceIn2 = RangesKt.coerceIn(secondaryCastOverlayView.dragStartTopPx + iRoundToInt2, 0, iCoerceAtLeast2);
        secondaryCastOverlayView.currentDragLeftPx = iCoerceIn;
        secondaryCastOverlayView.currentDragTopPx = iCoerceIn2;
        secondaryCastOverlayView.applyAbsoluteButtonPosition(iDp, iDp2, iCoerceIn, iCoerceIn2);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void enterButtonDragMode() {
        int iDp;
        int iDp2;
        if (this.destroyed || this.expanded || this.movedBeforeLongPress || this.floatingButton.getVisibility() != 0) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = this.floatingButton.getLayoutParams();
        FrameLayout.LayoutParams layoutParams2 = layoutParams instanceof FrameLayout.LayoutParams ? (FrameLayout.LayoutParams) layoutParams : null;
        Integer numValueOf = Integer.valueOf(this.floatingButton.getWidth());
        if (numValueOf.intValue() <= 0) {
            numValueOf = null;
        }
        if (numValueOf != null) {
            iDp = numValueOf.intValue();
        } else {
            iDp = layoutParams2 != null ? layoutParams2.width : dp(70);
        }
        Integer numValueOf2 = Integer.valueOf(this.floatingButton.getHeight());
        Integer num = numValueOf2.intValue() > 0 ? numValueOf2 : null;
        if (num != null) {
            iDp2 = num.intValue();
        } else {
            iDp2 = layoutParams2 != null ? layoutParams2.height : dp(70);
        }
        int left = this.floatingButton.getLeft();
        int top = this.floatingButton.getTop();
        this.isDraggingButton = true;
        this.dragStartRawX = this.lastRawX;
        this.dragStartRawY = this.lastRawY;
        this.dragStartLeftPx = left;
        this.dragStartTopPx = top;
        this.currentDragLeftPx = left;
        this.currentDragTopPx = top;
        applyAbsoluteButtonPosition(iDp, iDp2, left, top);
        ViewParent parent = this.floatingButton.getParent();
        if (parent != null) {
            parent.requestDisallowInterceptTouchEvent(true);
        }
        bringToFront();
        this.floatingButton.setDragging(true);
        this.floatingButton.animate().scaleX(1.12f).scaleY(1.12f).setDuration(110L).start();
        try {
            Result.Companion companion = Result.Companion;
            SecondaryCastOverlayView secondaryCastOverlayView = this;
            Result.constructor-impl(Boolean.valueOf(this.floatingButton.performHapticFeedback(0)));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            Result.constructor-impl(ResultKt.createFailure(th));
        }
    }

    private final void finishButtonDrag(boolean savePosition) {
        int iDp;
        int iDp2;
        this.isDraggingButton = false;
        this.floatingButton.setDragging(false);
        this.floatingButton.animate().scaleX(1.0f).scaleY(1.0f).setDuration(110L).start();
        ViewParent parent = this.floatingButton.getParent();
        if (parent != null) {
            parent.requestDisallowInterceptTouchEvent(false);
        }
        if (savePosition) {
            Pair<Integer, Integer> pairLiveOverlaySizePx = liveOverlaySizePx();
            int iIntValue = ((Number) pairLiveOverlaySizePx.component1()).intValue();
            int iIntValue2 = ((Number) pairLiveOverlaySizePx.component2()).intValue();
            Integer numValueOf = Integer.valueOf(this.floatingButton.getWidth());
            if (numValueOf.intValue() <= 0) {
                numValueOf = null;
            }
            if (numValueOf != null) {
                iDp = numValueOf.intValue();
            } else {
                ViewGroup.LayoutParams layoutParams = this.floatingButton.getLayoutParams();
                iDp = layoutParams != null ? layoutParams.width : dp(70);
            }
            int i = iDp;
            Integer numValueOf2 = Integer.valueOf(this.floatingButton.getHeight());
            Integer num = numValueOf2.intValue() > 0 ? numValueOf2 : null;
            if (num != null) {
                iDp2 = num.intValue();
            } else {
                ViewGroup.LayoutParams layoutParams2 = this.floatingButton.getLayoutParams();
                iDp2 = layoutParams2 != null ? layoutParams2.height : dp(70);
            }
            int i2 = iDp2;
            int iCoerceAtLeast = RangesKt.coerceAtLeast(iIntValue - i, 0);
            int iCoerceAtLeast2 = RangesKt.coerceAtLeast(iIntValue2 - i2, 0);
            int iCoerceIn = RangesKt.coerceIn(this.currentDragLeftPx, 0, iCoerceAtLeast);
            int iCoerceIn2 = RangesKt.coerceIn(this.currentDragTopPx, 0, iCoerceAtLeast2);
            applyAbsoluteButtonPosition(i, i2, iCoerceIn, iCoerceIn2);
            this.prefs.saveCustomPosition(iCoerceIn, iCoerceIn2, iIntValue, iIntValue2, i, i2);
            this.host.notifySettingsChanged();
            return;
        }
        applyVisibilityAndPosition();
    }

    private final void applyAbsoluteButtonPosition(int btnW, int btnH, int leftPx, int topPx) {
        ViewGroup.LayoutParams layoutParams = this.floatingButton.getLayoutParams();
        FrameLayout.LayoutParams layoutParams2 = layoutParams instanceof FrameLayout.LayoutParams ? (FrameLayout.LayoutParams) layoutParams : null;
        if (layoutParams2 != null && layoutParams2.width == btnW && layoutParams2.height == btnH && layoutParams2.gravity == 51 && layoutParams2.leftMargin == leftPx && layoutParams2.topMargin == topPx && layoutParams2.rightMargin == 0 && layoutParams2.bottomMargin == 0) {
            return;
        }
        CastFloatingButtonView castFloatingButtonView = this.floatingButton;
        FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(btnW, btnH, 51);
        layoutParams3.leftMargin = leftPx;
        layoutParams3.topMargin = topPx;
        layoutParams3.rightMargin = 0;
        layoutParams3.bottomMargin = 0;
        castFloatingButtonView.setLayoutParams(layoutParams3);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final void fpComposeLayerViews() throws NoWhenBranchMatchedException {
        this.floatingButton.setOnClickListener(new View.OnClickListener() { // from class: com.zcplay.ext.cast.SecondaryCastOverlayView$$ExternalSyntheticLambda10
            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) throws NoWhenBranchMatchedException {
                this.f$0.fpExpandLayer();
            }
        });
        fpDeployFloatCtrlDragProc();
        Pair<Integer, Integer> pairPreferredSizePx = this.floatingButton.preferredSizePx();
        int iIntValue = ((Number) pairPreferredSizePx.component1()).intValue();
        int iIntValue2 = ((Number) pairPreferredSizePx.component2()).intValue();
        CastFloatingButtonView castFloatingButtonView = this.floatingButton;
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(iIntValue, iIntValue2, 51);
        layoutParams.leftMargin = dp(12);
        layoutParams.topMargin = this.reservedTopPx;
        Unit unit = Unit.INSTANCE;
        addView(castFloatingButtonView, layoutParams);
        SecondaryCastOverlayView$scrim$1 secondaryCastOverlayView$scrim$1 = this.scrim;
        secondaryCastOverlayView$scrim$1.setVisibility(8);
        secondaryCastOverlayView$scrim$1.setBackgroundColor(855638016);
        secondaryCastOverlayView$scrim$1.setClickable(true);
        secondaryCastOverlayView$scrim$1.setFocusable(true);
        secondaryCastOverlayView$scrim$1.setOnClickListener(new View.OnClickListener() { // from class: com.zcplay.ext.cast.SecondaryCastOverlayView$$ExternalSyntheticLambda11
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.fpCollapseToFloatCtrl();
            }
        });
        secondaryCastOverlayView$scrim$1.setOnApplyWindowInsetsListener(new View.OnApplyWindowInsetsListener() { // from class: com.zcplay.ext.cast.SecondaryCastOverlayView$$ExternalSyntheticLambda12
            @Override // android.view.View.OnApplyWindowInsetsListener
            public final WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
                return SecondaryCastOverlayView.buildOverlayViews$lambda$31$lambda$30(view, windowInsets);
            }
        });
        LinearLayout linearLayout = this.panelCard;
        linearLayout.setOrientation(1);
        linearLayout.setClickable(true);
        linearLayout.setFocusable(true);
        linearLayout.setPadding(dp(22), dp(16), dp(22), dp(18));
        LinearLayout linearLayout2 = new LinearLayout(this.activity);
        linearLayout2.setOrientation(1);
        linearLayout2.setPadding(0, 0, 0, dp(10));
        LinearLayout linearLayout3 = new LinearLayout(this.activity);
        linearLayout3.setOrientation(0);
        linearLayout3.setGravity(16);
        TextView textView = new TextView(this.activity);
        textView.setText("A");
        textView.setTextColor(-1);
        textView.setTextSize(2, 17.0f);
        textView.setTypeface(Typeface.create("sans-serif-medium", 1));
        textView.setGravity(17);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(1);
        gradientDrawable.setColor(1711276032);
        gradientDrawable.setStroke(RangesKt.coerceAtLeast(dp(1), 1), 1442840575);
        textView.setBackground(gradientDrawable);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(dp(38), dp(38));
        layoutParams2.rightMargin = dp(10);
        Unit unit2 = Unit.INSTANCE;
        linearLayout3.addView(textView, layoutParams2);
        LinearLayout linearLayout4 = new LinearLayout(this.activity);
        linearLayout4.setOrientation(1);
        TextView textView2 = new TextView(this.activity);
        textView2.setText("副屏投屏");
        textView2.setTextSize(2, 18.0f);
        textView2.setTypeface(Typeface.create("sans-serif-medium", 1));
        textView2.setSingleLine(true);
        textView2.setEllipsize(TextUtils.TruncateAt.END);
        this.headerTitleView = textView2;
        linearLayout4.addView(textView2);
        TextView textView3 = new TextView(this.activity);
        textView3.setText("正在扫描副屏…");
        textView3.setTextSize(2, 12.5f);
        textView3.setSingleLine(true);
        textView3.setEllipsize(TextUtils.TruncateAt.END);
        this.headerScreenBadge = textView3;
        linearLayout4.addView(textView3);
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(0, -2, 1.0f);
        layoutParams3.rightMargin = dp(8);
        Unit unit3 = Unit.INSTANCE;
        linearLayout3.addView(linearLayout4, layoutParams3);
        LinearLayout linearLayout5 = new LinearLayout(this.activity);
        linearLayout5.setOrientation(0);
        linearLayout5.setGravity(16);
        this.headerWideActions = linearLayout5;
        linearLayout3.addView(linearLayout5, new LinearLayout.LayoutParams(-2, -2));
        this.refreshButton = SecondaryBoardManagerKt.fpComposeBoardPillCtrl(this.activity, "刷新", false, this.darkMode, new Function0() { // from class: com.zcplay.ext.cast.SecondaryCastOverlayView$$ExternalSyntheticLambda13
            public final Object invoke() {
                return SecondaryCastOverlayView.buildOverlayViews$lambda$43(this.f$0);
            }
        });
        this.boardButton = SecondaryBoardManagerKt.fpComposeBoardPillCtrl(this.activity, "副屏桌面", true, this.darkMode, new Function0() { // from class: com.zcplay.ext.cast.SecondaryCastOverlayView$$ExternalSyntheticLambda14
            public final Object invoke() {
                return SecondaryCastOverlayView.buildOverlayViews$lambda$44(this.f$0);
            }
        });
        this.recallButton = SecondaryBoardManagerKt.fpComposeBoardPillCtrl(this.activity, "撤回投屏", false, this.darkMode, new Function0() { // from class: com.zcplay.ext.cast.SecondaryCastOverlayView$$ExternalSyntheticLambda15
            public final Object invoke() {
                return SecondaryCastOverlayView.buildOverlayViews$lambda$45(this.f$0);
            }
        });
        TextView textViewFpComposeBoardPillCtrl = SecondaryBoardManagerKt.fpComposeBoardPillCtrl(this.activity, "关闭", false, this.darkMode, new Function0() { // from class: com.zcplay.ext.cast.SecondaryCastOverlayView$$ExternalSyntheticLambda16
            public final Object invoke() {
                return SecondaryCastOverlayView.buildOverlayViews$lambda$46(this.f$0);
            }
        });
        this.minimizeButton = textViewFpComposeBoardPillCtrl;
        linearLayout3.addView(textViewFpComposeBoardPillCtrl, new LinearLayout.LayoutParams(-2, dp(40)));
        linearLayout2.addView(linearLayout3, new LinearLayout.LayoutParams(-1, -2));
        LinearLayout linearLayout6 = new LinearLayout(this.activity);
        linearLayout6.setOrientation(0);
        linearLayout6.setGravity(16);
        this.headerCompactActions = linearLayout6;
        HorizontalScrollView horizontalScrollView = new HorizontalScrollView(this.activity);
        horizontalScrollView.setHorizontalScrollBarEnabled(false);
        horizontalScrollView.setOverScrollMode(2);
        horizontalScrollView.setVisibility(8);
        horizontalScrollView.addView(linearLayout6);
        this.headerCompactActionsScroll = horizontalScrollView;
        LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams4.topMargin = dp(8);
        Unit unit4 = Unit.INSTANCE;
        linearLayout2.addView(horizontalScrollView, layoutParams4);
        this.panelCard.addView(linearLayout2);
        TextView textView4 = new TextView(this.activity);
        textView4.setText("选择投放屏幕");
        textView4.setTextSize(2, 12.5f);
        textView4.setTypeface(Typeface.create("sans-serif-medium", 0));
        textView4.setPadding(dp(2), 0, 0, dp(6));
        this.screenSectionLabel = textView4;
        this.panelCard.addView(textView4);
        HorizontalScrollView horizontalScrollView2 = new HorizontalScrollView(this.activity);
        horizontalScrollView2.setHorizontalScrollBarEnabled(false);
        horizontalScrollView2.setOverScrollMode(2);
        LinearLayout linearLayout7 = new LinearLayout(this.activity);
        linearLayout7.setOrientation(0);
        this.screenRow = linearLayout7;
        horizontalScrollView2.addView(linearLayout7);
        this.panelCard.addView(horizontalScrollView2, new LinearLayout.LayoutParams(-1, -2));
        LinearLayout linearLayout8 = new LinearLayout(this.activity);
        linearLayout8.setOrientation(0);
        linearLayout8.setGravity(16);
        linearLayout8.setPadding(dp(12), dp(7), dp(10), dp(7));
        linearLayout8.setVisibility(8);
        TextView textView5 = new TextView(this.activity);
        textView5.setTextSize(2, 12.5f);
        textView5.setSingleLine(true);
        textView5.setEllipsize(TextUtils.TruncateAt.END);
        this.activeCastText = textView5;
        LinearLayout.LayoutParams layoutParams5 = new LinearLayout.LayoutParams(0, -2, 1.0f);
        layoutParams5.rightMargin = dp(8);
        Unit unit5 = Unit.INSTANCE;
        linearLayout8.addView(textView5, layoutParams5);
        TextView textViewFpComposeBoardPillCtrl2 = SecondaryBoardManagerKt.fpComposeBoardPillCtrl(this.activity, "撤回投屏", false, this.darkMode, new Function0() { // from class: com.zcplay.ext.cast.SecondaryCastOverlayView$$ExternalSyntheticLambda17
            public final Object invoke() {
                return SecondaryCastOverlayView.buildOverlayViews$lambda$56(this.f$0);
            }
        });
        textViewFpComposeBoardPillCtrl2.setTextSize(2, 12.0f);
        textViewFpComposeBoardPillCtrl2.setPadding(dp(12), 0, dp(12), 0);
        this.activeCastAction = textViewFpComposeBoardPillCtrl2;
        linearLayout8.addView(textViewFpComposeBoardPillCtrl2, new LinearLayout.LayoutParams(-2, dp(30)));
        this.activeCastBanner = linearLayout8;
        LinearLayout.LayoutParams layoutParams6 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams6.topMargin = dp(8);
        Unit unit6 = Unit.INSTANCE;
        this.panelCard.addView(linearLayout8, layoutParams6);
        TextView textView6 = new TextView(this.activity);
        textView6.setText("投屏应用（媒体与第三方应用）");
        textView6.setTextSize(2, 12.5f);
        textView6.setTypeface(Typeface.create("sans-serif-medium", 0));
        textView6.setPadding(dp(2), dp(10), 0, dp(6));
        this.appSectionLabel = textView6;
        this.panelCard.addView(textView6);
        FrameLayout frameLayout = new FrameLayout(this.activity);
        frameLayout.setPadding(dp(10), dp(6), dp(10), dp(8));
        this.appTray = frameLayout;
        ScrollView scrollView = new ScrollView(this.activity);
        scrollView.setVerticalScrollBarEnabled(false);
        LinearLayout linearLayout9 = new LinearLayout(this.activity);
        linearLayout9.setOrientation(1);
        this.appGridBox = linearLayout9;
        scrollView.addView(linearLayout9, new ViewGroup.LayoutParams(-1, -2));
        frameLayout.addView(scrollView, new FrameLayout.LayoutParams(-1, -1));
        TextView textView7 = new TextView(this.activity);
        textView7.setText("正在扫描媒体与第三方应用…");
        textView7.setTextSize(2, 13.5f);
        textView7.setGravity(17);
        textView7.setVisibility(0);
        this.emptyAppsLabel = textView7;
        frameLayout.addView(textView7, new FrameLayout.LayoutParams(-1, -1));
        this.panelCard.addView(frameLayout, new LinearLayout.LayoutParams(-1, 0, 1.0f));
        this.scrim.addView(this.panelCard, fpComposePanelGridParams());
        addView(this.scrim, new FrameLayout.LayoutParams(-1, -1));
        fpCommitResponsiveTopProfile(SecondaryCastOverlayHandleKt.fpDeriveMirrorGridMetrics(fpLocateLivePanelSpanPx(), currentDensity()).fpFetchMiniGrid());
        fpCommitPanelPalette();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final WindowInsets buildOverlayViews$lambda$31$lambda$30(View view, WindowInsets windowInsets) {
        int systemWindowInsetLeft;
        int systemWindowInsetTop;
        int systemWindowInsetRight;
        int systemWindowInsetBottom;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(windowInsets, "insets");
        if (Build.VERSION.SDK_INT >= 30) {
            Insets insets = windowInsets.getInsets(WindowInsets.Type.systemBars() | WindowInsets.Type.displayCutout());
            Intrinsics.checkNotNullExpressionValue(insets, "getInsets(...)");
            systemWindowInsetLeft = insets.left;
            systemWindowInsetTop = insets.top;
            systemWindowInsetRight = insets.right;
            systemWindowInsetBottom = insets.bottom;
        } else {
            systemWindowInsetLeft = windowInsets.getSystemWindowInsetLeft();
            systemWindowInsetTop = windowInsets.getSystemWindowInsetTop();
            systemWindowInsetRight = windowInsets.getSystemWindowInsetRight();
            systemWindowInsetBottom = windowInsets.getSystemWindowInsetBottom();
        }
        if (view.getPaddingLeft() == systemWindowInsetLeft && view.getPaddingTop() == systemWindowInsetTop && view.getPaddingRight() == systemWindowInsetRight && view.getPaddingBottom() == systemWindowInsetBottom) {
            return windowInsets;
        }
        view.setPadding(systemWindowInsetLeft, systemWindowInsetTop, systemWindowInsetRight, systemWindowInsetBottom);
        return windowInsets;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit buildOverlayViews$lambda$43(SecondaryCastOverlayView secondaryCastOverlayView) {
        secondaryCastOverlayView.fpSyncDevicesAndApps(true);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit buildOverlayViews$lambda$44(SecondaryCastOverlayView secondaryCastOverlayView) throws NoWhenBranchMatchedException {
        secondaryCastOverlayView.fpFlipSubBoard();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit buildOverlayViews$lambda$45(SecondaryCastOverlayView secondaryCastOverlayView) throws NoWhenBranchMatchedException {
        secondaryCastOverlayView.fpRecallSelectedPanel();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit buildOverlayViews$lambda$46(SecondaryCastOverlayView secondaryCastOverlayView) {
        secondaryCastOverlayView.fpCollapseToFloatCtrl();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit buildOverlayViews$lambda$56(SecondaryCastOverlayView secondaryCastOverlayView) throws NoWhenBranchMatchedException {
        secondaryCastOverlayView.fpRecallSelectedPanel();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final void fpCommitPanelPalette() throws NoWhenBranchMatchedException {
        boolean z = this.darkMode;
        int i = z ? -871164388 : -655165958;
        int i2 = z ? 1040187391 : 857219115;
        int i3 = z ? 654311423 : 370679851;
        int i4 = z ? 872385024 : 620726784;
        int i5 = z ? 1728023040 : 1440772096;
        int color = Color.parseColor(z ? "#F4F6FA" : "#161D26");
        int color2 = Color.parseColor(this.darkMode ? "#A7B0BE" : "#546172");
        LinearLayout linearLayout = this.panelCard;
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(i);
        gradientDrawable.setStroke(RangesKt.coerceAtLeast(dp(1), 1), i2);
        gradientDrawable.setCornerRadius(dp(24));
        linearLayout.setBackground(gradientDrawable);
        FrameLayout frameLayout = this.appTray;
        if (frameLayout != null) {
            GradientDrawable gradientDrawable2 = new GradientDrawable();
            gradientDrawable2.setColor(i3);
            gradientDrawable2.setCornerRadius(dp(16));
            frameLayout.setBackground(gradientDrawable2);
        }
        LinearLayout linearLayout2 = this.activeCastBanner;
        if (linearLayout2 != null) {
            GradientDrawable gradientDrawable3 = new GradientDrawable();
            gradientDrawable3.setColor(i4);
            gradientDrawable3.setStroke(RangesKt.coerceAtLeast(dp(1), 1), i5);
            gradientDrawable3.setCornerRadius(dp(12));
            linearLayout2.setBackground(gradientDrawable3);
        }
        TextView textView = this.activeCastText;
        if (textView != null) {
            textView.setTextColor(color);
        }
        TextView textView2 = this.headerTitleView;
        if (textView2 != null) {
            textView2.setTextColor(color);
        }
        TextView textView3 = this.headerScreenBadge;
        if (textView3 != null) {
            textView3.setTextColor(color2);
        }
        TextView textView4 = this.screenSectionLabel;
        if (textView4 != null) {
            textView4.setTextColor(color2);
        }
        TextView textView5 = this.appSectionLabel;
        if (textView5 != null) {
            textView5.setTextColor(color2);
        }
        TextView textView6 = this.emptyAppsLabel;
        if (textView6 != null) {
            textView6.setTextColor(color2);
        }
        TextView textView7 = this.refreshButton;
        if (textView7 != null) {
            fpOpStylePill(textView7, PillStyle.NEUTRAL);
        }
        TextView textView8 = this.minimizeButton;
        if (textView8 != null) {
            fpOpStylePill(textView8, PillStyle.NEUTRAL);
        }
        fpPatchTopActions();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final void fpOpStylePill(TextView textView, PillStyle pillStyle) throws NoWhenBranchMatchedException {
        int color;
        int color2;
        int i = WhenMappings.$EnumSwitchMapping$0[pillStyle.ordinal()];
        if (i == 1) {
            color = Color.parseColor("#D9FF8A00");
        } else if (i == 2) {
            color = Color.parseColor("#CCDC3545");
        } else {
            if (i != 3) {
                throw new NoWhenBranchMatchedException();
            }
            color = this.darkMode ? 956301311 : 571875372;
        }
        int i2 = WhenMappings.$EnumSwitchMapping$0[pillStyle.ordinal()];
        int i3 = 1728053247;
        if (i2 != 1 && i2 != 2) {
            if (i2 != 3) {
                throw new NoWhenBranchMatchedException();
            }
            i3 = this.darkMode ? 822083583 : 706093100;
        }
        int i4 = WhenMappings.$EnumSwitchMapping$0[pillStyle.ordinal()];
        if (i4 == 1 || i4 == 2) {
            color2 = -1;
        } else {
            if (i4 != 3) {
                throw new NoWhenBranchMatchedException();
            }
            color2 = Color.parseColor(this.darkMode ? "#F2F4F8" : "#18202B");
        }
        textView.setTextColor(color2);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(color);
        gradientDrawable.setStroke(RangesKt.coerceAtLeast(dp(1), 1), i3);
        gradientDrawable.setCornerRadius(dp(18));
        textView.setBackground(gradientDrawable);
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0077 A[PHI: r1
      0x0077: PHI (r1v14 java.lang.Integer) = (r1v5 java.lang.Integer), (r1v8 java.lang.Integer) binds: [B:18:0x0075, B:26:0x0094] A[DONT_GENERATE, DONT_INLINE]] */
    private final Pair<Integer, Integer> fpEffectiveViewportDimPx() {
        int iIntValue;
        int iIntValue2;
        DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
        Integer numValueOf = Integer.valueOf((this.scrim.getWidth() - this.scrim.getPaddingLeft()) - this.scrim.getPaddingRight());
        if (numValueOf.intValue() <= 0) {
            numValueOf = null;
        }
        Integer numValueOf2 = Integer.valueOf((this.scrim.getHeight() - this.scrim.getPaddingTop()) - this.scrim.getPaddingBottom());
        if (numValueOf2.intValue() <= 0) {
            numValueOf2 = null;
        }
        Integer numValueOf3 = Integer.valueOf(getWidth());
        if (numValueOf3.intValue() <= 0) {
            numValueOf3 = null;
        }
        Integer numValueOf4 = Integer.valueOf(getHeight());
        if (numValueOf4.intValue() <= 0) {
            numValueOf4 = null;
        }
        if (numValueOf != null) {
            iIntValue = numValueOf.intValue();
        } else if (numValueOf3 != null) {
            iIntValue = numValueOf3.intValue();
        } else {
            numValueOf = Integer.valueOf(this.viewportWidth);
            if (numValueOf.intValue() <= 0) {
                numValueOf = null;
            }
            if (numValueOf != null) {
                iIntValue = numValueOf.intValue();
            } else {
                iIntValue = displayMetrics.widthPixels;
            }
        }
        if (numValueOf2 != null) {
            iIntValue2 = numValueOf2.intValue();
        } else if (numValueOf4 != null) {
            iIntValue2 = numValueOf4.intValue();
        } else {
            Integer numValueOf5 = Integer.valueOf(this.viewportHeight);
            Integer num = numValueOf5.intValue() > 0 ? numValueOf5 : null;
            iIntValue2 = num != null ? num.intValue() : displayMetrics.heightPixels;
        }
        return TuplesKt.to(Integer.valueOf(iIntValue), Integer.valueOf(iIntValue2));
    }

    private final FrameLayout.LayoutParams fpComposePanelGridParams() {
        Pair<Integer, Integer> pairFpEffectiveViewportDimPx = fpEffectiveViewportDimPx();
        Pair<Integer, Integer> pairFpDeriveMirrorPanelDimPx = SecondaryCastOverlayHandleKt.fpDeriveMirrorPanelDimPx(((Number) pairFpEffectiveViewportDimPx.component1()).intValue(), ((Number) pairFpEffectiveViewportDimPx.component2()).intValue(), currentDensity());
        int iIntValue = ((Number) pairFpDeriveMirrorPanelDimPx.component1()).intValue();
        int iIntValue2 = ((Number) pairFpDeriveMirrorPanelDimPx.component2()).intValue();
        this.measuredPanelWidthPx = iIntValue;
        return new FrameLayout.LayoutParams(iIntValue, iIntValue2, 17);
    }

    private final void fpPatchPanelGridParams() {
        FrameLayout.LayoutParams layoutParamsFpComposePanelGridParams = fpComposePanelGridParams();
        ViewGroup.LayoutParams layoutParams = this.panelCard.getLayoutParams();
        FrameLayout.LayoutParams layoutParams2 = layoutParams instanceof FrameLayout.LayoutParams ? (FrameLayout.LayoutParams) layoutParams : null;
        if (layoutParams2 != null && layoutParams2.width == layoutParamsFpComposePanelGridParams.width && layoutParams2.height == layoutParamsFpComposePanelGridParams.height && layoutParams2.gravity == layoutParamsFpComposePanelGridParams.gravity) {
            return;
        }
        this.panelCard.setLayoutParams(layoutParamsFpComposePanelGridParams);
    }

    private final int fpLocateLivePanelSpanPx() {
        Pair<Integer, Integer> pairFpEffectiveViewportDimPx = fpEffectiveViewportDimPx();
        int iIntValue = ((Number) pairFpEffectiveViewportDimPx.component1()).intValue();
        int iIntValue2 = ((Number) SecondaryCastOverlayHandleKt.fpDeriveMirrorPanelDimPx(iIntValue, ((Number) pairFpEffectiveViewportDimPx.component2()).intValue(), currentDensity()).getFirst()).intValue();
        int i = this.measuredPanelWidthPx;
        if (i <= 0 || i > iIntValue) {
            return (this.panelCard.getWidth() <= 0 || this.panelCard.getWidth() > iIntValue) ? iIntValue2 : this.panelCard.getWidth();
        }
        return i;
    }

    static /* synthetic */ void syncResponsivePanelContent$default(SecondaryCastOverlayView secondaryCastOverlayView, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        secondaryCastOverlayView.fpReconcileResponsivePanelContent(z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void fpReconcileResponsivePanelContent(boolean z) {
        int iFpLocateLivePanelSpanPx = fpLocateLivePanelSpanPx();
        fpCommitResponsiveTopProfile(SecondaryCastOverlayHandleKt.fpDeriveMirrorGridMetrics(iFpLocateLivePanelSpanPx, currentDensity()).fpFetchMiniGrid());
        boolean z2 = Math.abs(iFpLocateLivePanelSpanPx - this.lastSyncedPanelWidthPx) >= dp(8);
        if (z || z2) {
            this.lastSyncedPanelWidthPx = iFpLocateLivePanelSpanPx;
            fpPaintSurfaceCards();
            fpPaintClientGrid();
        }
    }

    private final void fpCommitResponsiveTopProfile(boolean z) {
        LinearLayout linearLayout;
        HorizontalScrollView horizontalScrollView;
        if (Intrinsics.areEqual(this.compactHeaderApplied, Boolean.valueOf(z))) {
            return;
        }
        this.compactHeaderApplied = Boolean.valueOf(z);
        LinearLayout linearLayout2 = this.headerWideActions;
        if (linearLayout2 == null || (linearLayout = this.headerCompactActions) == null || (horizontalScrollView = this.headerCompactActionsScroll) == null) {
            return;
        }
        List<TextView> listListOfNotNull = CollectionsKt.listOfNotNull(new TextView[]{this.refreshButton, this.boardButton, this.recallButton});
        for (TextView textView : listListOfNotNull) {
            ViewParent parent = textView.getParent();
            ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
            if (viewGroup != null) {
                viewGroup.removeView(textView);
            }
        }
        if (!z) {
            linearLayout = linearLayout2;
        }
        int iDp = dp(z ? 38 : 40);
        int i = 0;
        for (TextView textView2 : listListOfNotNull) {
            int i2 = i + 1;
            boolean z2 = i == CollectionsKt.getLastIndex(listListOfNotNull);
            TextView textView3 = textView2;
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, iDp);
            layoutParams.rightMargin = (z && z2) ? 0 : dp(8);
            Unit unit = Unit.INSTANCE;
            linearLayout.addView(textView3, layoutParams);
            i = i2;
        }
        linearLayout2.setVisibility(z ? 8 : 0);
        horizontalScrollView.setVisibility(z ? 0 : 8);
        if (z) {
            this.panelCard.setPadding(dp(14), dp(14), dp(14), dp(14));
        } else {
            this.panelCard.setPadding(dp(22), dp(16), dp(22), dp(18));
        }
    }

    /* JADX WARN: Code duplicated, block: B:24:0x007d  */
    /* JADX WARN: Code duplicated, block: B:25:0x007f  */
    private final Pair<Integer, Boolean> resolveFallbackDockAnchor() {
        Object obj;
        Object obj2;
        try {
            Result.Companion companion = Result.Companion;
            SecondaryCastOverlayView secondaryCastOverlayView = this;
            obj = Result.constructor-impl(Boolean.valueOf(this.activity.getSharedPreferences("xcertplay_airplay", 0).getBoolean("right_hand_drive", false)));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
        if (Result.isFailure-impl(obj)) {
            obj = false;
        }
        Boolean bool = (Boolean) obj;
        boolean zBooleanValue = bool.booleanValue();
        try {
            Result.Companion companion3 = Result.Companion;
            SecondaryCastOverlayView secondaryCastOverlayView2 = this;
            obj2 = Result.constructor-impl(this.activity.getSharedPreferences("diplay_carplay_dock", 0).getString("dock", null));
        } catch (Throwable th2) {
            Result.Companion companion4 = Result.Companion;
            obj2 = Result.constructor-impl(ResultKt.createFailure(th2));
        }
        if (Result.isFailure-impl(obj2)) {
            obj2 = null;
        }
        String str = (String) obj2;
        int i = 80;
        if (!Intrinsics.areEqual(str, "BOTTOM")) {
            if (!Intrinsics.areEqual(str, "DRIVER_SIDE")) {
                Integer numValueOf = Integer.valueOf(getWidth());
                if (numValueOf.intValue() <= 0) {
                    numValueOf = null;
                }
                int iIntValue = numValueOf != null ? numValueOf.intValue() : this.viewportWidth;
                Integer numValueOf2 = Integer.valueOf(getHeight());
                Integer num = numValueOf2.intValue() > 0 ? numValueOf2 : null;
                int iIntValue2 = num != null ? num.intValue() : this.viewportHeight;
                if (iIntValue <= 0 || iIntValue2 <= iIntValue) {
                    if (zBooleanValue) {
                        i = 5;
                    } else {
                        i = 3;
                    }
                }
            } else if (zBooleanValue) {
                i = 5;
            } else {
                i = 3;
            }
        }
        return TuplesKt.to(Integer.valueOf(i), bool);
    }

    private final void applyVisibilityAndPosition() {
        int iDp;
        int iDp2;
        int i;
        int i2;
        int i3;
        if (!this.prefs.getOverlayEnabled() || !this.sessionVisible || this.destroyed) {
            if (this.isDraggingButton) {
                this.isDraggingButton = false;
                this.floatingButton.setDragging(false);
                this.floatingButton.setScaleX(1.0f);
                this.floatingButton.setScaleY(1.0f);
            }
            this.uiHandler.removeCallbacks(this.longPressDragRunnable);
            this.expanded = false;
            this.floatingButton.setVisibility(8);
            this.scrim.setVisibility(8);
            return;
        }
        if (this.isDraggingButton) {
            return;
        }
        Pair<Integer, Boolean> pairResolveActiveDockAnchor = resolveActiveDockAnchor();
        int iIntValue = ((Number) pairResolveActiveDockAnchor.component1()).intValue();
        boolean zBooleanValue = ((Boolean) pairResolveActiveDockAnchor.component2()).booleanValue();
        Pair<Integer, Integer> pairResolvedButtonSizePx = resolvedButtonSizePx(iIntValue);
        int iIntValue2 = ((Number) pairResolvedButtonSizePx.component1()).intValue();
        int iIntValue3 = ((Number) pairResolvedButtonSizePx.component2()).intValue();
        Integer numValueOf = Integer.valueOf(getWidth());
        if (numValueOf.intValue() <= 0) {
            numValueOf = null;
        }
        int iIntValue4 = numValueOf != null ? numValueOf.intValue() : this.viewportWidth;
        Integer numValueOf2 = Integer.valueOf(getHeight());
        if (numValueOf2.intValue() <= 0) {
            numValueOf2 = null;
        }
        int iIntValue5 = numValueOf2 != null ? numValueOf2.intValue() : this.viewportHeight;
        RememberedFloatingPosition rememberedFloatingPositionLoadCustomPosition = this.prefs.loadCustomPosition();
        if (rememberedFloatingPositionLoadCustomPosition != null) {
            Pair<Integer, Integer> pairFpLocateRememberedFloatPos = CastPrefsKt.fpLocateRememberedFloatPos(rememberedFloatingPositionLoadCustomPosition, iIntValue4, iIntValue5, iIntValue2, iIntValue3);
            applyAbsoluteButtonPosition(iIntValue2, iIntValue3, ((Number) pairFpLocateRememberedFloatPos.component1()).intValue(), ((Number) pairFpLocateRememberedFloatPos.component2()).intValue());
        } else {
            int iDp3 = dp(4);
            if (this.hostDockSlotProvided) {
                iDp = this.dockStackOffsetPx;
            } else if (iIntValue == 80) {
                iDp = this.hostAnchorProvided ? this.dockStackOffsetPx : this.reservedTopPx;
            } else {
                iDp = (this.hostAnchorProvided ? this.dockStackOffsetPx : this.reservedTopPx) + dp(117);
            }
            if (!this.hostDockSlotProvided || (iDp2 = this.dockEdgeInsetPx) <= 0) {
                if (iIntValue == 80) {
                    iDp2 = dp(98);
                } else {
                    iDp2 = dp(16);
                }
            }
            if (iIntValue == 5) {
                Integer numValueOf3 = Integer.valueOf(iIntValue5 - iIntValue3);
                numValueOf3.intValue();
                if (iIntValue5 <= 0) {
                    numValueOf3 = null;
                }
                Integer numValueOf4 = numValueOf3 != null ? Integer.valueOf(RangesKt.coerceAtLeast(numValueOf3.intValue(), 0)) : null;
                if (numValueOf4 != null) {
                    iDp = RangesKt.coerceIn(iDp, 0, numValueOf4.intValue());
                }
                Integer numValueOf5 = Integer.valueOf((iIntValue4 - iIntValue2) - iDp3);
                numValueOf5.intValue();
                if (iIntValue4 <= 0) {
                    numValueOf5 = null;
                }
                Integer numValueOf6 = numValueOf5 != null ? Integer.valueOf(RangesKt.coerceAtLeast(numValueOf5.intValue(), iDp3)) : null;
                if (numValueOf6 != null) {
                    iDp2 = RangesKt.coerceIn(iDp2, iDp3, numValueOf6.intValue());
                }
                i = 53;
                i2 = 0;
                i3 = 0;
            } else if (iIntValue == 80) {
                Integer numValueOf7 = Integer.valueOf(iIntValue4 - iIntValue2);
                numValueOf7.intValue();
                if (iIntValue4 <= 0) {
                    numValueOf7 = null;
                }
                Integer numValueOf8 = numValueOf7 != null ? Integer.valueOf(RangesKt.coerceAtLeast(numValueOf7.intValue(), 0)) : null;
                if (numValueOf8 != null) {
                    iDp = RangesKt.coerceIn(iDp, 0, numValueOf8.intValue());
                }
                Integer numValueOf9 = Integer.valueOf((iIntValue5 - iIntValue3) - iDp3);
                numValueOf9.intValue();
                if (iIntValue5 <= 0) {
                    numValueOf9 = null;
                }
                Integer numValueOf10 = numValueOf9 != null ? Integer.valueOf(RangesKt.coerceAtLeast(numValueOf9.intValue(), iDp3)) : null;
                if (numValueOf10 != null) {
                    iDp2 = RangesKt.coerceIn(iDp2, iDp3, numValueOf10.intValue());
                }
                if (zBooleanValue) {
                    i = 85;
                    i2 = 0;
                    i3 = iDp2;
                    iDp2 = iDp;
                    iDp = 0;
                } else {
                    i = 83;
                    i2 = iDp;
                    i3 = iDp2;
                    iDp = 0;
                    iDp2 = 0;
                }
            } else {
                Integer numValueOf11 = Integer.valueOf(iIntValue5 - iIntValue3);
                numValueOf11.intValue();
                if (iIntValue5 <= 0) {
                    numValueOf11 = null;
                }
                Integer numValueOf12 = numValueOf11 != null ? Integer.valueOf(RangesKt.coerceAtLeast(numValueOf11.intValue(), 0)) : null;
                if (numValueOf12 != null) {
                    iDp = RangesKt.coerceIn(iDp, 0, numValueOf12.intValue());
                }
                Integer numValueOf13 = Integer.valueOf((iIntValue4 - iIntValue2) - iDp3);
                numValueOf13.intValue();
                if (iIntValue4 <= 0) {
                    numValueOf13 = null;
                }
                Integer numValueOf14 = numValueOf13 != null ? Integer.valueOf(RangesKt.coerceAtLeast(numValueOf13.intValue(), iDp3)) : null;
                if (numValueOf14 != null) {
                    iDp2 = RangesKt.coerceIn(iDp2, iDp3, numValueOf14.intValue());
                }
                i = 51;
                i3 = 0;
                i2 = iDp2;
                iDp2 = 0;
            }
            ViewGroup.LayoutParams layoutParams = this.floatingButton.getLayoutParams();
            FrameLayout.LayoutParams layoutParams2 = layoutParams instanceof FrameLayout.LayoutParams ? (FrameLayout.LayoutParams) layoutParams : null;
            if (layoutParams2 == null || layoutParams2.width != iIntValue2 || layoutParams2.height != iIntValue3 || layoutParams2.gravity != i || layoutParams2.leftMargin != i2 || layoutParams2.topMargin != iDp || layoutParams2.rightMargin != iDp2 || layoutParams2.bottomMargin != i3) {
                CastFloatingButtonView castFloatingButtonView = this.floatingButton;
                FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(iIntValue2, iIntValue3, i);
                layoutParams3.leftMargin = i2;
                layoutParams3.topMargin = iDp;
                layoutParams3.rightMargin = iDp2;
                layoutParams3.bottomMargin = i3;
                castFloatingButtonView.setLayoutParams(layoutParams3);
            }
        }
        if (this.expanded) {
            this.floatingButton.setVisibility(8);
            this.scrim.setVisibility(0);
            this.scrim.requestApplyInsets();
        } else {
            this.scrim.setVisibility(8);
            this.floatingButton.setVisibility(0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void fpExpandLayer() throws NoWhenBranchMatchedException {
        if (!this.prefs.getOverlayEnabled() || this.destroyed) {
            return;
        }
        this.expanded = true;
        bringToFront();
        fpPatchPanelGridParams();
        fpCommitPanelPalette();
        fpReconcileResponsivePanelContent(true);
        applyVisibilityAndPosition();
        refreshDevicesAndApps$default(this, false, 1, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void fpCollapseToFloatCtrl() {
        this.expanded = false;
        applyVisibilityAndPosition();
    }

    static /* synthetic */ void refreshDevicesAndApps$default(SecondaryCastOverlayView secondaryCastOverlayView, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        secondaryCastOverlayView.fpSyncDevicesAndApps(z);
    }

    private final void fpSyncDevicesAndApps(final boolean z) {
        if (this.scanning || this.destroyed) {
            return;
        }
        this.scanning = true;
        if (this.apps.isEmpty()) {
            TextView textView = this.emptyAppsLabel;
            if (textView != null) {
                textView.setText("正在扫描媒体与第三方应用…");
            }
            TextView textView2 = this.emptyAppsLabel;
            if (textView2 != null) {
                textView2.setVisibility(0);
            }
        }
        new Thread(new Runnable() { // from class: com.zcplay.ext.cast.SecondaryCastOverlayView$$ExternalSyntheticLambda5
            @Override // java.lang.Runnable
            public final void run() {
                SecondaryCastOverlayView.refreshDevicesAndApps$lambda$91(this.f$0, z);
            }
        }, "zcarplay-cast-scan").start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void refreshDevicesAndApps$lambda$91(final SecondaryCastOverlayView secondaryCastOverlayView, final boolean z) {
        final List<CastDisplayInfo> listScan = CastDisplayScanner.INSTANCE.scan(secondaryCastOverlayView.activity);
        final List<CastAppEntry> listScan2 = CastAppCatalog.INSTANCE.scan(secondaryCastOverlayView.activity);
        secondaryCastOverlayView.uiHandler.post(new Runnable() { // from class: com.zcplay.ext.cast.SecondaryCastOverlayView$$ExternalSyntheticLambda19
            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
            @Override // java.lang.Runnable
            public final void run() throws NoWhenBranchMatchedException {
                SecondaryCastOverlayView.refreshDevicesAndApps$lambda$91$lambda$90(this.f$0, listScan, listScan2, z);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final void refreshDevicesAndApps$lambda$91$lambda$90(SecondaryCastOverlayView secondaryCastOverlayView, List list, List list2, boolean z) throws NoWhenBranchMatchedException {
        secondaryCastOverlayView.scanning = false;
        if (secondaryCastOverlayView.destroyed) {
            return;
        }
        secondaryCastOverlayView.displays = list;
        int iFpLocateSelectedPanelUid = CastDisplayScanner.INSTANCE.fpLocateSelectedPanelUid(secondaryCastOverlayView.displays, secondaryCastOverlayView.prefs.fpFetchSelectedPanelUid());
        secondaryCastOverlayView.selectedDisplayId = iFpLocateSelectedPanelUid;
        if (iFpLocateSelectedPanelUid > 0) {
            secondaryCastOverlayView.prefs.fpAssignSelectedPanelUid(iFpLocateSelectedPanelUid);
        }
        secondaryCastOverlayView.apps = list2;
        secondaryCastOverlayView.fpPaintSurfaceCards();
        secondaryCastOverlayView.fpPaintClientGrid();
        secondaryCastOverlayView.fpPatchTopActions();
        if (z) {
            Toast.makeText(secondaryCastOverlayView.activity, "已刷新：" + secondaryCastOverlayView.displays.size() + " 块副屏 · " + secondaryCastOverlayView.apps.size() + " 个应用", 0).show();
        }
    }

    private final CastDisplayInfo fpSelectedPanel() {
        Object next;
        Iterator<T> it = this.displays.iterator();
        while (it.hasNext()) {
            next = it.next();
            if (((CastDisplayInfo) next).getId() == this.selectedDisplayId) {
                return (CastDisplayInfo) next;
            }
        }
        next = null;
        return (CastDisplayInfo) next;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final void fpPatchTopActions() throws NoWhenBranchMatchedException {
        String str;
        String str2;
        CharSequence charSequence;
        String str3;
        CastDisplayInfo castDisplayInfoFpSelectedPanel = fpSelectedPanel();
        TextView textView = this.headerScreenBadge;
        if (textView != null) {
            if (castDisplayInfoFpSelectedPanel != null) {
                str3 = this.prefs.labelFor(castDisplayInfoFpSelectedPanel) + " · #" + castDisplayInfoFpSelectedPanel.getId() + " · " + castDisplayInfoFpSelectedPanel.fpDimCopy();
            }
            textView.setText(str3);
        }
        boolean z = castDisplayInfoFpSelectedPanel != null && SecondaryBoardManager.INSTANCE.fpVerifyLiveOn(castDisplayInfoFpSelectedPanel.getId());
        List<CastRecord> listFpMirrorRecordsFor = castDisplayInfoFpSelectedPanel != null ? this.prefs.fpMirrorRecordsFor(castDisplayInfoFpSelectedPanel.getId()) : CollectionsKt.emptyList();
        boolean z2 = castDisplayInfoFpSelectedPanel != null && CastCoverPresenter.INSTANCE.fpVerifyCovering(castDisplayInfoFpSelectedPanel.getId());
        boolean z3 = z || !listFpMirrorRecordsFor.isEmpty() || z2;
        TextView textView2 = this.boardButton;
        if (textView2 != null) {
            textView2.setText(z ? "撤回桌面" : "副屏桌面");
            textView2.setEnabled((castDisplayInfoFpSelectedPanel == null || this.recalling) ? false : true);
            textView2.setAlpha(textView2.isEnabled() ? 1.0f : 0.45f);
            fpOpStylePill(textView2, (z || castDisplayInfoFpSelectedPanel == null) ? PillStyle.NEUTRAL : PillStyle.ACCENT);
        }
        TextView textView3 = this.recallButton;
        if (textView3 != null) {
            if (!this.recalling) {
                if (!listFpMirrorRecordsFor.isEmpty() || z || !z2) {
                    if (!listFpMirrorRecordsFor.isEmpty()) {
                        charSequence = "撤回投屏(" + listFpMirrorRecordsFor.size() + ")";
                    }
                }
            }
            textView3.setText(charSequence);
            textView3.setEnabled((castDisplayInfoFpSelectedPanel == null || !z3 || this.recalling) ? false : true);
            textView3.setAlpha(textView3.isEnabled() ? 1.0f : 0.45f);
            fpOpStylePill(textView3, (!z3 || castDisplayInfoFpSelectedPanel == null) ? PillStyle.NEUTRAL : PillStyle.DANGER);
        }
        LinearLayout linearLayout = this.activeCastBanner;
        if (linearLayout != null) {
            if (castDisplayInfoFpSelectedPanel != null) {
                List<CastRecord> list = listFpMirrorRecordsFor;
                if (!list.isEmpty() || z2) {
                    linearLayout.setVisibility(0);
                    TextView textView4 = this.activeCastText;
                    if (textView4 != null) {
                        String str4 = "";
                        if (!list.isEmpty()) {
                            String strJoinToString$default = CollectionsKt.joinToString$default(CollectionsKt.take(listFpMirrorRecordsFor, 2), "、", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1() { // from class: com.zcplay.ext.cast.SecondaryCastOverlayView$$ExternalSyntheticLambda9
                                public final Object invoke(Object obj) {
                                    return SecondaryCastOverlayView.updateHeaderActions$lambda$95((CastRecord) obj);
                                }
                            }, 30, (Object) null);
                            if (listFpMirrorRecordsFor.size() > 2) {
                                str4 = " 等 " + listFpMirrorRecordsFor.size() + " 个应用";
                            }
                            str2 = "当前已投放：" + strJoinToString$default + str4;
                        } else {
                            String strFpCoveredCaption = CastCoverPresenter.INSTANCE.fpCoveredCaption(castDisplayInfoFpSelectedPanel.getId());
                            str4 = strFpCoveredCaption != null ? strFpCoveredCaption : "";
                            if (str4.length() > 0) {
                                str = "当前副屏已遮挡「" + str4 + "」";
                            } else {
                                str = "当前副屏画面已遮挡";
                            }
                            str2 = str;
                        }
                        textView4.setText(str2);
                    }
                    TextView textView5 = this.activeCastAction;
                    if (textView5 != null) {
                        textView5.setText((listFpMirrorRecordsFor.isEmpty() && z2) ? "解除遮挡" : "一键撤回");
                        textView5.setEnabled(true ^ this.recalling);
                        fpOpStylePill(textView5, !list.isEmpty() ? PillStyle.DANGER : PillStyle.NEUTRAL);
                        return;
                    }
                    return;
                }
            }
            linearLayout.setVisibility(8);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence updateHeaderActions$lambda$95(CastRecord castRecord) {
        Intrinsics.checkNotNullParameter(castRecord, "it");
        return castRecord.getLabel();
    }

    private final void fpPaintSurfaceCards() {
        int i;
        int color;
        String strFpDimCopy;
        int color2;
        LinearLayout linearLayout = this.screenRow;
        if (linearLayout == null) {
            return;
        }
        linearLayout.removeAllViews();
        int color3 = Color.parseColor(this.darkMode ? "#F4F6FA" : "#161D26");
        int color4 = Color.parseColor(this.darkMode ? "#A7B0BE" : "#546172");
        int i2 = 0;
        int i3 = 1;
        if (this.displays.isEmpty()) {
            LinearLayout linearLayout2 = new LinearLayout(this.activity);
            linearLayout2.setOrientation(1);
            linearLayout2.setGravity(16);
            linearLayout2.setPadding(dp(14), dp(10), dp(14), dp(10));
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setColor(this.darkMode ? 654311423 : 370679851);
            gradientDrawable.setCornerRadius(dp(14));
            linearLayout2.setBackground(gradientDrawable);
            TextView textView = new TextView(this.activity);
            textView.setText("未检测到副屏");
            textView.setTextColor(color3);
            textView.setTextSize(2, 13.5f);
            textView.setTypeface(Typeface.create("sans-serif-medium", 1));
            linearLayout2.addView(textView);
            TextView textView2 = new TextView(this.activity);
            textView2.setText("开启副驾或后排屏幕后点击右上角「刷新」");
            textView2.setTextColor(color4);
            textView2.setTextSize(2, 11.5f);
            textView2.setPadding(0, dp(2), 0, 0);
            linearLayout2.addView(textView2);
            linearLayout.addView(linearLayout2, new LinearLayout.LayoutParams(dp(280), dp(64)));
            return;
        }
        Iterator<CastDisplayInfo> it = this.displays.iterator();
        while (it.hasNext()) {
            final CastDisplayInfo next = it.next();
            int i4 = next.getId() == this.selectedDisplayId ? i3 : i2;
            boolean zFpVerifyLiveOn = SecondaryBoardManager.INSTANCE.fpVerifyLiveOn(next.getId());
            List<CastRecord> listFpMirrorRecordsFor = this.prefs.fpMirrorRecordsFor(next.getId());
            boolean zFpVerifyCovering = CastCoverPresenter.INSTANCE.fpVerifyCovering(next.getId());
            LinearLayout linearLayout3 = new LinearLayout(this.activity);
            linearLayout3.setOrientation(i3);
            linearLayout3.setPadding(dp(12), dp(8), dp(12), dp(8));
            linearLayout3.setClickable(true);
            linearLayout3.setFocusable(true);
            GradientDrawable gradientDrawable2 = new GradientDrawable();
            if (i4 != 0 && this.darkMode) {
                i = 1308592640;
            } else if (i4 == 0 || this.darkMode) {
                i = this.darkMode ? 654311423 : 404234283;
            } else {
                i = 872385024;
            }
            gradientDrawable2.setColor(i);
            int iCoerceAtLeast = RangesKt.coerceAtLeast(dp(i4 != 0 ? 2 : 1), 1);
            if (i4 != 0) {
                color = Color.parseColor("#FF8A00");
            } else {
                color = this.darkMode ? 721420287 : 572006443;
            }
            gradientDrawable2.setStroke(iCoerceAtLeast, color);
            gradientDrawable2.setCornerRadius(dp(14));
            linearLayout3.setBackground(gradientDrawable2);
            linearLayout3.setOnClickListener(new View.OnClickListener() { // from class: com.zcplay.ext.cast.SecondaryCastOverlayView$$ExternalSyntheticLambda0
                /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) throws NoWhenBranchMatchedException {
                    SecondaryCastOverlayView.renderScreenCards$lambda$103$lambda$102(this.f$0, next, view);
                }
            });
            LinearLayout linearLayout4 = new LinearLayout(this.activity);
            linearLayout4.setOrientation(0);
            linearLayout4.setGravity(16);
            TextView textView3 = new TextView(this.activity);
            int i5 = color4;
            textView3.setText("#" + next.getId());
            textView3.setTextColor(i4 != 0 ? Color.parseColor("#FFB257") : i5);
            textView3.setTextSize(2, 11.5f);
            textView3.setTypeface(Typeface.create("sans-serif-medium", 1));
            Iterator<CastDisplayInfo> it2 = it;
            linearLayout4.addView(textView3, new LinearLayout.LayoutParams(0, -2, 1.0f));
            TextView textView4 = new TextView(this.activity);
            textView4.setText(next.fpFetchHoldsTap() ? "可触控" : "仅观看");
            textView4.setTextColor(next.fpFetchHoldsTap() ? Color.parseColor("#4ADE80") : i5);
            textView4.setTextSize(2, 10.5f);
            linearLayout4.addView(textView4);
            linearLayout3.addView(linearLayout4);
            TextView textView5 = new TextView(this.activity);
            textView5.setText(this.prefs.labelFor(next));
            textView5.setTextColor(color3);
            textView5.setTextSize(2, 13.5f);
            textView5.setTypeface(Typeface.create("sans-serif-medium", i4));
            textView5.setSingleLine(true);
            textView5.setEllipsize(TextUtils.TruncateAt.END);
            i2 = 0;
            textView5.setPadding(0, dp(2), 0, 0);
            linearLayout3.addView(textView5);
            List<CastRecord> list = listFpMirrorRecordsFor;
            if (!list.isEmpty()) {
                strFpDimCopy = "已投放：" + ((CastRecord) CollectionsKt.first(listFpMirrorRecordsFor)).getLabel();
            } else if (zFpVerifyLiveOn) {
                strFpDimCopy = "副屏桌面运行中";
            } else if (zFpVerifyCovering) {
                strFpDimCopy = "画面已遮挡";
            } else {
                strFpDimCopy = next.fpDimCopy();
            }
            if (!list.isEmpty()) {
                color2 = Color.parseColor("#FFB257");
            } else if (zFpVerifyLiveOn) {
                color2 = Color.parseColor("#4ADE80");
            } else {
                color2 = zFpVerifyCovering ? Color.parseColor("#F87171") : i5;
            }
            TextView textView6 = new TextView(this.activity);
            textView6.setText(strFpDimCopy);
            textView6.setTextColor(color2);
            textView6.setTextSize(2, 11.0f);
            textView6.setSingleLine(true);
            textView6.setEllipsize(TextUtils.TruncateAt.END);
            linearLayout3.addView(textView6);
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(dp(Intrinsics.areEqual(this.compactHeaderApplied, true) ? 164 : 188), dp(74));
            layoutParams.rightMargin = dp(10);
            Unit unit = Unit.INSTANCE;
            linearLayout.addView(linearLayout3, layoutParams);
            i3 = 1;
            color4 = i5;
            it = it2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final void renderScreenCards$lambda$103$lambda$102(SecondaryCastOverlayView secondaryCastOverlayView, CastDisplayInfo castDisplayInfo, View view) throws NoWhenBranchMatchedException {
        secondaryCastOverlayView.selectedDisplayId = castDisplayInfo.getId();
        secondaryCastOverlayView.prefs.fpAssignSelectedPanelUid(castDisplayInfo.getId());
        secondaryCastOverlayView.fpPaintSurfaceCards();
        secondaryCastOverlayView.fpPatchTopActions();
    }

    private final void fpPaintClientGrid() {
        TextView textView;
        LinearLayout linearLayout = this.appGridBox;
        if (linearLayout == null || (textView = this.emptyAppsLabel) == null) {
            return;
        }
        if (this.apps.isEmpty()) {
            linearLayout.removeAllViews();
            textView.setText(this.scanning ? "正在扫描媒体与第三方应用…" : "暂无可投放的媒体或第三方应用");
            textView.setVisibility(0);
        } else {
            textView.setVisibility(8);
            CastGridMetrics castGridMetricsFpDeriveMirrorGridMetrics = SecondaryCastOverlayHandleKt.fpDeriveMirrorGridMetrics(RangesKt.coerceAtLeast(fpLocateLivePanelSpanPx(), dp(280)), currentDensity());
            SecondaryBoardManagerKt.fpPopulateClientGrid(this.activity, linearLayout, this.apps, castGridMetricsFpDeriveMirrorGridMetrics.fpFetchCols(), castGridMetricsFpDeriveMirrorGridMetrics.fpFetchGlyphDimDp(), Color.parseColor(this.darkMode ? "#F2F4F8" : "#161D26"), castGridMetricsFpDeriveMirrorGridMetrics.fpFetchCaptionCopySp(), new Function1() { // from class: com.zcplay.ext.cast.SecondaryCastOverlayView$$ExternalSyntheticLambda1
                public final Object invoke(Object obj) {
                    return SecondaryCastOverlayView.renderAppGrid$lambda$110(this.f$0, (CastAppEntry) obj);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit renderAppGrid$lambda$110(SecondaryCastOverlayView secondaryCastOverlayView, CastAppEntry castAppEntry) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(castAppEntry, "entry");
        secondaryCastOverlayView.fpOnClientSelected(castAppEntry);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final void fpOnClientSelected(CastAppEntry castAppEntry) throws NoWhenBranchMatchedException {
        CastDisplayInfo castDisplayInfoFpSelectedPanel = fpSelectedPanel();
        if (castDisplayInfoFpSelectedPanel == null) {
            Toast.makeText(this.activity, "请先选择投放屏幕", 0).show();
            return;
        }
        CastCoverPresenter.INSTANCE.fpOpDismissOn(castDisplayInfoFpSelectedPanel.getId());
        CastLaunchResult castLaunchResultFpLaunchClient = CastLauncher.INSTANCE.fpLaunchClient(this.activity, castAppEntry.getPackageName(), castDisplayInfoFpSelectedPanel.getId());
        if (castLaunchResultFpLaunchClient.getSuccess()) {
            SecondaryBoardManager.INSTANCE.recordAppCast$ext_secondary_cast(this.host, castAppEntry, castDisplayInfoFpSelectedPanel.getId());
            fpPaintSurfaceCards();
            fpPatchTopActions();
            Toast.makeText(this.activity, "已投放到 " + this.prefs.labelFor(castDisplayInfoFpSelectedPanel) + "：" + castAppEntry.getLabel(), 0).show();
            return;
        }
        Activity activity = this.activity;
        String errorMessage = castLaunchResultFpLaunchClient.getErrorMessage();
        if (errorMessage == null) {
            errorMessage = "投放失败";
        }
        Toast.makeText(activity, errorMessage, 0).show();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final void fpRecallSelectedPanel() throws NoWhenBranchMatchedException {
        if (this.recalling || this.destroyed) {
            return;
        }
        CastDisplayInfo castDisplayInfoFpSelectedPanel = fpSelectedPanel();
        if (castDisplayInfoFpSelectedPanel == null) {
            Toast.makeText(this.activity, "请先选择投放屏幕", 0).show();
            return;
        }
        this.recalling = true;
        fpPatchTopActions();
        SecondaryBoardManager.INSTANCE.fpRecallOnPanel(this.activity, this.prefs, castDisplayInfoFpSelectedPanel.getId(), this.prefs.labelFor(castDisplayInfoFpSelectedPanel), new Function1() { // from class: com.zcplay.ext.cast.SecondaryCastOverlayView$$ExternalSyntheticLambda2
            public final Object invoke(Object obj) {
                return SecondaryCastOverlayView.recallSelectedDisplay$lambda$111(this.f$0, (String) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit recallSelectedDisplay$lambda$111(SecondaryCastOverlayView secondaryCastOverlayView, String str) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(str, "feedback");
        secondaryCastOverlayView.recalling = false;
        if (!secondaryCastOverlayView.destroyed) {
            secondaryCastOverlayView.fpPaintSurfaceCards();
            secondaryCastOverlayView.fpPatchTopActions();
            Toast.makeText(secondaryCastOverlayView.activity, str, 0).show();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final void fpFlipSubBoard() throws NoWhenBranchMatchedException {
        String str;
        CastDisplayInfo castDisplayInfoFpSelectedPanel = fpSelectedPanel();
        if (castDisplayInfoFpSelectedPanel == null) {
            Toast.makeText(this.activity, "请先选择投放屏幕", 0).show();
            return;
        }
        String strLabelFor = this.prefs.labelFor(castDisplayInfoFpSelectedPanel);
        if (SecondaryBoardManager.INSTANCE.fpVerifyLiveOn(castDisplayInfoFpSelectedPanel.getId())) {
            SecondaryBoardManager.INSTANCE.fpOpDismissOn(castDisplayInfoFpSelectedPanel.getId());
            Toast.makeText(this.activity, "已撤回 " + strLabelFor + " 副屏桌面", 0).show();
        } else {
            boolean zFpOpLaunchBoard = SecondaryBoardManager.INSTANCE.fpOpLaunchBoard(this.activity, this.host, castDisplayInfoFpSelectedPanel.getId(), strLabelFor);
            Activity activity = this.activity;
            if (zFpOpLaunchBoard) {
                str = "已在 " + strLabelFor + " 打开副屏桌面";
            } else {
                str = "无法在该屏幕打开副屏桌面";
            }
            Toast.makeText(activity, str, 0).show();
        }
        fpPaintSurfaceCards();
        fpPatchTopActions();
    }

    private final int dp(int value) {
        return MathKt.roundToInt(value * currentDensity());
    }

    /* JADX INFO: compiled from: SecondaryCastOverlayHandle.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lcom/zcplay/ext/cast/SecondaryCastOverlayView$Companion;", "", "<init>", "()V", "LONG_PRESS_DRAG_MS", "", SecondaryCastExtensionPlugin.MODULE_ID}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}
