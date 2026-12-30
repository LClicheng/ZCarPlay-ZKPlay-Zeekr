package com.zcplay.ext.cinema;

import android.app.Activity;
import android.content.Intent;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.SurfaceTexture;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.view.Display;
import android.view.KeyEvent;
import android.view.Surface;
import android.view.TextureView;
import android.view.View;
import android.view.WindowInsets;
import android.view.WindowInsetsController;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.SeekBar;
import android.widget.TextView;
import android.widget.Toast;
import com.zcplay.shell.api.ActivityDelegate;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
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
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: CinemaStageActivityDelegate.kt */
@Metadata(d1 = {"\u0000º\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0007\n\u0002\b\u001f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0012\u0010I\u001a\u00020\f2\b\u0010J\u001a\u0004\u0018\u00010KH\u0016J\b\u0010L\u001a\u00020\fH\u0016J\b\u0010M\u001a\u00020\fH\u0016J\"\u0010N\u001a\u00020\f2\u0006\u0010O\u001a\u00020P2\u0006\u0010Q\u001a\u00020P2\b\u0010R\u001a\u0004\u0018\u00010SH\u0016J\b\u0010T\u001a\u00020\fH\u0016J\b\u0010U\u001a\u00020\u0007H\u0016J\b\u0010V\u001a\u00020PH\u0002J\b\u0010W\u001a\u00020\fH\u0002J\u0010\u0010X\u001a\u00020P2\u0006\u0010Y\u001a\u00020PH\u0002J\u0010\u0010Z\u001a\u00020[2\u0006\u0010Y\u001a\u00020[H\u0002J4\u0010\\\u001a\u00020(2\u0006\u0010]\u001a\u00020\u00132\u0006\u0010^\u001a\u00020[2\u0006\u0010_\u001a\u00020P2\b\b\u0002\u0010`\u001a\u00020\u00072\b\b\u0002\u0010a\u001a\u00020\u0007H\u0002J\b\u0010b\u001a\u00020\fH\u0002J\b\u0010c\u001a\u00020*H\u0002J\b\u0010d\u001a\u00020,H\u0002J\u0010\u0010e\u001a\u00020,2\u0006\u0010f\u001a\u00020\u0007H\u0002J\u0010\u0010g\u001a\u00020,2\u0006\u0010f\u001a\u00020\u0007H\u0002J\u0010\u0010h\u001a\u00020,2\u0006\u0010f\u001a\u00020\u0007H\u0002J(\u0010i\u001a\u00020,2\u0006\u0010j\u001a\u00020P2\u0006\u0010k\u001a\u00020\u00132\u0006\u0010l\u001a\u00020\u00132\u0006\u0010m\u001a\u00020\u0013H\u0002J\b\u0010n\u001a\u00020,H\u0002J\b\u0010o\u001a\u00020,H\u0002J\u001e\u0010p\u001a\u00020(2\u0006\u0010q\u001a\u00020\u00132\f\u0010r\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH\u0002J0\u0010s\u001a\u00020(2\u0006\u0010q\u001a\u00020\u00132\u0006\u0010t\u001a\u00020\u00072\b\b\u0002\u0010u\u001a\u00020\u00072\f\u0010r\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH\u0002J\b\u0010v\u001a\u00020\fH\u0002J\b\u0010w\u001a\u00020\fH\u0002J\b\u0010x\u001a\u00020\fH\u0002J\u0018\u0010y\u001a\u00020\f2\u0006\u0010z\u001a\u00020{2\u0006\u0010q\u001a\u00020\u0013H\u0002J\u0010\u0010|\u001a\u00020\f2\u0006\u0010}\u001a\u00020~H\u0002J\b\u0010\u007f\u001a\u00020\fH\u0002J\t\u0010\u0080\u0001\u001a\u00020\fH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\n\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\u0017\u001a\u00020\u00188BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u0019\u0010\u001aR\u000e\u0010\u001d\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001e\u001a\u0004\u0018\u00010\u001fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\"X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020$X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010%\u001a\u00020&X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010'\u001a\u00020(X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010)\u001a\u00020*X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010+\u001a\u00020,X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010-\u001a\u00020,X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010.\u001a\u00020,X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010/\u001a\u00020*X\u0082.¢\u0006\u0002\n\u0000R\u000e\u00100\u001a\u00020(X\u0082.¢\u0006\u0002\n\u0000R\u000e\u00101\u001a\u00020(X\u0082.¢\u0006\u0002\n\u0000R\u000e\u00102\u001a\u00020(X\u0082.¢\u0006\u0002\n\u0000R\u000e\u00103\u001a\u00020(X\u0082.¢\u0006\u0002\n\u0000R\u000e\u00104\u001a\u00020(X\u0082.¢\u0006\u0002\n\u0000R\u000e\u00105\u001a\u00020(X\u0082.¢\u0006\u0002\n\u0000R\u000e\u00106\u001a\u00020(X\u0082.¢\u0006\u0002\n\u0000R\u000e\u00107\u001a\u000208X\u0082.¢\u0006\u0002\n\u0000R\u000e\u00109\u001a\u00020(X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010:\u001a\u00020(X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010;\u001a\u00020(X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010<\u001a\u00020(X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010=\u001a\u00020(X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010>\u001a\u00020(X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010?\u001a\u00020(X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010@\u001a\u00020(X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010A\u001a\u00020(X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010B\u001a\u00020(X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010C\u001a\u00020(X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010D\u001a\u00020(X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010E\u001a\u00020FX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010G\u001a\u00020HX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0081\u0001"}, d2 = {"Lcom/zcplay/ext/cinema/CinemaStageActivityDelegate;", "Lcom/zcplay/shell/api/ActivityDelegate;", "activity", "Landroid/app/Activity;", "<init>", "(Landroid/app/Activity;)V", "zh", "", "handler", "Landroid/os/Handler;", "detachStateListener", "Lkotlin/Function0;", "", "lastPhotoIdentity", "", "seekingByUser", "rejectedWrongDisplay", "lastCanAttachStage", "lastDisplayError", "", "displayPicker", "Lcom/zcplay/ext/cinema/CinemaPanel;", "speedPicker", "sources", "Lcom/zcplay/ext/cinema/CinemaSourcesDialog;", "getSources", "()Lcom/zcplay/ext/cinema/CinemaSourcesDialog;", "sources$delegate", "Lkotlin/Lazy;", "sourcesOpened", "activeSurface", "Landroid/view/Surface;", "night", "ui", "Lcom/zcplay/ext/cinema/CinemaUiScaler;", "textureView", "Lcom/zcplay/ext/cinema/AspectRatioTextureView;", "photoView", "Landroid/widget/ImageView;", "playbackBannerPill", "Landroid/widget/TextView;", "standbyLayer", "Landroid/view/View;", "hudTopBar", "Landroid/widget/LinearLayout;", "hudBottomBar", "headerStatusPill", "headerStatusDot", "headerStatusText", "headerDisplayBtn", "heroDeviceNameText", "heroNetworkSubText", "heroSurroundBtn", "heroMetaChannelVal", "heroMetaHandshakeVal", "qrImageView", "Lcom/zcplay/ext/cinema/CinemaQrView;", "qrUrlPillText", "hudModeBadge", "hudTitleText", "hudSubText", "hudRestoreAudioBtn", "hudRotateBtn", "hudScaleBtn", "hudSurroundBtn", "hudDisplayBtn", "hudPlayPauseBtn", "hudSpeedBtn", "hudTimeText", "hudSeekBar", "Landroid/widget/SeekBar;", "hideHudRunnable", "Ljava/lang/Runnable;", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "onResume", "onStop", "onActivityResult", "requestCode", "", "resultCode", "data", "Landroid/content/Intent;", "onDestroy", "onBackPressed", "resolveCurrentDisplayId", "applyImmersiveMode", "dp", "v", "sp", "", "styledText", "content", "spSize", "color", "bold", "singleLine", "buildContentView", "buildStandbyLayer", "buildHeaderBar", "buildHeroCard", "wide", "buildQrCard", "buildMethodsSection", "buildMethodCell", "index", "number", "title", "desc", "buildTopHudBar", "buildBottomHudBar", "makeHeaderButton", "label", "onClick", "makeHudButton", "danger", "primary", "showNetworkSources", "showPlaybackDisplayPicker", "showPlaybackSpeedPicker", "applyHeaderStatusPill", "tone", "Lcom/zcplay/ext/cinema/CinemaTheme$PillTone;", "renderState", "state", "Lcom/zcplay/ext/cinema/CinemaUiState;", "toggleHudVisibility", "scheduleHudHide", AirPlayCinemaExtensionPlugin.MODULE_ID}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class CinemaStageActivityDelegate implements ActivityDelegate, Runnable {
    private Surface activeSurface;
    private final Activity activity;
    private Function0<Unit> detachStateListener;
    private CinemaPanel displayPicker;
    private final Handler handler;
    private TextView headerDisplayBtn;
    private View headerStatusDot;
    private LinearLayout headerStatusPill;
    private TextView headerStatusText;
    private TextView heroDeviceNameText;
    private TextView heroMetaChannelVal;
    private TextView heroMetaHandshakeVal;
    private TextView heroNetworkSubText;
    private TextView heroSurroundBtn;
    private final Runnable hideHudRunnable;
    private LinearLayout hudBottomBar;
    private TextView hudDisplayBtn;
    private TextView hudModeBadge;
    private TextView hudPlayPauseBtn;
    private TextView hudRestoreAudioBtn;
    private TextView hudRotateBtn;
    private TextView hudScaleBtn;
    private SeekBar hudSeekBar;
    private TextView hudSpeedBtn;
    private TextView hudSubText;
    private TextView hudSurroundBtn;
    private TextView hudTimeText;
    private TextView hudTitleText;
    private LinearLayout hudTopBar;
    private boolean lastCanAttachStage;
    private String lastDisplayError;
    private byte[] lastPhotoIdentity;
    private boolean night;
    private ImageView photoView;
    private TextView playbackBannerPill;
    private CinemaQrView qrImageView;
    private TextView qrUrlPillText;
    private boolean rejectedWrongDisplay;
    private boolean seekingByUser;

    /* JADX INFO: renamed from: sources$delegate, reason: from kotlin metadata */
    private final Lazy sources;
    private boolean sourcesOpened;
    private CinemaPanel speedPicker;
    private View standbyLayer;
    private AspectRatioTextureView textureView;
    private CinemaUiScaler ui;
    private final boolean zh;

    /* JADX INFO: compiled from: CinemaStageActivityDelegate.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[CinemaMode.values().length];
            try {
                iArr[CinemaMode.MIRRORING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[CinemaMode.AIRPLAY_VIDEO.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[CinemaMode.DLNA_VIDEO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[CinemaMode.NETWORK_VIDEO.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[CinemaMode.PHOTO.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[CinemaMode.IDLE.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public CinemaStageActivityDelegate(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.activity = activity;
        this.zh = CinemaLanguageKt.fpTheaterChinese(activity);
        this.handler = new Handler(Looper.getMainLooper());
        this.lastDisplayError = "";
        this.sources = LazyKt.lazy(new Function0() { // from class: com.zcplay.ext.cinema.CinemaStageActivityDelegate$$ExternalSyntheticLambda13
            public final Object invoke() {
                return CinemaStageActivityDelegate.sources_delegate$lambda$0(this.f$0);
            }
        });
        this.night = true;
        this.hideHudRunnable = new Runnable() { // from class: com.zcplay.ext.cinema.CinemaStageActivityDelegate$$ExternalSyntheticLambda14
            @Override // java.lang.Runnable
            public final void run() {
                CinemaStageActivityDelegate.hideHudRunnable$lambda$1(this.f$0);
            }
        };
    }

    private boolean lastStandbyWide;
    private View rootContainer;
    private View.OnLayoutChangeListener viewportLayoutListener;

    @Override
    public void run() {
        fpRefreshViewportLayout();
    }

    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        CinemaSplitScreenHelper.fpPostRefresh(this.rootContainer, this);
    }

    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        return super.onKeyDown(i, keyEvent);
    }

    public void onMultiWindowModeChanged(boolean z, Configuration configuration) {
        super.onMultiWindowModeChanged(z, configuration);
        CinemaSplitScreenHelper.fpPostRefresh(this.rootContainer, this);
    }

    private void fpRefreshViewportLayout() {
        if (this.rejectedWrongDisplay || this.ui == null || this.standbyLayer == null
                || this.activity.isFinishing() || this.activity.isDestroyed()) {
            return;
        }
        float newScale = CinemaTheme.INSTANCE.fpLocateStageScale(this.activity);
        CinemaUiScaler newUi = new CinemaUiScaler(this.activity, newScale);
        boolean newWide = newUi.fpSurfaceSpanEffectiveDp() >= 760;
        if (Math.abs(newScale - this.ui.getScale()) < 0.01f && newWide == this.lastStandbyWide) {
            return;
        }
        this.ui = newUi;
        this.lastStandbyWide = newWide;
        View newStandby = fpComposeStandbyLayer();
        CinemaSplitScreenHelper.fpReplaceStandbyLayer(this.standbyLayer, newStandby);
        this.standbyLayer = newStandby;
        renderState(CinemaSessionController.INSTANCE.getUiState());
    }

    public void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
    }

    public void onPause() {
        super.onPause();
    }

    public void onPictureInPictureModeChanged(boolean z, Configuration configuration) {
        super.onPictureInPictureModeChanged(z, configuration);
    }

    public void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        super.onRequestPermissionsResult(i, strArr, iArr);
    }

    public void onStart() {
        super.onStart();
    }

    public void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
    }

    private final CinemaSourcesDialog getSources() {
        return (CinemaSourcesDialog) this.sources.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CinemaSourcesDialog sources_delegate$lambda$0(CinemaStageActivityDelegate cinemaStageActivityDelegate) {
        return new CinemaSourcesDialog(cinemaStageActivityDelegate.activity, new CinemaStageActivityDelegate$sources$2$1(CinemaSessionController.INSTANCE), false, null, 12, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void hideHudRunnable$lambda$1(CinemaStageActivityDelegate cinemaStageActivityDelegate) {
        if (CinemaSessionController.INSTANCE.getUiState().getMode() != CinemaMode.IDLE) {
            LinearLayout linearLayout = cinemaStageActivityDelegate.hudTopBar;
            LinearLayout linearLayout2 = null;
            if (linearLayout == null) {
                Intrinsics.throwUninitializedPropertyAccessException("hudTopBar");
                linearLayout = null;
            }
            linearLayout.setVisibility(8);
            LinearLayout linearLayout3 = cinemaStageActivityDelegate.hudBottomBar;
            if (linearLayout3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("hudBottomBar");
            } else {
                linearLayout2 = linearLayout3;
            }
            linearLayout2.setVisibility(8);
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public void onCreate(Bundle savedInstanceState) throws NoWhenBranchMatchedException {
        Bundle bundleExtra;
        Bundle bundleExtra2;
        Intent intent = this.activity.getIntent();
        long j = (intent == null || (bundleExtra2 = intent.getBundleExtra(CinemaSessionController.HOST_PAYLOAD_EXTRA)) == null) ? 0L : bundleExtra2.getLong(CinemaSessionController.MIRROR_WINDOW_TICKET);
        if (savedInstanceState == null && j != 0 && !CinemaSessionController.INSTANCE.fpAcceptFlipViewport(j)) {
            this.rejectedWrongDisplay = true;
            this.activity.finish();
            return;
        }
        int iFpLocateActivePanelUid = fpLocateActivePanelUid();
        Intent intent2 = this.activity.getIntent();
        int i = -1;
        if (intent2 != null && (bundleExtra = intent2.getBundleExtra(CinemaSessionController.HOST_PAYLOAD_EXTRA)) != null) {
            i = bundleExtra.getInt(CinemaSessionController.EXTRA_EXPECTED_DISPLAY_ID, -1);
        }
        if (i > 0 && (iFpLocateActivePanelUid != i || !CinemaSessionController.INSTANCE.fpAcceptSubStage(i))) {
            this.rejectedWrongDisplay = true;
            this.activity.finish();
            try {
                Result.Companion companion = Result.Companion;
                CinemaStageActivityDelegate cinemaStageActivityDelegate = this;
                this.activity.overridePendingTransition(0, 0);
                Result.constructor-impl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                Result.constructor-impl(ResultKt.createFailure(th));
            }
            CinemaSessionController.INSTANCE.fpOnSubActivityRejected(i);
            return;
        }
        CinemaSessionController.INSTANCE.fpEnrollStagePanel(this.activity, iFpLocateActivePanelUid);
        this.activity.getWindow().addFlags(128);
        fpCommitImmersiveProfile();
        this.night = CinemaTheme.INSTANCE.isNight(this.activity);
        this.ui = new CinemaUiScaler(this.activity, CinemaTheme.INSTANCE.fpLocateStageScale(this.activity));
        CinemaSessionController.INSTANCE.fpOpOnStageCreated(iFpLocateActivePanelUid);
        buildContentView();
        this.detachStateListener = CinemaSessionController.INSTANCE.addStateListener(new Function1() { // from class: com.zcplay.ext.cinema.CinemaStageActivityDelegate$$ExternalSyntheticLambda12
            public final Object invoke(Object obj) {
                return CinemaStageActivityDelegate.onCreate$lambda$3(this.f$0, (CinemaUiState) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit onCreate$lambda$3(CinemaStageActivityDelegate cinemaStageActivityDelegate, CinemaUiState cinemaUiState) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(cinemaUiState, "state");
        cinemaStageActivityDelegate.renderState(cinemaUiState);
        return Unit.INSTANCE;
    }

    public void onResume() {
        if (this.rejectedWrongDisplay) {
            return;
        }
        fpCommitImmersiveProfile();
        CinemaSessionController.INSTANCE.registerHostActivity(this.activity);
        CinemaSessionController.INSTANCE.fpOpOnStageResumed(fpLocateActivePanelUid());
        CinemaSessionController.INSTANCE.fpOnStageFg(this.activity);
    }

    public void onStop() {
        if (this.rejectedWrongDisplay) {
            return;
        }
        CinemaSessionController.INSTANCE.fpOnStageBg(this.activity);
        if (fpLocateActivePanelUid() == 0) {
            CinemaSessionController.INSTANCE.fpOnMainPanelBackgrounded();
        }
    }

    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        Uri data2;
        if (this.rejectedWrongDisplay || requestCode != 22105 || resultCode != -1 || data == null || (data2 = data.getData()) == null) {
            return;
        }
        this.sourcesOpened = true;
        getSources().fpOpOnDocument(data2);
    }

    public void onDestroy() {
        Object obj;
        if (this.sourcesOpened) {
            getSources().close();
        }
        CinemaPanel cinemaPanel = this.displayPicker;
        if (cinemaPanel != null) {
            cinemaPanel.dismiss();
        }
        CinemaPanel cinemaPanel2 = this.speedPicker;
        if (cinemaPanel2 != null) {
            cinemaPanel2.dismiss();
        }
        CinemaSessionController.INSTANCE.fpOnPeerActivityDestroyed(this.activity);
        if (this.rejectedWrongDisplay) {
            return;
        }
        this.handler.removeCallbacks(this.hideHudRunnable);
        Function0<Unit> function0 = this.detachStateListener;
        if (function0 != null) {
            function0.invoke();
        }
        this.detachStateListener = null;
        if (this.textureView != null) {
            CinemaSessionController cinemaSessionController = CinemaSessionController.INSTANCE;
            AspectRatioTextureView aspectRatioTextureView = this.textureView;
            if (aspectRatioTextureView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("textureView");
                aspectRatioTextureView = null;
            }
            cinemaSessionController.fpUnmountSurfaceIfMatches(aspectRatioTextureView, this.activeSurface);
        }
        Surface surface = this.activeSurface;
        if (surface != null) {
            try {
                Result.Companion companion = Result.Companion;
                CinemaStageActivityDelegate cinemaStageActivityDelegate = this;
                surface.release();
                obj = Result.constructor-impl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj = Result.constructor-impl(ResultKt.createFailure(th));
            }
            Result.box-impl(obj);
        }
        CinemaSplitScreenHelper.fpDetachViewportListener(this.rootContainer, this.viewportLayoutListener, this);
        this.viewportLayoutListener = null;
        this.rootContainer = null;
        this.activeSurface = null;
        CinemaSessionController.INSTANCE.fpOpOnStageDestroyed(this.activity);
    }

    public boolean onBackPressed() {
        if (CinemaSessionController.INSTANCE.getUiState().getMode() == CinemaMode.IDLE) {
            return false;
        }
        CinemaSessionController.INSTANCE.fpHaltEveryPlayback();
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:8:0x001d  */
    public final int fpLocateActivePanelUid() {
        Object obj;
        Integer numValueOf;
        try {
            Result.Companion companion = Result.Companion;
            CinemaStageActivityDelegate cinemaStageActivityDelegate = this;
            if (Build.VERSION.SDK_INT >= 30) {
                Display display = this.activity.getDisplay();
                if (display != null) {
                    numValueOf = Integer.valueOf(display.getDisplayId());
                } else {
                    numValueOf = null;
                }
            } else {
                Display defaultDisplay = this.activity.getWindowManager().getDefaultDisplay();
                if (defaultDisplay != null) {
                    numValueOf = Integer.valueOf(defaultDisplay.getDisplayId());
                } else {
                    numValueOf = null;
                }
            }
            obj = Result.constructor-impl(numValueOf);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
        Integer num = (Integer) (Result.isFailure-impl(obj) ? null : obj);
        if (num != null) {
            return num.intValue();
        }
        return 0;
    }

    private final void fpCommitImmersiveProfile() {
        Unit unit;
        try {
            Result.Companion companion = Result.Companion;
            CinemaStageActivityDelegate cinemaStageActivityDelegate = this;
            if (Build.VERSION.SDK_INT >= 30) {
                WindowInsetsController insetsController = this.activity.getWindow().getInsetsController();
                if (insetsController != null) {
                    insetsController.hide(WindowInsets.Type.statusBars() | WindowInsets.Type.navigationBars());
                    insetsController.setSystemBarsBehavior(2);
                    unit = Unit.INSTANCE;
                } else {
                    unit = null;
                }
            } else {
                this.activity.getWindow().getDecorView().setSystemUiVisibility(4102);
                unit = Unit.INSTANCE;
            }
            Result.constructor-impl(unit);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            Result.constructor-impl(ResultKt.createFailure(th));
        }
    }

    private final int dp(int v) {
        CinemaUiScaler cinemaUiScaler = this.ui;
        if (cinemaUiScaler == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ui");
            cinemaUiScaler = null;
        }
        return cinemaUiScaler.dp(v);
    }

    private final float sp(float v) {
        CinemaUiScaler cinemaUiScaler = this.ui;
        if (cinemaUiScaler == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ui");
            cinemaUiScaler = null;
        }
        return cinemaUiScaler.spPx(v);
    }

    static /* synthetic */ TextView styledText$default(CinemaStageActivityDelegate cinemaStageActivityDelegate, String str, float f, int i, boolean z, boolean z2, int i2, Object obj) {
        if ((i2 & 8) != 0) {
            z = false;
        }
        if ((i2 & 16) != 0) {
            z2 = false;
        }
        return cinemaStageActivityDelegate.styledText(str, f, i, z, z2);
    }

    private final TextView styledText(String content, float spSize, int color, boolean bold, boolean singleLine) {
        TextView textView = new TextView(this.activity);
        textView.setText(content);
        textView.setTextColor(color);
        textView.setTextSize(0, sp(spSize));
        textView.setTypeface(Typeface.create(bold ? "sans-serif-medium" : "sans-serif", bold ? 1 : 0));
        textView.setIncludeFontPadding(false);
        if (singleLine) {
            textView.setSingleLine(true);
            textView.setEllipsize(TextUtils.TruncateAt.END);
        }
        return textView;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final void buildContentView() throws NoWhenBranchMatchedException {
        FrameLayout frameLayout = new FrameLayout(this.activity);
        frameLayout.setBackgroundColor(-16118510);
        final AspectRatioTextureView aspectRatioTextureView = new AspectRatioTextureView(this.activity);
        aspectRatioTextureView.setSurfaceTextureListener(new TextureView.SurfaceTextureListener() { // from class: com.zcplay.ext.cinema.CinemaStageActivityDelegate$buildContentView$1$1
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
                Surface surface2 = this.this$0.activeSurface;
                if (surface2 != null) {
                    surface2.release();
                }
                Surface surface3 = new Surface(surface);
                this.this$0.activeSurface = surface3;
                if (CinemaSessionController.INSTANCE.fpCanMountStageSurface(this.this$0.fpLocateActivePanelUid())) {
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
        this.textureView = aspectRatioTextureView;
        frameLayout.addView(aspectRatioTextureView, new FrameLayout.LayoutParams(-1, -1, 17));
        ImageView imageView = new ImageView(this.activity);
        imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        imageView.setVisibility(8);
        imageView.setBackgroundColor(-16118510);
        this.photoView = imageView;
        frameLayout.addView(imageView, new FrameLayout.LayoutParams(-1, -1));
        TextView textViewStyledText$default = styledText$default(this, "", 15.0f, -1117191, true, false, 16, null);
        textViewStyledText$default.setGravity(17);
        textViewStyledText$default.setPadding(dp(22), dp(13), dp(22), dp(13));
        CinemaTheme cinemaTheme = CinemaTheme.INSTANCE;
        CinemaUiScaler cinemaUiScaler = this.ui;
        LinearLayout linearLayout = null;
        if (cinemaUiScaler == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ui");
            cinemaUiScaler = null;
        }
        textViewStyledText$default.setBackground(cinemaTheme.hudGlassBar(cinemaUiScaler, 16));
        textViewStyledText$default.setVisibility(8);
        this.playbackBannerPill = textViewStyledText$default;
        if (textViewStyledText$default == null) {
            Intrinsics.throwUninitializedPropertyAccessException("playbackBannerPill");
            textViewStyledText$default = null;
        }
        frameLayout.addView(textViewStyledText$default, new FrameLayout.LayoutParams(-2, -2, 17));
        frameLayout.setOnClickListener(new View.OnClickListener() { // from class: com.zcplay.ext.cinema.CinemaStageActivityDelegate$$ExternalSyntheticLambda8
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                CinemaStageActivityDelegate.buildContentView$lambda$15(this.f$0, view);
            }
        });
        View viewFpComposeStandbyLayer = fpComposeStandbyLayer();
        this.standbyLayer = viewFpComposeStandbyLayer;
        if (viewFpComposeStandbyLayer == null) {
            Intrinsics.throwUninitializedPropertyAccessException("standbyLayer");
            viewFpComposeStandbyLayer = null;
        }
        frameLayout.addView(viewFpComposeStandbyLayer, new FrameLayout.LayoutParams(-1, -1));
        LinearLayout linearLayoutFpComposeTopHudStrip = fpComposeTopHudStrip();
        this.hudTopBar = linearLayoutFpComposeTopHudStrip;
        if (linearLayoutFpComposeTopHudStrip == null) {
            Intrinsics.throwUninitializedPropertyAccessException("hudTopBar");
            linearLayoutFpComposeTopHudStrip = null;
        }
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2, 48);
        layoutParams.leftMargin = dp(24);
        layoutParams.topMargin = dp(18);
        layoutParams.rightMargin = dp(24);
        Unit unit = Unit.INSTANCE;
        frameLayout.addView(linearLayoutFpComposeTopHudStrip, layoutParams);
        LinearLayout linearLayoutFpComposeBottomHudStrip = fpComposeBottomHudStrip();
        this.hudBottomBar = linearLayoutFpComposeBottomHudStrip;
        if (linearLayoutFpComposeBottomHudStrip == null) {
            Intrinsics.throwUninitializedPropertyAccessException("hudBottomBar");
        } else {
            linearLayout = linearLayoutFpComposeBottomHudStrip;
        }
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-1, -2, 80);
        layoutParams2.leftMargin = dp(24);
        layoutParams2.rightMargin = dp(24);
        layoutParams2.bottomMargin = dp(18);
        Unit unit2 = Unit.INSTANCE;
        frameLayout.addView(linearLayout, layoutParams2);
        this.rootContainer = frameLayout;
        this.viewportLayoutListener = CinemaSplitScreenHelper.fpAttachViewportListener(frameLayout, this);
        this.activity.setContentView(frameLayout);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void buildContentView$lambda$15(CinemaStageActivityDelegate cinemaStageActivityDelegate, View view) {
        if (CinemaSessionController.INSTANCE.getUiState().getMode() != CinemaMode.IDLE) {
            cinemaStageActivityDelegate.fpFlipHudVisibility();
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final View fpComposeStandbyLayer() throws NoWhenBranchMatchedException {
        CinemaUiScaler cinemaUiScaler = this.ui;
        if (cinemaUiScaler == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ui");
            cinemaUiScaler = null;
        }
        boolean z = cinemaUiScaler.fpSurfaceSpanEffectiveDp() >= 760;
        this.lastStandbyWide = z;
        ScrollView scrollView = new ScrollView(this.activity);
        scrollView.setFillViewport(true);
        scrollView.setVerticalScrollBarEnabled(false);
        scrollView.setBackground(CinemaTheme.INSTANCE.fpViewBackdrop(this.night));
        LinearLayout linearLayout = new LinearLayout(this.activity);
        linearLayout.setOrientation(1);
        int iDp = dp(28);
        int iDp2 = dp(22);
        linearLayout.setPadding(iDp, iDp2, iDp, iDp2);
        LinearLayout linearLayoutBuildHeaderBar = buildHeaderBar();
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        layoutParams.bottomMargin = dp(18);
        Unit unit = Unit.INSTANCE;
        linearLayout.addView(linearLayoutBuildHeaderBar, layoutParams);
        LinearLayout linearLayoutFpComposeHeroTile = fpComposeHeroTile(z);
        LinearLayout linearLayoutFpComposeQrTile = fpComposeQrTile(z);
        if (z) {
            LinearLayout linearLayout2 = new LinearLayout(this.activity);
            linearLayout2.setOrientation(0);
            linearLayout2.setBaselineAligned(false);
            LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(0, -1, 1.56f);
            layoutParams2.setMarginEnd(dp(16));
            Unit unit2 = Unit.INSTANCE;
            linearLayout2.addView(linearLayoutFpComposeHeroTile, layoutParams2);
            linearLayout2.addView(linearLayoutFpComposeQrTile, new LinearLayout.LayoutParams(0, -1, 1.0f));
            LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-1, 0, 1.0f);
            layoutParams3.bottomMargin = dp(18);
            Unit unit3 = Unit.INSTANCE;
            linearLayout.addView(linearLayout2, layoutParams3);
        } else {
            LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(-1, -2);
            layoutParams4.bottomMargin = dp(16);
            Unit unit4 = Unit.INSTANCE;
            linearLayout.addView(linearLayoutFpComposeHeroTile, layoutParams4);
            LinearLayout.LayoutParams layoutParams5 = new LinearLayout.LayoutParams(-1, -2);
            layoutParams5.bottomMargin = dp(16);
            Unit unit5 = Unit.INSTANCE;
            linearLayout.addView(linearLayoutFpComposeQrTile, layoutParams5);
        }
        linearLayout.addView(fpComposeMethodsGroup(z), new LinearLayout.LayoutParams(-1, -2));
        scrollView.addView(linearLayout, new FrameLayout.LayoutParams(-1, -1));
        return scrollView;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final LinearLayout buildHeaderBar() throws NoWhenBranchMatchedException {
        LinearLayout linearLayout = new LinearLayout(this.activity);
        linearLayout.setOrientation(0);
        linearLayout.setGravity(16);
        LinearLayout linearLayout2 = new LinearLayout(this.activity);
        linearLayout2.setOrientation(0);
        linearLayout2.setGravity(16);
        linearLayout2.setLayoutParams(new LinearLayout.LayoutParams(0, -2, 1.0f));
        View view = new View(this.activity);
        CinemaTheme cinemaTheme = CinemaTheme.INSTANCE;
        CinemaUiScaler cinemaUiScaler = this.ui;
        TextView textView = null;
        if (cinemaUiScaler == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ui");
            cinemaUiScaler = null;
        }
        view.setBackground(cinemaTheme.sectionAccentBar(cinemaUiScaler, this.night));
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(dp(4), dp(22));
        layoutParams.setMarginEnd(dp(11));
        view.setLayoutParams(layoutParams);
        linearLayout2.addView(view);
        linearLayout2.addView(styledText(this.zh ? "无线影院投屏" : "Wireless Cinema", 26.0f, CinemaTheme.INSTANCE.primaryText(this.night), true, true));
        View view2 = new View(this.activity);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(dp(7), dp(7));
        layoutParams2.setMarginEnd(dp(6));
        view2.setLayoutParams(layoutParams2);
        this.headerStatusDot = view2;
        this.headerStatusText = styledText(this.zh ? "正在初始化" : "Initializing", 12.5f, CinemaTheme.INSTANCE.secondaryText(this.night), true, true);
        LinearLayout linearLayout3 = new LinearLayout(this.activity);
        linearLayout3.setOrientation(0);
        linearLayout3.setGravity(16);
        linearLayout3.setPadding(dp(11), dp(5), dp(12), dp(5));
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams3.setMarginStart(dp(14));
        linearLayout3.setLayoutParams(layoutParams3);
        View view3 = this.headerStatusDot;
        if (view3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("headerStatusDot");
            view3 = null;
        }
        linearLayout3.addView(view3);
        TextView textView2 = this.headerStatusText;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("headerStatusText");
            textView2 = null;
        }
        linearLayout3.addView(textView2);
        this.headerStatusPill = linearLayout3;
        fpCommitTopStatePill(CinemaTheme.PillTone.QUIET, this.zh ? "启动中" : "Starting");
        LinearLayout linearLayout4 = this.headerStatusPill;
        if (linearLayout4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("headerStatusPill");
            linearLayout4 = null;
        }
        linearLayout2.addView(linearLayout4);
        TextView textViewFpCraftTopCtrl = fpCraftTopCtrl(this.zh ? "切到副屏" : "Other display", new Function0() { // from class: com.zcplay.ext.cinema.CinemaStageActivityDelegate$$ExternalSyntheticLambda9
            public final Object invoke() {
                return CinemaStageActivityDelegate.buildHeaderBar$lambda$34(this.f$0);
            }
        });
        LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams4.setMarginEnd(dp(10));
        textViewFpCraftTopCtrl.setLayoutParams(layoutParams4);
        this.headerDisplayBtn = textViewFpCraftTopCtrl;
        TextView textViewFpCraftTopCtrl2 = fpCraftTopCtrl(this.zh ? "返回" : "Back", new Function0() { // from class: com.zcplay.ext.cinema.CinemaStageActivityDelegate$$ExternalSyntheticLambda10
            public final Object invoke() {
                return CinemaStageActivityDelegate.buildHeaderBar$lambda$37(this.f$0);
            }
        });
        linearLayout.addView(linearLayout2);
        TextView textView3 = this.headerDisplayBtn;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("headerDisplayBtn");
        } else {
            textView = textView3;
        }
        linearLayout.addView(textView);
        linearLayout.addView(textViewFpCraftTopCtrl2);
        return linearLayout;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit buildHeaderBar$lambda$34(CinemaStageActivityDelegate cinemaStageActivityDelegate) {
        cinemaStageActivityDelegate.fpPresentPlaybackPanelPicker();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit buildHeaderBar$lambda$37(CinemaStageActivityDelegate cinemaStageActivityDelegate) {
        cinemaStageActivityDelegate.activity.finish();
        return Unit.INSTANCE;
    }

    private final LinearLayout fpComposeHeroTile(boolean z) {
        TextView textView;
        LinearLayout linearLayout = new LinearLayout(this.activity);
        linearLayout.setOrientation(1);
        CinemaTheme cinemaTheme = CinemaTheme.INSTANCE;
        CinemaUiScaler cinemaUiScaler = this.ui;
        if (cinemaUiScaler == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ui");
            cinemaUiScaler = null;
        }
        linearLayout.setBackground(cinemaTheme.fpHeroGlassTile(cinemaUiScaler, this.night, 25));
        linearLayout.setClipToOutline(true);
        linearLayout.setPadding(dp(26), dp(24), dp(26), dp(22));
        LinearLayout linearLayout2 = new LinearLayout(this.activity);
        linearLayout2.setOrientation(0);
        linearLayout2.setGravity(16);
        TextView textViewStyledText = styledText("WIRELESS CINEMA", 12.0f, CinemaTheme.INSTANCE.faintText(this.night), true, true);
        textViewStyledText.setLetterSpacing(0.12f);
        linearLayout2.addView(textViewStyledText);
        TextView textViewStyledText2 = styledText(this.zh ? "AirPlay · DLNA · 扫码直投" : "AirPlay · DLNA · Scan to cast", 12.0f, CinemaTheme.INSTANCE.pillStyle(this.night, CinemaTheme.PillTone.QUIET).getText(), true, true);
        CinemaTheme cinemaTheme2 = CinemaTheme.INSTANCE;
        CinemaUiScaler cinemaUiScaler2 = this.ui;
        if (cinemaUiScaler2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ui");
            cinemaUiScaler2 = null;
        }
        textViewStyledText2.setBackground(cinemaTheme2.pillDrawable(cinemaUiScaler2, this.night, CinemaTheme.PillTone.QUIET, 8));
        textViewStyledText2.setPadding(dp(10), dp(4), dp(10), dp(4));
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        layoutParams.setMarginStart(dp(12));
        textViewStyledText2.setLayoutParams(layoutParams);
        linearLayout2.addView(textViewStyledText2);
        linearLayout.addView(linearLayout2);
        final Function0 function0 = new Function0() { // from class: com.zcplay.ext.cinema.CinemaStageActivityDelegate$$ExternalSyntheticLambda22
            public final Object invoke() {
                return CinemaStageActivityDelegate.buildHeroCard$lambda$44(this.f$0);
            }
        };
        LinearLayout linearLayout3 = new LinearLayout(this.activity);
        linearLayout3.setOrientation(0);
        linearLayout3.setGravity(16);
        linearLayout3.setPadding(0, dp(14), 0, dp(6));
        TextView textViewStyledText3 = styledText("AirPlay", z ? 30.0f : 26.0f, CinemaTheme.INSTANCE.primaryText(this.night), true, true);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(0, -2, 1.0f);
        layoutParams2.setMarginEnd(dp(12));
        textViewStyledText3.setLayoutParams(layoutParams2);
        textViewStyledText3.setOnClickListener(new View.OnClickListener() { // from class: com.zcplay.ext.cinema.CinemaStageActivityDelegate$$ExternalSyntheticLambda23
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                function0.invoke();
            }
        });
        this.heroDeviceNameText = textViewStyledText3;
        TextView textViewStyledText4 = styledText(this.zh ? "修改名称" : "Rename", 13.5f, CinemaTheme.INSTANCE.primaryText(this.night), true, true);
        textViewStyledText4.setGravity(17);
        textViewStyledText4.setMinHeight(dp(42));
        CinemaTheme cinemaTheme3 = CinemaTheme.INSTANCE;
        CinemaUiScaler cinemaUiScaler3 = this.ui;
        if (cinemaUiScaler3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ui");
            cinemaUiScaler3 = null;
        }
        textViewStyledText4.setBackground(cinemaTheme3.subtlePillButton(cinemaUiScaler3, this.night, 12));
        textViewStyledText4.setPadding(dp(16), dp(9), dp(16), dp(9));
        textViewStyledText4.setOnClickListener(new View.OnClickListener() { // from class: com.zcplay.ext.cinema.CinemaStageActivityDelegate$$ExternalSyntheticLambda24
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                function0.invoke();
            }
        });
        TextView textView2 = this.heroDeviceNameText;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("heroDeviceNameText");
            textView2 = null;
        }
        linearLayout3.addView(textView2);
        linearLayout3.addView(textViewStyledText4);
        linearLayout.addView(linearLayout3);
        TextView textViewStyledText$default = styledText$default(this, this.zh ? "正在检测局域网 Wi-Fi 与无线热点..." : "Checking Wi-Fi and hotspots…", 14.5f, CinemaTheme.INSTANCE.secondaryText(this.night), false, false, 24, null);
        textViewStyledText$default.setLineSpacing(dp(3), 1.0f);
        this.heroNetworkSubText = textViewStyledText$default;
        if (textViewStyledText$default == null) {
            Intrinsics.throwUninitializedPropertyAccessException("heroNetworkSubText");
            textViewStyledText$default = null;
        }
        linearLayout.addView(textViewStyledText$default);
        LinearLayout linearLayout4 = new LinearLayout(this.activity);
        linearLayout4.setOrientation(0);
        linearLayout4.setGravity(16);
        linearLayout4.setPadding(0, dp(20), 0, dp(16));
        TextView textViewStyledText5 = styledText(this.zh ? "影院音效：7.1.4 环绕" : "7.1.4 surround", 15.5f, CinemaTheme.INSTANCE.fpFetchMainCtaCopyTint(), true, true);
        textViewStyledText5.setGravity(17);
        textViewStyledText5.setMinHeight(dp(52));
        textViewStyledText5.setMinWidth(dp(188));
        CinemaTheme cinemaTheme4 = CinemaTheme.INSTANCE;
        CinemaUiScaler cinemaUiScaler4 = this.ui;
        if (cinemaUiScaler4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ui");
            cinemaUiScaler4 = null;
        }
        textViewStyledText5.setBackground(cinemaTheme4.primaryCopperButton(cinemaUiScaler4, 14));
        textViewStyledText5.setPadding(dp(22), dp(12), dp(22), dp(12));
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams3.setMarginEnd(dp(12));
        textViewStyledText5.setLayoutParams(layoutParams3);
        textViewStyledText5.setOnClickListener(new View.OnClickListener() { // from class: com.zcplay.ext.cinema.CinemaStageActivityDelegate$$ExternalSyntheticLambda25
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                CinemaStageActivityDelegate.buildHeroCard$lambda$55$lambda$54(view);
            }
        });
        this.heroSurroundBtn = textViewStyledText5;
        TextView textViewStyledText6 = styledText(this.zh ? "刷新广播" : "Refresh", 15.5f, CinemaTheme.INSTANCE.primaryText(this.night), true, true);
        textViewStyledText6.setGravity(17);
        textViewStyledText6.setMinHeight(dp(52));
        textViewStyledText6.setMinWidth(dp(126));
        CinemaTheme cinemaTheme5 = CinemaTheme.INSTANCE;
        CinemaUiScaler cinemaUiScaler5 = this.ui;
        if (cinemaUiScaler5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ui");
            cinemaUiScaler5 = null;
        }
        textViewStyledText6.setBackground(cinemaTheme5.secondaryGlassButton(cinemaUiScaler5, this.night, 14));
        textViewStyledText6.setPadding(dp(22), dp(12), dp(22), dp(12));
        textViewStyledText6.setOnClickListener(new View.OnClickListener() { // from class: com.zcplay.ext.cinema.CinemaStageActivityDelegate$$ExternalSyntheticLambda26
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                CinemaStageActivityDelegate.buildHeroCard$lambda$57$lambda$56(view);
            }
        });
        TextView textView3 = this.heroSurroundBtn;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("heroSurroundBtn");
            textView3 = null;
        }
        linearLayout4.addView(textView3);
        linearLayout4.addView(textViewStyledText6);
        CinemaSplitScreenHelper.fpConfigureHeroActionsRow(linearLayout4, textView3, textViewStyledText6, z, dp(10));
        linearLayout.addView(linearLayout4);
        linearLayout.addView(fpCraftTopCtrl(this.zh ? "网络频道" : "Channels", new Function0() { // from class: com.zcplay.ext.cinema.CinemaStageActivityDelegate$$ExternalSyntheticLambda27
            public final Object invoke() {
                return CinemaStageActivityDelegate.buildHeroCard$lambda$58(this.f$0);
            }
        }));
        linearLayout.addView(new View(this.activity), new LinearLayout.LayoutParams(-1, 0, 1.0f));
        LinearLayout linearLayout5 = new LinearLayout(this.activity);
        linearLayout5.setOrientation(1);
        CinemaTheme cinemaTheme6 = CinemaTheme.INSTANCE;
        CinemaUiScaler cinemaUiScaler6 = this.ui;
        if (cinemaUiScaler6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ui");
            cinemaUiScaler6 = null;
        }
        linearLayout5.setBackground(cinemaTheme6.recessedBar(cinemaUiScaler6, this.night, 14));
        linearLayout5.setClipToOutline(true);
        linearLayout5.setPadding(dp(18), dp(13), dp(18), dp(12));
        LinearLayout linearLayout6 = new LinearLayout(this.activity);
        linearLayout6.setOrientation(0);
        linearLayout6.setGravity(16);
        LinearLayout linearLayout7 = new LinearLayout(this.activity);
        linearLayout7.setOrientation(1);
        linearLayout7.setLayoutParams(new LinearLayout.LayoutParams(0, -2, 1.05f));
        linearLayout7.addView(styledText$default(this, this.zh ? "无线通道" : "Discovery", 12.0f, CinemaTheme.INSTANCE.faintText(this.night), false, true, 8, null));
        TextView textViewStyledText7 = styledText(this.zh ? "等待 Wi-Fi / 热点" : "Waiting for Wi-Fi or hotspot", 15.0f, CinemaTheme.INSTANCE.primaryText(this.night), true, true);
        textViewStyledText7.setPadding(0, dp(4), 0, 0);
        this.heroMetaChannelVal = textViewStyledText7;
        if (textViewStyledText7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("heroMetaChannelVal");
            textViewStyledText7 = null;
        }
        linearLayout7.addView(textViewStyledText7);
        View view = new View(this.activity);
        view.setBackgroundColor(CinemaTheme.INSTANCE.hairlineColor(this.night));
        LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(RangesKt.coerceAtLeast(dp(1), 1), dp(34));
        layoutParams4.setMarginStart(dp(16));
        layoutParams4.setMarginEnd(dp(16));
        view.setLayoutParams(layoutParams4);
        LinearLayout linearLayout8 = new LinearLayout(this.activity);
        linearLayout8.setOrientation(1);
        linearLayout8.setLayoutParams(new LinearLayout.LayoutParams(0, -2, 1.0f));
        linearLayout8.addView(styledText$default(this, this.zh ? "镜像引擎与连接" : "Mirroring & connection", 12.0f, CinemaTheme.INSTANCE.faintText(this.night), false, true, 8, null));
        TextView textViewStyledText8 = styledText(this.zh ? "等待手机连接" : "Waiting for phone", 15.0f, CinemaTheme.INSTANCE.primaryText(this.night), true, true);
        CinemaUiViewsKt.fpActivateFlipDiag(textViewStyledText8);
        textViewStyledText8.setPadding(0, dp(4), 0, 0);
        this.heroMetaHandshakeVal = textViewStyledText8;
        if (textViewStyledText8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("heroMetaHandshakeVal");
            textView = null;
        } else {
            textView = textViewStyledText8;
        }
        linearLayout8.addView(textView);
        linearLayout6.addView(linearLayout7);
        linearLayout6.addView(view);
        linearLayout6.addView(linearLayout8);
        linearLayout5.addView(linearLayout6, new LinearLayout.LayoutParams(-1, -2));
        View view2 = new View(this.activity);
        view2.setBackgroundColor(CinemaTheme.INSTANCE.hairlineColor(this.night));
        LinearLayout.LayoutParams layoutParams5 = new LinearLayout.LayoutParams(-1, RangesKt.coerceAtLeast(dp(1), 1));
        layoutParams5.topMargin = dp(10);
        layoutParams5.bottomMargin = dp(8);
        view2.setLayoutParams(layoutParams5);
        linearLayout5.addView(view2);
        TextView textViewStyledText$default2 = styledText$default(this, CinemaLanguageKt.fpTheaterFlipReconnectTip(this.zh), 12.5f, CinemaTheme.INSTANCE.fpOpAccentCopper(this.night), false, false, 24, null);
        textViewStyledText$default2.setLineSpacing(dp(2), 1.0f);
        linearLayout5.addView(textViewStyledText$default2, new LinearLayout.LayoutParams(-1, -2));
        linearLayout.addView(linearLayout5, new LinearLayout.LayoutParams(-1, -2));
        return linearLayout;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit buildHeroCard$lambda$44(CinemaStageActivityDelegate cinemaStageActivityDelegate) {
        CinemaNameEditorDialog cinemaNameEditorDialog = CinemaNameEditorDialog.INSTANCE;
        Activity activity = cinemaStageActivityDelegate.activity;
        String deviceName = CinemaSessionController.INSTANCE.getUiState().getDeviceName();
        CinemaUiScaler cinemaUiScaler = cinemaStageActivityDelegate.ui;
        if (cinemaUiScaler == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ui");
            cinemaUiScaler = null;
        }
        cinemaNameEditorDialog.show(activity, deviceName, cinemaUiScaler, new Function1() { // from class: com.zcplay.ext.cinema.CinemaStageActivityDelegate$$ExternalSyntheticLambda11
            public final Object invoke(Object obj) {
                return CinemaStageActivityDelegate.buildHeroCard$lambda$44$lambda$43((String) obj);
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit buildHeroCard$lambda$44$lambda$43(String str) {
        Intrinsics.checkNotNullParameter(str, "newName");
        CinemaSessionController.INSTANCE.fpPatchNodeTag(str);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void buildHeroCard$lambda$55$lambda$54(View view) {
        CinemaSessionController.INSTANCE.fpFlipSpatial();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void buildHeroCard$lambda$57$lambda$56(View view) {
        CinemaSessionController.INSTANCE.fpSyncNet();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit buildHeroCard$lambda$58(CinemaStageActivityDelegate cinemaStageActivityDelegate) {
        cinemaStageActivityDelegate.showNetworkSources();
        return Unit.INSTANCE;
    }

    private final LinearLayout fpComposeQrTile(boolean z) {
        CinemaUiScaler cinemaUiScaler;
        TextView textView;
        LinearLayout linearLayout = new LinearLayout(this.activity);
        linearLayout.setOrientation(1);
        linearLayout.setGravity(1);
        CinemaTheme cinemaTheme = CinemaTheme.INSTANCE;
        CinemaUiScaler cinemaUiScaler2 = this.ui;
        if (cinemaUiScaler2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ui");
            cinemaUiScaler = null;
        } else {
            cinemaUiScaler = cinemaUiScaler2;
        }
        linearLayout.setBackground(CinemaTheme.glassCard$default(cinemaTheme, cinemaUiScaler, this.night, 25, false, 8, (Object) null));
        linearLayout.setClipToOutline(true);
        linearLayout.setPadding(dp(22), dp(22), dp(22), dp(20));
        LinearLayout linearLayout2 = new LinearLayout(this.activity);
        linearLayout2.setOrientation(0);
        linearLayout2.setGravity(16);
        linearLayout2.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
        TextView textViewStyledText = styledText(this.zh ? "扫码直投" : "Scan to cast", 18.0f, CinemaTheme.INSTANCE.primaryText(this.night), true, true);
        textViewStyledText.setLayoutParams(new LinearLayout.LayoutParams(0, -2, 1.0f));
        linearLayout2.addView(textViewStyledText);
        TextView textViewStyledText2 = styledText(this.zh ? "免装 App" : "No app needed", 11.5f, CinemaTheme.INSTANCE.pillStyle(this.night, CinemaTheme.PillTone.GOOD).getText(), true, true);
        CinemaTheme cinemaTheme2 = CinemaTheme.INSTANCE;
        CinemaUiScaler cinemaUiScaler3 = this.ui;
        if (cinemaUiScaler3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ui");
            cinemaUiScaler3 = null;
        }
        textViewStyledText2.setBackground(cinemaTheme2.pillDrawable(cinemaUiScaler3, this.night, CinemaTheme.PillTone.GOOD, 8));
        textViewStyledText2.setPadding(dp(9), dp(4), dp(9), dp(4));
        linearLayout2.addView(textViewStyledText2);
        linearLayout.addView(linearLayout2);
        FrameLayout frameLayout = new FrameLayout(this.activity);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, z ? 0 : -2, z ? 1.0f : 0.0f);
        layoutParams.topMargin = dp(12);
        layoutParams.bottomMargin = dp(12);
        frameLayout.setLayoutParams(layoutParams);
        int iDp = dp(z ? 196 : 210);
        FrameLayout frameLayout2 = new FrameLayout(this.activity);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(-1);
        CinemaUiScaler cinemaUiScaler4 = this.ui;
        if (cinemaUiScaler4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ui");
            cinemaUiScaler4 = null;
        }
        gradientDrawable.setCornerRadius(cinemaUiScaler4.dpF(16.0f));
        frameLayout2.setBackground(gradientDrawable);
        frameLayout2.setPadding(dp(10), dp(10), dp(10), dp(10));
        CinemaQrView cinemaQrView = new CinemaQrView(this.activity, this.zh);
        this.qrImageView = cinemaQrView;
        frameLayout2.addView(cinemaQrView, new FrameLayout.LayoutParams(iDp, iDp, 17));
        frameLayout.addView(frameLayout2, new FrameLayout.LayoutParams(-2, -2, 17));
        linearLayout.addView(frameLayout);
        TextView textViewStyledText3 = styledText(this.zh ? "连接 Wi-Fi 后自动生成" : "Connect to Wi-Fi for a QR code", 12.5f, CinemaTheme.INSTANCE.primaryText(this.night), true, true);
        textViewStyledText3.setGravity(17);
        CinemaTheme cinemaTheme3 = CinemaTheme.INSTANCE;
        CinemaUiScaler cinemaUiScaler5 = this.ui;
        if (cinemaUiScaler5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ui");
            cinemaUiScaler5 = null;
        }
        textViewStyledText3.setBackground(cinemaTheme3.recessedBar(cinemaUiScaler5, this.night, 10));
        textViewStyledText3.setPadding(dp(12), dp(7), dp(12), dp(7));
        this.qrUrlPillText = textViewStyledText3;
        if (textViewStyledText3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("qrUrlPillText");
            textView = null;
        } else {
            textView = textViewStyledText3;
        }
        linearLayout.addView(textView, new LinearLayout.LayoutParams(-1, -2));
        TextView textViewStyledText$default = styledText$default(this, this.zh ? "微信或相机扫码，直传手机本地视频与照片" : "Scan with your camera or WeChat to send photos and videos", 12.5f, CinemaTheme.INSTANCE.faintText(this.night), false, true, 8, null);
        textViewStyledText$default.setGravity(17);
        textViewStyledText$default.setPadding(0, dp(8), 0, 0);
        linearLayout.addView(textViewStyledText$default, new LinearLayout.LayoutParams(-1, -2));
        return linearLayout;
    }

    private final LinearLayout fpComposeMethodsGroup(boolean z) {
        LinearLayout.LayoutParams layoutParams;
        LinearLayout.LayoutParams layoutParams2;
        LinearLayout linearLayout = new LinearLayout(this.activity);
        int i = 1;
        linearLayout.setOrientation(1);
        LinearLayout linearLayout2 = new LinearLayout(this.activity);
        linearLayout2.setOrientation(0);
        linearLayout2.setGravity(16);
        linearLayout2.setPadding(dp(4), 0, dp(4), dp(10));
        View view = new View(this.activity);
        CinemaTheme cinemaTheme = CinemaTheme.INSTANCE;
        CinemaUiScaler cinemaUiScaler = this.ui;
        CinemaUiScaler cinemaUiScaler2 = null;
        if (cinemaUiScaler == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ui");
            cinemaUiScaler = null;
        }
        view.setBackground(cinemaTheme.sectionAccentBar(cinemaUiScaler, this.night));
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(dp(3), dp(15));
        layoutParams3.setMarginEnd(dp(9));
        view.setLayoutParams(layoutParams3);
        linearLayout2.addView(view);
        linearLayout2.addView(styledText$default(this, this.zh ? "支持投屏方式" : "Ways to cast", 17.0f, CinemaTheme.INSTANCE.fpGroupHeadingCopy(this.night), true, false, 16, null));
        linearLayout.addView(linearLayout2);
        LinearLayout linearLayout3 = new LinearLayout(this.activity);
        linearLayout3.setOrientation(!z ? 1 : 0);
        CinemaTheme cinemaTheme2 = CinemaTheme.INSTANCE;
        CinemaUiScaler cinemaUiScaler3 = this.ui;
        if (cinemaUiScaler3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ui");
        } else {
            cinemaUiScaler2 = cinemaUiScaler3;
        }
        linearLayout3.setBackground(cinemaTheme2.glassCard(cinemaUiScaler2, this.night, 22, true));
        linearLayout3.setClipToOutline(true);
        Triple[] tripleArr = new Triple[3];
        boolean z2 = this.zh;
        tripleArr[0] = new Triple("01", z2 ? "iPhone 屏幕镜像" : "iPhone Screen Mirroring", z2 ? "同 Wi-Fi / 热点下打开控制中心点「屏幕镜像」，选本机名称实时同步画面与声音" : "Join the same Wi-Fi or hotspot. In Control Center, tap Screen Mirroring and select this device.");
        boolean z3 = this.zh;
        tripleArr[1] = new Triple("02", z3 ? "视频 App TV 投屏" : "Cast from a video app", z3 ? "腾讯 / B站 / 爱奇艺 / 优酷点击「TV 投屏」选本机，畅享大屏与独立影院音效" : "Tap the cast icon in a supported video app and select this device.");
        boolean z4 = this.zh;
        tripleArr[2] = new Triple("03", z4 ? "局域网扫码直投" : "Scan to cast over Wi-Fi", z4 ? "手机扫码直接发送本地相册视频、照片或 m3u8 直播流，免装 App 局域网直传" : "Scan the QR code to send photos, videos or M3U8 live streams. No app needed.");
        int i2 = 0;
        for (Object obj : CollectionsKt.listOf(tripleArr)) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            Triple triple = (Triple) obj;
            String str = (String) triple.component1();
            String str2 = (String) triple.component2();
            String str3 = (String) triple.component3();
            if (i2 > 0) {
                View view2 = new View(this.activity);
                view2.setBackgroundColor(CinemaTheme.INSTANCE.hairlineColor(this.night));
                if (z) {
                    LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(RangesKt.coerceAtLeast(dp(i), i), -1);
                    layoutParams4.topMargin = dp(16);
                    layoutParams4.bottomMargin = dp(16);
                    layoutParams2 = layoutParams4;
                } else {
                    LinearLayout.LayoutParams layoutParams5 = new LinearLayout.LayoutParams(-1, RangesKt.coerceAtLeast(dp(i), i));
                    layoutParams5.setMarginStart(dp(18));
                    layoutParams5.setMarginEnd(dp(18));
                    layoutParams2 = layoutParams5;
                }
                view2.setLayoutParams(layoutParams2);
                linearLayout3.addView(view2);
            }
            LinearLayout linearLayoutFpComposeMethodCell = fpComposeMethodCell(i2, str, str2, str3);
            if (z) {
                layoutParams = new LinearLayout.LayoutParams(0, -2, 1.0f);
            } else {
                layoutParams = new LinearLayout.LayoutParams(-1, -2);
            }
            linearLayout3.addView(linearLayoutFpComposeMethodCell, layoutParams);
            i2 = i3;
            i = 1;
        }
        linearLayout.addView(linearLayout3, new LinearLayout.LayoutParams(-1, -2));
        return linearLayout;
    }

    private final LinearLayout fpComposeMethodCell(int i, String str, String str2, String str3) {
        CinemaTheme.BadgeStyle badgeStyleFpStepPillStyle = CinemaTheme.INSTANCE.fpStepPillStyle(this.night, i);
        LinearLayout linearLayout = new LinearLayout(this.activity);
        linearLayout.setOrientation(1);
        linearLayout.setPadding(dp(20), dp(16), dp(20), dp(16));
        LinearLayout linearLayout2 = new LinearLayout(this.activity);
        linearLayout2.setOrientation(0);
        linearLayout2.setGravity(16);
        TextView textViewStyledText$default = styledText$default(this, str, 13.0f, badgeStyleFpStepPillStyle.getText(), true, false, 16, null);
        textViewStyledText$default.setGravity(17);
        CinemaTheme cinemaTheme = CinemaTheme.INSTANCE;
        CinemaUiScaler cinemaUiScaler = this.ui;
        if (cinemaUiScaler == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ui");
            cinemaUiScaler = null;
        }
        textViewStyledText$default.setBackground(cinemaTheme.fpStepPillDrawable(cinemaUiScaler, this.night, i));
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(dp(34), dp(34));
        layoutParams.setMarginEnd(dp(11));
        textViewStyledText$default.setLayoutParams(layoutParams);
        linearLayout2.addView(textViewStyledText$default);
        linearLayout2.addView(styledText(str2, 16.5f, CinemaTheme.INSTANCE.primaryText(this.night), true, true));
        linearLayout.addView(linearLayout2);
        TextView textViewStyledText$default2 = styledText$default(this, str3, 13.5f, CinemaTheme.INSTANCE.secondaryText(this.night), false, false, 24, null);
        textViewStyledText$default2.setLineSpacing(dp(3), 1.0f);
        textViewStyledText$default2.setPadding(0, dp(9), 0, 0);
        linearLayout.addView(textViewStyledText$default2);
        return linearLayout;
    }

    private final LinearLayout fpComposeTopHudStrip() {
        TextView textView;
        LinearLayout linearLayout = new LinearLayout(this.activity);
        linearLayout.setOrientation(0);
        linearLayout.setGravity(16);
        CinemaTheme cinemaTheme = CinemaTheme.INSTANCE;
        CinemaUiScaler cinemaUiScaler = this.ui;
        if (cinemaUiScaler == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ui");
            cinemaUiScaler = null;
        }
        linearLayout.setBackground(cinemaTheme.hudGlassBar(cinemaUiScaler, 18));
        linearLayout.setPadding(dp(18), dp(12), dp(18), dp(12));
        linearLayout.setVisibility(8);
        TextView textViewMakeHudButton$default = makeHudButton$default(this, this.zh ? "退出" : "Exit", false, false, new Function0() { // from class: com.zcplay.ext.cinema.CinemaStageActivityDelegate$$ExternalSyntheticLambda15
            public final Object invoke() {
                return CinemaStageActivityDelegate.buildTopHudBar$lambda$95(this.f$0);
            }
        }, 4, null);
        TextView textViewStyledText = styledText("AirPlay", 12.5f, CinemaTheme.INSTANCE.pillStyle(true, CinemaTheme.PillTone.GOOD).getText(), true, true);
        CinemaTheme cinemaTheme2 = CinemaTheme.INSTANCE;
        CinemaUiScaler cinemaUiScaler2 = this.ui;
        if (cinemaUiScaler2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ui");
            cinemaUiScaler2 = null;
        }
        textViewStyledText.setBackground(cinemaTheme2.pillDrawable(cinemaUiScaler2, true, CinemaTheme.PillTone.GOOD, 8));
        textViewStyledText.setPadding(dp(10), dp(5), dp(10), dp(5));
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        layoutParams.setMarginStart(dp(12));
        layoutParams.setMarginEnd(dp(12));
        textViewStyledText.setLayoutParams(layoutParams);
        this.hudModeBadge = textViewStyledText;
        LinearLayout linearLayout2 = new LinearLayout(this.activity);
        linearLayout2.setOrientation(1);
        linearLayout2.setLayoutParams(new LinearLayout.LayoutParams(0, -2, 1.0f));
        this.hudTitleText = styledText(this.zh ? "无线影院" : "Cinema", 16.5f, -1117191, true, true);
        TextView textViewStyledText$default = styledText$default(this, "", 12.5f, -6049859, false, true, 8, null);
        textViewStyledText$default.setPadding(0, dp(3), 0, 0);
        this.hudSubText = textViewStyledText$default;
        TextView textView2 = this.hudTitleText;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("hudTitleText");
            textView2 = null;
        }
        linearLayout2.addView(textView2);
        TextView textView3 = this.hudSubText;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("hudSubText");
            textView3 = null;
        }
        linearLayout2.addView(textView3);
        TextView textViewFpCraftHudCtrl = fpCraftHudCtrl(this.zh ? "恢复声音" : "Unmute", false, true, new Function0() { // from class: com.zcplay.ext.cinema.CinemaStageActivityDelegate$$ExternalSyntheticLambda16
            public final Object invoke() {
                return CinemaStageActivityDelegate.buildTopHudBar$lambda$100(this.f$0);
            }
        });
        textViewFpCraftHudCtrl.setVisibility(8);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams2.setMarginEnd(dp(10));
        textViewFpCraftHudCtrl.setLayoutParams(layoutParams2);
        this.hudRestoreAudioBtn = textViewFpCraftHudCtrl;
        TextView textViewMakeHudButton$default2 = makeHudButton$default(this, this.zh ? "横竖屏" : "Rotate", false, false, new Function0() { // from class: com.zcplay.ext.cinema.CinemaStageActivityDelegate$$ExternalSyntheticLambda17
            public final Object invoke() {
                return CinemaStageActivityDelegate.buildTopHudBar$lambda$103(this.f$0);
            }
        }, 4, null);
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams3.setMarginEnd(dp(10));
        textViewMakeHudButton$default2.setLayoutParams(layoutParams3);
        this.hudRotateBtn = textViewMakeHudButton$default2;
        TextView textViewMakeHudButton$default3 = makeHudButton$default(this, this.zh ? "铺满" : "Fill", false, false, new Function0() { // from class: com.zcplay.ext.cinema.CinemaStageActivityDelegate$$ExternalSyntheticLambda18
            public final Object invoke() {
                return CinemaStageActivityDelegate.buildTopHudBar$lambda$106(this.f$0);
            }
        }, 4, null);
        LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams4.setMarginEnd(dp(10));
        textViewMakeHudButton$default3.setLayoutParams(layoutParams4);
        this.hudScaleBtn = textViewMakeHudButton$default3;
        TextView textViewMakeHudButton$default4 = makeHudButton$default(this, this.zh ? "影院音效" : "Audio", false, false, new Function0() { // from class: com.zcplay.ext.cinema.CinemaStageActivityDelegate$$ExternalSyntheticLambda19
            public final Object invoke() {
                return CinemaStageActivityDelegate.buildTopHudBar$lambda$109(this.f$0);
            }
        }, 4, null);
        LinearLayout.LayoutParams layoutParams5 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams5.setMarginEnd(dp(10));
        textViewMakeHudButton$default4.setLayoutParams(layoutParams5);
        this.hudSurroundBtn = textViewMakeHudButton$default4;
        this.hudDisplayBtn = makeHudButton$default(this, this.zh ? "切屏" : "Display", false, false, new Function0() { // from class: com.zcplay.ext.cinema.CinemaStageActivityDelegate$$ExternalSyntheticLambda20
            public final Object invoke() {
                return CinemaStageActivityDelegate.buildTopHudBar$lambda$112(this.f$0);
            }
        }, 4, null);
        linearLayout.addView(textViewMakeHudButton$default);
        TextView textView4 = this.hudModeBadge;
        if (textView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("hudModeBadge");
            textView4 = null;
        }
        linearLayout.addView(textView4);
        linearLayout.addView(linearLayout2);
        TextView textView5 = this.hudRestoreAudioBtn;
        if (textView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("hudRestoreAudioBtn");
            textView5 = null;
        }
        linearLayout.addView(textView5);
        TextView textView6 = this.hudRotateBtn;
        if (textView6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("hudRotateBtn");
            textView6 = null;
        }
        linearLayout.addView(textView6);
        TextView textView7 = this.hudScaleBtn;
        if (textView7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("hudScaleBtn");
            textView7 = null;
        }
        linearLayout.addView(textView7);
        TextView textView8 = this.hudSurroundBtn;
        if (textView8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("hudSurroundBtn");
            textView8 = null;
        }
        linearLayout.addView(textView8);
        TextView textView9 = this.hudDisplayBtn;
        if (textView9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("hudDisplayBtn");
            textView = null;
        } else {
            textView = textView9;
        }
        linearLayout.addView(textView);
        linearLayout.setBackground(null);
        linearLayout.setPadding(0, 0, 0, 0);
        linearLayout.setVisibility(View.VISIBLE);
        CinemaTheme cinemaThemeWrap = CinemaTheme.INSTANCE;
        CinemaUiScaler cinemaUiScalerWrap = this.ui;
        if (cinemaUiScalerWrap == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ui");
            cinemaUiScalerWrap = null;
        }
        return CinemaSplitScreenHelper.fpWrapTopHudBar(
                this.activity,
                linearLayout,
                cinemaThemeWrap.hudGlassBar(cinemaUiScalerWrap, 18),
                dp(18),
                dp(12));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit buildTopHudBar$lambda$95(CinemaStageActivityDelegate cinemaStageActivityDelegate) {
        cinemaStageActivityDelegate.activity.finish();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit buildTopHudBar$lambda$100(CinemaStageActivityDelegate cinemaStageActivityDelegate) {
        CinemaSessionController.INSTANCE.fpReclaimSoundSel();
        cinemaStageActivityDelegate.scheduleHudHide();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit buildTopHudBar$lambda$103(CinemaStageActivityDelegate cinemaStageActivityDelegate) {
        CinemaSessionController.INSTANCE.fpCycleVisualRotation();
        cinemaStageActivityDelegate.scheduleHudHide();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit buildTopHudBar$lambda$106(CinemaStageActivityDelegate cinemaStageActivityDelegate) {
        CinemaSessionController.INSTANCE.fpFlipVisualScaleProfile();
        cinemaStageActivityDelegate.scheduleHudHide();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit buildTopHudBar$lambda$109(CinemaStageActivityDelegate cinemaStageActivityDelegate) {
        CinemaSessionController.INSTANCE.fpFlipSpatial();
        cinemaStageActivityDelegate.scheduleHudHide();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit buildTopHudBar$lambda$112(CinemaStageActivityDelegate cinemaStageActivityDelegate) {
        cinemaStageActivityDelegate.fpPresentPlaybackPanelPicker();
        return Unit.INSTANCE;
    }

    private final LinearLayout fpComposeBottomHudStrip() {
        LinearLayout linearLayout = new LinearLayout(this.activity);
        linearLayout.setOrientation(1);
        CinemaTheme cinemaTheme = CinemaTheme.INSTANCE;
        CinemaUiScaler cinemaUiScaler = this.ui;
        if (cinemaUiScaler == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ui");
            cinemaUiScaler = null;
        }
        linearLayout.setBackground(cinemaTheme.hudGlassBar(cinemaUiScaler, 18));
        linearLayout.setPadding(dp(18), dp(12), dp(18), dp(12));
        linearLayout.setVisibility(8);
        LinearLayout linearLayout2 = new LinearLayout(this.activity);
        linearLayout2.setOrientation(0);
        linearLayout2.setGravity(16);
        final SeekBar seekBar = new SeekBar(this.activity);
        seekBar.setMax(1000);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(0, -2, 1.0f);
        layoutParams.setMarginEnd(dp(14));
        seekBar.setLayoutParams(layoutParams);
        seekBar.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() { // from class: com.zcplay.ext.cinema.CinemaStageActivityDelegate$buildBottomHudBar$1$2
            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onProgressChanged(SeekBar seekBar2, int progress, boolean fromUser) {
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onStartTrackingTouch(SeekBar seekBar2) {
                this.this$0.seekingByUser = true;
                seekBar.getHandler().removeCallbacks(this.this$0.hideHudRunnable);
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onStopTrackingTouch(SeekBar seekBar2) {
                this.this$0.seekingByUser = false;
                long durationMs = CinemaSessionController.INSTANCE.getUiState().getDurationMs();
                if (durationMs > 0 && seekBar2 != null) {
                    CinemaSessionController.INSTANCE.fpJumpToMs((durationMs * ((long) seekBar2.getProgress())) / 1000);
                }
                this.this$0.scheduleHudHide();
            }
        });
        this.hudSeekBar = seekBar;
        this.hudTimeText = styledText("00:00 / 00:00", 13.5f, -3155741, true, true);
        SeekBar seekBar2 = this.hudSeekBar;
        if (seekBar2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("hudSeekBar");
            seekBar2 = null;
        }
        linearLayout2.addView(seekBar2);
        TextView textView = this.hudTimeText;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("hudTimeText");
            textView = null;
        }
        linearLayout2.addView(textView);
        LinearLayout linearLayout3 = new LinearLayout(this.activity);
        linearLayout3.setOrientation(0);
        linearLayout3.setGravity(17);
        linearLayout3.setPadding(0, dp(10), 0, 0);
        TextView textViewMakeHudButton$default = makeHudButton$default(this, this.zh ? "快退 15s" : "−15s", false, false, new Function0() { // from class: com.zcplay.ext.cinema.CinemaStageActivityDelegate$$ExternalSyntheticLambda1
            public final Object invoke() {
                return CinemaStageActivityDelegate.buildBottomHudBar$lambda$118(this.f$0);
            }
        }, 4, null);
        this.hudPlayPauseBtn = fpCraftHudCtrl(this.zh ? "暂停" : "Pause", false, true, new Function0() { // from class: com.zcplay.ext.cinema.CinemaStageActivityDelegate$$ExternalSyntheticLambda2
            public final Object invoke() {
                return CinemaStageActivityDelegate.buildBottomHudBar$lambda$119(this.f$0);
            }
        });
        TextView textViewMakeHudButton$default2 = makeHudButton$default(this, this.zh ? "快进 15s" : "+15s", false, false, new Function0() { // from class: com.zcplay.ext.cinema.CinemaStageActivityDelegate$$ExternalSyntheticLambda3
            public final Object invoke() {
                return CinemaStageActivityDelegate.buildBottomHudBar$lambda$120(this.f$0);
            }
        }, 4, null);
        final TextView textViewMakeHudButton$default3 = makeHudButton$default(this, CinemaPlaybackSpeed.INSTANCE.fpShapeCaption(1.0f), false, false, new Function0() { // from class: com.zcplay.ext.cinema.CinemaStageActivityDelegate$$ExternalSyntheticLambda4
            public final Object invoke() {
                return CinemaStageActivityDelegate.buildBottomHudBar$lambda$121(this.f$0);
            }
        }, 4, null);
        textViewMakeHudButton$default3.setVisibility(8);
        textViewMakeHudButton$default3.setOnLongClickListener(new View.OnLongClickListener() { // from class: com.zcplay.ext.cinema.CinemaStageActivityDelegate$$ExternalSyntheticLambda5
            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View view) {
                return CinemaStageActivityDelegate.buildBottomHudBar$lambda$124$lambda$123(textViewMakeHudButton$default3, this, view);
            }
        });
        this.hudSpeedBtn = textViewMakeHudButton$default3;
        TextView textViewMakeHudButton$default4 = makeHudButton$default(this, this.zh ? "停止投屏" : "Stop casting", true, false, new Function0() { // from class: com.zcplay.ext.cinema.CinemaStageActivityDelegate$$ExternalSyntheticLambda6
            public final Object invoke() {
                return CinemaStageActivityDelegate.buildBottomHudBar$lambda$125();
            }
        }, 4, null);
        TextView textView2 = this.hudPlayPauseBtn;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("hudPlayPauseBtn");
            textView2 = null;
        }
        TextView textView3 = this.hudSpeedBtn;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("hudSpeedBtn");
            textView3 = null;
        }
        for (TextView textView4 : CollectionsKt.listOf(new TextView[]{textViewMakeHudButton$default, textView2, textViewMakeHudButton$default2, textView3, textViewMakeHudButton$default4})) {
            LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
            layoutParams2.setMarginStart(dp(8));
            layoutParams2.setMarginEnd(dp(8));
            textView4.setLayoutParams(layoutParams2);
            linearLayout3.addView(textView4);
        }
        TextView textViewMakeHudButton$default5 = makeHudButton$default(this, this.zh ? "网络频道" : "Channels", false, false, new Function0() { // from class: com.zcplay.ext.cinema.CinemaStageActivityDelegate$$ExternalSyntheticLambda7
            public final Object invoke() {
                return CinemaStageActivityDelegate.buildBottomHudBar$lambda$127(this.f$0);
            }
        }, 4, null);
        HorizontalScrollView horizontalScrollView = new HorizontalScrollView(this.activity);
        horizontalScrollView.setHorizontalScrollBarEnabled(false);
        horizontalScrollView.setFillViewport(true);
        horizontalScrollView.addView(linearLayout3);
        linearLayout3.addView(textViewMakeHudButton$default5);
        linearLayout.addView(linearLayout2);
        linearLayout.addView(horizontalScrollView);
        return linearLayout;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit buildBottomHudBar$lambda$118(CinemaStageActivityDelegate cinemaStageActivityDelegate) {
        CinemaSessionController.INSTANCE.fpJumpByDeltaMs(-15000L);
        cinemaStageActivityDelegate.scheduleHudHide();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit buildBottomHudBar$lambda$119(CinemaStageActivityDelegate cinemaStageActivityDelegate) {
        CinemaSessionController.INSTANCE.fpFlipStreamHold();
        cinemaStageActivityDelegate.scheduleHudHide();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit buildBottomHudBar$lambda$120(CinemaStageActivityDelegate cinemaStageActivityDelegate) {
        CinemaSessionController.INSTANCE.fpJumpByDeltaMs(15000L);
        cinemaStageActivityDelegate.scheduleHudHide();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit buildBottomHudBar$lambda$121(CinemaStageActivityDelegate cinemaStageActivityDelegate) {
        CinemaSessionController.INSTANCE.fpCyclePlaybackVel();
        cinemaStageActivityDelegate.scheduleHudHide();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean buildBottomHudBar$lambda$124$lambda$123(TextView textView, CinemaStageActivityDelegate cinemaStageActivityDelegate, View view) {
        try {
            Result.Companion companion = Result.Companion;
            Result.constructor-impl(Boolean.valueOf(textView.performHapticFeedback(0)));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            Result.constructor-impl(ResultKt.createFailure(th));
        }
        cinemaStageActivityDelegate.fpPresentPlaybackVelPicker();
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit buildBottomHudBar$lambda$125() {
        CinemaSessionController.INSTANCE.fpHaltEveryPlayback();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit buildBottomHudBar$lambda$127(CinemaStageActivityDelegate cinemaStageActivityDelegate) {
        cinemaStageActivityDelegate.showNetworkSources();
        return Unit.INSTANCE;
    }

    private final TextView fpCraftTopCtrl(String str, final Function0<Unit> function0) {
        TextView textViewStyledText = styledText(str, 14.5f, CinemaTheme.INSTANCE.primaryText(this.night), true, true);
        textViewStyledText.setGravity(17);
        textViewStyledText.setMinHeight(dp(46));
        textViewStyledText.setMinWidth(dp(96));
        textViewStyledText.setPadding(dp(18), dp(10), dp(18), dp(10));
        CinemaTheme cinemaTheme = CinemaTheme.INSTANCE;
        CinemaUiScaler cinemaUiScaler = this.ui;
        if (cinemaUiScaler == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ui");
            cinemaUiScaler = null;
        }
        textViewStyledText.setBackground(cinemaTheme.secondaryGlassButton(cinemaUiScaler, this.night, 14));
        textViewStyledText.setOnClickListener(new View.OnClickListener() { // from class: com.zcplay.ext.cinema.CinemaStageActivityDelegate$$ExternalSyntheticLambda21
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                function0.invoke();
            }
        });
        return textViewStyledText;
    }

    static /* synthetic */ TextView makeHudButton$default(CinemaStageActivityDelegate cinemaStageActivityDelegate, String str, boolean z, boolean z2, Function0 function0, int i, Object obj) {
        if ((i & 4) != 0) {
            z2 = false;
        }
        return cinemaStageActivityDelegate.fpCraftHudCtrl(str, z, z2, function0);
    }

    private final TextView fpCraftHudCtrl(String str, boolean z, boolean z2, final Function0<Unit> function0) {
        GradientDrawable gradientDrawableSecondaryGlassButton;
        TextView textViewStyledText = styledText(str, 14.5f, z2 ? CinemaTheme.INSTANCE.fpFetchMainCtaCopyTint() : -1117191, true, true);
        textViewStyledText.setGravity(17);
        textViewStyledText.setMinHeight(dp(46));
        textViewStyledText.setMinWidth(dp(92));
        textViewStyledText.setPadding(dp(18), dp(10), dp(18), dp(10));
        CinemaUiScaler cinemaUiScaler = null;
        if (z) {
            CinemaTheme cinemaTheme = CinemaTheme.INSTANCE;
            CinemaUiScaler cinemaUiScaler2 = this.ui;
            if (cinemaUiScaler2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("ui");
            } else {
                cinemaUiScaler = cinemaUiScaler2;
            }
            gradientDrawableSecondaryGlassButton = cinemaTheme.dangerGlassButton(cinemaUiScaler, 14);
        } else if (z2) {
            CinemaTheme cinemaTheme2 = CinemaTheme.INSTANCE;
            CinemaUiScaler cinemaUiScaler3 = this.ui;
            if (cinemaUiScaler3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("ui");
            } else {
                cinemaUiScaler = cinemaUiScaler3;
            }
            gradientDrawableSecondaryGlassButton = cinemaTheme2.primaryCopperButton(cinemaUiScaler, 14);
        } else {
            CinemaTheme cinemaTheme3 = CinemaTheme.INSTANCE;
            CinemaUiScaler cinemaUiScaler4 = this.ui;
            if (cinemaUiScaler4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("ui");
            } else {
                cinemaUiScaler = cinemaUiScaler4;
            }
            gradientDrawableSecondaryGlassButton = cinemaTheme3.secondaryGlassButton(cinemaUiScaler, true, 14);
        }
        textViewStyledText.setBackground(gradientDrawableSecondaryGlassButton);
        textViewStyledText.setOnClickListener(new View.OnClickListener() { // from class: com.zcplay.ext.cinema.CinemaStageActivityDelegate$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                function0.invoke();
            }
        });
        return textViewStyledText;
    }

    private final void showNetworkSources() {
        this.sourcesOpened = true;
        CinemaSourcesDialog.show$default(getSources(), false, 1, null);
    }

    private final void fpPresentPlaybackPanelPicker() {
        CinemaPanel cinemaPanel = this.displayPicker;
        if (cinemaPanel == null || !cinemaPanel.isShowing()) {
            this.handler.removeCallbacks(this.hideHudRunnable);
            CinemaPanel cinemaPanelShowCinemaDisplayPicker$default = CinemaPanelKt.showCinemaDisplayPicker$default(this.activity, this.night, false, new CinemaStageActivityDelegate$showPlaybackDisplayPicker$1(this), 4, null);
            this.displayPicker = cinemaPanelShowCinemaDisplayPicker$default;
            if (cinemaPanelShowCinemaDisplayPicker$default == null) {
                scheduleHudHide();
            }
        }
    }

    private final void fpPresentPlaybackVelPicker() {
        CinemaPanel cinemaPanel = this.speedPicker;
        if (cinemaPanel == null || !cinemaPanel.isShowing()) {
            this.handler.removeCallbacks(this.hideHudRunnable);
            CinemaPanel cinemaPanelFpPresentTheaterVelPicker = CinemaPanelKt.fpPresentTheaterVelPicker(this.activity, this.night, new CinemaStageActivityDelegate$showPlaybackSpeedPicker$1(this));
            this.speedPicker = cinemaPanelFpPresentTheaterVelPicker;
            if (cinemaPanelFpPresentTheaterVelPicker == null) {
                scheduleHudHide();
            }
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final void fpCommitTopStatePill(CinemaTheme.PillTone pillTone, String str) throws NoWhenBranchMatchedException {
        CinemaTheme.PillStyle pillStyle = CinemaTheme.INSTANCE.pillStyle(this.night, pillTone);
        LinearLayout linearLayout = this.headerStatusPill;
        TextView textView = null;
        if (linearLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("headerStatusPill");
            linearLayout = null;
        }
        CinemaTheme cinemaTheme = CinemaTheme.INSTANCE;
        CinemaUiScaler cinemaUiScaler = this.ui;
        if (cinemaUiScaler == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ui");
            cinemaUiScaler = null;
        }
        linearLayout.setBackground(cinemaTheme.pillDrawable(cinemaUiScaler, this.night, pillTone, 9));
        View view = this.headerStatusDot;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("headerStatusDot");
            view = null;
        }
        view.setBackground(CinemaTheme.INSTANCE.dotDrawable(pillStyle.getText()));
        TextView textView2 = this.headerStatusText;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("headerStatusText");
            textView2 = null;
        }
        textView2.setTextColor(pillStyle.getText());
        TextView textView3 = this.headerStatusText;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("headerStatusText");
        } else {
            textView = textView3;
        }
        textView.setText(str);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:246:0x03c5  */
    /* JADX WARN: Code duplicated, block: B:249:0x03cf  */
    /* JADX WARN: Code duplicated, block: B:252:0x03e0  */
    private final void renderState(CinemaUiState state) throws NoWhenBranchMatchedException {
        Object obj;
        int iFpFetchVisualRotationDegrees;
        StringBuilder sb;
        String string;
        GradientDrawable gradientDrawableSecondaryGlassButton;
        String str;
        TextView textView;
        CinemaUiScaler cinemaUiScaler;
        TextView textView2;
        String string2;
        StringBuilder sb2;
        String str2;
        String str3;
        LinearLayout linearLayout;
        String str4;
        GradientDrawable gradientDrawableSecondaryGlassButton2;
        Object obj2;
        String string3;
        CinemaQrView cinemaQrView;
        String string4;
        StringBuilder sb3;
        String str5;
        boolean z;
        try {
            Result.Companion companion = Result.Companion;
            CinemaStageActivityDelegate cinemaStageActivityDelegate = this;
            List<CinemaDisplayChoice> listFpCatalogDisplays = CinemaSessionController.INSTANCE.fpCatalogDisplays(this.activity);
            if (!(listFpCatalogDisplays instanceof Collection) || !listFpCatalogDisplays.isEmpty()) {
                Iterator<T> it = listFpCatalogDisplays.iterator();
                while (true) {
                    if (it.hasNext()) {
                        if (((CinemaDisplayChoice) it.next()).getDisplayId() > 0) {
                            z = true;
                            break;
                        }
                    } else {
                        z = false;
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
        boolean z2 = state.fpFetchSubPresentationPanelUid() > 0;
        boolean zFpCanMountStageSurface = CinemaSessionController.INSTANCE.fpCanMountStageSurface(fpLocateActivePanelUid());
        if (!this.lastCanAttachStage && zFpCanMountStageSurface) {
            AspectRatioTextureView aspectRatioTextureView = this.textureView;
            if (aspectRatioTextureView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("textureView");
                aspectRatioTextureView = null;
            }
            if (aspectRatioTextureView.isAvailable()) {
                AspectRatioTextureView aspectRatioTextureView2 = this.textureView;
                if (aspectRatioTextureView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("textureView");
                    aspectRatioTextureView2 = null;
                }
                if (aspectRatioTextureView2.getSurfaceTexture() != null) {
                    Surface surface = this.activeSurface;
                    if (surface == null || surface == null || !surface.isValid()) {
                        Surface surface2 = this.activeSurface;
                        if (surface2 != null) {
                            surface2.release();
                            Unit unit = Unit.INSTANCE;
                        }
                        AspectRatioTextureView aspectRatioTextureView3 = this.textureView;
                        if (aspectRatioTextureView3 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("textureView");
                            aspectRatioTextureView3 = null;
                        }
                        SurfaceTexture surfaceTexture = aspectRatioTextureView3.getSurfaceTexture();
                        Intrinsics.checkNotNull(surfaceTexture);
                        this.activeSurface = new Surface(surfaceTexture);
                    }
                    CinemaSessionController cinemaSessionController = CinemaSessionController.INSTANCE;
                    AspectRatioTextureView aspectRatioTextureView4 = this.textureView;
                    if (aspectRatioTextureView4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("textureView");
                        aspectRatioTextureView4 = null;
                    }
                    CinemaSessionController.attachTextureView$default(cinemaSessionController, aspectRatioTextureView4, false, 2, null);
                    CinemaSessionController.attachSurface$default(CinemaSessionController.INSTANCE, this.activeSurface, false, 2, null);
                }
            }
        }
        this.lastCanAttachStage = zFpCanMountStageSurface;
        if (!Intrinsics.areEqual(state.fpFetchPanelFault(), this.lastDisplayError)) {
            String strFpFetchPanelFault = state.fpFetchPanelFault();
            this.lastDisplayError = strFpFetchPanelFault;
            if (strFpFetchPanelFault.length() > 0) {
                Toast.makeText(this.activity, this.lastDisplayError, 1).show();
            }
        }
        TextView textView3 = this.headerDisplayBtn;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("headerDisplayBtn");
            textView3 = null;
        }
        textView3.setVisibility((zBooleanValue || z2) ? 0 : 8);
        TextView textView4 = this.hudDisplayBtn;
        if (textView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("hudDisplayBtn");
            textView4 = null;
        }
        textView4.setVisibility((zBooleanValue || z2) ? 0 : 8);
        String str6 = state.fpFetchLivePanelUid() == 0 ? this.zh ? "切到副屏" : "Other display" : this.zh ? "切换屏幕" : "Switch display";
        TextView textView5 = this.headerDisplayBtn;
        if (textView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("headerDisplayBtn");
            textView5 = null;
        }
        String str7 = str6;
        textView5.setText(str7);
        TextView textView6 = this.hudDisplayBtn;
        if (textView6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("hudDisplayBtn");
            textView6 = null;
        }
        textView6.setText(str7);
        boolean z3 = (state.getMode() == CinemaMode.PHOTO || state.getMode() == CinemaMode.IDLE) ? false : true;
        TextView textView7 = this.hudRotateBtn;
        if (textView7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("hudRotateBtn");
            textView7 = null;
        }
        textView7.setVisibility(z3 ? 0 : 8);
        TextView textView8 = this.hudRotateBtn;
        if (textView8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("hudRotateBtn");
            textView8 = null;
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
        textView8.setText(string);
        TextView textView9 = this.hudScaleBtn;
        if (textView9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("hudScaleBtn");
            textView9 = null;
        }
        textView9.setVisibility(z3 ? 0 : 8);
        boolean z4 = state.fpFetchVisualScaleProfile() == CinemaVideoScaleMode.FILL;
        TextView textView10 = this.hudScaleBtn;
        if (textView10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("hudScaleBtn");
            textView10 = null;
        }
        boolean z5 = this.zh;
        textView10.setText(z4 ? z5 ? "铺满中" : "Filled" : z5 ? "铺满" : "Fill");
        TextView textView11 = this.hudScaleBtn;
        if (textView11 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("hudScaleBtn");
            textView11 = null;
        }
        CinemaTheme cinemaTheme = CinemaTheme.INSTANCE;
        CinemaUiScaler cinemaUiScaler2 = this.ui;
        if (z4) {
            if (cinemaUiScaler2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("ui");
                cinemaUiScaler2 = null;
            }
            gradientDrawableSecondaryGlassButton = cinemaTheme.primaryCopperButton(cinemaUiScaler2, 14);
        } else {
            if (cinemaUiScaler2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("ui");
                cinemaUiScaler2 = null;
            }
            gradientDrawableSecondaryGlassButton = cinemaTheme.secondaryGlassButton(cinemaUiScaler2, true, 14);
        }
        textView11.setBackground(gradientDrawableSecondaryGlassButton);
        TextView textView12 = this.hudScaleBtn;
        if (textView12 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("hudScaleBtn");
            textView12 = null;
        }
        textView12.setTextColor(z4 ? CinemaTheme.INSTANCE.fpFetchMainCtaCopyTint() : -1117191);
        TextView textView13 = this.hudRestoreAudioBtn;
        if (textView13 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("hudRestoreAudioBtn");
            textView13 = null;
        }
        textView13.setVisibility((state.fpFetchSoundMutedBySel() && z3) ? 0 : 8);
        if (state.fpFetchSpatialEnabled() && state.fpFetchSpatialModInstalled()) {
            String strFpFetchChCaption = Intrinsics.areEqual(state.fpFetchChCaption(), "待机") ? this.zh ? "7.1.4 环绕" : "7.1.4 surround" : state.fpFetchChCaption();
            TextView textView14 = this.heroSurroundBtn;
            if (textView14 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("heroSurroundBtn");
                textView14 = null;
            }
            textView14.setText(this.zh ? "影院音效：" + strFpFetchChCaption : "Audio · " + strFpFetchChCaption);
            TextView textView15 = this.heroSurroundBtn;
            if (textView15 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("heroSurroundBtn");
                textView15 = null;
            }
            CinemaTheme cinemaTheme2 = CinemaTheme.INSTANCE;
            CinemaUiScaler cinemaUiScaler3 = this.ui;
            if (cinemaUiScaler3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("ui");
                cinemaUiScaler3 = null;
            }
            textView15.setBackground(cinemaTheme2.primaryCopperButton(cinemaUiScaler3, 14));
            TextView textView16 = this.heroSurroundBtn;
            if (textView16 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("heroSurroundBtn");
                textView16 = null;
            }
            textView16.setTextColor(CinemaTheme.INSTANCE.fpFetchMainCtaCopyTint());
            TextView textView17 = this.hudSurroundBtn;
            if (textView17 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("hudSurroundBtn");
                textView17 = null;
            }
            StringBuilder sb4 = this.zh ? new StringBuilder("影院 (") : new StringBuilder("Audio (");
            sb4.append(strFpFetchChCaption);
            sb4.append(")");
            textView17.setText(sb4.toString());
            TextView textView18 = this.hudSurroundBtn;
            if (textView18 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("hudSurroundBtn");
                textView18 = null;
            }
            CinemaTheme cinemaTheme3 = CinemaTheme.INSTANCE;
            CinemaUiScaler cinemaUiScaler4 = this.ui;
            if (cinemaUiScaler4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("ui");
                cinemaUiScaler4 = null;
            }
            textView18.setBackground(cinemaTheme3.primaryCopperButton(cinemaUiScaler4, 14));
            TextView textView19 = this.hudSurroundBtn;
            if (textView19 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("hudSurroundBtn");
                textView19 = null;
            }
            textView19.setTextColor(CinemaTheme.INSTANCE.fpFetchMainCtaCopyTint());
        } else {
            TextView textView20 = this.heroSurroundBtn;
            if (textView20 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("heroSurroundBtn");
                textView20 = null;
            }
            textView20.setText(state.fpFetchSpatialModInstalled() ? this.zh ? "影院音效：原声 2.0" : "Audio · Stereo" : this.zh ? "原声 2.0（需上混插件）" : "Stereo · Upmix required");
            TextView textView21 = this.heroSurroundBtn;
            if (textView21 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("heroSurroundBtn");
                textView21 = null;
            }
            CinemaTheme cinemaTheme4 = CinemaTheme.INSTANCE;
            CinemaUiScaler cinemaUiScaler5 = this.ui;
            if (cinemaUiScaler5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("ui");
                cinemaUiScaler5 = null;
            }
            textView21.setBackground(cinemaTheme4.secondaryGlassButton(cinemaUiScaler5, this.night, 14));
            TextView textView22 = this.heroSurroundBtn;
            if (textView22 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("heroSurroundBtn");
                textView22 = null;
            }
            textView22.setTextColor(CinemaTheme.INSTANCE.primaryText(this.night));
            TextView textView23 = this.hudSurroundBtn;
            if (textView23 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("hudSurroundBtn");
                textView23 = null;
            }
            String str8 = "Stereo";
            if (!state.fpFetchSpatialModInstalled()) {
                if (this.zh) {
                }
                textView23.setText(str);
                textView = this.hudSurroundBtn;
                if (textView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("hudSurroundBtn");
                    textView = null;
                }
                CinemaTheme cinemaTheme5 = CinemaTheme.INSTANCE;
                cinemaUiScaler = this.ui;
                if (cinemaUiScaler == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("ui");
                    cinemaUiScaler = null;
                }
                textView.setBackground(cinemaTheme5.secondaryGlassButton(cinemaUiScaler, true, 14));
                textView2 = this.hudSurroundBtn;
                if (textView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("hudSurroundBtn");
                    textView2 = null;
                }
                textView2.setTextColor(-1117191);
            } else if (this.zh) {
                str8 = "原声 2.0";
            }
            str = str8;
            textView23.setText(str);
            textView = this.hudSurroundBtn;
            if (textView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("hudSurroundBtn");
                textView = null;
            }
            CinemaTheme cinemaTheme6 = CinemaTheme.INSTANCE;
            cinemaUiScaler = this.ui;
            if (cinemaUiScaler == null) {
                Intrinsics.throwUninitializedPropertyAccessException("ui");
                cinemaUiScaler = null;
            }
            textView.setBackground(cinemaTheme6.secondaryGlassButton(cinemaUiScaler, true, 14));
            textView2 = this.hudSurroundBtn;
            if (textView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("hudSurroundBtn");
                textView2 = null;
            }
            textView2.setTextColor(-1117191);
        }
        if (state.getMode() == CinemaMode.IDLE) {
            View view = this.standbyLayer;
            if (view == null) {
                Intrinsics.throwUninitializedPropertyAccessException("standbyLayer");
                view = null;
            }
            view.setVisibility(0);
            ImageView imageView = this.photoView;
            if (imageView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("photoView");
                imageView = null;
            }
            imageView.setVisibility(8);
            TextView textView24 = this.playbackBannerPill;
            if (textView24 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("playbackBannerPill");
                textView24 = null;
            }
            textView24.setVisibility(8);
            LinearLayout linearLayout2 = this.hudTopBar;
            if (linearLayout2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("hudTopBar");
                linearLayout2 = null;
            }
            linearLayout2.setVisibility(8);
            LinearLayout linearLayout3 = this.hudBottomBar;
            if (linearLayout3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("hudBottomBar");
                linearLayout3 = null;
            }
            linearLayout3.setVisibility(8);
            this.handler.removeCallbacks(this.hideHudRunnable);
            TextView textView25 = this.heroDeviceNameText;
            if (textView25 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("heroDeviceNameText");
                textView25 = null;
            }
            textView25.setText(state.getDeviceName());
            if (state.fpFetchMdnsLive()) {
                fpCommitTopStatePill(CinemaTheme.PillTone.GOOD, this.zh ? "无线广播已就绪" : "Ready to cast");
            } else {
                fpCommitTopStatePill(CinemaTheme.PillTone.WARNING, this.zh ? "等待局域网" : "Waiting for network");
            }
            TextView textView26 = this.heroNetworkSubText;
            if (textView26 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("heroNetworkSubText");
                textView26 = null;
            }
            if (!StringsKt.isBlank(state.fpFetchLanIp())) {
                String str9 = (!state.fpFetchAirplayListening() || state.fpFetchAirplayEp() <= 0) ? this.zh ? "AirPlay 未就绪" : "AirPlay not ready" : "AirPlay " + state.fpFetchAirplayEp();
                Integer numValueOf = Integer.valueOf(state.fpFetchDlnaEp());
                if (numValueOf.intValue() <= 0) {
                    numValueOf = null;
                }
                if (numValueOf == null || (string4 = numValueOf.toString()) == null) {
                    string4 = "—";
                }
                if (this.zh) {
                    String strFpFetchLanIp = state.fpFetchLanIp();
                    sb3 = new StringBuilder("局域网 ");
                    sb3.append(strFpFetchLanIp);
                    sb3.append(" · ");
                    sb3.append(str9);
                    sb3.append(" · DLNA ");
                    sb3.append(string4);
                    str5 = "（点击名称可随时修改）";
                } else {
                    String strFpFetchLanIp2 = state.fpFetchLanIp();
                    sb3 = new StringBuilder("LAN ");
                    sb3.append(strFpFetchLanIp2);
                    sb3.append(" · ");
                    sb3.append(str9);
                    sb3.append(" · DLNA ");
                    sb3.append(string4);
                    str5 = " · Tap the name to edit";
                }
                sb3.append(str5);
                string3 = sb3.toString();
            } else {
                string3 = this.zh ? "请先连接 Wi-Fi 或开启个人热点，与手机处于同一局域网后点击「刷新广播」" : "Connect this device and your phone to the same Wi-Fi or hotspot, then tap Refresh.";
            }
            textView26.setText(string3);
            TextView textView27 = this.heroMetaChannelVal;
            if (textView27 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("heroMetaChannelVal");
                textView27 = null;
            }
            String strFpTheaterState = CinemaLanguageKt.fpTheaterState(state.fpFetchMdnsState(), this.zh);
            if (StringsKt.isBlank(strFpTheaterState)) {
                strFpTheaterState = this.zh ? "等待 Wi-Fi / 热点" : "Waiting for Wi-Fi or hotspot";
            }
            textView27.setText(strFpTheaterState);
            TextView textView28 = this.heroMetaHandshakeVal;
            if (textView28 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("heroMetaHandshakeVal");
                textView28 = null;
            }
            textView28.setText(CinemaUiViewsKt.fpFlipConnCaption(state, this.zh));
            TextView textView29 = this.qrUrlPillText;
            if (textView29 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("qrUrlPillText");
                textView29 = null;
            }
            textView29.setText(CinemaSessionControllerKt.fpWebMirrorCaption(state, this.zh));
            CinemaQrView cinemaQrView2 = this.qrImageView;
            if (cinemaQrView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("qrImageView");
                cinemaQrView = null;
            } else {
                cinemaQrView = cinemaQrView2;
            }
            cinemaQrView.bind(state);
            return;
        }
        View view2 = this.standbyLayer;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("standbyLayer");
            view2 = null;
        }
        view2.setVisibility(8);
        if (!StringsKt.isBlank(state.fpFetchPlaybackStrip())) {
            string2 = CinemaLanguageKt.fpTheaterState(state.fpFetchPlaybackStrip(), this.zh);
        } else if (z2) {
            if (this.zh) {
                String strFpFetchSubPresentationCaption = state.fpFetchSubPresentationCaption();
                if (StringsKt.isBlank(strFpFetchSubPresentationCaption)) {
                    strFpFetchSubPresentationCaption = "副屏";
                }
                sb2 = new StringBuilder("正在 ");
                sb2.append((Object) strFpFetchSubPresentationCaption);
                str2 = " 投影播放 · 轻点画面可旋转横竖屏或撤回主屏";
            } else {
                String strFpFetchSubPresentationCaption2 = state.fpFetchSubPresentationCaption();
                if (StringsKt.isBlank(strFpFetchSubPresentationCaption2)) {
                    strFpFetchSubPresentationCaption2 = "another display";
                }
                sb2 = new StringBuilder("Playing on ");
                sb2.append((Object) strFpFetchSubPresentationCaption2);
                str2 = " · Tap to rotate or bring back";
            }
            sb2.append(str2);
            string2 = sb2.toString();
        } else {
            string2 = "";
        }
        String str10 = string2;
        if (!StringsKt.isBlank(str10)) {
            TextView textView30 = this.playbackBannerPill;
            if (textView30 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("playbackBannerPill");
                textView30 = null;
            }
            textView30.setText(str10);
            TextView textView31 = this.playbackBannerPill;
            if (textView31 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("playbackBannerPill");
                textView31 = null;
            }
            textView31.setVisibility(0);
        } else {
            TextView textView32 = this.playbackBannerPill;
            if (textView32 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("playbackBannerPill");
                textView32 = null;
            }
            textView32.setVisibility(8);
        }
        if (state.getMode() == CinemaMode.PHOTO) {
            ImageView imageView2 = this.photoView;
            if (imageView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("photoView");
                imageView2 = null;
            }
            imageView2.setVisibility(0);
            byte[] bArrFpFetchPhotoBytes = state.fpFetchPhotoBytes();
            if (bArrFpFetchPhotoBytes != null && bArrFpFetchPhotoBytes != this.lastPhotoIdentity) {
                this.lastPhotoIdentity = bArrFpFetchPhotoBytes;
                try {
                    Result.Companion companion3 = Result.Companion;
                    CinemaStageActivityDelegate cinemaStageActivityDelegate2 = this;
                    obj2 = Result.constructor-impl(BitmapFactory.decodeByteArray(bArrFpFetchPhotoBytes, 0, bArrFpFetchPhotoBytes.length));
                } catch (Throwable th2) {
                    Result.Companion companion4 = Result.Companion;
                    obj2 = Result.constructor-impl(ResultKt.createFailure(th2));
                }
                if (Result.isFailure-impl(obj2)) {
                    obj2 = null;
                }
                Bitmap bitmap = (Bitmap) obj2;
                if (bitmap != null) {
                    ImageView imageView3 = this.photoView;
                    if (imageView3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("photoView");
                        imageView3 = null;
                    }
                    imageView3.setImageBitmap(bitmap);
                }
            }
        } else {
            ImageView imageView4 = this.photoView;
            if (imageView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("photoView");
                imageView4 = null;
            }
            imageView4.setVisibility(8);
            AspectRatioTextureView aspectRatioTextureView5 = this.textureView;
            if (aspectRatioTextureView5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("textureView");
                aspectRatioTextureView5 = null;
            }
            aspectRatioTextureView5.fpAssignVisualPresentation(state.getVideoWidth(), state.getVideoHeight(), state.fpFetchVisualRotationDegrees(), state.fpFetchVisualScaleProfile());
        }
        TextView textView33 = this.hudModeBadge;
        if (textView33 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("hudModeBadge");
            textView33 = null;
        }
        switch (WhenMappings.$EnumSwitchMapping$0[state.getMode().ordinal()]) {
            case 1:
                str3 = !this.zh ? "AirPlay mirroring" : "AirPlay 镜像";
                break;
            case 2:
                str3 = !this.zh ? "AirPlay video" : "AirPlay 视频";
                break;
            case 3:
                str3 = !this.zh ? "DLNA casting" : "DLNA 投屏";
                break;
            case 4:
                str3 = !this.zh ? "Channels" : "网络频道";
                break;
            case 5:
                str3 = !this.zh ? "Photos" : "相册投屏";
                break;
            case 6:
                str3 = "";
                break;
            default:
                throw new NoWhenBranchMatchedException();
        }
        textView33.setText(str3);
        TextView textView34 = this.hudTitleText;
        if (textView34 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("hudTitleText");
            textView34 = null;
        }
        String title = state.getTitle();
        if (StringsKt.isBlank(title)) {
            title = state.getDeviceName();
        }
        textView34.setText(title);
        TextView textView35 = this.hudSubText;
        if (textView35 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("hudSubText");
            textView35 = null;
        }
        textView35.setText(state.getSubtitle());
        TextView textView36 = this.hudPlayPauseBtn;
        if (textView36 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("hudPlayPauseBtn");
            textView36 = null;
        }
        textView36.setText(state.isPlaying() ? this.zh ? "暂停" : "Pause" : this.zh ? "播放" : "Play");
        boolean zFpFetchCanAdjustPlaybackVel = state.fpFetchCanAdjustPlaybackVel();
        TextView textView37 = this.hudSpeedBtn;
        if (textView37 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("hudSpeedBtn");
            textView37 = null;
        }
        textView37.setVisibility(zFpFetchCanAdjustPlaybackVel ? 0 : 8);
        if (zFpFetchCanAdjustPlaybackVel) {
            boolean zIsDefault = CinemaPlaybackSpeed.INSTANCE.isDefault(state.getPlaybackSpeed());
            TextView textView38 = this.hudSpeedBtn;
            if (textView38 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("hudSpeedBtn");
                textView38 = null;
            }
            textView38.setText(CinemaPlaybackSpeed.INSTANCE.fpShapeCaption(state.getPlaybackSpeed()));
            TextView textView39 = this.hudSpeedBtn;
            if (textView39 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("hudSpeedBtn");
                textView39 = null;
            }
            CinemaTheme cinemaTheme7 = CinemaTheme.INSTANCE;
            CinemaUiScaler cinemaUiScaler6 = this.ui;
            if (zIsDefault) {
                if (cinemaUiScaler6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("ui");
                    cinemaUiScaler6 = null;
                }
                gradientDrawableSecondaryGlassButton2 = cinemaTheme7.secondaryGlassButton(cinemaUiScaler6, true, 14);
            } else {
                if (cinemaUiScaler6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("ui");
                    cinemaUiScaler6 = null;
                }
                gradientDrawableSecondaryGlassButton2 = cinemaTheme7.primaryCopperButton(cinemaUiScaler6, 14);
            }
            textView39.setBackground(gradientDrawableSecondaryGlassButton2);
            TextView textView40 = this.hudSpeedBtn;
            if (textView40 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("hudSpeedBtn");
                textView40 = null;
            }
            textView40.setTextColor(zIsDefault ? -1117191 : CinemaTheme.INSTANCE.fpFetchMainCtaCopyTint());
        }
        boolean zIsUrlVideo = state.getMode().isUrlVideo();
        if (zIsUrlVideo && !this.seekingByUser) {
            long jCoerceAtLeast = RangesKt.coerceAtLeast(state.getDurationMs(), 0L);
            long jCoerceIn = RangesKt.coerceIn(state.getPositionMs(), 0L, RangesKt.coerceAtLeast(jCoerceAtLeast, state.getPositionMs()));
            SeekBar seekBar = this.hudSeekBar;
            if (seekBar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("hudSeekBar");
                seekBar = null;
            }
            seekBar.setEnabled(jCoerceAtLeast > 0);
            SeekBar seekBar2 = this.hudSeekBar;
            if (seekBar2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("hudSeekBar");
                seekBar2 = null;
            }
            seekBar2.setProgress(jCoerceAtLeast > 0 ? RangesKt.coerceIn((int) ((1000 * jCoerceIn) / jCoerceAtLeast), 0, 1000) : 0);
            TextView textView41 = this.hudTimeText;
            if (textView41 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("hudTimeText");
                textView41 = null;
            }
            if (jCoerceAtLeast > 0 || state.getMode() != CinemaMode.NETWORK_VIDEO) {
                str4 = DlnaMediaRenderer.INSTANCE.fpShapeHhMmSs(jCoerceIn) + " / " + DlnaMediaRenderer.INSTANCE.fpShapeHhMmSs(jCoerceAtLeast);
            } else {
                str4 = this.zh ? "直播" : "Live";
            }
            textView41.setText(str4);
        }
        LinearLayout linearLayout4 = this.hudTopBar;
        if (linearLayout4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("hudTopBar");
            linearLayout4 = null;
        }
        if (linearLayout4.getVisibility() == 0) {
            LinearLayout linearLayout5 = this.hudBottomBar;
            if (linearLayout5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("hudBottomBar");
                linearLayout = null;
            } else {
                linearLayout = linearLayout5;
            }
            linearLayout.setVisibility(zIsUrlVideo ? 0 : 8);
        }
    }

    private final void fpFlipHudVisibility() {
        LinearLayout linearLayout = this.hudTopBar;
        LinearLayout linearLayout2 = null;
        if (linearLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("hudTopBar");
            linearLayout = null;
        }
        if (linearLayout.getVisibility() != 0) {
            boolean zIsUrlVideo = CinemaSessionController.INSTANCE.getUiState().getMode().isUrlVideo();
            LinearLayout linearLayout3 = this.hudTopBar;
            if (linearLayout3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("hudTopBar");
                linearLayout3 = null;
            }
            linearLayout3.setVisibility(0);
            LinearLayout linearLayout4 = this.hudBottomBar;
            if (linearLayout4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("hudBottomBar");
            } else {
                linearLayout2 = linearLayout4;
            }
            linearLayout2.setVisibility(zIsUrlVideo ? 0 : 8);
            scheduleHudHide();
            return;
        }
        LinearLayout linearLayout5 = this.hudTopBar;
        if (linearLayout5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("hudTopBar");
            linearLayout5 = null;
        }
        linearLayout5.setVisibility(8);
        LinearLayout linearLayout6 = this.hudBottomBar;
        if (linearLayout6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("hudBottomBar");
        } else {
            linearLayout2 = linearLayout6;
        }
        linearLayout2.setVisibility(8);
        this.handler.removeCallbacks(this.hideHudRunnable);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void scheduleHudHide() {
        this.handler.removeCallbacks(this.hideHudRunnable);
        this.handler.postDelayed(this.hideHudRunnable, 4000L);
    }
}
