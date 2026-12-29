package com.shilapi.xcertplay;

/* JADX INFO: compiled from: CarPlayVideoActivity.kt */
@kotlin.Metadata(d1 = {"\u0000y\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0003\n\u0002\b\u0006*\u0001\u001a\b\u0007\u0018\u0000 72\u00020\u0001:\u00017B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001fH\u0014J\b\u0010 \u001a\u00020\tH\u0002J\b\u0010!\u001a\u00020\u001dH\u0002J\b\u0010\"\u001a\u00020\u001dH\u0002J\b\u0010#\u001a\u00020\u001dH\u0002J\u0010\u0010$\u001a\u00020\u00142\u0006\u0010%\u001a\u00020&H\u0002J\u0006\u0010'\u001a\u00020(J\u0006\u0010)\u001a\u00020\u001dJ\u0006\u0010*\u001a\u00020\u001dJ\u000e\u0010+\u001a\u00020\u001d2\u0006\u0010,\u001a\u00020-J\u0006\u0010.\u001a\u00020\u001dJ\b\u0010/\u001a\u00020\u001dH\u0002J\u0010\u00100\u001a\u00020\u00142\u0006\u00101\u001a\u000202H\u0002J\b\u00103\u001a\u00020\u0014H\u0002J\b\u00104\u001a\u00020\u001dH\u0014J\u0010\u00105\u001a\u00020-2\u0006\u00106\u001a\u00020-H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\rX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0018X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0019\u001a\u00020\u001aX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u001b¨\u00068"}, d2 = {"Lcom/shilapi/xcertplay/CarPlayVideoActivity;", "Landroid/app/Activity;", "<init>", "()V", "main", "Landroid/os/Handler;", "player", "Landroidx/media3/exoplayer/ExoPlayer;", "controls", "Landroid/view/View;", "playPause", "Landroid/widget/ImageView;", "position", "Landroid/widget/TextView;", "length", "timeBar", "Landroid/widget/SeekBar;", "scrubbing", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "loadedUrl", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "prepared", "encryptionLogged", "hideControls", "Ljava/lang/Runnable;", "tick", "com/shilapi/xcertplay/CarPlayVideoActivity$tick$1", "Lcom/shilapi/xcertplay/CarPlayVideoActivity$tick$1;", "onCreate", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "savedInstanceState", "Landroid/os/Bundle;", "controlBar", "showControls", "updatePlayPause", "updateTime", "time", "millis", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "state", "Lcom/shilapi/xcertplay/airplay/VideoInCar$PlayerState;", "load", "applyRate", "skip", "deltaMillis", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "applySeek", "logEncryption", "causes", com.shilapi.xcertplay.MapEmbedService.KEY_ERROR, com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "playbackNetworkSummary", "onDestroy", "dp", "value", "Companion", "common"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class CarPlayVideoActivity extends android.app.Activity {

    @java.lang.Deprecated
    public static final long CONTROLS_MILLIS = 5000;
    private static final com.shilapi.xcertplay.CarPlayVideoActivity.Companion Companion = new com.shilapi.xcertplay.CarPlayVideoActivity.Companion(null);

    @java.lang.Deprecated
    public static final java.lang.String TAG = "DiPlay-Video";

    @java.lang.Deprecated
    public static final long TICK_MILLIS = 500;
    private android.view.View controls;
    private boolean encryptionLogged;
    private android.widget.TextView length;
    private java.lang.String loadedUrl;
    private android.widget.ImageView playPause;
    private androidx.media3.exoplayer.ExoPlayer player;
    private android.widget.TextView position;
    private boolean prepared;
    private boolean scrubbing;
    private android.widget.SeekBar timeBar;
    private final android.os.Handler main = new android.os.Handler(android.os.Looper.getMainLooper());
    private final java.lang.Runnable hideControls = new java.lang.Runnable() { // from class: com.shilapi.xcertplay.CarPlayVideoActivity$$ExternalSyntheticLambda1
        @Override // java.lang.Runnable
        public final void run() {
            com.shilapi.xcertplay.CarPlayVideoActivity.hideControls$lambda$0(this.f$0);
        }
    };
    private final com.shilapi.xcertplay.CarPlayVideoActivity$tick$1 tick = new java.lang.Runnable() { // from class: com.shilapi.xcertplay.CarPlayVideoActivity$tick$1
        @Override // java.lang.Runnable
        public void run() {
            this.this$0.fpPatchClk();
            this.this$0.main.postDelayed(this, 500L);
        }
    };

    /* JADX INFO: Access modifiers changed from: private */
    public static final void hideControls$lambda$0(com.shilapi.xcertplay.CarPlayVideoActivity carPlayVideoActivity) {
        android.view.View view = carPlayVideoActivity.controls;
        if (view == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("controls");
            view = null;
        }
        view.setVisibility(8);
        carPlayVideoActivity.main.removeCallbacks(carPlayVideoActivity.tick);
    }

    @Override // android.app.Activity
    protected void onCreate(android.os.Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        androidx.core.view.WindowCompat.setDecorFitsSystemWindows(getWindow(), false);
        androidx.core.view.WindowInsetsControllerCompat windowInsetsControllerCompat = new androidx.core.view.WindowInsetsControllerCompat(getWindow(), getWindow().getDecorView());
        windowInsetsControllerCompat.hide(androidx.core.view.WindowInsetsCompat.Type.systemBars());
        windowInsetsControllerCompat.setSystemBarsBehavior(2);
        androidx.media3.datasource.DataSource.Factory allowCrossProtocolRedirects = new androidx.media3.datasource.DefaultHttpDataSource.Factory().setAllowCrossProtocolRedirects(true);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(allowCrossProtocolRedirects, "setAllowCrossProtocolRedirects(...)");
        com.shilapi.xcertplay.CarPlayVideoActivity carPlayVideoActivity = this;
        androidx.media3.exoplayer.ExoPlayer exoPlayerBuild = new androidx.media3.exoplayer.ExoPlayer.Builder(carPlayVideoActivity).setMediaSourceFactory(new androidx.media3.exoplayer.source.DefaultMediaSourceFactory(new com.shilapi.xcertplay.IphoneResolvingDataSource.Factory(new androidx.media3.datasource.DefaultDataSource.Factory(carPlayVideoActivity, allowCrossProtocolRedirects)))).build();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(exoPlayerBuild, "build(...)");
        this.player = exoPlayerBuild;
        android.view.View view = null;
        if (exoPlayerBuild == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("player");
            exoPlayerBuild = null;
        }
        exoPlayerBuild.addListener(new androidx.media3.common.Player.Listener() { // from class: com.shilapi.xcertplay.CarPlayVideoActivity.onCreate.2
            public void onPlaybackStateChanged(int state) {
                if (state != 3 || com.shilapi.xcertplay.CarPlayVideoActivity.this.prepared) {
                    return;
                }
                com.shilapi.xcertplay.CarPlayVideoActivity.this.prepared = true;
                androidx.media3.exoplayer.ExoPlayer exoPlayer = com.shilapi.xcertplay.CarPlayVideoActivity.this.player;
                androidx.media3.exoplayer.ExoPlayer exoPlayer2 = null;
                if (exoPlayer == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("player");
                    exoPlayer = null;
                }
                long duration = exoPlayer.getDuration();
                androidx.media3.exoplayer.ExoPlayer exoPlayer3 = com.shilapi.xcertplay.CarPlayVideoActivity.this.player;
                if (exoPlayer3 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("player");
                    exoPlayer3 = null;
                }
                int i = exoPlayer3.getVideoSize().width;
                androidx.media3.exoplayer.ExoPlayer exoPlayer4 = com.shilapi.xcertplay.CarPlayVideoActivity.this.player;
                if (exoPlayer4 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("player");
                } else {
                    exoPlayer2 = exoPlayer4;
                }
                com.shilapi.xcertplay.DiagnosticLog.i("DiPlay-Video", "prepared duration=" + duration + " ms size=" + i + "x" + exoPlayer2.getVideoSize().height);
            }

            public void onTimelineChanged(androidx.media3.common.Timeline timeline, int reason) {
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(timeline, "timeline");
                com.shilapi.xcertplay.CarPlayVideoActivity.this.fpTraceEncryption();
            }

            public void onPlayerError(androidx.media3.common.PlaybackException error) {
                int i;
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(error, com.shilapi.xcertplay.MapEmbedService.KEY_ERROR);
                com.shilapi.xcertplay.DiagnosticLog.w("DiPlay-Video", "player error " + error.getErrorCodeName() + ": " + com.shilapi.xcertplay.CarPlayVideoActivity.this.fpOpCauses((java.lang.Throwable) error));
                com.shilapi.xcertplay.CarPlayVideo carPlayVideo = com.shilapi.xcertplay.CarPlayVideo.INSTANCE;
                int i2 = error.errorCode;
                if (2000 > i2 || i2 >= 3000) {
                    i = (4000 > i2 || i2 >= 5000) ? com.shilapi.xcertplay.airplay.VideoInCar.ERROR_INCOMPATIBLE_ASSET : com.shilapi.xcertplay.airplay.VideoInCar.ERROR_DECODER;
                } else {
                    i = com.shilapi.xcertplay.airplay.VideoInCar.ERROR_NETWORK;
                }
                carPlayVideo.fpOpOnPlayerFailed(i);
            }
        });
        android.view.View playerView = new androidx.media3.ui.PlayerView(carPlayVideoActivity);
        playerView.setUseController(false);
        playerView.setShutterBackgroundColor(com.shilapi.xcertplay.MapTuning.NIGHT_MASK);
        androidx.media3.exoplayer.ExoPlayer exoPlayer = this.player;
        if (exoPlayer == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("player");
            exoPlayer = null;
        }
        playerView.setPlayer((androidx.media3.common.Player) exoPlayer);
        this.controls = fpControlStrip();
        android.widget.FrameLayout frameLayout = new android.widget.FrameLayout(carPlayVideoActivity);
        frameLayout.setBackgroundColor(com.shilapi.xcertplay.MapTuning.NIGHT_MASK);
        frameLayout.addView(playerView, new android.widget.FrameLayout.LayoutParams(-1, -1, 17));
        android.view.View view2 = this.controls;
        if (view2 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("controls");
        } else {
            view = view2;
        }
        frameLayout.addView(view, new android.widget.FrameLayout.LayoutParams(-1, -1));
        setContentView(frameLayout);
        playerView.setOnClickListener(new android.view.View.OnClickListener() { // from class: com.shilapi.xcertplay.CarPlayVideoActivity$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(android.view.View view3) {
                this.f$0.fpPresentControls();
            }
        });
        com.shilapi.xcertplay.CarPlayVideo.INSTANCE.setActivity(this);
        load();
        fpPresentControls();
    }

    private final android.view.View fpControlStrip() {
        com.shilapi.xcertplay.CarPlayVideoActivity carPlayVideoActivity = this;
        android.widget.TextView textView = new android.widget.TextView(carPlayVideoActivity);
        textView.setText("‹  " + getString(com.shilapi.xcertplay.host.R.string.video_back_to_carplay));
        textView.setTextColor(-1);
        textView.setTextSize(2, 20.0f);
        textView.setGravity(17);
        textView.setMinHeight(dp(64));
        textView.setMinWidth(dp(64));
        textView.setPadding(dp(24), 0, dp(24), 0);
        android.graphics.drawable.GradientDrawable gradientDrawable = new android.graphics.drawable.GradientDrawable();
        gradientDrawable.setCornerRadius(dp(32));
        gradientDrawable.setColor(com.shilapi.xcertplay.CarPlayHostActivity.SWIPE_SCRIM_COLOR);
        textView.setBackground(gradientDrawable);
        textView.setOnClickListener(new android.view.View.OnClickListener() { // from class: com.shilapi.xcertplay.CarPlayVideoActivity$$ExternalSyntheticLambda5
            @Override // android.view.View.OnClickListener
            public final void onClick(android.view.View view) {
                this.f$0.finish();
            }
        });
        this.playPause = controlBar$round(this, androidx.media3.ui.R.drawable.exo_icon_play, com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, new kotlin.jvm.functions.Function0() { // from class: com.shilapi.xcertplay.CarPlayVideoActivity$$ExternalSyntheticLambda6
            public final java.lang.Object invoke() {
                return com.shilapi.xcertplay.CarPlayVideoActivity.controlBar$lambda$11();
            }
        });
        android.widget.LinearLayout linearLayout = new android.widget.LinearLayout(carPlayVideoActivity);
        linearLayout.setOrientation(0);
        linearLayout.setGravity(17);
        int i = androidx.media3.ui.R.drawable.exo_icon_rewind;
        java.lang.String string = getString(androidx.media3.ui.R.string.exo_controls_rewind_description);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        linearLayout.addView(controlBar$round(this, i, string, new kotlin.jvm.functions.Function0() { // from class: com.shilapi.xcertplay.CarPlayVideoActivity$$ExternalSyntheticLambda7
            public final java.lang.Object invoke() {
                return com.shilapi.xcertplay.CarPlayVideoActivity.controlBar$lambda$15$lambda$12(this.f$0);
            }
        }), new android.widget.LinearLayout.LayoutParams(dp(80), dp(80)));
        android.widget.ImageView imageView = this.playPause;
        if (imageView == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("playPause");
            imageView = null;
        }
        android.widget.LinearLayout.LayoutParams layoutParams = new android.widget.LinearLayout.LayoutParams(dp(96), dp(96));
        layoutParams.setMarginStart(dp(48));
        layoutParams.setMarginEnd(dp(48));
        kotlin.Unit unit = kotlin.Unit.INSTANCE;
        linearLayout.addView(imageView, layoutParams);
        int i2 = androidx.media3.ui.R.drawable.exo_icon_fastforward;
        java.lang.String string2 = getString(androidx.media3.ui.R.string.exo_controls_fastforward_description);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        linearLayout.addView(controlBar$round(this, i2, string2, new kotlin.jvm.functions.Function0() { // from class: com.shilapi.xcertplay.CarPlayVideoActivity$$ExternalSyntheticLambda8
            public final java.lang.Object invoke() {
                return com.shilapi.xcertplay.CarPlayVideoActivity.controlBar$lambda$15$lambda$14(this.f$0);
            }
        }), new android.widget.LinearLayout.LayoutParams(dp(80), dp(80)));
        this.position = controlBar$timeText(this);
        this.length = controlBar$timeText(this);
        android.widget.SeekBar seekBar = new android.widget.SeekBar(carPlayVideoActivity);
        seekBar.setProgressTintList(android.content.res.ColorStateList.valueOf(-1));
        seekBar.setThumbTintList(android.content.res.ColorStateList.valueOf(-1));
        seekBar.setSecondaryProgressTintList(android.content.res.ColorStateList.valueOf(-2130706433));
        seekBar.setProgressBackgroundTintList(android.content.res.ColorStateList.valueOf(1308622847));
        seekBar.setMinimumHeight(dp(48));
        seekBar.setPadding(dp(20), dp(16), dp(20), dp(16));
        seekBar.setOnSeekBarChangeListener(new android.widget.SeekBar.OnSeekBarChangeListener() { // from class: com.shilapi.xcertplay.CarPlayVideoActivity$controlBar$2$1
            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onProgressChanged(android.widget.SeekBar bar, int progress, boolean fromUser) {
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(bar, "bar");
                if (fromUser) {
                    android.widget.TextView textView2 = this.this$0.position;
                    if (textView2 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("position");
                        textView2 = null;
                    }
                    textView2.setText(this.this$0.time(progress));
                }
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onStartTrackingTouch(android.widget.SeekBar bar) {
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(bar, "bar");
                this.this$0.scrubbing = true;
                this.this$0.main.removeCallbacks(this.this$0.hideControls);
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onStopTrackingTouch(android.widget.SeekBar bar) {
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(bar, "bar");
                this.this$0.scrubbing = false;
                if (this.this$0.prepared) {
                    androidx.media3.exoplayer.ExoPlayer exoPlayer = this.this$0.player;
                    if (exoPlayer == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("player");
                        exoPlayer = null;
                    }
                    exoPlayer.seekTo(bar.getProgress());
                }
                this.this$0.fpPresentControls();
            }
        });
        this.timeBar = seekBar;
        android.widget.LinearLayout linearLayout2 = new android.widget.LinearLayout(carPlayVideoActivity);
        linearLayout2.setOrientation(0);
        linearLayout2.setGravity(16);
        android.widget.TextView textView2 = this.position;
        if (textView2 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("position");
            textView2 = null;
        }
        linearLayout2.addView(textView2);
        android.widget.SeekBar seekBar2 = this.timeBar;
        if (seekBar2 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("timeBar");
            seekBar2 = null;
        }
        linearLayout2.addView(seekBar2, new android.widget.LinearLayout.LayoutParams(0, -2, 1.0f));
        android.widget.TextView textView3 = this.length;
        if (textView3 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("length");
            textView3 = null;
        }
        linearLayout2.addView(textView3);
        android.widget.LinearLayout linearLayout3 = new android.widget.LinearLayout(carPlayVideoActivity);
        linearLayout3.setOrientation(1);
        linearLayout3.setPadding(dp(32), dp(48), dp(32), dp(24));
        linearLayout3.setBackground(new android.graphics.drawable.GradientDrawable(android.graphics.drawable.GradientDrawable.Orientation.BOTTOM_TOP, new int[]{-872415232, 0}));
        linearLayout3.addView(linearLayout);
        android.widget.LinearLayout.LayoutParams layoutParams2 = new android.widget.LinearLayout.LayoutParams(-1, -2);
        layoutParams2.topMargin = dp(16);
        kotlin.Unit unit2 = kotlin.Unit.INSTANCE;
        linearLayout3.addView(linearLayout2, layoutParams2);
        android.widget.FrameLayout frameLayout = new android.widget.FrameLayout(carPlayVideoActivity);
        android.widget.FrameLayout.LayoutParams layoutParams3 = new android.widget.FrameLayout.LayoutParams(-2, -2, 8388659);
        layoutParams3.setMargins(dp(24), dp(24), dp(24), dp(24));
        kotlin.Unit unit3 = kotlin.Unit.INSTANCE;
        frameLayout.addView(textView, layoutParams3);
        frameLayout.addView(linearLayout3, new android.widget.FrameLayout.LayoutParams(-1, -2, 80));
        frameLayout.setOnClickListener(new android.view.View.OnClickListener() { // from class: com.shilapi.xcertplay.CarPlayVideoActivity$$ExternalSyntheticLambda9
            @Override // android.view.View.OnClickListener
            public final void onClick(android.view.View view) {
                com.shilapi.xcertplay.CarPlayVideoActivity.controlBar$lambda$23$lambda$22(this.f$0, view);
            }
        });
        return frameLayout;
    }

    private static final android.widget.ImageView controlBar$round(final com.shilapi.xcertplay.CarPlayVideoActivity carPlayVideoActivity, int i, java.lang.String str, final kotlin.jvm.functions.Function0<kotlin.Unit> function0) {
        android.widget.ImageView imageView = new android.widget.ImageView(carPlayVideoActivity);
        imageView.setImageResource(i);
        imageView.setColorFilter(-1);
        imageView.setContentDescription(str);
        imageView.setScaleType(android.widget.ImageView.ScaleType.FIT_CENTER);
        imageView.setPadding(carPlayVideoActivity.dp(18), carPlayVideoActivity.dp(18), carPlayVideoActivity.dp(18), carPlayVideoActivity.dp(18));
        android.graphics.drawable.GradientDrawable gradientDrawable = new android.graphics.drawable.GradientDrawable();
        gradientDrawable.setShape(1);
        gradientDrawable.setColor(Integer.MIN_VALUE);
        imageView.setBackground(gradientDrawable);
        imageView.setOnClickListener(new android.view.View.OnClickListener() { // from class: com.shilapi.xcertplay.CarPlayVideoActivity$$ExternalSyntheticLambda2
            @Override // android.view.View.OnClickListener
            public final void onClick(android.view.View view) {
                com.shilapi.xcertplay.CarPlayVideoActivity.controlBar$round$lambda$10$lambda$9(function0, carPlayVideoActivity, view);
            }
        });
        return imageView;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void controlBar$round$lambda$10$lambda$9(kotlin.jvm.functions.Function0 function0, com.shilapi.xcertplay.CarPlayVideoActivity carPlayVideoActivity, android.view.View view) {
        function0.invoke();
        carPlayVideoActivity.fpPresentControls();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.Unit controlBar$lambda$11() {
        com.shilapi.xcertplay.CarPlayVideo.INSTANCE.fpAssignPlaying(!com.shilapi.xcertplay.CarPlayVideo.INSTANCE.getPlaying());
        return kotlin.Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.Unit controlBar$lambda$15$lambda$12(com.shilapi.xcertplay.CarPlayVideoActivity carPlayVideoActivity) {
        carPlayVideoActivity.skip(-10000);
        return kotlin.Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.Unit controlBar$lambda$15$lambda$14(com.shilapi.xcertplay.CarPlayVideoActivity carPlayVideoActivity) {
        carPlayVideoActivity.skip(com.shilapi.xcertplay.CarPlayVideo.SKIP_MILLIS);
        return kotlin.Unit.INSTANCE;
    }

    private static final android.widget.TextView controlBar$timeText(com.shilapi.xcertplay.CarPlayVideoActivity carPlayVideoActivity) {
        android.widget.TextView textView = new android.widget.TextView(carPlayVideoActivity);
        textView.setTextColor(-1);
        textView.setTextSize(2, 18.0f);
        textView.setFontFeatureSettings("tnum");
        return textView;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void controlBar$lambda$23$lambda$22(com.shilapi.xcertplay.CarPlayVideoActivity carPlayVideoActivity, android.view.View view) {
        carPlayVideoActivity.hideControls.run();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void fpPresentControls() {
        fpPatchStreamHold();
        fpPatchClk();
        android.view.View view = this.controls;
        if (view == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("controls");
            view = null;
        }
        view.setVisibility(0);
        this.main.removeCallbacks(this.tick);
        this.main.postDelayed(this.tick, 500L);
        this.main.removeCallbacks(this.hideControls);
        if (this.scrubbing) {
            return;
        }
        this.main.postDelayed(this.hideControls, 5000L);
    }

    private final void fpPatchStreamHold() {
        boolean playing = com.shilapi.xcertplay.CarPlayVideo.INSTANCE.getPlaying();
        android.widget.ImageView imageView = this.playPause;
        android.widget.ImageView imageView2 = null;
        if (imageView == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("playPause");
            imageView = null;
        }
        imageView.setImageResource(playing ? androidx.media3.ui.R.drawable.exo_icon_pause : androidx.media3.ui.R.drawable.exo_icon_play);
        android.widget.ImageView imageView3 = this.playPause;
        if (imageView3 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("playPause");
        } else {
            imageView2 = imageView3;
        }
        imageView2.setContentDescription(getString(playing ? com.shilapi.xcertplay.host.R.string.video_pause : com.shilapi.xcertplay.host.R.string.video_play));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void fpPatchClk() {
        java.lang.String strTime;
        java.lang.String strTime2;
        androidx.media3.exoplayer.ExoPlayer exoPlayer = this.player;
        androidx.media3.exoplayer.ExoPlayer exoPlayer2 = null;
        if (exoPlayer == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("player");
            exoPlayer = null;
        }
        java.lang.Long lValueOf = java.lang.Long.valueOf(exoPlayer.getDuration());
        long jLongValue = lValueOf.longValue();
        if (!this.prepared || jLongValue == -9223372036854775807L || jLongValue <= 0) {
            lValueOf = null;
        }
        android.widget.SeekBar seekBar = this.timeBar;
        if (seekBar == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("timeBar");
            seekBar = null;
        }
        seekBar.setEnabled(lValueOf != null);
        android.widget.SeekBar seekBar2 = this.timeBar;
        if (seekBar2 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("timeBar");
            seekBar2 = null;
        }
        seekBar2.setVisibility(lValueOf == null ? 4 : 0);
        android.widget.TextView textView = this.length;
        if (textView == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("length");
            textView = null;
        }
        textView.setText((lValueOf == null || (strTime2 = time(lValueOf.longValue())) == null) ? com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO : strTime2);
        if (lValueOf == null) {
            android.widget.TextView textView2 = this.position;
            if (textView2 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("position");
                textView2 = null;
            }
            if (this.prepared) {
                androidx.media3.exoplayer.ExoPlayer exoPlayer3 = this.player;
                if (exoPlayer3 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("player");
                } else {
                    exoPlayer2 = exoPlayer3;
                }
                strTime = time(exoPlayer2.getCurrentPosition());
            }
            textView2.setText(strTime);
            return;
        }
        android.widget.SeekBar seekBar3 = this.timeBar;
        if (seekBar3 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("timeBar");
            seekBar3 = null;
        }
        seekBar3.setMax((int) kotlin.ranges.RangesKt.coerceAtMost(lValueOf.longValue(), 2147483647L));
        android.widget.SeekBar seekBar4 = this.timeBar;
        if (seekBar4 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("timeBar");
            seekBar4 = null;
        }
        androidx.media3.exoplayer.ExoPlayer exoPlayer4 = this.player;
        if (exoPlayer4 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("player");
            exoPlayer4 = null;
        }
        seekBar4.setSecondaryProgress((int) kotlin.ranges.RangesKt.coerceIn(exoPlayer4.getBufferedPosition(), 0L, lValueOf.longValue()));
        if (this.scrubbing) {
            return;
        }
        android.widget.SeekBar seekBar5 = this.timeBar;
        if (seekBar5 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("timeBar");
            seekBar5 = null;
        }
        androidx.media3.exoplayer.ExoPlayer exoPlayer5 = this.player;
        if (exoPlayer5 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("player");
            exoPlayer5 = null;
        }
        seekBar5.setProgress((int) kotlin.ranges.RangesKt.coerceIn(exoPlayer5.getCurrentPosition(), 0L, lValueOf.longValue()));
        android.widget.TextView textView3 = this.position;
        if (textView3 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("position");
            textView3 = null;
        }
        androidx.media3.exoplayer.ExoPlayer exoPlayer6 = this.player;
        if (exoPlayer6 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("player");
        } else {
            exoPlayer2 = exoPlayer6;
        }
        textView3.setText(time(exoPlayer2.getCurrentPosition()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final java.lang.String time(long millis) {
        long jCoerceAtLeast = kotlin.ranges.RangesKt.coerceAtLeast(millis / ((long) 1000), 0L);
        if (jCoerceAtLeast >= 3600) {
            kotlin.jvm.internal.StringCompanionObject stringCompanionObject = kotlin.jvm.internal.StringCompanionObject.INSTANCE;
            long j = 60;
            java.lang.String str = java.lang.String.format(java.util.Locale.ROOT, "%d:%02d:%02d", java.util.Arrays.copyOf(new java.lang.Object[]{java.lang.Long.valueOf(jCoerceAtLeast / ((long) 3600)), java.lang.Long.valueOf((jCoerceAtLeast / j) % j), java.lang.Long.valueOf(jCoerceAtLeast % j)}, 3));
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            return str;
        }
        kotlin.jvm.internal.StringCompanionObject stringCompanionObject2 = kotlin.jvm.internal.StringCompanionObject.INSTANCE;
        long j2 = 60;
        java.lang.String str2 = java.lang.String.format(java.util.Locale.ROOT, "%d:%02d", java.util.Arrays.copyOf(new java.lang.Object[]{java.lang.Long.valueOf(jCoerceAtLeast / j2), java.lang.Long.valueOf(jCoerceAtLeast % j2)}, 2));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
        return str2;
    }

    public final com.shilapi.xcertplay.airplay.VideoInCar.PlayerState state() {
        androidx.media3.exoplayer.ExoPlayer exoPlayer = this.player;
        androidx.media3.exoplayer.ExoPlayer exoPlayer2 = null;
        if (exoPlayer == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("player");
            exoPlayer = null;
        }
        java.lang.Long lValueOf = java.lang.Long.valueOf(exoPlayer.getDuration());
        if (lValueOf.longValue() == -9223372036854775807L) {
            lValueOf = null;
        }
        long jCoerceAtLeast = lValueOf != null ? kotlin.ranges.RangesKt.coerceAtLeast(lValueOf.longValue(), 0L) : 0L;
        boolean z = this.prepared;
        androidx.media3.exoplayer.ExoPlayer exoPlayer3 = this.player;
        if (exoPlayer3 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("player");
            exoPlayer3 = null;
        }
        boolean zIsPlaying = exoPlayer3.isPlaying();
        androidx.media3.exoplayer.ExoPlayer exoPlayer4 = this.player;
        if (exoPlayer4 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("player");
            exoPlayer4 = null;
        }
        double currentPosition = exoPlayer4.getCurrentPosition() / 1000.0d;
        double d = jCoerceAtLeast / 1000.0d;
        androidx.media3.exoplayer.ExoPlayer exoPlayer5 = this.player;
        if (exoPlayer5 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("player");
        } else {
            exoPlayer2 = exoPlayer5;
        }
        return new com.shilapi.xcertplay.airplay.VideoInCar.PlayerState(z, zIsPlaying, currentPosition, d, exoPlayer2.getBufferedPosition() / 1000.0d);
    }

    public final void load() {
        java.lang.String url = com.shilapi.xcertplay.CarPlayVideo.INSTANCE.getUrl();
        if (url == null || kotlin.jvm.internal.Intrinsics.areEqual(url, this.loadedUrl)) {
            return;
        }
        this.loadedUrl = url;
        this.prepared = false;
        this.encryptionLogged = false;
        java.lang.String scheme = android.net.Uri.parse(url).getScheme();
        if (scheme == null) {
            scheme = com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO;
        }
        com.shilapi.xcertplay.DiagnosticLog.i("DiPlay-Video", "loading video scheme=" + scheme + " " + fpPlaybackNetBrief());
        androidx.media3.common.MediaItem.Builder uri = new androidx.media3.common.MediaItem.Builder().setUri(url);
        if (com.shilapi.xcertplay.CarPlayVideo.INSTANCE.fpFetchStreaming()) {
            uri.setMimeType("application/x-mpegURL");
        }
        androidx.media3.common.MediaItem mediaItemBuild = uri.build();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(mediaItemBuild, "build(...)");
        androidx.media3.exoplayer.ExoPlayer exoPlayer = this.player;
        androidx.media3.exoplayer.ExoPlayer exoPlayer2 = null;
        if (exoPlayer == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("player");
            exoPlayer = null;
        }
        java.lang.Integer numFpFetchQueuedJumpMs = com.shilapi.xcertplay.CarPlayVideo.INSTANCE.fpFetchQueuedJumpMs();
        exoPlayer.setMediaItem(mediaItemBuild, numFpFetchQueuedJumpMs != null ? numFpFetchQueuedJumpMs.intValue() : com.shilapi.xcertplay.CarPlayVideo.INSTANCE.fpFetchLaunchMs());
        com.shilapi.xcertplay.CarPlayVideo.INSTANCE.fpAssignQueuedJumpMs(null);
        androidx.media3.exoplayer.ExoPlayer exoPlayer3 = this.player;
        if (exoPlayer3 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("player");
        } else {
            exoPlayer2 = exoPlayer3;
        }
        exoPlayer2.prepare();
        fpCommitFreq();
    }

    public final void fpCommitFreq() {
        androidx.media3.exoplayer.ExoPlayer exoPlayer = this.player;
        android.view.View view = null;
        if (exoPlayer == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("player");
            exoPlayer = null;
        }
        exoPlayer.setPlayWhenReady(com.shilapi.xcertplay.CarPlayVideo.INSTANCE.getPlaying());
        android.view.View view2 = this.controls;
        if (view2 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("controls");
        } else {
            view = view2;
        }
        if (view.getVisibility() == 0) {
            fpPatchStreamHold();
        }
    }

    public final void skip(int deltaMillis) {
        if (this.prepared) {
            androidx.media3.exoplayer.ExoPlayer exoPlayer = this.player;
            androidx.media3.exoplayer.ExoPlayer exoPlayer2 = null;
            if (exoPlayer == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("player");
                exoPlayer = null;
            }
            java.lang.Long lValueOf = java.lang.Long.valueOf(exoPlayer.getDuration());
            if (lValueOf.longValue() == -9223372036854775807L) {
                lValueOf = null;
            }
            long jLongValue = lValueOf != null ? lValueOf.longValue() : Long.MAX_VALUE;
            androidx.media3.exoplayer.ExoPlayer exoPlayer3 = this.player;
            if (exoPlayer3 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("player");
                exoPlayer3 = null;
            }
            androidx.media3.exoplayer.ExoPlayer exoPlayer4 = this.player;
            if (exoPlayer4 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("player");
            } else {
                exoPlayer2 = exoPlayer4;
            }
            exoPlayer3.seekTo(kotlin.ranges.RangesKt.coerceIn(exoPlayer2.getCurrentPosition() + ((long) deltaMillis), 0L, jLongValue));
        }
    }

    public final void fpCommitJump() {
        java.lang.Integer numFpFetchQueuedJumpMs = com.shilapi.xcertplay.CarPlayVideo.INSTANCE.fpFetchQueuedJumpMs();
        if (numFpFetchQueuedJumpMs != null) {
            int iIntValue = numFpFetchQueuedJumpMs.intValue();
            androidx.media3.exoplayer.ExoPlayer exoPlayer = this.player;
            if (exoPlayer == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("player");
                exoPlayer = null;
            }
            exoPlayer.seekTo(iIntValue);
            com.shilapi.xcertplay.CarPlayVideo.INSTANCE.fpAssignQueuedJumpMs(null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void fpTraceEncryption() {
        java.lang.String str;
        java.lang.String scheme;
        java.util.ArrayList arrayList;
        if (this.encryptionLogged) {
            return;
        }
        androidx.media3.exoplayer.ExoPlayer exoPlayer = this.player;
        if (exoPlayer == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("player");
            exoPlayer = null;
        }
        java.lang.Object currentManifest = exoPlayer.getCurrentManifest();
        androidx.media3.exoplayer.hls.HlsManifest hlsManifest = currentManifest instanceof androidx.media3.exoplayer.hls.HlsManifest ? (androidx.media3.exoplayer.hls.HlsManifest) currentManifest : null;
        if (hlsManifest == null) {
            return;
        }
        this.encryptionLogged = true;
        androidx.media3.exoplayer.hls.playlist.HlsMediaPlaylist hlsMediaPlaylist = hlsManifest.mediaPlaylist;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(hlsMediaPlaylist, "mediaPlaylist");
        java.util.List list = hlsMediaPlaylist.segments;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(list, "segments");
        java.util.Iterator it = list.iterator();
        do {
            if (!it.hasNext()) {
                str = null;
                break;
            }
            str = ((androidx.media3.exoplayer.hls.playlist.HlsMediaPlaylist.Segment) it.next()).fullSegmentEncryptionKeyUri;
        } while (str == null);
        if (str != null) {
            scheme = android.net.Uri.parse(str).getScheme();
            if (scheme == null) {
                scheme = "relative";
            }
        } else {
            scheme = null;
        }
        androidx.media3.common.DrmInitData drmInitData = hlsMediaPlaylist.protectionSchemes;
        if (drmInitData != null) {
            java.lang.Iterable iterableUntil = kotlin.ranges.RangesKt.until(0, drmInitData.schemeDataCount);
            java.util.ArrayList arrayList2 = new java.util.ArrayList(kotlin.collections.CollectionsKt.collectionSizeOrDefault(iterableUntil, 10));
            kotlin.collections.IntIterator it2 = iterableUntil.iterator();
            while (it2.hasNext()) {
                arrayList2.add(drmInitData.get(it2.nextInt()).uuid);
            }
            arrayList = arrayList2;
        } else {
            arrayList = null;
        }
        java.util.List list2 = hlsManifest.multivariantPlaylist.sessionKeyDrmInitData;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(list2, "sessionKeyDrmInitData");
        java.util.List list3 = list2;
        java.util.ArrayList arrayList3 = new java.util.ArrayList(kotlin.collections.CollectionsKt.collectionSizeOrDefault(list3, 10));
        java.util.Iterator it3 = list3.iterator();
        while (it3.hasNext()) {
            arrayList3.add(((androidx.media3.common.DrmInitData) it3.next()).schemeType);
        }
        java.util.ArrayList arrayList4 = arrayList3;
        androidx.media3.common.DrmInitData drmInitData2 = hlsMediaPlaylist.protectionSchemes;
        java.lang.String str2 = drmInitData2 != null ? drmInitData2.schemeType : null;
        com.shilapi.xcertplay.DiagnosticLog.i("DiPlay-Video", "HLS encryption aes128KeyScheme=" + scheme + " sampleAesSchemeType=" + str2 + " drmUuids=" + arrayList + " sessionKeys=" + arrayList4 + " segments=" + hlsMediaPlaylist.segments.size());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final java.lang.Throwable causes$lambda$33(java.lang.Throwable th) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(th, com.shilapi.xcertplay.AppLocale.ITALIAN);
        return th.getCause();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final java.lang.String fpOpCauses(java.lang.Throwable th) {
        return kotlin.sequences.SequencesKt.joinToString$default(kotlin.sequences.SequencesKt.take(kotlin.sequences.SequencesKt.generateSequence(th, new kotlin.jvm.functions.Function1() { // from class: com.shilapi.xcertplay.CarPlayVideoActivity$$ExternalSyntheticLambda3
            public final java.lang.Object invoke(java.lang.Object obj) {
                return com.shilapi.xcertplay.CarPlayVideoActivity.causes$lambda$33((java.lang.Throwable) obj);
            }
        }), 4), " <- ", (java.lang.CharSequence) null, (java.lang.CharSequence) null, 0, (java.lang.CharSequence) null, new kotlin.jvm.functions.Function1() { // from class: com.shilapi.xcertplay.CarPlayVideoActivity$$ExternalSyntheticLambda4
            public final java.lang.Object invoke(java.lang.Object obj) {
                return com.shilapi.xcertplay.CarPlayVideoActivity.causes$lambda$34((java.lang.Throwable) obj);
            }
        }, 30, (java.lang.Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final java.lang.CharSequence causes$lambda$34(java.lang.Throwable th) {
        java.lang.String strReplace;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(th, com.shilapi.xcertplay.AppLocale.ITALIAN);
        java.lang.String simpleName = th.getClass().getSimpleName();
        java.lang.String message = th.getMessage();
        if (message != null) {
            strReplace = new kotlin.text.Regex("\\w+://\\S+").replace(message, "<url>");
        } else {
            strReplace = null;
        }
        return simpleName + "(" + strReplace + ")";
    }

    private final java.lang.String fpPlaybackNetBrief() {
        android.net.ConnectivityManager connectivityManager = (android.net.ConnectivityManager) getSystemService(android.net.ConnectivityManager.class);
        android.net.Network activeNetwork = connectivityManager != null ? connectivityManager.getActiveNetwork() : null;
        android.net.NetworkCapabilities networkCapabilities = activeNetwork != null ? connectivityManager.getNetworkCapabilities(activeNetwork) : null;
        if (activeNetwork == null || networkCapabilities == null) {
            return "network=none";
        }
        java.util.List listCreateListBuilder = kotlin.collections.CollectionsKt.createListBuilder();
        if (networkCapabilities.hasTransport(1)) {
            listCreateListBuilder.add("wifi");
        }
        if (networkCapabilities.hasTransport(0)) {
            listCreateListBuilder.add("cellular");
        }
        if (networkCapabilities.hasTransport(3)) {
            listCreateListBuilder.add("ethernet");
        }
        if (networkCapabilities.hasTransport(4)) {
            listCreateListBuilder.add("vpn");
        }
        java.util.List listBuild = kotlin.collections.CollectionsKt.build(listCreateListBuilder);
        if (listBuild.isEmpty()) {
            listBuild = kotlin.collections.CollectionsKt.listOf("other");
        }
        return "network=" + kotlin.collections.CollectionsKt.joinToString$default(listBuild, "+", (java.lang.CharSequence) null, (java.lang.CharSequence) null, 0, (java.lang.CharSequence) null, (kotlin.jvm.functions.Function1) null, 62, (java.lang.Object) null) + " internet=" + networkCapabilities.hasCapability(12) + " validated=" + networkCapabilities.hasCapability(16);
    }

    @Override // android.app.Activity
    protected void onDestroy() {
        java.lang.Integer numValueOf;
        this.main.removeCallbacks(this.hideControls);
        this.main.removeCallbacks(this.tick);
        androidx.media3.exoplayer.ExoPlayer exoPlayer = null;
        if (com.shilapi.xcertplay.CarPlayVideo.INSTANCE.getActivity() == this) {
            com.shilapi.xcertplay.CarPlayVideo.INSTANCE.setActivity(null);
            com.shilapi.xcertplay.CarPlayVideo carPlayVideo = com.shilapi.xcertplay.CarPlayVideo.INSTANCE;
            if (this.prepared) {
                androidx.media3.exoplayer.ExoPlayer exoPlayer2 = this.player;
                if (exoPlayer2 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("player");
                    exoPlayer2 = null;
                }
                numValueOf = java.lang.Integer.valueOf((int) exoPlayer2.getCurrentPosition());
            } else {
                numValueOf = null;
            }
            carPlayVideo.fpOpOnPlayerClosed(numValueOf);
        }
        androidx.media3.exoplayer.ExoPlayer exoPlayer3 = this.player;
        if (exoPlayer3 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("player");
        } else {
            exoPlayer = exoPlayer3;
        }
        exoPlayer.release();
        super.onDestroy();
    }

    private final int dp(int value) {
        return kotlin.math.MathKt.roundToInt(value * getResources().getDisplayMetrics().density);
    }

    /* JADX INFO: compiled from: CarPlayVideoActivity.kt */
    @kotlin.Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lcom/shilapi/xcertplay/CarPlayVideoActivity$Companion;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", "TAG", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "CONTROLS_MILLIS", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "TICK_MILLIS", "common"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}
