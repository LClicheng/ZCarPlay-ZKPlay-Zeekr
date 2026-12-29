package com.zcplay.ext.cinema;

import android.app.Presentation;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.SurfaceTexture;
import android.graphics.Typeface;
import android.graphics.drawable.ColorDrawable;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.provider.Settings;
import android.text.TextUtils;
import android.view.Display;
import android.view.Surface;
import android.view.TextureView;
import android.view.Window;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: CinemaSecondaryPresentation.kt */
@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u0000 -2\u00020\u0001:\u0001-B3\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t¢\u0006\u0004\b\f\u0010\rJ\u0012\u0010$\u001a\u00020\u000b2\b\u0010%\u001a\u0004\u0018\u00010&H\u0014J\b\u0010'\u001a\u00020\u000bH\u0014J\b\u0010(\u001a\u00020\u000bH\u0014J\b\u0010)\u001a\u00020\u000bH\u0016J\u0010\u0010*\u001a\u00020\u000b2\u0006\u0010+\u001a\u00020,H\u0002R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u001aX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u001cX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u001eX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020 X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\u001eX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020\u001eX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020\u001eX\u0082.¢\u0006\u0002\n\u0000¨\u0006."}, d2 = {"Lcom/zcplay/ext/cinema/CinemaSecondaryPresentation;", "Landroid/app/Presentation;", "context", "Landroid/content/Context;", "display", "Landroid/view/Display;", "overlayWindow", "", "onLog", "Lkotlin/Function1;", "", "", "<init>", "(Landroid/content/Context;Landroid/view/Display;ZLkotlin/jvm/functions/Function1;)V", "zh", "uiHandler", "Landroid/os/Handler;", "detachStateListener", "Lkotlin/Function0;", "activeSurface", "Landroid/view/Surface;", "lastPhotoIdentity", "", "claimedDimProjection", "destroyed", "textureView", "Lcom/zcplay/ext/cinema/AspectRatioTextureView;", "photoView", "Landroid/widget/ImageView;", "bannerPill", "Landroid/widget/TextView;", "standbyContainer", "Landroid/widget/LinearLayout;", "standbyTitleText", "standbySubText", "standbyStatusText", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "onStart", "onStop", "dismiss", "renderState", "state", "Lcom/zcplay/ext/cinema/CinemaUiState;", "Companion", AirPlayCinemaExtensionPlugin.MODULE_ID}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class CinemaSecondaryPresentation extends Presentation {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private Surface activeSurface;
    private TextView bannerPill;
    private boolean claimedDimProjection;
    private boolean destroyed;
    private Function0<Unit> detachStateListener;
    private byte[] lastPhotoIdentity;
    private final Function1<String, Unit> onLog;
    private final boolean overlayWindow;
    private ImageView photoView;
    private LinearLayout standbyContainer;
    private TextView standbyStatusText;
    private TextView standbySubText;
    private TextView standbyTitleText;
    private AspectRatioTextureView textureView;
    private final Handler uiHandler;
    private final boolean zh;

    private static final int onCreate$dp(float f, int i) {
        return (int) (i * f);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public CinemaSecondaryPresentation(Context context, Display display, boolean z, Function1<? super String, Unit> function1) {
        super(context, display);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(display, "display");
        Intrinsics.checkNotNullParameter(function1, "onLog");
        this.overlayWindow = z;
        this.onLog = function1;
        this.zh = CinemaLanguageKt.fpTheaterChinese(context);
        this.uiHandler = new Handler(Looper.getMainLooper());
    }

    @Override // android.app.Dialog
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Window window = getWindow();
        if (window != null) {
            window.setBackgroundDrawable(new ColorDrawable(CinemaFloatingButtonView.ON_TEXT_PRESSED));
            if (this.overlayWindow && Build.VERSION.SDK_INT >= 26) {
                window.setType(2038);
            }
            window.addFlags(136);
            WindowManager.LayoutParams attributes = window.getAttributes();
            attributes.width = -1;
            attributes.height = -1;
            attributes.gravity = 8388659;
            window.setAttributes(attributes);
        }
        float fCoerceAtLeast = RangesKt.coerceAtLeast(getContext().getResources().getDisplayMetrics().density, 0.75f);
        FrameLayout frameLayout = new FrameLayout(getContext());
        frameLayout.setBackgroundColor(CinemaFloatingButtonView.ON_TEXT_PRESSED);
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        final AspectRatioTextureView aspectRatioTextureView = new AspectRatioTextureView(context);
        aspectRatioTextureView.setSurfaceTextureListener(new TextureView.SurfaceTextureListener() { // from class: com.zcplay.ext.cinema.CinemaSecondaryPresentation$onCreate$2$1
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
                CinemaSessionController.INSTANCE.fpMountTextureWidget(aspectRatioTextureView, true);
                CinemaSessionController.INSTANCE.attachSurface(surface3, true);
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
        ImageView imageView = new ImageView(getContext());
        imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        imageView.setVisibility(8);
        imageView.setBackgroundColor(CinemaFloatingButtonView.ON_TEXT_PRESSED);
        this.photoView = imageView;
        frameLayout.addView(imageView, new FrameLayout.LayoutParams(-1, -1));
        TextView textView = new TextView(getContext());
        textView.setTextColor(-1117191);
        textView.setTextSize(2, 15.0f);
        textView.setTypeface(Typeface.create("sans-serif-medium", 1));
        textView.setGravity(17);
        textView.setBackgroundColor(-870966236);
        textView.setPadding(onCreate$dp(fCoerceAtLeast, 20), onCreate$dp(fCoerceAtLeast, 10), onCreate$dp(fCoerceAtLeast, 20), onCreate$dp(fCoerceAtLeast, 10));
        textView.setVisibility(8);
        this.bannerPill = textView;
        frameLayout.addView(textView, new FrameLayout.LayoutParams(-2, -2, 17));
        TextView textView2 = new TextView(getContext());
        textView2.setTextColor(-1117191);
        textView2.setTextSize(2, 24.0f);
        textView2.setTypeface(Typeface.create("sans-serif-medium", 1));
        textView2.setGravity(17);
        textView2.setSingleLine(true);
        textView2.setEllipsize(TextUtils.TruncateAt.END);
        this.standbyTitleText = textView2;
        TextView textView3 = new TextView(getContext());
        textView3.setTextColor(-6049859);
        textView3.setTextSize(2, 14.5f);
        textView3.setGravity(17);
        textView3.setPadding(0, onCreate$dp(fCoerceAtLeast, 8), 0, 0);
        this.standbySubText = textView3;
        TextView textView4 = new TextView(getContext());
        textView4.setTextColor(-996961);
        textView4.setTextSize(2, 13.5f);
        textView4.setTypeface(Typeface.create("sans-serif-medium", 1));
        textView4.setGravity(17);
        textView4.setPadding(0, onCreate$dp(fCoerceAtLeast, 10), 0, 0);
        this.standbyStatusText = textView4;
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setOrientation(1);
        linearLayout.setGravity(17);
        linearLayout.setBackgroundColor(-16052717);
        linearLayout.setPadding(onCreate$dp(fCoerceAtLeast, 36), onCreate$dp(fCoerceAtLeast, 24), onCreate$dp(fCoerceAtLeast, 36), onCreate$dp(fCoerceAtLeast, 24));
        TextView textView5 = this.standbyTitleText;
        TextView textView6 = null;
        if (textView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("standbyTitleText");
            textView5 = null;
        }
        linearLayout.addView(textView5);
        TextView textView7 = this.standbySubText;
        if (textView7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("standbySubText");
            textView7 = null;
        }
        linearLayout.addView(textView7);
        TextView textView8 = this.standbyStatusText;
        if (textView8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("standbyStatusText");
        } else {
            textView6 = textView8;
        }
        linearLayout.addView(textView6);
        this.standbyContainer = linearLayout;
        frameLayout.addView(linearLayout, new FrameLayout.LayoutParams(-1, -1));
        setContentView(frameLayout);
        this.detachStateListener = CinemaSessionController.INSTANCE.addStateListener(new Function1() { // from class: com.zcplay.ext.cinema.CinemaSecondaryPresentation$$ExternalSyntheticLambda1
            public final Object invoke(Object obj) {
                return CinemaSecondaryPresentation.onCreate$lambda$10(this.f$0, (CinemaUiState) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreate$lambda$10(final CinemaSecondaryPresentation cinemaSecondaryPresentation, final CinemaUiState cinemaUiState) {
        Intrinsics.checkNotNullParameter(cinemaUiState, "state");
        if (!cinemaSecondaryPresentation.destroyed) {
            cinemaSecondaryPresentation.uiHandler.post(new Runnable() { // from class: com.zcplay.ext.cinema.CinemaSecondaryPresentation$$ExternalSyntheticLambda0
                /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
                @Override // java.lang.Runnable
                public final void run() throws NoWhenBranchMatchedException {
                    CinemaSecondaryPresentation.onCreate$lambda$10$lambda$9(this.f$0, cinemaUiState);
                }
            });
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final void onCreate$lambda$10$lambda$9(CinemaSecondaryPresentation cinemaSecondaryPresentation, CinemaUiState cinemaUiState) throws NoWhenBranchMatchedException {
        if (cinemaSecondaryPresentation.destroyed) {
            return;
        }
        cinemaSecondaryPresentation.renderState(cinemaUiState);
    }

    @Override // android.app.Presentation, android.app.Dialog
    protected void onStart() {
        super.onStart();
        Display display = getDisplay();
        if (display != null && CinemaClusterDimHelper.INSTANCE.shouldToggleDimSwitch(display) && CinemaClusterDimHelper.INSTANCE.setProjectScreenSwitch(true, this.onLog)) {
            this.claimedDimProjection = true;
        }
        AspectRatioTextureView aspectRatioTextureView = this.textureView;
        if (aspectRatioTextureView != null) {
            AspectRatioTextureView aspectRatioTextureView2 = null;
            if (aspectRatioTextureView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("textureView");
                aspectRatioTextureView = null;
            }
            if (aspectRatioTextureView.isAvailable()) {
                AspectRatioTextureView aspectRatioTextureView3 = this.textureView;
                if (aspectRatioTextureView3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("textureView");
                    aspectRatioTextureView3 = null;
                }
                if (aspectRatioTextureView3.getSurfaceTexture() != null) {
                    Surface surface = this.activeSurface;
                    if (surface == null || surface == null || !surface.isValid()) {
                        Surface surface2 = this.activeSurface;
                        if (surface2 != null) {
                            surface2.release();
                        }
                        AspectRatioTextureView aspectRatioTextureView4 = this.textureView;
                        if (aspectRatioTextureView4 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("textureView");
                            aspectRatioTextureView4 = null;
                        }
                        SurfaceTexture surfaceTexture = aspectRatioTextureView4.getSurfaceTexture();
                        Intrinsics.checkNotNull(surfaceTexture);
                        this.activeSurface = new Surface(surfaceTexture);
                    }
                    CinemaSessionController cinemaSessionController = CinemaSessionController.INSTANCE;
                    AspectRatioTextureView aspectRatioTextureView5 = this.textureView;
                    if (aspectRatioTextureView5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("textureView");
                    } else {
                        aspectRatioTextureView2 = aspectRatioTextureView5;
                    }
                    cinemaSessionController.fpMountTextureWidget(aspectRatioTextureView2, true);
                    CinemaSessionController.INSTANCE.attachSurface(this.activeSurface, true);
                }
            }
        }
    }

    @Override // android.app.Presentation, android.app.Dialog
    protected void onStop() {
        if (this.claimedDimProjection) {
            this.claimedDimProjection = false;
            CinemaClusterDimHelper.INSTANCE.setProjectScreenSwitch(false, this.onLog);
        }
        super.onStop();
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        Object obj;
        this.destroyed = true;
        this.uiHandler.removeCallbacksAndMessages(null);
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
                CinemaSecondaryPresentation cinemaSecondaryPresentation = this;
                surface.release();
                obj = Result.constructor-impl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj = Result.constructor-impl(ResultKt.createFailure(th));
            }
            Result.box-impl(obj);
        }
        this.activeSurface = null;
        if (this.claimedDimProjection) {
            this.claimedDimProjection = false;
            CinemaClusterDimHelper.INSTANCE.setProjectScreenSwitch(false, this.onLog);
        }
        super.dismiss();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final void renderState(CinemaUiState state) throws NoWhenBranchMatchedException {
        Object obj;
        String deviceName;
        StringBuilder sb;
        String string;
        String strFpFlipConnCaption;
        String str;
        String strFpFetchLanIp;
        int iFpFetchDlnaEp;
        StringBuilder sb2;
        AspectRatioTextureView aspectRatioTextureView = null;
        TextView textView = null;
        ImageView imageView = null;
        if (state.getMode() == CinemaMode.IDLE) {
            LinearLayout linearLayout = this.standbyContainer;
            if (linearLayout == null) {
                Intrinsics.throwUninitializedPropertyAccessException("standbyContainer");
                linearLayout = null;
            }
            linearLayout.setVisibility(0);
            ImageView imageView2 = this.photoView;
            if (imageView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("photoView");
                imageView2 = null;
            }
            imageView2.setVisibility(8);
            TextView textView2 = this.bannerPill;
            if (textView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bannerPill");
                textView2 = null;
            }
            textView2.setVisibility(8);
            TextView textView3 = this.standbyTitleText;
            if (textView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("standbyTitleText");
                textView3 = null;
            }
            if (this.zh) {
                deviceName = state.getDeviceName();
                sb = new StringBuilder("无线影院 · ");
            } else {
                deviceName = state.getDeviceName();
                sb = new StringBuilder("Cinema · ");
            }
            sb.append(deviceName);
            textView3.setText(sb.toString());
            TextView textView4 = this.standbySubText;
            if (textView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("standbySubText");
                textView4 = null;
            }
            if (!StringsKt.isBlank(state.fpFetchLanIp())) {
                if (!state.fpFetchAirplayListening() || state.fpFetchAirplayEp() <= 0) {
                    str = this.zh ? "AirPlay 准备中" : "Starting AirPlay";
                } else {
                    str = "AirPlay " + state.fpFetchAirplayEp();
                }
                if (this.zh) {
                    strFpFetchLanIp = state.fpFetchLanIp();
                    iFpFetchDlnaEp = state.fpFetchDlnaEp();
                    sb2 = new StringBuilder("局域网 ");
                } else {
                    strFpFetchLanIp = state.fpFetchLanIp();
                    iFpFetchDlnaEp = state.fpFetchDlnaEp();
                    sb2 = new StringBuilder("LAN ");
                }
                sb2.append(strFpFetchLanIp);
                sb2.append(" · ");
                sb2.append(str);
                sb2.append(" · DLNA ");
                sb2.append(iFpFetchDlnaEp);
                string = sb2.toString();
            } else {
                string = this.zh ? "请连接车机 Wi-Fi 或个人热点后发起投屏" : "Connect to Wi-Fi or a hotspot to cast";
            }
            textView4.setText(string);
            TextView textView5 = this.standbyStatusText;
            if (textView5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("standbyStatusText");
            } else {
                textView = textView5;
            }
            if (state.fpFetchFlipLibrary() != MirrorLibraryState.READY || !StringsKt.isBlank(state.fpFetchAirplayWireFault()) || !StringsKt.isBlank(state.fpFetchHandshakeHint())) {
                strFpFlipConnCaption = CinemaUiViewsKt.fpFlipConnCaption(state, this.zh);
            } else if (state.fpFetchMdnsLive()) {
                strFpFlipConnCaption = this.zh ? "仪表/副屏已就绪 · 等待手机投屏" : "Display ready · Waiting for phone";
            } else {
                String strFpTheaterState = CinemaLanguageKt.fpTheaterState(state.fpFetchMdnsState(), this.zh);
                if (StringsKt.isBlank(strFpTheaterState)) {
                    strFpTheaterState = this.zh ? "正在初始化无线广播..." : "Starting discovery…";
                }
                strFpFlipConnCaption = strFpTheaterState;
            }
            textView.setText(strFpFlipConnCaption);
            return;
        }
        LinearLayout linearLayout2 = this.standbyContainer;
        if (linearLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("standbyContainer");
            linearLayout2 = null;
        }
        linearLayout2.setVisibility(8);
        if (!StringsKt.isBlank(state.fpFetchPlaybackStrip())) {
            TextView textView6 = this.bannerPill;
            if (textView6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bannerPill");
                textView6 = null;
            }
            textView6.setText(CinemaLanguageKt.fpTheaterState(state.fpFetchPlaybackStrip(), this.zh));
            TextView textView7 = this.bannerPill;
            if (textView7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bannerPill");
                textView7 = null;
            }
            textView7.setVisibility(0);
        } else {
            TextView textView8 = this.bannerPill;
            if (textView8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bannerPill");
                textView8 = null;
            }
            textView8.setVisibility(8);
        }
        if (state.getMode() == CinemaMode.PHOTO) {
            ImageView imageView3 = this.photoView;
            if (imageView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("photoView");
                imageView3 = null;
            }
            imageView3.setVisibility(0);
            byte[] bArrFpFetchPhotoBytes = state.fpFetchPhotoBytes();
            if (bArrFpFetchPhotoBytes == null || bArrFpFetchPhotoBytes == this.lastPhotoIdentity) {
                return;
            }
            this.lastPhotoIdentity = bArrFpFetchPhotoBytes;
            try {
                Result.Companion companion = Result.Companion;
                CinemaSecondaryPresentation cinemaSecondaryPresentation = this;
                obj = Result.constructor-impl(BitmapFactory.decodeByteArray(bArrFpFetchPhotoBytes, 0, bArrFpFetchPhotoBytes.length));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj = Result.constructor-impl(ResultKt.createFailure(th));
            }
            if (Result.isFailure-impl(obj)) {
                obj = null;
            }
            Bitmap bitmap = (Bitmap) obj;
            if (bitmap != null) {
                ImageView imageView4 = this.photoView;
                if (imageView4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("photoView");
                } else {
                    imageView = imageView4;
                }
                imageView.setImageBitmap(bitmap);
                return;
            }
            return;
        }
        ImageView imageView5 = this.photoView;
        if (imageView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("photoView");
            imageView5 = null;
        }
        imageView5.setVisibility(8);
        AspectRatioTextureView aspectRatioTextureView2 = this.textureView;
        if (aspectRatioTextureView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("textureView");
        } else {
            aspectRatioTextureView = aspectRatioTextureView2;
        }
        aspectRatioTextureView.fpAssignVisualPresentation(state.getVideoWidth(), state.getVideoHeight(), state.fpFetchVisualRotationDegrees(), state.fpFetchVisualScaleProfile());
    }

    /* JADX INFO: compiled from: CinemaSecondaryPresentation.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lcom/zcplay/ext/cinema/CinemaSecondaryPresentation$Companion;", "", "<init>", "()V", "hasOverlayPermission", "", "context", "Landroid/content/Context;", AirPlayCinemaExtensionPlugin.MODULE_ID}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final boolean hasOverlayPermission(Context context) {
            Object obj;
            Intrinsics.checkNotNullParameter(context, "context");
            try {
                Result.Companion companion = Result.Companion;
                Companion companion2 = this;
                Context applicationContext = context.getApplicationContext();
                if (applicationContext != null) {
                    context = applicationContext;
                }
                obj = Result.constructor-impl(Boolean.valueOf(Settings.canDrawOverlays(context)));
            } catch (Throwable th) {
                Result.Companion companion3 = Result.Companion;
                obj = Result.constructor-impl(ResultKt.createFailure(th));
            }
            if (Result.isFailure-impl(obj)) {
                obj = false;
            }
            return ((Boolean) obj).booleanValue();
        }
    }
}
