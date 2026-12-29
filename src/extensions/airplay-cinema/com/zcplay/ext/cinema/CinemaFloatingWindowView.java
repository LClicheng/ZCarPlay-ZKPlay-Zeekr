package com.zcplay.ext.cinema;

import android.app.Activity;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.SurfaceTexture;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.Surface;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.SeekBar;
import android.widget.TextView;
import android.widget.Toast;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.math.MathKt;
import kotlin.ranges.RangesKt;
import kotlin.reflect.KFunction;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: CinemaFloatingWindowView.kt */
@Metadata(d1 = {"\u0000è\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\b\b\u0000\u0018\u0000 £\u00012\u00020\u0001:\u0002£\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\u0004\b\u000b\u0010\fJ\u0016\u0010n\u001a\u00020\n2\u0006\u0010o\u001a\u00020\"2\u0006\u0010p\u001a\u00020\"J\u0016\u0010q\u001a\u00020\n2\u0006\u0010o\u001a\u00020\"2\u0006\u0010p\u001a\u00020\"J\u0006\u0010r\u001a\u00020\u0007J\b\u0010s\u001a\u00020\nH\u0002J\u0006\u0010t\u001a\u00020\nJ\b\u0010u\u001a\u00020\nH\u0002J\u0006\u0010v\u001a\u00020\nJ\b\u0010w\u001a\u00020\nH\u0002J\b\u0010x\u001a\u00020\nH\u0002J\u0010\u0010y\u001a\u00020\n2\u0006\u0010z\u001a\u00020%H\u0002J\u0010\u0010{\u001a\u00020\n2\u0006\u0010|\u001a\u00020\"H\u0002J\b\u0010}\u001a\u00020\nH\u0002J\u0010\u0010~\u001a\u00020\n2\u0006\u0010\u007f\u001a\u00020iH\u0002J\u0013\u0010\u0080\u0001\u001a\u00020\n2\b\u0010\u0081\u0001\u001a\u00030\u0082\u0001H\u0002J\u0010\u0010\u0083\u0001\u001a\u00020\n2\u0007\u0010\u0084\u0001\u001a\u00020\u0007J\u0018\u0010\u0085\u0001\u001a\u00020\n2\r\u0010\u0086\u0001\u001a\b\u0012\u0004\u0012\u00020\n0\tH\u0002J\u0013\u0010\u0087\u0001\u001a\u00030\u0088\u00012\u0007\u0010\u0089\u0001\u001a\u000204H\u0002J\t\u0010\u008a\u0001\u001a\u00020\nH\u0002J\t\u0010\u008b\u0001\u001a\u00020\nH\u0002J\t\u0010\u008c\u0001\u001a\u00020\nH\u0002J\t\u0010\u008d\u0001\u001a\u00020\nH\u0002J\t\u0010\u008e\u0001\u001a\u00020\"H\u0002J\t\u0010\u008f\u0001\u001a\u00020\"H\u0002J,\u0010\u0090\u0001\u001a\u0002082\u0007\u0010\u0091\u0001\u001a\u00020\u00152\t\b\u0002\u0010\u0092\u0001\u001a\u00020\u00072\r\u0010\u0093\u0001\u001a\b\u0012\u0004\u0012\u00020\n0\tH\u0002J7\u0010\u0094\u0001\u001a\u0002082\u0007\u0010\u0091\u0001\u001a\u00020\u00152\t\b\u0002\u0010\u0095\u0001\u001a\u00020\u00072\t\b\u0002\u0010\u0092\u0001\u001a\u00020\u00072\r\u0010\u0093\u0001\u001a\b\u0012\u0004\u0012\u00020\n0\tH\u0002J\n\u0010\u0096\u0001\u001a\u00030\u0097\u0001H\u0002J\n\u0010\u0098\u0001\u001a\u00030\u0097\u0001H\u0002JF\u0010\u0099\u0001\u001a\u0002082\u0007\u0010\u009a\u0001\u001a\u00020\u00152\b\u0010\u009b\u0001\u001a\u00030\u009c\u00012\u0007\u0010\u009d\u0001\u001a\u00020\"2\t\b\u0002\u0010\u009e\u0001\u001a\u00020\u00072\t\b\u0002\u0010\u009f\u0001\u001a\u00020\u00072\t\b\u0002\u0010 \u0001\u001a\u00020\u0007H\u0002J\u0012\u0010¡\u0001\u001a\u00020\"2\u0007\u0010¢\u0001\u001a\u00020\"H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R*\u0010\u000f\u001a\u001e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t0\u0010j\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t`\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\u0016\u001a\u00020\u00178BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u0018\u0010\u0019R\u000e\u0010\u001c\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u001eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020 X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\"X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020\"X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020%X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010&\u001a\u0004\u0018\u00010'X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010(\u001a\u00020\"X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010)\u001a\u0004\u0018\u00010*X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010+\u001a\u00020,X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010-\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010.\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010/\u001a\u0004\u0018\u000100X\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u00101\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00102\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00103\u001a\u000204X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00105\u001a\u000206X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00107\u001a\u000208X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00109\u001a\u000208X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010:\u001a\u000208X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010;\u001a\u000208X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010<\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010=\u001a\u00020>X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010?\u001a\u00020@X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010A\u001a\u000208X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010B\u001a\u000204X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010C\u001a\u000204X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010D\u001a\u00020EX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010F\u001a\u000208X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010G\u001a\u000208X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010H\u001a\u000208X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010I\u001a\u000208X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010J\u001a\u000208X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010K\u001a\u000208X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010L\u001a\u000208X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010M\u001a\u000208X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010N\u001a\u000208X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010O\u001a\u000208X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010P\u001a\u000208X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010Q\u001a\u000208X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010R\u001a\u00020SX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010T\u001a\u000204X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010U\u001a\u000204X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010V\u001a\u000204X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010W\u001a\u000208X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010X\u001a\u000208X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010Y\u001a\u000208X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010Z\u001a\u000208X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010[\u001a\u000208X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\\\u001a\u00020]X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010^\u001a\u000208X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010_\u001a\u000204X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010`\u001a\u000208X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010a\u001a\u000208X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010b\u001a\u000208X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010c\u001a\u000208X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010d\u001a\u000208X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010e\u001a\u000208X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010f\u001a\u000208X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010g\u001a\u000208X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010h\u001a\u00020iX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010j\u001a\u00020iX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010k\u001a\u000208X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010l\u001a\u00020mX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006¤\u0001"}, d2 = {"Lcom/zcplay/ext/cinema/CinemaFloatingWindowView;", "Landroid/widget/FrameLayout;", "activity", "Landroid/app/Activity;", "boundsStore", "Lcom/zcplay/ext/cinema/CinemaWindowBoundsStore;", "initialNight", "", "onRequestClose", "Lkotlin/Function0;", "", "<init>", "(Landroid/app/Activity;Lcom/zcplay/ext/cinema/CinemaWindowBoundsStore;ZLkotlin/jvm/functions/Function0;)V", "zh", "night", "appearanceUpdates", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "actionPanel", "Lcom/zcplay/ext/cinema/CinemaPanel;", "shownDisplayError", "", "sources", "Lcom/zcplay/ext/cinema/CinemaSourcesDialog;", "getSources", "()Lcom/zcplay/ext/cinema/CinemaSourcesDialog;", "sources$delegate", "Lkotlin/Lazy;", "sourcesOpened", "ui", "Lcom/zcplay/ext/cinema/CinemaUiScaler;", "handler", "Landroid/os/Handler;", "viewportW", "", "viewportH", "currentRect", "Lcom/zcplay/ext/cinema/ResolvedCinemaWindowRect;", "floatingBounds", "Lcom/zcplay/ext/cinema/RememberedCinemaWindowBounds;", "sizePresetIndex", "lastPhotoIdentity", "", "lastRenderedMode", "Lcom/zcplay/ext/cinema/CinemaMode;", "lastSecondaryPresentationActive", "seekingByUser", "activeSurface", "Landroid/view/Surface;", "detachStateListener", "destroyed", "headerBar", "Landroid/widget/LinearLayout;", "headerDot", "Landroid/view/View;", "headerTitleText", "Landroid/widget/TextView;", "headerDisplayBtn", "headerSizeBtn", "headerFullBtn", "videoLayer", "textureView", "Lcom/zcplay/ext/cinema/AspectRatioTextureView;", "photoView", "Landroid/widget/ImageView;", "bannerPill", "playbackHudBar", "hudSeekRow", "hudSeekBar", "Landroid/widget/SeekBar;", "hudTimeText", "hudRewBtn", "hudPlayPauseBtn", "hudFwdBtn", "hudSpeedBtn", "hudRotateBtn", "hudScaleBtn", "hudSnapBtn", "hudRestoreAudioBtn", "hudSurroundBtn", "hudStopBtn", "remoteStopBtn", "standbyScroll", "Landroid/widget/ScrollView;", "standbyPairRow", "standbyHeroCol", "standbyQrCol", "standbyDeviceName", "standbyNetSub", "standbyChannelText", "standbyHandshakeText", "standbySurroundBtn", "standbyQrImg", "Lcom/zcplay/ext/cinema/CinemaQrView;", "standbyQrUrl", "remoteClusterLayer", "remoteClusterTitle", "remoteClusterSub", "remoteClusterPlayBtn", "remoteClusterSpeedBtn", "remoteClusterRotateBtn", "remoteClusterScaleBtn", "remoteClusterRestoreAudioBtn", "remoteClusterSurroundBtn", "leftResizeGrip", "Lcom/zcplay/ext/cinema/CinemaResizeGripView;", "rightResizeGrip", "resizeBadge", "hideChromeRunnable", "Ljava/lang/Runnable;", "applyInitialBounds", "vw", "vh", "onHostViewportChanged", "restoreIfFullScreen", "toggleFullScreen", "onHostResume", "showNetworkSources", "destroy", "snapWindowToVideoAspect", "cycleWindowSizePreset", "applyBoundsRect", "rect", "updateStandbyOrientationForWidth", "windowWidthPx", "installHeaderDragListener", "installResizeGripListener", "grip", "renderState", "state", "Lcom/zcplay/ext/cinema/CinemaUiState;", "updateAppearance", "nextNight", "bindAppearance", "update", "scrollActions", "Landroid/widget/HorizontalScrollView;", "row", "togglePlaybackChrome", "rescheduleIfPlaying", "openSpeedPicker", "scheduleChromeHide", "minWindowWidthPx", "minWindowHeightPx", "makeHeaderAction", "label", "danger", "onClick", "makeHudPill", "primary", "headerBtnLp", "Landroid/widget/LinearLayout$LayoutParams;", "hudBtnLp", "styledText", "content", "spSize", "", "color", "bold", "singleLine", "followTheme", "dp", "v", "Companion", AirPlayCinemaExtensionPlugin.MODULE_ID}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class CinemaFloatingWindowView extends FrameLayout {

    @Deprecated
    public static final long CHROME_AUTO_HIDE_MS = 3500;
    private static final Companion Companion = new Companion(null);
    private CinemaPanel actionPanel;
    private Surface activeSurface;
    private final Activity activity;
    private final ArrayList<Function0<Unit>> appearanceUpdates;
    private final TextView bannerPill;
    private final CinemaWindowBoundsStore boundsStore;
    private ResolvedCinemaWindowRect currentRect;
    private boolean destroyed;
    private Function0<Unit> detachStateListener;
    private RememberedCinemaWindowBounds floatingBounds;
    private final Handler handler;
    private final LinearLayout headerBar;
    private final TextView headerDisplayBtn;
    private final View headerDot;
    private final TextView headerFullBtn;
    private final TextView headerSizeBtn;
    private final TextView headerTitleText;
    private final Runnable hideChromeRunnable;
    private final TextView hudFwdBtn;
    private final TextView hudPlayPauseBtn;
    private final TextView hudRestoreAudioBtn;
    private final TextView hudRewBtn;
    private final TextView hudRotateBtn;
    private final TextView hudScaleBtn;
    private final SeekBar hudSeekBar;
    private final LinearLayout hudSeekRow;
    private final TextView hudSnapBtn;
    private final TextView hudSpeedBtn;
    private final TextView hudStopBtn;
    private final TextView hudSurroundBtn;
    private final TextView hudTimeText;
    private byte[] lastPhotoIdentity;
    private CinemaMode lastRenderedMode;
    private boolean lastSecondaryPresentationActive;
    private final CinemaResizeGripView leftResizeGrip;
    private boolean night;
    private final Function0<Unit> onRequestClose;
    private final ImageView photoView;
    private final LinearLayout playbackHudBar;
    private final LinearLayout remoteClusterLayer;
    private final TextView remoteClusterPlayBtn;
    private final TextView remoteClusterRestoreAudioBtn;
    private final TextView remoteClusterRotateBtn;
    private final TextView remoteClusterScaleBtn;
    private final TextView remoteClusterSpeedBtn;
    private final TextView remoteClusterSub;
    private final TextView remoteClusterSurroundBtn;
    private final TextView remoteClusterTitle;
    private final TextView remoteStopBtn;
    private final TextView resizeBadge;
    private final CinemaResizeGripView rightResizeGrip;
    private boolean seekingByUser;
    private String shownDisplayError;
    private int sizePresetIndex;

    /* JADX INFO: renamed from: sources$delegate, reason: from kotlin metadata */
    private final Lazy sources;
    private boolean sourcesOpened;
    private final TextView standbyChannelText;
    private final TextView standbyDeviceName;
    private final TextView standbyHandshakeText;
    private final LinearLayout standbyHeroCol;
    private final TextView standbyNetSub;
    private final LinearLayout standbyPairRow;
    private final LinearLayout standbyQrCol;
    private final CinemaQrView standbyQrImg;
    private final TextView standbyQrUrl;
    private final ScrollView standbyScroll;
    private final TextView standbySurroundBtn;
    private final AspectRatioTextureView textureView;
    private final CinemaUiScaler ui;
    private final FrameLayout videoLayer;
    private int viewportH;
    private int viewportW;
    private final boolean zh;

    /* JADX INFO: compiled from: CinemaFloatingWindowView.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[CinemaMode.values().length];
            try {
                iArr[CinemaMode.IDLE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CinemaFloatingWindowView(Activity activity, CinemaWindowBoundsStore cinemaWindowBoundsStore, boolean z, Function0<Unit> function0) {
        super(activity);
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(cinemaWindowBoundsStore, "boundsStore");
        Intrinsics.checkNotNullParameter(function0, "onRequestClose");
        this.activity = activity;
        this.boundsStore = cinemaWindowBoundsStore;
        this.onRequestClose = function0;
        boolean zFpTheaterChinese = CinemaLanguageKt.fpTheaterChinese(activity);
        this.zh = zFpTheaterChinese;
        this.night = z;
        this.appearanceUpdates = new ArrayList<>();
        this.shownDisplayError = "";
        this.sources = LazyKt.lazy(new Function0() { // from class: com.zcplay.ext.cinema.CinemaFloatingWindowView$$ExternalSyntheticLambda3
            public final Object invoke() {
                return CinemaFloatingWindowView.sources_delegate$lambda$1(this.f$0);
            }
        });
        CinemaUiScaler cinemaUiScaler = new CinemaUiScaler(activity, CinemaTheme.INSTANCE.fpLocateStageScale(activity));
        this.ui = cinemaUiScaler;
        this.handler = new Handler(Looper.getMainLooper());
        this.currentRect = new ResolvedCinemaWindowRect(0, 0, 0, 0);
        this.lastRenderedMode = CinemaMode.IDLE;
        this.hideChromeRunnable = new Runnable() { // from class: com.zcplay.ext.cinema.CinemaFloatingWindowView$$ExternalSyntheticLambda14
            @Override // java.lang.Runnable
            public final void run() {
                CinemaFloatingWindowView.hideChromeRunnable$lambda$2(this.f$0);
            }
        };
        fpWireLook(new Function0() { // from class: com.zcplay.ext.cinema.CinemaFloatingWindowView$$ExternalSyntheticLambda25
            public final Object invoke() {
                return CinemaFloatingWindowView._init_$lambda$3(this.f$0);
            }
        });
        setClipToOutline(true);
        setElevation(cinemaUiScaler.dpF(18.0f));
        setClickable(true);
        setFocusable(true);
        FrameLayout frameLayout = new FrameLayout(activity);
        frameLayout.setBackgroundColor(-16118510);
        Unit unit = Unit.INSTANCE;
        this.videoLayer = frameLayout;
        final AspectRatioTextureView aspectRatioTextureView = new AspectRatioTextureView(activity);
        aspectRatioTextureView.setSurfaceTextureListener(new TextureView.SurfaceTextureListener() { // from class: com.zcplay.ext.cinema.CinemaFloatingWindowView$3$1
            @Override // android.view.TextureView.SurfaceTextureListener
            public void onSurfaceTextureSizeChanged(SurfaceTexture surface, int width, int height) {
                Intrinsics.checkNotNullParameter(surface, "surface");
            }

            @Override // android.view.TextureView.SurfaceTextureListener
            public void onSurfaceTextureUpdated(SurfaceTexture surface) {
                Intrinsics.checkNotNullParameter(surface, "surface");
            }

            @Override // android.view.TextureView.SurfaceTextureListener
            public void onSurfaceTextureAvailable(SurfaceTexture surface, int width, int height) {
                Intrinsics.checkNotNullParameter(surface, "surface");
                if (this.this$0.destroyed) {
                    return;
                }
                Surface surface2 = this.this$0.activeSurface;
                if (surface2 != null) {
                    surface2.release();
                }
                Surface surface3 = new Surface(surface);
                this.this$0.activeSurface = surface3;
                if (CinemaSessionController.INSTANCE.fpCanMountStageSurface(0)) {
                    CinemaSessionController.attachTextureView$default(CinemaSessionController.INSTANCE, aspectRatioTextureView, false, 2, null);
                    CinemaSessionController.attachSurface$default(CinemaSessionController.INSTANCE, surface3, false, 2, null);
                }
            }

            @Override // android.view.TextureView.SurfaceTextureListener
            public boolean onSurfaceTextureDestroyed(SurfaceTexture surface) {
                Intrinsics.checkNotNullParameter(surface, "surface");
                CinemaSessionController.INSTANCE.fpUnmountSurfaceIfMatches(aspectRatioTextureView, this.this$0.activeSurface);
                Surface surface2 = this.this$0.activeSurface;
                if (surface2 != null) {
                    surface2.release();
                }
                this.this$0.activeSurface = null;
                return true;
            }
        });
        Unit unit2 = Unit.INSTANCE;
        this.textureView = aspectRatioTextureView;
        frameLayout.addView(aspectRatioTextureView, new FrameLayout.LayoutParams(-1, -1, 17));
        ImageView imageView = new ImageView(activity);
        imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        imageView.setVisibility(8);
        imageView.setBackgroundColor(-16118510);
        Unit unit3 = Unit.INSTANCE;
        this.photoView = imageView;
        frameLayout.addView(imageView, new FrameLayout.LayoutParams(-1, -1));
        TextView textViewStyledText$default = styledText$default(this, "", 13.0f, -1117191, true, false, false, 16, null);
        textViewStyledText$default.setGravity(17);
        textViewStyledText$default.setBackground(CinemaTheme.INSTANCE.hudGlassBar(cinemaUiScaler, 12));
        textViewStyledText$default.setPadding(dp(14), dp(8), dp(14), dp(8));
        textViewStyledText$default.setVisibility(8);
        Unit unit4 = Unit.INSTANCE;
        this.bannerPill = textViewStyledText$default;
        frameLayout.addView(textViewStyledText$default, new FrameLayout.LayoutParams(-2, -2, 17));
        final SeekBar seekBar = new SeekBar(activity);
        seekBar.setMax(1000);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(0, -2, 1.0f);
        layoutParams.setMarginEnd(dp(8));
        seekBar.setLayoutParams(layoutParams);
        seekBar.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() { // from class: com.zcplay.ext.cinema.CinemaFloatingWindowView$6$2
            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onProgressChanged(SeekBar seekBar2, int progress, boolean fromUser) {
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onStartTrackingTouch(SeekBar seekBar2) {
                this.this$0.seekingByUser = true;
                seekBar.getHandler().removeCallbacks(this.this$0.hideChromeRunnable);
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onStopTrackingTouch(SeekBar seekBar2) {
                this.this$0.seekingByUser = false;
                long durationMs = CinemaSessionController.INSTANCE.getUiState().getDurationMs();
                if (durationMs > 0 && seekBar2 != null) {
                    CinemaSessionController.INSTANCE.fpJumpToMs((durationMs * ((long) seekBar2.getProgress())) / 1000);
                }
                this.this$0.scheduleChromeHide();
            }
        });
        Unit unit5 = Unit.INSTANCE;
        this.hudSeekBar = seekBar;
        TextView textViewStyledText$default2 = styledText$default(this, "00:00 / 00:00", 11.5f, -3155741, true, true, false, 32, null);
        this.hudTimeText = textViewStyledText$default2;
        LinearLayout linearLayout = new LinearLayout(activity);
        linearLayout.setOrientation(0);
        linearLayout.setGravity(16);
        linearLayout.addView(seekBar);
        linearLayout.addView(textViewStyledText$default2);
        Unit unit6 = Unit.INSTANCE;
        this.hudSeekRow = linearLayout;
        TextView textViewMakeHudPill$default = makeHudPill$default(this, "-15s", false, false, new Function0() { // from class: com.zcplay.ext.cinema.CinemaFloatingWindowView$$ExternalSyntheticLambda36
            public final Object invoke() {
                return CinemaFloatingWindowView._init_$lambda$11(this.f$0);
            }
        }, 6, null);
        this.hudRewBtn = textViewMakeHudPill$default;
        TextView textViewMakeHudPill$default2 = makeHudPill$default(this, zFpTheaterChinese ? "暂停" : "Pause", true, false, new Function0() { // from class: com.zcplay.ext.cinema.CinemaFloatingWindowView$$ExternalSyntheticLambda39
            public final Object invoke() {
                return CinemaFloatingWindowView._init_$lambda$12(this.f$0);
            }
        }, 4, null);
        this.hudPlayPauseBtn = textViewMakeHudPill$default2;
        TextView textViewMakeHudPill$default3 = makeHudPill$default(this, "+15s", false, false, new Function0() { // from class: com.zcplay.ext.cinema.CinemaFloatingWindowView$$ExternalSyntheticLambda40
            public final Object invoke() {
                return CinemaFloatingWindowView._init_$lambda$13(this.f$0);
            }
        }, 6, null);
        this.hudFwdBtn = textViewMakeHudPill$default3;
        final TextView textViewMakeHudPill$default4 = makeHudPill$default(this, CinemaPlaybackSpeed.INSTANCE.fpShapeCaption(1.0f), false, false, new Function0() { // from class: com.zcplay.ext.cinema.CinemaFloatingWindowView$$ExternalSyntheticLambda41
            public final Object invoke() {
                return CinemaFloatingWindowView._init_$lambda$14(this.f$0);
            }
        }, 6, null);
        textViewMakeHudPill$default4.setVisibility(8);
        textViewMakeHudPill$default4.setOnLongClickListener(new View.OnLongClickListener() { // from class: com.zcplay.ext.cinema.CinemaFloatingWindowView$$ExternalSyntheticLambda42
            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View view) {
                return CinemaFloatingWindowView.lambda$17$lambda$16(textViewMakeHudPill$default4, this, view);
            }
        });
        Unit unit7 = Unit.INSTANCE;
        this.hudSpeedBtn = textViewMakeHudPill$default4;
        TextView textViewMakeHudPill$default5 = makeHudPill$default(this, zFpTheaterChinese ? "横竖屏" : "Rotate", false, false, new Function0() { // from class: com.zcplay.ext.cinema.CinemaFloatingWindowView$$ExternalSyntheticLambda43
            public final Object invoke() {
                return CinemaFloatingWindowView._init_$lambda$18(this.f$0);
            }
        }, 6, null);
        this.hudRotateBtn = textViewMakeHudPill$default5;
        TextView textViewMakeHudPill$default6 = makeHudPill$default(this, zFpTheaterChinese ? "铺满" : "Fill", false, false, new Function0() { // from class: com.zcplay.ext.cinema.CinemaFloatingWindowView$$ExternalSyntheticLambda44
            public final Object invoke() {
                return CinemaFloatingWindowView._init_$lambda$19(this.f$0);
            }
        }, 6, null);
        this.hudScaleBtn = textViewMakeHudPill$default6;
        TextView textViewMakeHudPill$default7 = makeHudPill$default(this, zFpTheaterChinese ? "贴合" : "Fit", false, false, new Function0() { // from class: com.zcplay.ext.cinema.CinemaFloatingWindowView$$ExternalSyntheticLambda4
            public final Object invoke() {
                return CinemaFloatingWindowView._init_$lambda$20(this.f$0);
            }
        }, 6, null);
        this.hudSnapBtn = textViewMakeHudPill$default7;
        TextView textViewMakeHudPill$default8 = makeHudPill$default(this, zFpTheaterChinese ? "恢复声音" : "Unmute", true, false, new Function0() { // from class: com.zcplay.ext.cinema.CinemaFloatingWindowView$$ExternalSyntheticLambda5
            public final Object invoke() {
                return CinemaFloatingWindowView._init_$lambda$21(this.f$0);
            }
        }, 4, null);
        textViewMakeHudPill$default8.setVisibility(8);
        Unit unit8 = Unit.INSTANCE;
        this.hudRestoreAudioBtn = textViewMakeHudPill$default8;
        TextView textViewMakeHudPill$default9 = makeHudPill$default(this, zFpTheaterChinese ? "影院音效" : "Audio", false, false, new Function0() { // from class: com.zcplay.ext.cinema.CinemaFloatingWindowView$$ExternalSyntheticLambda6
            public final Object invoke() {
                return CinemaFloatingWindowView._init_$lambda$23(this.f$0);
            }
        }, 6, null);
        this.hudSurroundBtn = textViewMakeHudPill$default9;
        TextView textViewMakeHudPill$default10 = makeHudPill$default(this, zFpTheaterChinese ? "停止" : "Stop", false, true, new Function0() { // from class: com.zcplay.ext.cinema.CinemaFloatingWindowView$$ExternalSyntheticLambda7
            public final Object invoke() {
                return CinemaFloatingWindowView._init_$lambda$24();
            }
        }, 2, null);
        this.hudStopBtn = textViewMakeHudPill$default10;
        LinearLayout linearLayout2 = new LinearLayout(activity);
        linearLayout2.setOrientation(0);
        linearLayout2.setGravity(16);
        linearLayout2.addView(textViewMakeHudPill$default8, hudBtnLp());
        linearLayout2.addView(textViewMakeHudPill$default, hudBtnLp());
        linearLayout2.addView(textViewMakeHudPill$default2, hudBtnLp());
        linearLayout2.addView(textViewMakeHudPill$default3, hudBtnLp());
        linearLayout2.addView(textViewMakeHudPill$default4, hudBtnLp());
        linearLayout2.addView(textViewMakeHudPill$default5, hudBtnLp());
        linearLayout2.addView(textViewMakeHudPill$default6, hudBtnLp());
        linearLayout2.addView(textViewMakeHudPill$default7, hudBtnLp());
        linearLayout2.addView(textViewMakeHudPill$default9, hudBtnLp());
        linearLayout2.addView(textViewMakeHudPill$default10);
        LinearLayout linearLayout3 = new LinearLayout(activity);
        linearLayout3.setOrientation(1);
        linearLayout3.setBackground(CinemaTheme.INSTANCE.hudGlassBar(cinemaUiScaler, 12));
        linearLayout3.setPadding(dp(10), dp(6), dp(10), dp(6));
        linearLayout3.setVisibility(8);
        linearLayout3.addView(linearLayout);
        HorizontalScrollView horizontalScrollViewFpPanActions = fpPanActions(linearLayout2);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams2.topMargin = dp(4);
        Unit unit9 = Unit.INSTANCE;
        linearLayout3.addView(horizontalScrollViewFpPanActions, layoutParams2);
        Unit unit10 = Unit.INSTANCE;
        this.playbackHudBar = linearLayout3;
        FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(-1, -2, 80);
        layoutParams3.leftMargin = dp(12);
        layoutParams3.rightMargin = dp(12);
        layoutParams3.bottomMargin = dp(8);
        Unit unit11 = Unit.INSTANCE;
        frameLayout.addView(linearLayout3, layoutParams3);
        frameLayout.setOnClickListener(new View.OnClickListener() { // from class: com.zcplay.ext.cinema.CinemaFloatingWindowView$$ExternalSyntheticLambda8
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                CinemaFloatingWindowView._init_$lambda$29(this.f$0, view);
            }
        });
        addView(frameLayout, new FrameLayout.LayoutParams(-1, -1));
        final ScrollView scrollView = new ScrollView(activity);
        scrollView.setFillViewport(true);
        scrollView.setVerticalScrollBarEnabled(false);
        fpWireLook(new Function0() { // from class: com.zcplay.ext.cinema.CinemaFloatingWindowView$$ExternalSyntheticLambda9
            public final Object invoke() {
                return CinemaFloatingWindowView.lambda$31$lambda$30(scrollView, this);
            }
        });
        Unit unit12 = Unit.INSTANCE;
        this.standbyScroll = scrollView;
        LinearLayout linearLayout4 = new LinearLayout(activity);
        linearLayout4.setOrientation(1);
        linearLayout4.setPadding(dp(16), dp(46), dp(16), dp(16));
        final Function0 function1 = new Function0() { // from class: com.zcplay.ext.cinema.CinemaFloatingWindowView$$ExternalSyntheticLambda10
            public final Object invoke() {
                return CinemaFloatingWindowView._init_$lambda$34(this.f$0);
            }
        };
        TextView textViewStyledText$default3 = styledText$default(this, "AirPlay", 21.0f, CinemaTheme.INSTANCE.primaryText(this.night), true, true, false, 32, null);
        LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(0, -2, 1.0f);
        layoutParams4.setMarginEnd(dp(8));
        textViewStyledText$default3.setLayoutParams(layoutParams4);
        textViewStyledText$default3.setOnClickListener(new View.OnClickListener() { // from class: com.zcplay.ext.cinema.CinemaFloatingWindowView$$ExternalSyntheticLambda11
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                function1.invoke();
            }
        });
        Unit unit13 = Unit.INSTANCE;
        this.standbyDeviceName = textViewStyledText$default3;
        final TextView textViewStyledText$default4 = styledText$default(this, zFpTheaterChinese ? "改名" : "Rename", 12.5f, CinemaTheme.INSTANCE.primaryText(this.night), true, true, false, 32, null);
        textViewStyledText$default4.setGravity(17);
        textViewStyledText$default4.setMinHeight(dp(42));
        fpWireLook(new Function0() { // from class: com.zcplay.ext.cinema.CinemaFloatingWindowView$$ExternalSyntheticLambda12
            public final Object invoke() {
                return CinemaFloatingWindowView.lambda$40$lambda$38(textViewStyledText$default4, this);
            }
        });
        textViewStyledText$default4.setPadding(dp(11), dp(5), dp(11), dp(5));
        textViewStyledText$default4.setOnClickListener(new View.OnClickListener() { // from class: com.zcplay.ext.cinema.CinemaFloatingWindowView$$ExternalSyntheticLambda13
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                function1.invoke();
            }
        });
        TextView textViewStyledText$default5 = styledText$default(this, zFpTheaterChinese ? "正在启动无线广播..." : "Starting discovery…", 12.5f, CinemaTheme.INSTANCE.secondaryText(this.night), false, false, false, 56, null);
        textViewStyledText$default5.setPadding(0, dp(5), 0, dp(10));
        Unit unit14 = Unit.INSTANCE;
        this.standbyNetSub = textViewStyledText$default5;
        TextView textViewStyledText$default6 = styledText$default(this, zFpTheaterChinese ? "影院音效：7.1.4 环绕" : "7.1.4 surround", 13.0f, CinemaTheme.INSTANCE.fpFetchMainCtaCopyTint(), true, true, false, 32, null);
        textViewStyledText$default6.setGravity(17);
        textViewStyledText$default6.setMinHeight(dp(40));
        textViewStyledText$default6.setBackground(CinemaTheme.INSTANCE.primaryCopperButton(cinemaUiScaler, 11));
        textViewStyledText$default6.setPadding(dp(14), dp(8), dp(14), dp(8));
        LinearLayout.LayoutParams layoutParams5 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams5.setMarginEnd(dp(8));
        textViewStyledText$default6.setLayoutParams(layoutParams5);
        textViewStyledText$default6.setOnClickListener(new View.OnClickListener() { // from class: com.zcplay.ext.cinema.CinemaFloatingWindowView$$ExternalSyntheticLambda15
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                CinemaSessionController.INSTANCE.fpFlipSpatial();
            }
        });
        Unit unit15 = Unit.INSTANCE;
        this.standbySurroundBtn = textViewStyledText$default6;
        final TextView textViewStyledText$default7 = styledText$default(this, zFpTheaterChinese ? "刷新广播" : "Refresh", 13.0f, CinemaTheme.INSTANCE.primaryText(this.night), true, true, false, 32, null);
        textViewStyledText$default7.setGravity(17);
        textViewStyledText$default7.setMinHeight(dp(40));
        fpWireLook(new Function0() { // from class: com.zcplay.ext.cinema.CinemaFloatingWindowView$$ExternalSyntheticLambda16
            public final Object invoke() {
                return CinemaFloatingWindowView.lambda$47$lambda$45(textViewStyledText$default7, this);
            }
        });
        textViewStyledText$default7.setPadding(dp(14), dp(8), dp(14), dp(8));
        textViewStyledText$default7.setOnClickListener(new View.OnClickListener() { // from class: com.zcplay.ext.cinema.CinemaFloatingWindowView$$ExternalSyntheticLambda17
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                CinemaSessionController.INSTANCE.fpSyncNet();
            }
        });
        TextView textViewStyledText$default8 = styledText$default(this, zFpTheaterChinese ? "等待 Wi-Fi / 热点" : "Waiting for Wi-Fi or hotspot", 12.5f, CinemaTheme.INSTANCE.primaryText(this.night), true, true, false, 32, null);
        this.standbyChannelText = textViewStyledText$default8;
        TextView textViewStyledText$default9 = styledText$default(this, MirrorLibraryState.WAITING.getMessage(), 12.0f, CinemaTheme.INSTANCE.secondaryText(this.night), false, true, false, 40, null);
        CinemaUiViewsKt.fpActivateFlipDiag(textViewStyledText$default9);
        Unit unit16 = Unit.INSTANCE;
        this.standbyHandshakeText = textViewStyledText$default9;
        final TextView textViewStyledText$default10 = styledText$default(this, CinemaLanguageKt.fpTheaterFlipReconnectTip(zFpTheaterChinese), 11.5f, CinemaTheme.INSTANCE.fpOpAccentCopper(this.night), false, false, false, 8, null);
        fpWireLook(new Function0() { // from class: com.zcplay.ext.cinema.CinemaFloatingWindowView$$ExternalSyntheticLambda18
            public final Object invoke() {
                return CinemaFloatingWindowView.lambda$50$lambda$49(textViewStyledText$default10, this);
            }
        });
        textViewStyledText$default10.setLineSpacing(dp(2), 1.0f);
        textViewStyledText$default10.setPadding(0, dp(4), 0, 0);
        final LinearLayout linearLayout5 = new LinearLayout(activity);
        linearLayout5.setOrientation(1);
        fpWireLook(new Function0() { // from class: com.zcplay.ext.cinema.CinemaFloatingWindowView$$ExternalSyntheticLambda19
            public final Object invoke() {
                return CinemaFloatingWindowView.lambda$58$lambda$51(linearLayout5, this);
            }
        });
        linearLayout5.setClipToOutline(true);
        linearLayout5.setPadding(dp(16), dp(14), dp(16), dp(14));
        LinearLayout linearLayout6 = new LinearLayout(activity);
        linearLayout6.setOrientation(0);
        linearLayout6.setGravity(16);
        linearLayout6.addView(textViewStyledText$default3);
        linearLayout6.addView(textViewStyledText$default4);
        linearLayout5.addView(linearLayout6);
        linearLayout5.addView(textViewStyledText$default5);
        LinearLayout linearLayout7 = new LinearLayout(activity);
        linearLayout7.setGravity(16);
        linearLayout7.addView(textViewStyledText$default6);
        linearLayout7.addView(textViewStyledText$default7);
        Unit unit17 = Unit.INSTANCE;
        linearLayout5.addView(fpPanActions(linearLayout7), new LinearLayout.LayoutParams(-1, -2));
        final LinearLayout linearLayout8 = new LinearLayout(activity);
        linearLayout8.setOrientation(1);
        fpWireLook(new Function0() { // from class: com.zcplay.ext.cinema.CinemaFloatingWindowView$$ExternalSyntheticLambda20
            public final Object invoke() {
                return CinemaFloatingWindowView.lambda$58$lambda$57$lambda$54(linearLayout8, this);
            }
        });
        linearLayout8.setPadding(dp(11), dp(8), dp(11), dp(8));
        LinearLayout.LayoutParams layoutParams6 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams6.topMargin = dp(10);
        linearLayout8.setLayoutParams(layoutParams6);
        linearLayout8.addView(textViewStyledText$default8);
        textViewStyledText$default9.setPadding(0, dp(3), 0, 0);
        linearLayout8.addView(textViewStyledText$default9);
        linearLayout8.addView(textViewStyledText$default10);
        linearLayout5.addView(linearLayout8);
        Unit unit18 = Unit.INSTANCE;
        this.standbyHeroCol = linearLayout5;
        CinemaQrView cinemaQrView = new CinemaQrView(activity, zFpTheaterChinese);
        this.standbyQrImg = cinemaQrView;
        TextView textViewStyledText$default11 = styledText$default(this, zFpTheaterChinese ? "连接 Wi-Fi 后生成二维码" : "Connect to Wi-Fi for a QR code", 11.0f, CinemaTheme.INSTANCE.secondaryText(this.night), false, true, false, 40, null);
        textViewStyledText$default11.setGravity(17);
        textViewStyledText$default11.setPadding(0, dp(7), 0, 0);
        Unit unit19 = Unit.INSTANCE;
        this.standbyQrUrl = textViewStyledText$default11;
        final LinearLayout linearLayout9 = new LinearLayout(activity);
        linearLayout9.setOrientation(1);
        linearLayout9.setGravity(17);
        fpWireLook(new Function0() { // from class: com.zcplay.ext.cinema.CinemaFloatingWindowView$$ExternalSyntheticLambda21
            public final Object invoke() {
                return CinemaFloatingWindowView.lambda$64$lambda$60(linearLayout9, this);
            }
        });
        linearLayout9.setClipToOutline(true);
        linearLayout9.setPadding(dp(12), dp(12), dp(12), dp(10));
        linearLayout9.addView(styledText$default(this, zFpTheaterChinese ? "扫码直投" : "Scan to cast", 13.5f, CinemaTheme.INSTANCE.primaryText(this.night), true, false, false, 48, null));
        FrameLayout frameLayout2 = new FrameLayout(activity);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(-1);
        gradientDrawable.setCornerRadius(cinemaUiScaler.dpF(10.0f));
        frameLayout2.setBackground(gradientDrawable);
        frameLayout2.setPadding(dp(6), dp(6), dp(6), dp(6));
        LinearLayout.LayoutParams layoutParams7 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams7.topMargin = dp(7);
        frameLayout2.setLayoutParams(layoutParams7);
        frameLayout2.addView(cinemaQrView, new FrameLayout.LayoutParams(dp(124), dp(124), 17));
        linearLayout9.addView(frameLayout2);
        linearLayout9.addView(textViewStyledText$default11, new LinearLayout.LayoutParams(-1, -2));
        Unit unit20 = Unit.INSTANCE;
        this.standbyQrCol = linearLayout9;
        LinearLayout linearLayout10 = new LinearLayout(activity);
        linearLayout10.setOrientation(0);
        linearLayout10.setBaselineAligned(false);
        LinearLayout.LayoutParams layoutParams8 = new LinearLayout.LayoutParams(0, -2, 1.45f);
        layoutParams8.setMarginEnd(dp(12));
        Unit unit21 = Unit.INSTANCE;
        linearLayout10.addView(linearLayout5, layoutParams8);
        linearLayout10.addView(linearLayout9, new LinearLayout.LayoutParams(0, -2, 1.0f));
        Unit unit22 = Unit.INSTANCE;
        this.standbyPairRow = linearLayout10;
        linearLayout4.addView(linearLayout10, new LinearLayout.LayoutParams(-1, -2));
        TextView textViewStyledText$default12 = styledText$default(this, zFpTheaterChinese ? "支持：iPhone 屏幕镜像（自动/手动横竖屏） · 视频 App TV 投屏 · 手机扫码直投（拖顶栏移动，左右下角缩放）" : "Mirror your iPhone, cast from a video app or scan the QR code. Drag the top bar to move and the bottom corners to resize.", 11.5f, CinemaTheme.INSTANCE.faintText(this.night), false, false, false, 56, null);
        textViewStyledText$default12.setLineSpacing(dp(2), 1.0f);
        textViewStyledText$default12.setPadding(dp(28), dp(10), dp(28), dp(4));
        Unit unit23 = Unit.INSTANCE;
        linearLayout4.addView(textViewStyledText$default12);
        scrollView.addView(linearLayout4, new FrameLayout.LayoutParams(-1, -1));
        addView(scrollView, new FrameLayout.LayoutParams(-1, -1));
        TextView textViewStyledText$default13 = styledText$default(this, zFpTheaterChinese ? "正在副屏 / 仪表屏投影" : "Casting to another display", 18.0f, CinemaTheme.INSTANCE.primaryText(this.night), true, true, false, 32, null);
        textViewStyledText$default13.setGravity(17);
        Unit unit24 = Unit.INSTANCE;
        this.remoteClusterTitle = textViewStyledText$default13;
        TextView textViewStyledText$default14 = styledText$default(this, "", 13.0f, CinemaTheme.INSTANCE.secondaryText(this.night), false, false, false, 56, null);
        textViewStyledText$default14.setGravity(17);
        textViewStyledText$default14.setPadding(0, dp(6), 0, dp(16));
        Unit unit25 = Unit.INSTANCE;
        this.remoteClusterSub = textViewStyledText$default14;
        TextView textViewMakeHudPill$default11 = makeHudPill$default(this, zFpTheaterChinese ? "撤回本窗" : "Play here", true, false, new Function0() { // from class: com.zcplay.ext.cinema.CinemaFloatingWindowView$$ExternalSyntheticLambda22
            public final Object invoke() {
                return CinemaFloatingWindowView._init_$lambda$70(this.f$0);
            }
        }, 4, null);
        TextView textViewMakeHudPill$default12 = makeHudPill$default(this, zFpTheaterChinese ? "横竖屏" : "Rotate", false, false, new Function0() { // from class: com.zcplay.ext.cinema.CinemaFloatingWindowView$$ExternalSyntheticLambda23
            public final Object invoke() {
                return CinemaFloatingWindowView._init_$lambda$71();
            }
        }, 6, null);
        this.remoteClusterRotateBtn = textViewMakeHudPill$default12;
        TextView textViewMakeHudPill$default13 = makeHudPill$default(this, zFpTheaterChinese ? "铺满" : "Fill", false, false, new Function0() { // from class: com.zcplay.ext.cinema.CinemaFloatingWindowView$$ExternalSyntheticLambda24
            public final Object invoke() {
                return CinemaFloatingWindowView._init_$lambda$72();
            }
        }, 6, null);
        this.remoteClusterScaleBtn = textViewMakeHudPill$default13;
        TextView textViewMakeHudPill$default14 = makeHudPill$default(this, zFpTheaterChinese ? "恢复声音" : "Unmute", true, false, new Function0() { // from class: com.zcplay.ext.cinema.CinemaFloatingWindowView$$ExternalSyntheticLambda26
            public final Object invoke() {
                return CinemaFloatingWindowView._init_$lambda$73();
            }
        }, 4, null);
        textViewMakeHudPill$default14.setVisibility(8);
        Unit unit26 = Unit.INSTANCE;
        this.remoteClusterRestoreAudioBtn = textViewMakeHudPill$default14;
        TextView textViewMakeHudPill$default15 = makeHudPill$default(this, zFpTheaterChinese ? "暂停" : "Pause", false, false, new Function0() { // from class: com.zcplay.ext.cinema.CinemaFloatingWindowView$$ExternalSyntheticLambda27
            public final Object invoke() {
                return CinemaFloatingWindowView._init_$lambda$75();
            }
        }, 6, null);
        this.remoteClusterPlayBtn = textViewMakeHudPill$default15;
        final TextView textViewMakeHudPill$default16 = makeHudPill$default(this, CinemaPlaybackSpeed.INSTANCE.fpShapeCaption(1.0f), false, false, new Function0() { // from class: com.zcplay.ext.cinema.CinemaFloatingWindowView$$ExternalSyntheticLambda28
            public final Object invoke() {
                return CinemaFloatingWindowView._init_$lambda$76();
            }
        }, 6, null);
        textViewMakeHudPill$default16.setVisibility(8);
        textViewMakeHudPill$default16.setOnLongClickListener(new View.OnLongClickListener() { // from class: com.zcplay.ext.cinema.CinemaFloatingWindowView$$ExternalSyntheticLambda29
            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View view) {
                return CinemaFloatingWindowView.lambda$79$lambda$78(textViewMakeHudPill$default16, this, view);
            }
        });
        Unit unit27 = Unit.INSTANCE;
        this.remoteClusterSpeedBtn = textViewMakeHudPill$default16;
        TextView textViewMakeHudPill$default17 = makeHudPill$default(this, zFpTheaterChinese ? "影院音效" : "Audio", false, false, new Function0() { // from class: com.zcplay.ext.cinema.CinemaFloatingWindowView$$ExternalSyntheticLambda30
            public final Object invoke() {
                return CinemaFloatingWindowView._init_$lambda$80();
            }
        }, 6, null);
        this.remoteClusterSurroundBtn = textViewMakeHudPill$default17;
        TextView textViewMakeHudPill$default18 = makeHudPill$default(this, zFpTheaterChinese ? "停止投屏" : "Stop casting", false, true, new Function0() { // from class: com.zcplay.ext.cinema.CinemaFloatingWindowView$$ExternalSyntheticLambda31
            public final Object invoke() {
                return CinemaFloatingWindowView._init_$lambda$81();
            }
        }, 2, null);
        this.remoteStopBtn = textViewMakeHudPill$default18;
        LinearLayout linearLayout11 = new LinearLayout(activity);
        linearLayout11.setOrientation(0);
        linearLayout11.setGravity(16);
        linearLayout11.addView(textViewMakeHudPill$default11, hudBtnLp());
        linearLayout11.addView(textViewMakeHudPill$default14, hudBtnLp());
        linearLayout11.addView(textViewMakeHudPill$default12, hudBtnLp());
        linearLayout11.addView(textViewMakeHudPill$default13, hudBtnLp());
        linearLayout11.addView(textViewMakeHudPill$default15, hudBtnLp());
        linearLayout11.addView(textViewMakeHudPill$default16, hudBtnLp());
        linearLayout11.addView(textViewMakeHudPill$default17, hudBtnLp());
        linearLayout11.addView(textViewMakeHudPill$default18);
        final LinearLayout linearLayout12 = new LinearLayout(activity);
        linearLayout12.setOrientation(1);
        linearLayout12.setGravity(17);
        fpWireLook(new Function0() { // from class: com.zcplay.ext.cinema.CinemaFloatingWindowView$$ExternalSyntheticLambda32
            public final Object invoke() {
                return CinemaFloatingWindowView.lambda$84$lambda$83(linearLayout12, this);
            }
        });
        linearLayout12.setPadding(dp(24), dp(48), dp(24), dp(24));
        linearLayout12.setVisibility(8);
        linearLayout12.addView(textViewStyledText$default13);
        linearLayout12.addView(textViewStyledText$default14);
        linearLayout12.addView(fpPanActions(linearLayout11), new LinearLayout.LayoutParams(-1, -2));
        Unit unit28 = Unit.INSTANCE;
        this.remoteClusterLayer = linearLayout12;
        addView(linearLayout12, new FrameLayout.LayoutParams(-1, -1));
        View view = new View(activity);
        view.setBackground(CinemaTheme.INSTANCE.dotDrawable(CinemaTheme.INSTANCE.pillStyle(this.night, CinemaTheme.PillTone.QUIET).getText()));
        LinearLayout.LayoutParams layoutParams9 = new LinearLayout.LayoutParams(dp(7), dp(7));
        layoutParams9.setMarginEnd(dp(7));
        view.setLayoutParams(layoutParams9);
        Unit unit29 = Unit.INSTANCE;
        this.headerDot = view;
        TextView textViewStyledText$default15 = styledText$default(this, zFpTheaterChinese ? "无线影院" : "Cinema", 14.0f, CinemaTheme.INSTANCE.primaryText(this.night), true, true, false, 32, null);
        LinearLayout.LayoutParams layoutParams10 = new LinearLayout.LayoutParams(0, -2, 1.0f);
        layoutParams10.setMarginEnd(dp(6));
        textViewStyledText$default15.setLayoutParams(layoutParams10);
        Unit unit30 = Unit.INSTANCE;
        this.headerTitleText = textViewStyledText$default15;
        TextView textViewMakeHeaderAction$default = makeHeaderAction$default(this, zFpTheaterChinese ? "缩放" : "Size", false, new Function0() { // from class: com.zcplay.ext.cinema.CinemaFloatingWindowView$$ExternalSyntheticLambda33
            public final Object invoke() {
                return CinemaFloatingWindowView._init_$lambda$89(this.f$0);
            }
        }, 2, null);
        this.headerSizeBtn = textViewMakeHeaderAction$default;
        TextView textViewMakeHeaderAction$default2 = makeHeaderAction$default(this, zFpTheaterChinese ? "全屏" : "Full", false, new AnonymousClass48(this), 2, null);
        this.headerFullBtn = textViewMakeHeaderAction$default2;
        TextView textViewMakeHeaderAction$default3 = makeHeaderAction$default(this, zFpTheaterChinese ? "切屏" : "Display", false, new Function0() { // from class: com.zcplay.ext.cinema.CinemaFloatingWindowView$$ExternalSyntheticLambda34
            public final Object invoke() {
                return CinemaFloatingWindowView._init_$lambda$90(this.f$0);
            }
        }, 2, null);
        this.headerDisplayBtn = textViewMakeHeaderAction$default3;
        TextView textViewMakeHeaderAction$default4 = makeHeaderAction$default(this, zFpTheaterChinese ? "网络频道" : "Channels", false, new CinemaFloatingWindowView$networkBtn$1(this), 2, null);
        TextView textViewMakeHeaderAction = makeHeaderAction(zFpTheaterChinese ? "收起" : "Hide", true, new Function0() { // from class: com.zcplay.ext.cinema.CinemaFloatingWindowView$$ExternalSyntheticLambda35
            public final Object invoke() {
                return CinemaFloatingWindowView._init_$lambda$91(this.f$0);
            }
        });
        LinearLayout linearLayout13 = new LinearLayout(activity);
        linearLayout13.setGravity(8388629);
        linearLayout13.addView(textViewMakeHeaderAction$default, headerBtnLp());
        linearLayout13.addView(textViewMakeHeaderAction$default2, headerBtnLp());
        linearLayout13.addView(textViewMakeHeaderAction$default3, headerBtnLp());
        Unit unit31 = Unit.INSTANCE;
        HorizontalScrollView horizontalScrollViewFpPanActions2 = fpPanActions(linearLayout13);
        LinearLayout linearLayout14 = new LinearLayout(activity);
        linearLayout14.setOrientation(0);
        linearLayout14.setGravity(16);
        linearLayout14.setBackground(CinemaTheme.INSTANCE.recessedBar(cinemaUiScaler, this.night, 0));
        linearLayout14.setPadding(dp(12), dp(3), dp(8), dp(3));
        final View view2 = new View(activity);
        fpWireLook(new Function0() { // from class: com.zcplay.ext.cinema.CinemaFloatingWindowView$$ExternalSyntheticLambda37
            public final Object invoke() {
                return CinemaFloatingWindowView.lambda$97$lambda$95$lambda$93(view2, this);
            }
        });
        LinearLayout.LayoutParams layoutParams11 = new LinearLayout.LayoutParams(dp(3), dp(14));
        layoutParams11.setMarginEnd(dp(8));
        view2.setLayoutParams(layoutParams11);
        linearLayout14.addView(view2);
        linearLayout14.addView(view);
        LinearLayout linearLayout15 = new LinearLayout(activity);
        linearLayout15.setGravity(16);
        linearLayout15.addView(textViewStyledText$default15);
        linearLayout15.addView(horizontalScrollViewFpPanActions2, new LinearLayout.LayoutParams(-2, -2));
        linearLayout14.addView(linearLayout15, new LinearLayout.LayoutParams(0, -2, 1.0f));
        linearLayout14.addView(textViewMakeHeaderAction$default4, headerBtnLp());
        linearLayout14.addView(textViewMakeHeaderAction, new LinearLayout.LayoutParams(-2, -2));
        Unit unit32 = Unit.INSTANCE;
        this.headerBar = linearLayout14;
        installHeaderDragListener();
        addView(linearLayout14, new FrameLayout.LayoutParams(-1, -2, 48));
        TextView textViewStyledText$default16 = styledText$default(this, "", 13.0f, -996961, true, true, false, 32, null);
        textViewStyledText$default16.setGravity(17);
        textViewStyledText$default16.setBackground(CinemaTheme.INSTANCE.hudGlassBar(cinemaUiScaler, 10));
        textViewStyledText$default16.setPadding(dp(12), dp(6), dp(12), dp(6));
        textViewStyledText$default16.setVisibility(8);
        Unit unit33 = Unit.INSTANCE;
        this.resizeBadge = textViewStyledText$default16;
        addView(textViewStyledText$default16, new FrameLayout.LayoutParams(-2, -2, 17));
        int iDp = dp(32);
        CinemaResizeGripView cinemaResizeGripView = new CinemaResizeGripView(activity, cinemaUiScaler, CinemaResizeCorner.BOTTOM_LEFT);
        this.leftResizeGrip = cinemaResizeGripView;
        CinemaResizeGripView cinemaResizeGripView2 = new CinemaResizeGripView(activity, cinemaUiScaler, CinemaResizeCorner.BOTTOM_RIGHT);
        this.rightResizeGrip = cinemaResizeGripView2;
        installResizeGripListener(cinemaResizeGripView);
        installResizeGripListener(cinemaResizeGripView2);
        addView(cinemaResizeGripView, new FrameLayout.LayoutParams(iDp, iDp, 83));
        addView(cinemaResizeGripView2, new FrameLayout.LayoutParams(iDp, iDp, 85));
        this.detachStateListener = CinemaSessionController.INSTANCE.addStateListener(new Function1() { // from class: com.zcplay.ext.cinema.CinemaFloatingWindowView$$ExternalSyntheticLambda38
            public final Object invoke(Object obj) {
                return CinemaFloatingWindowView._init_$lambda$99(this.f$0, (CinemaUiState) obj);
            }
        });
    }

    private final CinemaSourcesDialog getSources() {
        return (CinemaSourcesDialog) this.sources.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CinemaSourcesDialog sources_delegate$lambda$1(final CinemaFloatingWindowView cinemaFloatingWindowView) {
        return new CinemaSourcesDialog(cinemaFloatingWindowView.activity, new CinemaFloatingWindowView$sources$2$1(CinemaSessionController.INSTANCE), true, new Function0() { // from class: com.zcplay.ext.cinema.CinemaFloatingWindowView$$ExternalSyntheticLambda48
            public final Object invoke() {
                return Boolean.valueOf(this.f$0.night);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void hideChromeRunnable$lambda$2(CinemaFloatingWindowView cinemaFloatingWindowView) {
        CinemaUiState uiState = CinemaSessionController.INSTANCE.getUiState();
        if (uiState.getMode() == CinemaMode.IDLE || uiState.fpFetchLivePanelUid() > 0) {
            return;
        }
        cinemaFloatingWindowView.headerBar.setVisibility(8);
        cinemaFloatingWindowView.playbackHudBar.setVisibility(8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit _init_$lambda$3(CinemaFloatingWindowView cinemaFloatingWindowView) {
        cinemaFloatingWindowView.setBackground(CinemaTheme.glassCard$default(CinemaTheme.INSTANCE, cinemaFloatingWindowView.ui, cinemaFloatingWindowView.night, 20, false, 8, (Object) null));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit _init_$lambda$11(CinemaFloatingWindowView cinemaFloatingWindowView) {
        CinemaSessionController.INSTANCE.fpJumpByDeltaMs(-15000L);
        cinemaFloatingWindowView.scheduleChromeHide();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit _init_$lambda$12(CinemaFloatingWindowView cinemaFloatingWindowView) {
        CinemaSessionController.INSTANCE.fpFlipStreamHold();
        cinemaFloatingWindowView.scheduleChromeHide();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit _init_$lambda$13(CinemaFloatingWindowView cinemaFloatingWindowView) {
        CinemaSessionController.INSTANCE.fpJumpByDeltaMs(15000L);
        cinemaFloatingWindowView.scheduleChromeHide();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit _init_$lambda$14(CinemaFloatingWindowView cinemaFloatingWindowView) {
        CinemaSessionController.INSTANCE.fpCyclePlaybackVel();
        cinemaFloatingWindowView.scheduleChromeHide();
        return Unit.INSTANCE;
    }

    static final boolean lambda$17$lambda$16(TextView textView, CinemaFloatingWindowView cinemaFloatingWindowView, View view) {
        try {
            Result.Companion companion = Result.Companion;
            Result.constructor-impl(Boolean.valueOf(textView.performHapticFeedback(0)));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            Result.constructor-impl(ResultKt.createFailure(th));
        }
        cinemaFloatingWindowView.fpEnterVelPicker();
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit _init_$lambda$18(CinemaFloatingWindowView cinemaFloatingWindowView) {
        CinemaSessionController.INSTANCE.fpCycleVisualRotation();
        cinemaFloatingWindowView.scheduleChromeHide();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit _init_$lambda$19(CinemaFloatingWindowView cinemaFloatingWindowView) {
        CinemaSessionController.INSTANCE.fpFlipVisualScaleProfile();
        cinemaFloatingWindowView.scheduleChromeHide();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit _init_$lambda$20(CinemaFloatingWindowView cinemaFloatingWindowView) {
        cinemaFloatingWindowView.fpSnapViewportToVisualAspect();
        cinemaFloatingWindowView.scheduleChromeHide();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit _init_$lambda$21(CinemaFloatingWindowView cinemaFloatingWindowView) {
        CinemaSessionController.INSTANCE.fpReclaimSoundSel();
        cinemaFloatingWindowView.scheduleChromeHide();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit _init_$lambda$23(CinemaFloatingWindowView cinemaFloatingWindowView) {
        CinemaSessionController.INSTANCE.fpFlipSpatial();
        cinemaFloatingWindowView.scheduleChromeHide();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit _init_$lambda$24() {
        CinemaSessionController.INSTANCE.fpHaltEveryPlayback();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void _init_$lambda$29(CinemaFloatingWindowView cinemaFloatingWindowView, View view) {
        CinemaUiState uiState = CinemaSessionController.INSTANCE.getUiState();
        if (uiState.getMode() == CinemaMode.IDLE || uiState.fpFetchLivePanelUid() > 0) {
            return;
        }
        cinemaFloatingWindowView.fpFlipPlaybackChrome();
    }

    static final Unit lambda$31$lambda$30(ScrollView scrollView, CinemaFloatingWindowView cinemaFloatingWindowView) {
        scrollView.setBackground(CinemaTheme.INSTANCE.fpViewBackdrop(cinemaFloatingWindowView.night));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit _init_$lambda$34(CinemaFloatingWindowView cinemaFloatingWindowView) {
        CinemaNameEditorDialog.INSTANCE.show(cinemaFloatingWindowView.activity, CinemaSessionController.INSTANCE.getUiState().getDeviceName(), cinemaFloatingWindowView.ui, new Function1() { // from class: com.zcplay.ext.cinema.CinemaFloatingWindowView$$ExternalSyntheticLambda49
            public final Object invoke(Object obj) {
                return CinemaFloatingWindowView.lambda$34$lambda$33((String) obj);
            }
        });
        return Unit.INSTANCE;
    }

    static final Unit lambda$34$lambda$33(String str) {
        Intrinsics.checkNotNullParameter(str, "newName");
        CinemaSessionController.INSTANCE.fpPatchNodeTag(str);
        return Unit.INSTANCE;
    }

    static final Unit lambda$40$lambda$38(TextView textView, CinemaFloatingWindowView cinemaFloatingWindowView) {
        textView.setBackground(CinemaTheme.INSTANCE.subtlePillButton(cinemaFloatingWindowView.ui, cinemaFloatingWindowView.night, 9));
        return Unit.INSTANCE;
    }

    static final Unit lambda$47$lambda$45(TextView textView, CinemaFloatingWindowView cinemaFloatingWindowView) {
        textView.setBackground(CinemaTheme.INSTANCE.secondaryGlassButton(cinemaFloatingWindowView.ui, cinemaFloatingWindowView.night, 11));
        return Unit.INSTANCE;
    }

    static final Unit lambda$50$lambda$49(TextView textView, CinemaFloatingWindowView cinemaFloatingWindowView) {
        textView.setTextColor(CinemaTheme.INSTANCE.fpOpAccentCopper(cinemaFloatingWindowView.night));
        return Unit.INSTANCE;
    }

    static final Unit lambda$58$lambda$51(LinearLayout linearLayout, CinemaFloatingWindowView cinemaFloatingWindowView) {
        linearLayout.setBackground(CinemaTheme.INSTANCE.fpHeroGlassTile(cinemaFloatingWindowView.ui, cinemaFloatingWindowView.night, 16));
        return Unit.INSTANCE;
    }

    static final Unit lambda$58$lambda$57$lambda$54(LinearLayout linearLayout, CinemaFloatingWindowView cinemaFloatingWindowView) {
        linearLayout.setBackground(CinemaTheme.INSTANCE.recessedBar(cinemaFloatingWindowView.ui, cinemaFloatingWindowView.night, 11));
        return Unit.INSTANCE;
    }

    static final Unit lambda$64$lambda$60(LinearLayout linearLayout, CinemaFloatingWindowView cinemaFloatingWindowView) {
        linearLayout.setBackground(CinemaTheme.glassCard$default(CinemaTheme.INSTANCE, cinemaFloatingWindowView.ui, cinemaFloatingWindowView.night, 16, false, 8, (Object) null));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit _init_$lambda$70(CinemaFloatingWindowView cinemaFloatingWindowView) {
        CinemaSessionController.INSTANCE.fpSelectPlaybackPanel(0, cinemaFloatingWindowView.activity, true);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit _init_$lambda$71() {
        CinemaSessionController.INSTANCE.fpCycleVisualRotation();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit _init_$lambda$72() {
        CinemaSessionController.INSTANCE.fpFlipVisualScaleProfile();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit _init_$lambda$73() {
        CinemaSessionController.INSTANCE.fpReclaimSoundSel();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit _init_$lambda$75() {
        CinemaSessionController.INSTANCE.fpFlipStreamHold();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit _init_$lambda$76() {
        CinemaSessionController.INSTANCE.fpCyclePlaybackVel();
        return Unit.INSTANCE;
    }

    static final boolean lambda$79$lambda$78(TextView textView, CinemaFloatingWindowView cinemaFloatingWindowView, View view) {
        try {
            Result.Companion companion = Result.Companion;
            Result.constructor-impl(Boolean.valueOf(textView.performHapticFeedback(0)));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            Result.constructor-impl(ResultKt.createFailure(th));
        }
        cinemaFloatingWindowView.fpEnterVelPicker();
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit _init_$lambda$80() {
        CinemaSessionController.INSTANCE.fpFlipSpatial();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit _init_$lambda$81() {
        CinemaSessionController.INSTANCE.fpHaltEveryPlayback();
        return Unit.INSTANCE;
    }

    static final Unit lambda$84$lambda$83(LinearLayout linearLayout, CinemaFloatingWindowView cinemaFloatingWindowView) {
        linearLayout.setBackground(CinemaTheme.INSTANCE.fpViewBackdrop(cinemaFloatingWindowView.night));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit _init_$lambda$89(CinemaFloatingWindowView cinemaFloatingWindowView) {
        cinemaFloatingWindowView.cycleWindowSizePreset();
        cinemaFloatingWindowView.rescheduleIfPlaying();
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.zcplay.ext.cinema.CinemaFloatingWindowView$48, reason: invalid class name */
    /* JADX INFO: compiled from: CinemaFloatingWindowView.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    static final /* synthetic */ class AnonymousClass48 extends FunctionReferenceImpl implements Function0<Unit> {
        AnonymousClass48(Object obj) {
            super(0, obj, CinemaFloatingWindowView.class, "toggleFullScreen", "toggleFullScreen()V", 0);
        }

        public /* bridge */ /* synthetic */ Object invoke() {
            m38invoke();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m38invoke() {
            ((CinemaFloatingWindowView) this.receiver).toggleFullScreen();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit _init_$lambda$90(CinemaFloatingWindowView cinemaFloatingWindowView) {
        cinemaFloatingWindowView.handler.removeCallbacks(cinemaFloatingWindowView.hideChromeRunnable);
        CinemaPanel cinemaPanelFpPresentTheaterPanelPicker = CinemaPanelKt.fpPresentTheaterPanelPicker(cinemaFloatingWindowView.activity, cinemaFloatingWindowView.night, true, new CinemaFloatingWindowView$49$1(cinemaFloatingWindowView));
        cinemaFloatingWindowView.actionPanel = cinemaPanelFpPresentTheaterPanelPicker;
        if (cinemaPanelFpPresentTheaterPanelPicker == null) {
            cinemaFloatingWindowView.rescheduleIfPlaying();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit _init_$lambda$91(CinemaFloatingWindowView cinemaFloatingWindowView) {
        cinemaFloatingWindowView.onRequestClose.invoke();
        return Unit.INSTANCE;
    }

    static final Unit lambda$97$lambda$95$lambda$93(View view, CinemaFloatingWindowView cinemaFloatingWindowView) {
        view.setBackground(CinemaTheme.INSTANCE.sectionAccentBar(cinemaFloatingWindowView.ui, cinemaFloatingWindowView.night));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit _init_$lambda$99(CinemaFloatingWindowView cinemaFloatingWindowView, CinemaUiState cinemaUiState) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(cinemaUiState, "state");
        if (!cinemaFloatingWindowView.destroyed) {
            cinemaFloatingWindowView.renderState(cinemaUiState);
        }
        return Unit.INSTANCE;
    }

    public final void applyInitialBounds(int vw, int vh) {
        this.viewportW = RangesKt.coerceAtLeast(vw, 1);
        this.viewportH = RangesKt.coerceAtLeast(vh, 1);
        applyBoundsRect(CinemaFloatingWindowViewKt.fpLocateFloatViewportBounds(this.boundsStore.load(), this.viewportW, this.viewportH, minWindowWidthPx(), minWindowHeightPx(), dp(8)));
    }

    public final void onHostViewportChanged(int vw, int vh) {
        RememberedCinemaWindowBounds rememberedCinemaWindowBoundsLoad;
        if (this.destroyed || vw <= 0 || vh <= 0) {
            return;
        }
        if (vw == this.viewportW && vh == this.viewportH && this.currentRect.getWidth() > 0) {
            return;
        }
        int i = this.viewportW;
        int i2 = this.viewportH;
        this.viewportW = vw;
        this.viewportH = vh;
        if (this.floatingBounds != null) {
            applyBoundsRect(new ResolvedCinemaWindowRect(0, 0, vw, vh));
            return;
        }
        if (this.currentRect.getWidth() > 0 && i > 0 && i2 > 0) {
            rememberedCinemaWindowBoundsLoad = new RememberedCinemaWindowBounds(this.currentRect.getLeft(), this.currentRect.getTop(), this.currentRect.getWidth(), this.currentRect.getHeight(), i, i2);
        } else {
            rememberedCinemaWindowBoundsLoad = this.boundsStore.load();
        }
        applyBoundsRect(CinemaFloatingWindowViewKt.fpLocateFloatViewportBounds(rememberedCinemaWindowBoundsLoad, this.viewportW, this.viewportH, minWindowWidthPx(), minWindowHeightPx(), dp(8)));
    }

    public final boolean fpRecoverIfCompleteSurface() {
        if (this.floatingBounds == null) {
            return false;
        }
        toggleFullScreen();
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void toggleFullScreen() {
        int i;
        String str;
        int i2 = this.viewportW;
        if (i2 <= 0 || (i = this.viewportH) <= 0) {
            return;
        }
        RememberedCinemaWindowBounds rememberedCinemaWindowBounds = this.floatingBounds;
        if (rememberedCinemaWindowBounds == null) {
            this.floatingBounds = new RememberedCinemaWindowBounds(this.currentRect.getLeft(), this.currentRect.getTop(), this.currentRect.getWidth(), this.currentRect.getHeight(), this.viewportW, this.viewportH);
            applyBoundsRect(new ResolvedCinemaWindowRect(0, 0, this.viewportW, this.viewportH));
        } else {
            this.floatingBounds = null;
            applyBoundsRect(CinemaFloatingWindowViewKt.fpLocateFloatViewportBounds(rememberedCinemaWindowBounds, i2, i, minWindowWidthPx(), minWindowHeightPx(), dp(8)));
        }
        boolean z = this.floatingBounds == null;
        TextView textView = this.headerFullBtn;
        boolean z2 = this.zh;
        if (z) {
            str = z2 ? "全屏" : "Full";
        } else {
            str = z2 ? "浮窗" : "Window";
        }
        textView.setText(str);
        this.headerSizeBtn.setVisibility(z ? 0 : 8);
        this.leftResizeGrip.setVisibility(z ? 0 : 8);
        this.rightResizeGrip.setVisibility(this.leftResizeGrip.getVisibility());
        rescheduleIfPlaying();
    }

    public final void onHostResume() {
        if (this.sourcesOpened) {
            getSources().fpReloadAfterPeerContinue();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showNetworkSources() {
        this.sourcesOpened = true;
        CinemaSourcesDialog.show$default(getSources(), false, 1, null);
    }

    public final void destroy() {
        Object obj;
        this.destroyed = true;
        if (this.sourcesOpened) {
            getSources().close();
        }
        CinemaPanel cinemaPanel = this.actionPanel;
        if (cinemaPanel != null) {
            cinemaPanel.dismiss();
        }
        this.handler.removeCallbacksAndMessages(null);
        Function0<Unit> function0 = this.detachStateListener;
        if (function0 != null) {
            function0.invoke();
        }
        this.detachStateListener = null;
        CinemaSessionController.INSTANCE.fpUnmountSurfaceIfMatches(this.textureView, this.activeSurface);
        Surface surface = this.activeSurface;
        if (surface != null) {
            try {
                Result.Companion companion = Result.Companion;
                CinemaFloatingWindowView cinemaFloatingWindowView = this;
                surface.release();
                obj = Result.constructor-impl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj = Result.constructor-impl(ResultKt.createFailure(th));
            }
            Result.box-impl(obj);
        }
        this.activeSurface = null;
    }

    private final void fpSnapViewportToVisualAspect() {
        CinemaUiState uiState = CinemaSessionController.INSTANCE.getUiState();
        if (uiState.getVideoWidth() <= 0 || uiState.getVideoHeight() <= 0 || this.viewportW <= 0 || this.viewportH <= 0 || this.floatingBounds != null) {
            return;
        }
        ResolvedCinemaWindowRect resolvedCinemaWindowRectFpDeriveAspectSnappedViewportRect = CinemaFloatingWindowViewKt.fpDeriveAspectSnappedViewportRect(this.currentRect, uiState.getVideoWidth(), uiState.getVideoHeight(), uiState.fpFetchVisualRotationDegrees(), this.viewportW, this.viewportH, minWindowWidthPx(), minWindowHeightPx(), dp(8));
        applyBoundsRect(resolvedCinemaWindowRectFpDeriveAspectSnappedViewportRect);
        this.boundsStore.save(resolvedCinemaWindowRectFpDeriveAspectSnappedViewportRect, this.viewportW, this.viewportH);
        try {
            Result.Companion companion = Result.Companion;
            CinemaFloatingWindowView cinemaFloatingWindowView = this;
            Result.constructor-impl(Boolean.valueOf(performHapticFeedback(4)));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            Result.constructor-impl(ResultKt.createFailure(th));
        }
    }

    private final void cycleWindowSizePreset() {
        if (this.floatingBounds != null) {
            return;
        }
        int i = (this.sizePresetIndex + 1) % 3;
        this.sizePresetIndex = i;
        ResolvedCinemaWindowRect resolvedCinemaWindowRectFpDeriveTuneTheaterViewportRect = CinemaFloatingWindowViewKt.fpDeriveTuneTheaterViewportRect(i, this.viewportW, this.viewportH, minWindowWidthPx(), minWindowHeightPx(), dp(8));
        applyBoundsRect(resolvedCinemaWindowRectFpDeriveTuneTheaterViewportRect);
        this.boundsStore.save(resolvedCinemaWindowRectFpDeriveTuneTheaterViewportRect, this.viewportW, this.viewportH);
        try {
            Result.Companion companion = Result.Companion;
            CinemaFloatingWindowView cinemaFloatingWindowView = this;
            Result.constructor-impl(Boolean.valueOf(performHapticFeedback(4)));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            Result.constructor-impl(ResultKt.createFailure(th));
        }
    }

    private final void applyBoundsRect(ResolvedCinemaWindowRect rect) {
        this.currentRect = rect;
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        FrameLayout.LayoutParams layoutParams2 = layoutParams instanceof FrameLayout.LayoutParams ? (FrameLayout.LayoutParams) layoutParams : null;
        if (layoutParams2 == null) {
            layoutParams2 = new FrameLayout.LayoutParams(rect.getWidth(), rect.getHeight(), 51);
        }
        layoutParams2.width = rect.getWidth();
        layoutParams2.height = rect.getHeight();
        layoutParams2.gravity = 51;
        layoutParams2.leftMargin = rect.getLeft();
        layoutParams2.topMargin = rect.getTop();
        setLayoutParams(layoutParams2);
        fpPatchStandbyOrientationForSpan(rect.getWidth());
    }

    private final void fpPatchStandbyOrientationForSpan(int i) {
        boolean zFpTheaterMiniControls = CinemaFloatingWindowViewKt.fpTheaterMiniControls(i, dp(560));
        if (this.standbyPairRow.getOrientation() == zFpTheaterMiniControls) {
            return;
        }
        this.standbyPairRow.setOrientation(zFpTheaterMiniControls ? 1 : 0);
        if (zFpTheaterMiniControls) {
            LinearLayout linearLayout = this.standbyHeroCol;
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
            layoutParams.bottomMargin = dp(10);
            linearLayout.setLayoutParams(layoutParams);
            this.standbyQrCol.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
            return;
        }
        LinearLayout linearLayout2 = this.standbyHeroCol;
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(0, -2, 1.45f);
        layoutParams2.setMarginEnd(dp(12));
        linearLayout2.setLayoutParams(layoutParams2);
        this.standbyQrCol.setLayoutParams(new LinearLayout.LayoutParams(0, -2, 1.0f));
    }

    private final void installHeaderDragListener() {
        final Ref.FloatRef floatRef = new Ref.FloatRef();
        final Ref.FloatRef floatRef2 = new Ref.FloatRef();
        final Ref.IntRef intRef = new Ref.IntRef();
        final Ref.IntRef intRef2 = new Ref.IntRef();
        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        this.headerBar.setOnTouchListener(new View.OnTouchListener() { // from class: com.zcplay.ext.cinema.CinemaFloatingWindowView$$ExternalSyntheticLambda2
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return CinemaFloatingWindowView.installHeaderDragListener$lambda$106(this.f$0, floatRef, floatRef2, intRef, intRef2, booleanRef, view, motionEvent);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean installHeaderDragListener$lambda$106(CinemaFloatingWindowView cinemaFloatingWindowView, Ref.FloatRef floatRef, Ref.FloatRef floatRef2, Ref.IntRef intRef, Ref.IntRef intRef2, Ref.BooleanRef booleanRef, View view, MotionEvent motionEvent) {
        if (cinemaFloatingWindowView.floatingBounds != null || cinemaFloatingWindowView.destroyed) {
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            floatRef.element = motionEvent.getRawX();
            floatRef2.element = motionEvent.getRawY();
            intRef.element = cinemaFloatingWindowView.currentRect.getLeft();
            intRef2.element = cinemaFloatingWindowView.currentRect.getTop();
            booleanRef.element = false;
            cinemaFloatingWindowView.handler.removeCallbacks(cinemaFloatingWindowView.hideChromeRunnable);
            cinemaFloatingWindowView.bringToFront();
            return true;
        }
        if (actionMasked != 1) {
            if (actionMasked == 2) {
                int iRoundToInt = MathKt.roundToInt(motionEvent.getRawX() - floatRef.element);
                int iRoundToInt2 = MathKt.roundToInt(motionEvent.getRawY() - floatRef2.element);
                if (!booleanRef.element && (Math.abs(iRoundToInt) > 6 || Math.abs(iRoundToInt2) > 6)) {
                    booleanRef.element = true;
                    ViewParent parent = cinemaFloatingWindowView.getParent();
                    if (parent != null) {
                        parent.requestDisallowInterceptTouchEvent(true);
                    }
                }
                if (booleanRef.element) {
                    int iDp = cinemaFloatingWindowView.dp(8);
                    int iCoerceAtLeast = RangesKt.coerceAtLeast((cinemaFloatingWindowView.viewportW - cinemaFloatingWindowView.currentRect.getWidth()) - iDp, iDp);
                    int iCoerceAtLeast2 = RangesKt.coerceAtLeast((cinemaFloatingWindowView.viewportH - cinemaFloatingWindowView.currentRect.getHeight()) - iDp, iDp);
                    cinemaFloatingWindowView.applyBoundsRect(ResolvedCinemaWindowRect.copy$default(cinemaFloatingWindowView.currentRect, RangesKt.coerceIn(intRef.element + iRoundToInt, iDp, iCoerceAtLeast), RangesKt.coerceIn(intRef2.element + iRoundToInt2, iDp, iCoerceAtLeast2), 0, 0, 12, null));
                }
                return true;
            }
            if (actionMasked != 3) {
                return false;
            }
        }
        ViewParent parent2 = cinemaFloatingWindowView.getParent();
        if (parent2 != null) {
            parent2.requestDisallowInterceptTouchEvent(false);
        }
        if (booleanRef.element) {
            cinemaFloatingWindowView.boundsStore.save(cinemaFloatingWindowView.currentRect, cinemaFloatingWindowView.viewportW, cinemaFloatingWindowView.viewportH);
        }
        cinemaFloatingWindowView.rescheduleIfPlaying();
        return true;
    }

    private final void installResizeGripListener(final CinemaResizeGripView grip) {
        final Ref.FloatRef floatRef = new Ref.FloatRef();
        final Ref.FloatRef floatRef2 = new Ref.FloatRef();
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = new ResolvedCinemaWindowRect(0, 0, 0, 0);
        grip.setOnTouchListener(new View.OnTouchListener() { // from class: com.zcplay.ext.cinema.CinemaFloatingWindowView$$ExternalSyntheticLambda45
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return CinemaFloatingWindowView.installResizeGripListener$lambda$108(this.f$0, floatRef, floatRef2, objectRef, grip, view, motionEvent);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final boolean installResizeGripListener$lambda$108(CinemaFloatingWindowView cinemaFloatingWindowView, Ref.FloatRef floatRef, Ref.FloatRef floatRef2, Ref.ObjectRef objectRef, CinemaResizeGripView cinemaResizeGripView, View view, MotionEvent motionEvent) throws NoWhenBranchMatchedException {
        if (cinemaFloatingWindowView.destroyed) {
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            floatRef.element = motionEvent.getRawX();
            floatRef2.element = motionEvent.getRawY();
            objectRef.element = cinemaFloatingWindowView.currentRect;
            cinemaResizeGripView.setResizing(true);
            cinemaFloatingWindowView.handler.removeCallbacks(cinemaFloatingWindowView.hideChromeRunnable);
            ViewParent parent = cinemaFloatingWindowView.getParent();
            if (parent != null) {
                parent.requestDisallowInterceptTouchEvent(true);
            }
            cinemaFloatingWindowView.bringToFront();
            cinemaFloatingWindowView.resizeBadge.setText(((ResolvedCinemaWindowRect) objectRef.element).getWidth() + " × " + ((ResolvedCinemaWindowRect) objectRef.element).getHeight());
            cinemaFloatingWindowView.resizeBadge.setVisibility(0);
            try {
                Result.Companion companion = Result.Companion;
                Result.constructor-impl(Boolean.valueOf(cinemaResizeGripView.performHapticFeedback(4)));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                Result.constructor-impl(ResultKt.createFailure(th));
            }
            return true;
        }
        if (actionMasked != 1) {
            if (actionMasked == 2) {
                ResolvedCinemaWindowRect resolvedCinemaWindowRectFpDeriveResizedTheaterViewportRect = CinemaFloatingWindowViewKt.fpDeriveResizedTheaterViewportRect((ResolvedCinemaWindowRect) objectRef.element, cinemaResizeGripView.getCorner(), MathKt.roundToInt(motionEvent.getRawX() - floatRef.element), MathKt.roundToInt(motionEvent.getRawY() - floatRef2.element), cinemaFloatingWindowView.viewportW, cinemaFloatingWindowView.viewportH, cinemaFloatingWindowView.minWindowWidthPx(), cinemaFloatingWindowView.minWindowHeightPx(), cinemaFloatingWindowView.dp(8));
                cinemaFloatingWindowView.applyBoundsRect(resolvedCinemaWindowRectFpDeriveResizedTheaterViewportRect);
                cinemaFloatingWindowView.resizeBadge.setText(resolvedCinemaWindowRectFpDeriveResizedTheaterViewportRect.getWidth() + " × " + resolvedCinemaWindowRectFpDeriveResizedTheaterViewportRect.getHeight());
                return true;
            }
            if (actionMasked != 3) {
                return false;
            }
        }
        cinemaResizeGripView.setResizing(false);
        cinemaFloatingWindowView.resizeBadge.setVisibility(8);
        ViewParent parent2 = cinemaFloatingWindowView.getParent();
        if (parent2 != null) {
            parent2.requestDisallowInterceptTouchEvent(false);
        }
        cinemaFloatingWindowView.boundsStore.save(cinemaFloatingWindowView.currentRect, cinemaFloatingWindowView.viewportW, cinemaFloatingWindowView.viewportH);
        cinemaFloatingWindowView.rescheduleIfPlaying();
        return true;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v127 */
    /* JADX WARN: Type inference failed for: r0v130 */
    /* JADX WARN: Type inference failed for: r0v40 */
    /* JADX WARN: Type inference failed for: r0v41 */
    /* JADX WARN: Type inference failed for: r0v45 */
    /* JADX WARN: Type inference failed for: r0v46 */
    /* JADX WARN: Type inference failed for: r3v108 */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX WARN: Type inference failed for: r5v15 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3 */
    private final void renderState(CinemaUiState state) throws NoWhenBranchMatchedException {
        Object obj;
        String strFpFetchChCaption;
        String str;
        int iFpFetchVisualRotationDegrees;
        StringBuilder sb;
        String string;
        String str2;
        String str3;
        Object obj2;
        String deviceName;
        StringBuilder sb2;
        String string2;
        String strFpTheaterState;
        StringBuilder sb3;
        String str4;
        String string3;
        String strFpFetchLanIp;
        StringBuilder sb4;
        StringBuilder sb5;
        String string4;
        String str5;
        StringBuilder sb6;
        String str6;
        boolean z;
        try {
            Result.Companion companion = Result.Companion;
            CinemaFloatingWindowView cinemaFloatingWindowView = this;
            List<CinemaDisplayChoice> listFpCatalogDisplays = CinemaSessionController.INSTANCE.fpCatalogDisplays(this.activity);
            if (!(listFpCatalogDisplays instanceof Collection) || !listFpCatalogDisplays.isEmpty()) {
                Iterator it = listFpCatalogDisplays.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        z = false;
                        break;
                    } else if (((CinemaDisplayChoice) it.next()).getDisplayId() > 0) {
                        z = true;
                        break;
                    }
                }
            } else {
                z = false;
                break;
            }
            obj = Result.constructor-impl(Boolean.valueOf(z));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
        if (Result.isFailure-impl(obj)) {
            obj = false;
        }
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        ?? r3 = state.fpFetchLivePanelUid() > 0;
        if (this.lastSecondaryPresentationActive && r3 == false && this.textureView.isAvailable() && this.textureView.getSurfaceTexture() != null) {
            Surface surface = this.activeSurface;
            if (surface == null || surface == null || !surface.isValid()) {
                Surface surface2 = this.activeSurface;
                if (surface2 != null) {
                    surface2.release();
                    Unit unit = Unit.INSTANCE;
                }
                SurfaceTexture surfaceTexture = this.textureView.getSurfaceTexture();
                Intrinsics.checkNotNull(surfaceTexture);
                this.activeSurface = new Surface(surfaceTexture);
            }
            CinemaSessionController.attachTextureView$default(CinemaSessionController.INSTANCE, this.textureView, false, 2, null);
            CinemaSessionController.attachSurface$default(CinemaSessionController.INSTANCE, this.activeSurface, false, 2, null);
        }
        if (!Intrinsics.areEqual(this.shownDisplayError, state.fpFetchPanelFault())) {
            String strFpFetchPanelFault = state.fpFetchPanelFault();
            this.shownDisplayError = strFpFetchPanelFault;
            if (!StringsKt.isBlank(strFpFetchPanelFault) && isAttachedToWindow()) {
                Toast.makeText(this.activity, this.shownDisplayError, 1).show();
            }
        }
        this.headerDisplayBtn.setVisibility((zBooleanValue || r3 == true) ? 0 : 8);
        this.headerDisplayBtn.setText(this.zh ? "切屏" : "Display");
        if (Intrinsics.areEqual(state.fpFetchChCaption(), "待机")) {
            strFpFetchChCaption = this.zh ? "7.1.4 环绕" : "7.1.4 surround";
        } else {
            strFpFetchChCaption = state.fpFetchChCaption();
        }
        if (state.fpFetchSpatialEnabled() && state.fpFetchSpatialModInstalled()) {
            TextView textView = this.standbySurroundBtn;
            StringBuilder sb7 = this.zh ? new StringBuilder("影院音效：") : new StringBuilder("Audio · ");
            sb7.append(strFpFetchChCaption);
            textView.setText(sb7.toString());
            this.standbySurroundBtn.setBackground(CinemaTheme.INSTANCE.primaryCopperButton(this.ui, 11));
            this.standbySurroundBtn.setTextColor(CinemaTheme.INSTANCE.fpFetchMainCtaCopyTint());
            TextView textView2 = this.hudSurroundBtn;
            StringBuilder sb8 = this.zh ? new StringBuilder("影院 (") : new StringBuilder("Audio (");
            sb8.append(strFpFetchChCaption);
            sb8.append(")");
            textView2.setText(sb8.toString());
            this.hudSurroundBtn.setBackground(CinemaTheme.INSTANCE.primaryCopperButton(this.ui, 9));
            this.hudSurroundBtn.setTextColor(CinemaTheme.INSTANCE.fpFetchMainCtaCopyTint());
            TextView textView3 = this.remoteClusterSurroundBtn;
            StringBuilder sb9 = this.zh ? new StringBuilder("影院 (") : new StringBuilder("Audio (");
            sb9.append(strFpFetchChCaption);
            sb9.append(")");
            textView3.setText(sb9.toString());
            this.remoteClusterSurroundBtn.setBackground(CinemaTheme.INSTANCE.primaryCopperButton(this.ui, 9));
            this.remoteClusterSurroundBtn.setTextColor(CinemaTheme.INSTANCE.fpFetchMainCtaCopyTint());
        } else {
            if (state.fpFetchSpatialModInstalled()) {
                str = this.zh ? "原声 2.0（可切 7.1.4）" : "Stereo · 7.1.4 available";
            } else {
                str = this.zh ? "原声 2.0（需上混插件）" : "Stereo · Upmix required";
            }
            String str7 = "Stereo";
            if (state.fpFetchSpatialModInstalled()) {
                if (this.zh) {
                    str7 = "原声 2.0";
                }
            } else if (this.zh) {
                str7 = "2.0 原声";
            }
            this.standbySurroundBtn.setText(str);
            this.standbySurroundBtn.setBackground(CinemaTheme.INSTANCE.secondaryGlassButton(this.ui, this.night, 11));
            this.standbySurroundBtn.setTextColor(CinemaTheme.INSTANCE.primaryText(this.night));
            String str8 = str7;
            this.hudSurroundBtn.setText(str8);
            this.hudSurroundBtn.setBackground(CinemaTheme.INSTANCE.secondaryGlassButton(this.ui, true, 9));
            this.hudSurroundBtn.setTextColor(-1117191);
            this.remoteClusterSurroundBtn.setText(str8);
            this.remoteClusterSurroundBtn.setBackground(CinemaTheme.INSTANCE.secondaryGlassButton(this.ui, true, 9));
            this.remoteClusterSurroundBtn.setTextColor(-1117191);
        }
        if (state.fpFetchVisualRotationDegrees() == 0) {
            string = this.zh ? "横竖屏" : "Rotate";
        } else {
            if (this.zh) {
                iFpFetchVisualRotationDegrees = state.fpFetchVisualRotationDegrees();
                sb = new StringBuilder("旋转 ");
            } else {
                iFpFetchVisualRotationDegrees = state.fpFetchVisualRotationDegrees();
                sb = new StringBuilder("Rotate ");
            }
            sb.append(iFpFetchVisualRotationDegrees);
            sb.append("°");
            string = sb.toString();
        }
        String str9 = string;
        this.hudRotateBtn.setText(str9);
        this.remoteClusterRotateBtn.setText(str9);
        ?? r0 = state.fpFetchVisualScaleProfile() == CinemaVideoScaleMode.FILL;
        boolean z2 = this.zh;
        if (r0 == true) {
            str2 = z2 ? "铺满中" : "Filled";
        } else {
            str2 = z2 ? "铺满" : "Fill";
        }
        String str10 = str2;
        this.hudScaleBtn.setText(str10);
        TextView textView4 = this.hudScaleBtn;
        CinemaTheme cinemaTheme = CinemaTheme.INSTANCE;
        CinemaUiScaler cinemaUiScaler = this.ui;
        textView4.setBackground(r0 != false ? cinemaTheme.primaryCopperButton(cinemaUiScaler, 9) : cinemaTheme.secondaryGlassButton(cinemaUiScaler, true, 9));
        this.hudScaleBtn.setTextColor(r0 != false ? CinemaTheme.INSTANCE.fpFetchMainCtaCopyTint() : -1117191);
        this.remoteClusterScaleBtn.setText(str10);
        TextView textView5 = this.remoteClusterScaleBtn;
        CinemaTheme cinemaTheme2 = CinemaTheme.INSTANCE;
        CinemaUiScaler cinemaUiScaler2 = this.ui;
        textView5.setBackground(r0 != false ? cinemaTheme2.primaryCopperButton(cinemaUiScaler2, 9) : cinemaTheme2.secondaryGlassButton(cinemaUiScaler2, true, 9));
        this.remoteClusterScaleBtn.setTextColor(r0 != false ? CinemaTheme.INSTANCE.fpFetchMainCtaCopyTint() : -1117191);
        ?? r1 = (!state.fpFetchSoundMutedBySel() || state.getMode() == CinemaMode.IDLE || state.getMode() == CinemaMode.PHOTO) ? false : true;
        this.hudRestoreAudioBtn.setVisibility(r1 != false ? 0 : 8);
        this.remoteClusterRestoreAudioBtn.setVisibility(r1 != false ? 0 : 8);
        boolean zFpFetchCanAdjustPlaybackVel = state.fpFetchCanAdjustPlaybackVel();
        String strFpShapeCaption = CinemaPlaybackSpeed.INSTANCE.fpShapeCaption(state.getPlaybackSpeed());
        boolean zIsDefault = CinemaPlaybackSpeed.INSTANCE.isDefault(state.getPlaybackSpeed());
        this.hudSpeedBtn.setVisibility(zFpFetchCanAdjustPlaybackVel ? 0 : 8);
        this.remoteClusterSpeedBtn.setVisibility(zFpFetchCanAdjustPlaybackVel ? 0 : 8);
        if (zFpFetchCanAdjustPlaybackVel) {
            String str11 = strFpShapeCaption;
            this.hudSpeedBtn.setText(str11);
            TextView textView6 = this.hudSpeedBtn;
            CinemaTheme cinemaTheme3 = CinemaTheme.INSTANCE;
            CinemaUiScaler cinemaUiScaler3 = this.ui;
            textView6.setBackground(!zIsDefault ? cinemaTheme3.primaryCopperButton(cinemaUiScaler3, 9) : cinemaTheme3.secondaryGlassButton(cinemaUiScaler3, true, 9));
            this.hudSpeedBtn.setTextColor(!zIsDefault ? CinemaTheme.INSTANCE.fpFetchMainCtaCopyTint() : -1117191);
            this.remoteClusterSpeedBtn.setText(str11);
            TextView textView7 = this.remoteClusterSpeedBtn;
            CinemaTheme cinemaTheme4 = CinemaTheme.INSTANCE;
            CinemaUiScaler cinemaUiScaler4 = this.ui;
            textView7.setBackground(!zIsDefault ? cinemaTheme4.primaryCopperButton(cinemaUiScaler4, 9) : cinemaTheme4.secondaryGlassButton(cinemaUiScaler4, true, 9));
            this.remoteClusterSpeedBtn.setTextColor(zIsDefault ? -1117191 : CinemaTheme.INSTANCE.fpFetchMainCtaCopyTint());
        }
        if (r3 != false) {
            this.handler.removeCallbacks(this.hideChromeRunnable);
            this.headerBar.setVisibility(0);
            this.headerBar.setBackground(CinemaTheme.INSTANCE.recessedBar(this.ui, this.night, 0));
            this.headerTitleText.setTextColor(CinemaTheme.INSTANCE.primaryText(this.night));
            this.standbyScroll.setVisibility(8);
            this.playbackHudBar.setVisibility(8);
            this.remoteClusterLayer.setVisibility(0);
            String strFpFetchSubPresentationCaption = state.fpFetchSubPresentationCaption();
            if (StringsKt.isBlank(strFpFetchSubPresentationCaption)) {
                String str12 = this.zh ? "副屏 #" : "Display #";
                strFpFetchSubPresentationCaption = str12 + state.fpFetchLivePanelUid();
            }
            String str13 = strFpFetchSubPresentationCaption;
            this.headerDot.setBackground(CinemaTheme.INSTANCE.dotDrawable(CinemaTheme.INSTANCE.pillStyle(this.night, CinemaTheme.PillTone.GOOD).getText()));
            TextView textView8 = this.headerTitleText;
            StringBuilder sb10 = this.zh ? new StringBuilder("副屏遥控 · ") : new StringBuilder("Remote · ");
            sb10.append(str13);
            textView8.setText(sb10.toString());
            TextView textView9 = this.remoteClusterTitle;
            if (this.zh) {
                sb5 = new StringBuilder("正在 ");
                sb5.append(str13);
                str13 = " 投影";
            } else {
                sb5 = new StringBuilder("Casting to ");
            }
            sb5.append(str13);
            textView9.setText(sb5.toString());
            TextView textView10 = this.remoteClusterSub;
            if (WhenMappings.$EnumSwitchMapping$0[state.getMode().ordinal()] == 1) {
                if (this.zh) {
                    String deviceName2 = state.getDeviceName();
                    sb6 = new StringBuilder("无线广播就绪 (");
                    sb6.append(deviceName2);
                    str6 = ") · 等待手机发起镜像或投屏";
                } else {
                    String deviceName3 = state.getDeviceName();
                    sb6 = new StringBuilder();
                    sb6.append(deviceName3);
                    str6 = " is ready for mirroring or casting";
                }
                sb6.append(str6);
                string4 = sb6.toString();
            } else {
                String strFpFetchPlaybackStrip = state.fpFetchPlaybackStrip();
                if (StringsKt.isBlank(strFpFetchPlaybackStrip)) {
                    String title = state.getTitle();
                    if (StringsKt.isBlank(title)) {
                        title = state.getDeviceName();
                    }
                    String subtitle = state.getSubtitle();
                    if (StringsKt.isBlank(subtitle)) {
                        subtitle = this.zh ? "投屏播放中" : "Casting";
                    }
                    strFpFetchPlaybackStrip = ((Object) title) + " · " + ((Object) subtitle);
                }
                string4 = strFpFetchPlaybackStrip;
            }
            textView10.setText(string4);
            this.remoteClusterPlayBtn.setVisibility(state.getMode().isUrlVideo() ? 0 : 8);
            TextView textView11 = this.remoteClusterPlayBtn;
            if (state.isPlaying()) {
                str5 = this.zh ? "暂停" : "Pause";
            } else {
                str5 = this.zh ? "播放" : "Play";
            }
            textView11.setText(str5);
            this.remoteClusterRotateBtn.setVisibility(state.getMode() != CinemaMode.PHOTO ? 0 : 8);
            this.remoteClusterScaleBtn.setVisibility(state.getMode() == CinemaMode.PHOTO ? 8 : 0);
            this.lastRenderedMode = state.getMode();
            this.lastSecondaryPresentationActive = true;
            return;
        }
        this.remoteClusterLayer.setVisibility(8);
        if (state.getMode() == CinemaMode.IDLE) {
            this.handler.removeCallbacks(this.hideChromeRunnable);
            this.headerBar.setVisibility(0);
            this.headerBar.setBackground(CinemaTheme.INSTANCE.recessedBar(this.ui, this.night, 0));
            this.headerTitleText.setTextColor(CinemaTheme.INSTANCE.primaryText(this.night));
            this.standbyScroll.setVisibility(0);
            this.playbackHudBar.setVisibility(8);
            this.bannerPill.setVisibility(8);
            this.photoView.setVisibility(8);
            this.headerDot.setBackground(CinemaTheme.INSTANCE.dotDrawable(CinemaTheme.INSTANCE.pillStyle(this.night, state.fpFetchMdnsLive() ? CinemaTheme.PillTone.GOOD : CinemaTheme.PillTone.WARNING).getText()));
            TextView textView12 = this.headerTitleText;
            if (this.zh) {
                deviceName = state.getDeviceName();
                sb2 = new StringBuilder("无线影院 · ");
            } else {
                deviceName = state.getDeviceName();
                sb2 = new StringBuilder("Cinema · ");
            }
            sb2.append(deviceName);
            textView12.setText(sb2.toString());
            this.standbyDeviceName.setText(state.getDeviceName());
            TextView textView13 = this.standbyNetSub;
            if (!StringsKt.isBlank(state.fpFetchLanIp())) {
                if (!state.fpFetchAirplayListening() || state.fpFetchAirplayEp() <= 0) {
                    str4 = this.zh ? "AirPlay 未就绪" : "AirPlay not ready";
                } else {
                    str4 = "AirPlay " + state.fpFetchAirplayEp();
                }
                Integer numValueOf = Integer.valueOf(state.fpFetchDlnaEp());
                Integer num = numValueOf.intValue() > 0 ? numValueOf : null;
                if (num == null || (string3 = num.toString()) == null) {
                    string3 = "—";
                }
                if (this.zh) {
                    strFpFetchLanIp = state.fpFetchLanIp();
                    sb4 = new StringBuilder("局域网 ");
                } else {
                    strFpFetchLanIp = state.fpFetchLanIp();
                    sb4 = new StringBuilder("LAN ");
                }
                sb4.append(strFpFetchLanIp);
                sb4.append(" · ");
                sb4.append(str4);
                sb4.append(" · DLNA ");
                sb4.append(string3);
                string2 = sb4.toString();
            } else {
                string2 = this.zh ? "请连接车机 Wi-Fi 或个人热点后点「刷新广播」" : "Connect to Wi-Fi or a hotspot, then tap Refresh";
            }
            textView13.setText(string2);
            TextView textView14 = this.standbyChannelText;
            if (this.zh) {
                strFpTheaterState = CinemaLanguageKt.fpTheaterState(state.fpFetchMdnsState(), this.zh);
                if (StringsKt.isBlank(strFpTheaterState)) {
                    strFpTheaterState = "等待网络";
                }
                sb3 = new StringBuilder("无线通道：");
            } else {
                strFpTheaterState = CinemaLanguageKt.fpTheaterState(state.fpFetchMdnsState(), false);
                if (StringsKt.isBlank(strFpTheaterState)) {
                    strFpTheaterState = "Waiting for network";
                }
                sb3 = new StringBuilder("Discovery · ");
            }
            sb3.append((Object) strFpTheaterState);
            textView14.setText(sb3.toString());
            this.standbyHandshakeText.setText(CinemaUiViewsKt.fpFlipConnCaption(state, this.zh));
            this.standbyQrUrl.setText(CinemaSessionControllerKt.fpWebMirrorCaption(state, this.zh));
            this.standbyQrImg.bind(state);
            this.lastRenderedMode = CinemaMode.IDLE;
            this.lastSecondaryPresentationActive = false;
            return;
        }
        this.standbyScroll.setVisibility(8);
        this.headerBar.setBackground(CinemaTheme.INSTANCE.hudGlassBar(this.ui, 0));
        this.headerTitleText.setTextColor(CinemaTheme.INSTANCE.primaryText(true));
        this.headerDot.setBackground(CinemaTheme.INSTANCE.dotDrawable(CinemaTheme.INSTANCE.pillStyle(this.night, CinemaTheme.PillTone.GOOD).getText()));
        TextView textView15 = this.headerTitleText;
        String title2 = state.getTitle();
        if (StringsKt.isBlank(title2)) {
            title2 = state.getDeviceName();
        }
        textView15.setText(title2);
        if (this.lastRenderedMode == CinemaMode.IDLE || this.lastSecondaryPresentationActive) {
            this.headerBar.setVisibility(0);
            this.playbackHudBar.setVisibility(8);
            scheduleChromeHide();
        }
        if (!StringsKt.isBlank(state.fpFetchPlaybackStrip())) {
            this.bannerPill.setText(CinemaLanguageKt.fpTheaterState(state.fpFetchPlaybackStrip(), this.zh));
            this.bannerPill.setVisibility(0);
        } else {
            this.bannerPill.setVisibility(8);
        }
        if (state.getMode() == CinemaMode.PHOTO) {
            this.photoView.setVisibility(0);
            byte[] bArrFpFetchPhotoBytes = state.fpFetchPhotoBytes();
            if (bArrFpFetchPhotoBytes != null && bArrFpFetchPhotoBytes != this.lastPhotoIdentity) {
                this.lastPhotoIdentity = bArrFpFetchPhotoBytes;
                try {
                    Result.Companion companion3 = Result.Companion;
                    CinemaFloatingWindowView cinemaFloatingWindowView2 = this;
                    obj2 = Result.constructor-impl(BitmapFactory.decodeByteArray(bArrFpFetchPhotoBytes, 0, bArrFpFetchPhotoBytes.length));
                } catch (Throwable th2) {
                    Result.Companion companion4 = Result.Companion;
                    obj2 = Result.constructor-impl(ResultKt.createFailure(th2));
                }
                Bitmap bitmap = (Bitmap) (Result.isFailure-impl(obj2) ? null : obj2);
                if (bitmap != null) {
                    this.photoView.setImageBitmap(bitmap);
                }
            }
        } else {
            this.photoView.setVisibility(8);
            this.textureView.fpAssignVisualPresentation(state.getVideoWidth(), state.getVideoHeight(), state.fpFetchVisualRotationDegrees(), state.fpFetchVisualScaleProfile());
        }
        TextView textView16 = this.hudPlayPauseBtn;
        if (state.isPlaying()) {
            str3 = this.zh ? "暂停" : "Pause";
        } else {
            str3 = this.zh ? "播放" : "Play";
        }
        textView16.setText(str3);
        boolean zIsUrlVideo = state.getMode().isUrlVideo();
        ?? r5 = zIsUrlVideo && state.getDurationMs() > 0;
        this.hudSeekRow.setVisibility(r5 != false ? 0 : 8);
        this.hudRewBtn.setVisibility(r5 != false ? 0 : 8);
        this.hudPlayPauseBtn.setVisibility(zIsUrlVideo ? 0 : 8);
        this.hudFwdBtn.setVisibility(r5 != false ? 0 : 8);
        boolean z3 = state.getMode() != CinemaMode.PHOTO;
        this.hudRotateBtn.setVisibility(z3 ? 0 : 8);
        this.hudScaleBtn.setVisibility(z3 ? 0 : 8);
        this.hudSnapBtn.setVisibility(z3 ? 0 : 8);
        if (zIsUrlVideo && !this.seekingByUser) {
            long jCoerceAtLeast = RangesKt.coerceAtLeast(state.getDurationMs(), 0L);
            long jCoerceIn = RangesKt.coerceIn(state.getPositionMs(), 0L, RangesKt.coerceAtLeast(jCoerceAtLeast, state.getPositionMs()));
            this.hudSeekBar.setProgress(jCoerceAtLeast > 0 ? RangesKt.coerceIn((int) ((1000 * jCoerceIn) / jCoerceAtLeast), 0, 1000) : 0);
            this.hudTimeText.setText(DlnaMediaRenderer.INSTANCE.fpShapeHhMmSs(jCoerceIn) + " / " + DlnaMediaRenderer.INSTANCE.fpShapeHhMmSs(jCoerceAtLeast));
        }
        this.lastRenderedMode = state.getMode();
        this.lastSecondaryPresentationActive = false;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void updateAppearance(boolean nextNight) throws NoWhenBranchMatchedException {
        if (this.destroyed || this.night == nextNight) {
            return;
        }
        this.night = nextNight;
        CinemaPanel cinemaPanel = this.actionPanel;
        if (cinemaPanel != null) {
            cinemaPanel.dismiss();
        }
        Iterator<T> it = this.appearanceUpdates.iterator();
        while (it.hasNext()) {
            ((Function0) it.next()).invoke();
        }
        renderState(CinemaSessionController.INSTANCE.getUiState());
    }

    private final void fpWireLook(Function0<Unit> function0) {
        this.appearanceUpdates.add(function0);
        function0.invoke();
    }

    private final HorizontalScrollView fpPanActions(LinearLayout linearLayout) {
        HorizontalScrollView horizontalScrollView = new HorizontalScrollView(this.activity);
        horizontalScrollView.setFillViewport(false);
        horizontalScrollView.setHorizontalScrollBarEnabled(true);
        horizontalScrollView.setScrollbarFadingEnabled(true);
        horizontalScrollView.addView(linearLayout, new FrameLayout.LayoutParams(-2, -2));
        return horizontalScrollView;
    }

    private final void fpFlipPlaybackChrome() {
        if (this.headerBar.getVisibility() != 0 || this.playbackHudBar.getVisibility() != 0) {
            this.headerBar.setVisibility(0);
            this.playbackHudBar.setVisibility(0);
            scheduleChromeHide();
        } else {
            this.headerBar.setVisibility(8);
            this.playbackHudBar.setVisibility(8);
            this.handler.removeCallbacks(this.hideChromeRunnable);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void rescheduleIfPlaying() {
        CinemaUiState uiState = CinemaSessionController.INSTANCE.getUiState();
        if (uiState.getMode() == CinemaMode.IDLE || uiState.fpFetchLivePanelUid() > 0) {
            return;
        }
        scheduleChromeHide();
    }

    private final void fpEnterVelPicker() {
        CinemaPanel cinemaPanel = this.actionPanel;
        if (cinemaPanel == null || !cinemaPanel.isShowing()) {
            this.handler.removeCallbacks(this.hideChromeRunnable);
            CinemaPanel cinemaPanelFpPresentTheaterVelPicker = CinemaPanelKt.fpPresentTheaterVelPicker(this.activity, this.night, new CinemaFloatingWindowView$openSpeedPicker$1(this));
            this.actionPanel = cinemaPanelFpPresentTheaterVelPicker;
            if (cinemaPanelFpPresentTheaterVelPicker == null) {
                rescheduleIfPlaying();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void scheduleChromeHide() {
        this.handler.removeCallbacks(this.hideChromeRunnable);
        this.handler.postDelayed(this.hideChromeRunnable, CHROME_AUTO_HIDE_MS);
    }

    private final int minWindowWidthPx() {
        return Math.min(RangesKt.coerceAtLeast(MathKt.roundToInt(this.viewportW * 0.85f), 1), dp(260));
    }

    private final int minWindowHeightPx() {
        return Math.min(RangesKt.coerceAtLeast(MathKt.roundToInt(this.viewportH * 0.85f), 1), dp(200));
    }

    static /* synthetic */ TextView makeHeaderAction$default(CinemaFloatingWindowView cinemaFloatingWindowView, String str, boolean z, Function0 function0, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        return cinemaFloatingWindowView.makeHeaderAction(str, z, function0);
    }

    private final TextView makeHeaderAction(String label, final boolean danger, final Function0<Unit> onClick) {
        final TextView textViewStyledText$default = styledText$default(this, label, 12.5f, danger ? -10020 : CinemaTheme.INSTANCE.primaryText(this.night), true, true, false, 32, null);
        textViewStyledText$default.setGravity(17);
        textViewStyledText$default.setMinHeight(dp(42));
        textViewStyledText$default.setPadding(dp(10), dp(4), dp(10), dp(4));
        fpWireLook(new Function0() { // from class: com.zcplay.ext.cinema.CinemaFloatingWindowView$$ExternalSyntheticLambda0
            public final Object invoke() {
                return CinemaFloatingWindowView.makeHeaderAction$lambda$124$lambda$122(textViewStyledText$default, danger, this);
            }
        });
        textViewStyledText$default.setOnClickListener(new View.OnClickListener() { // from class: com.zcplay.ext.cinema.CinemaFloatingWindowView$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                onClick.invoke();
            }
        });
        return textViewStyledText$default;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit makeHeaderAction$lambda$124$lambda$122(TextView textView, boolean z, CinemaFloatingWindowView cinemaFloatingWindowView) {
        GradientDrawable gradientDrawableSubtlePillButton;
        if (z) {
            gradientDrawableSubtlePillButton = CinemaTheme.INSTANCE.dangerGlassButton(cinemaFloatingWindowView.ui, 11);
        } else {
            gradientDrawableSubtlePillButton = CinemaTheme.INSTANCE.subtlePillButton(cinemaFloatingWindowView.ui, cinemaFloatingWindowView.night, 11);
        }
        textView.setBackground(gradientDrawableSubtlePillButton);
        return Unit.INSTANCE;
    }

    static /* synthetic */ TextView makeHudPill$default(CinemaFloatingWindowView cinemaFloatingWindowView, String str, boolean z, boolean z2, Function0 function0, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        if ((i & 4) != 0) {
            z2 = false;
        }
        return cinemaFloatingWindowView.makeHudPill(str, z, z2, function0);
    }

    private final TextView makeHudPill(String label, final boolean primary, final boolean danger, final Function0<Unit> onClick) {
        final TextView textViewStyledText = styledText(label, 12.0f, primary ? CinemaTheme.INSTANCE.fpFetchMainCtaCopyTint() : -1117191, true, true, false);
        textViewStyledText.setGravity(17);
        textViewStyledText.setMinHeight(dp(42));
        textViewStyledText.setPadding(dp(11), dp(5), dp(11), dp(5));
        fpWireLook(new Function0() { // from class: com.zcplay.ext.cinema.CinemaFloatingWindowView$$ExternalSyntheticLambda46
            public final Object invoke() {
                return CinemaFloatingWindowView.makeHudPill$lambda$127$lambda$125(textViewStyledText, danger, this, primary);
            }
        });
        textViewStyledText.setOnClickListener(new View.OnClickListener() { // from class: com.zcplay.ext.cinema.CinemaFloatingWindowView$$ExternalSyntheticLambda47
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                onClick.invoke();
            }
        });
        return textViewStyledText;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit makeHudPill$lambda$127$lambda$125(TextView textView, boolean z, CinemaFloatingWindowView cinemaFloatingWindowView, boolean z2) {
        GradientDrawable gradientDrawableSecondaryGlassButton;
        if (z) {
            gradientDrawableSecondaryGlassButton = CinemaTheme.INSTANCE.dangerGlassButton(cinemaFloatingWindowView.ui, 11);
        } else if (z2) {
            gradientDrawableSecondaryGlassButton = CinemaTheme.INSTANCE.primaryCopperButton(cinemaFloatingWindowView.ui, 11);
        } else {
            gradientDrawableSecondaryGlassButton = CinemaTheme.INSTANCE.secondaryGlassButton(cinemaFloatingWindowView.ui, true, 11);
        }
        textView.setBackground(gradientDrawableSecondaryGlassButton);
        return Unit.INSTANCE;
    }

    private final LinearLayout.LayoutParams headerBtnLp() {
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        layoutParams.setMarginEnd(dp(6));
        return layoutParams;
    }

    private final LinearLayout.LayoutParams hudBtnLp() {
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        layoutParams.setMarginEnd(dp(6));
        return layoutParams;
    }

    static /* synthetic */ TextView styledText$default(CinemaFloatingWindowView cinemaFloatingWindowView, String str, float f, int i, boolean z, boolean z2, boolean z3, int i2, Object obj) {
        if ((i2 & 8) != 0) {
            z = false;
        }
        if ((i2 & 16) != 0) {
            z2 = false;
        }
        if ((i2 & 32) != 0) {
            z3 = true;
        }
        return cinemaFloatingWindowView.styledText(str, f, i, z, z2, z3);
    }

    private final TextView styledText(String content, float spSize, final int color, boolean bold, boolean singleLine, boolean followTheme) {
        final TextView textView = new TextView(this.activity);
        textView.setText(content);
        final KFunction cinemaFloatingWindowView$styledText$1$themedColor$3 = null;
        if (followTheme) {
            if (color == CinemaTheme.INSTANCE.primaryText(this.night)) {
                cinemaFloatingWindowView$styledText$1$themedColor$3 = new CinemaFloatingWindowView$styledText$1$themedColor$1(CinemaTheme.INSTANCE);
            } else if (color == CinemaTheme.INSTANCE.secondaryText(this.night)) {
                cinemaFloatingWindowView$styledText$1$themedColor$3 = new CinemaFloatingWindowView$styledText$1$themedColor$2(CinemaTheme.INSTANCE);
            } else if (color == CinemaTheme.INSTANCE.faintText(this.night)) {
                cinemaFloatingWindowView$styledText$1$themedColor$3 = new CinemaFloatingWindowView$styledText$1$themedColor$3(CinemaTheme.INSTANCE);
            }
            cinemaFloatingWindowView$styledText$1$themedColor$3 = (Function1) cinemaFloatingWindowView$styledText$1$themedColor$3;
        }
        fpWireLook(new Function0() { // from class: com.zcplay.ext.cinema.CinemaFloatingWindowView$$ExternalSyntheticLambda50
            public final Object invoke() {
                return CinemaFloatingWindowView.styledText$lambda$131$lambda$130(textView, cinemaFloatingWindowView$styledText$1$themedColor$3, this, color);
            }
        });
        textView.setTextSize(0, this.ui.spPx(spSize));
        textView.setTypeface(Typeface.create(bold ? "sans-serif-medium" : "sans-serif", bold ? 1 : 0));
        textView.setIncludeFontPadding(false);
        if (singleLine) {
            textView.setSingleLine(true);
            textView.setEllipsize(TextUtils.TruncateAt.END);
        }
        return textView;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit styledText$lambda$131$lambda$130(TextView textView, Function1 function1, CinemaFloatingWindowView cinemaFloatingWindowView, int i) {
        if (function1 != null) {
            i = ((Number) function1.invoke(Boolean.valueOf(cinemaFloatingWindowView.night))).intValue();
        }
        textView.setTextColor(i);
        return Unit.INSTANCE;
    }

    private final int dp(int v) {
        return this.ui.dp(v);
    }

    /* JADX INFO: compiled from: CinemaFloatingWindowView.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lcom/zcplay/ext/cinema/CinemaFloatingWindowView$Companion;", "", "<init>", "()V", "CHROME_AUTO_HIDE_MS", "", AirPlayCinemaExtensionPlugin.MODULE_ID}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}
