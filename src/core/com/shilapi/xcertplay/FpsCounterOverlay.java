package com.shilapi.xcertplay;

/* JADX INFO: compiled from: FpsCounterOverlay.kt */
@kotlin.Metadata(d1 = {"\u0000M\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0014\b\u0000\u0018\u0000 \u001c2\u00020\u0001:\u0001\u001cB'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u000e\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0007¢\u0006\u0004\b\t\u0010\nJ\u0006\u0010\u0016\u001a\u00020\u0017J\u0006\u0010\u0018\u001a\u00020\u0017J\u0012\u0010\u0019\u001a\u00020\u00172\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u000f\u001a\u00020\u0010¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0010\u0010\u0013\u001a\u00020\u0014X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0015¨\u0006\u001d"}, d2 = {"Lcom/shilapi/xcertplay/FpsCounterOverlay;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "context", "Landroid/content/Context;", "handler", "Landroid/os/Handler;", "counters", "Lkotlin/Function0;", "Lcom/shilapi/xcertplay/media/LiveVideoCounters;", "<init>", "(Landroid/content/Context;Landroid/os/Handler;Lkotlin/jvm/functions/Function0;)V", "meter", "Lcom/shilapi/xcertplay/media/LiveVideoMeter;", "density", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "view", "Landroid/widget/TextView;", "getView", "()Landroid/widget/TextView;", "tick", "com/shilapi/xcertplay/FpsCounterOverlay$tick$1", "Lcom/shilapi/xcertplay/FpsCounterOverlay$tick$1;", "start", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "stop", "show", "reading", "Lcom/shilapi/xcertplay/media/LiveVideoReading;", "Companion", "common"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class FpsCounterOverlay {
    private static final com.shilapi.xcertplay.FpsCounterOverlay.Companion Companion = new com.shilapi.xcertplay.FpsCounterOverlay.Companion(null);

    @java.lang.Deprecated
    public static final long INTERVAL_MS = 500;
    private final kotlin.jvm.functions.Function0<com.shilapi.xcertplay.media.LiveVideoCounters> counters;
    private final float density;
    private final android.os.Handler handler;
    private final com.shilapi.xcertplay.media.LiveVideoMeter meter;
    private final com.shilapi.xcertplay.FpsCounterOverlay$tick$1 tick;
    private final android.widget.TextView view;

    /* JADX WARN: Type inference failed for: r3v13, types: [com.shilapi.xcertplay.FpsCounterOverlay$tick$1] */
    public FpsCounterOverlay(android.content.Context context, android.os.Handler handler, kotlin.jvm.functions.Function0<com.shilapi.xcertplay.media.LiveVideoCounters> function0) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(handler, "handler");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(function0, "counters");
        this.handler = handler;
        this.counters = function0;
        this.meter = new com.shilapi.xcertplay.media.LiveVideoMeter();
        float f = context.getResources().getDisplayMetrics().density;
        this.density = f;
        android.widget.TextView textView = new android.widget.TextView(context);
        textView.setTypeface(android.graphics.Typeface.create(android.graphics.Typeface.MONOSPACE, 1));
        textView.setTextSize(14.0f);
        textView.setLineSpacing(0.0f, 1.1f);
        int i = (int) (10 * f);
        int i2 = (int) (6 * f);
        textView.setPadding(i, i2, i, i2);
        android.graphics.drawable.GradientDrawable gradientDrawable = new android.graphics.drawable.GradientDrawable();
        gradientDrawable.setColor(-1728053248);
        gradientDrawable.setCornerRadius(8 * f);
        textView.setBackground(gradientDrawable);
        textView.setClickable(false);
        textView.setFocusable(false);
        textView.setImportantForAccessibility(2);
        textView.setVisibility(8);
        this.view = textView;
        this.tick = new java.lang.Runnable() { // from class: com.shilapi.xcertplay.FpsCounterOverlay$tick$1
            @Override // java.lang.Runnable
            public void run() {
                com.shilapi.xcertplay.FpsCounterOverlay fpsCounterOverlay = this.this$0;
                fpsCounterOverlay.show(fpsCounterOverlay.meter.update((com.shilapi.xcertplay.media.LiveVideoCounters) this.this$0.counters.invoke(), java.lang.System.nanoTime()));
                this.this$0.handler.postDelayed(this, 500L);
            }
        };
    }

    public final android.widget.TextView getView() {
        return this.view;
    }

    public final void start() {
        this.handler.removeCallbacks(this.tick);
        this.meter.reset();
        show(null);
        this.view.setVisibility(0);
        this.handler.post(this.tick);
    }

    public final void stop() {
        this.handler.removeCallbacks(this.tick);
        this.view.setVisibility(8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void show(com.shilapi.xcertplay.media.LiveVideoReading reading) {
        android.content.Context context = this.view.getContext();
        if (reading == null) {
            this.view.setText(context.getString(com.shilapi.xcertplay.host.R.string.fps_counter_waiting));
            this.view.setTextColor(-1);
        } else {
            java.lang.String string = reading.getDecodeMillis() >= 0 ? context.getString(com.shilapi.xcertplay.host.R.string.fps_counter_millis, java.lang.Integer.valueOf(reading.getDecodeMillis())) : context.getString(com.shilapi.xcertplay.host.R.string.fps_counter_no_value);
            kotlin.jvm.internal.Intrinsics.checkNotNull(string);
            this.view.setText(context.getString(com.shilapi.xcertplay.host.R.string.fps_counter_text, java.lang.Integer.valueOf(reading.getShownFps()), java.lang.Integer.valueOf(reading.getReceivedFps()), string));
            this.view.setTextColor(com.shilapi.xcertplay.FpsCounterOverlayKt.fpFpsCounterTint(reading.getShownFps()));
        }
    }

    /* JADX INFO: compiled from: FpsCounterOverlay.kt */
    @kotlin.Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lcom/shilapi/xcertplay/FpsCounterOverlay$Companion;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", "INTERVAL_MS", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "common"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}
