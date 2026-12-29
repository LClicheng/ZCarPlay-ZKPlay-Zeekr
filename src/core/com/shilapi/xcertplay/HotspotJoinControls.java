package com.shilapi.xcertplay;

/* JADX INFO: compiled from: HotspotJoinControls.kt */
@kotlin.Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001:\u0002'(Bo\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u0005\u0012\u0014\b\u0002\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\f\u0012 \b\u0002\u0010\u000f\u001a\u001a\u0012\u0004\u0012\u00020\r\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\u0005\u0012\u0004\u0012\u00020\u00110\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u0006\u0010\u001a\u001a\u00020\u0015J\b\u0010\u001b\u001a\u00020\nH\u0002J\u0010\u0010\u001c\u001a\u00020\n2\u0006\u0010\u001d\u001a\u00020\u001eH\u0002J\u0010\u0010\u001f\u001a\u00020\n2\u0006\u0010\u001d\u001a\u00020\u001eH\u0002J\u0006\u0010 \u001a\u00020\nJ\u0010\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020\"H\u0002J\u0010\u0010$\u001a\u00020\"2\u0006\u0010%\u001a\u00020&H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\fX\u0082\u0004¢\u0006\u0002\n\u0000R&\u0010\u000f\u001a\u001a\u0012\u0004\u0012\u00020\r\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\u0005\u0012\u0004\u0012\u00020\u00110\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006)"}, d2 = {"Lcom/shilapi/xcertplay/HotspotJoinControls;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "activity", "Landroid/app/Activity;", "sessionActive", "Lkotlin/Function0;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "backend", "Lcom/shilapi/xcertplay/HotspotJoinControls$Backend;", "beforeAction", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "labelFactory", "Lkotlin/Function1;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "Landroid/widget/TextView;", "buttonFactory", "Lkotlin/Function2;", "Landroid/widget/Button;", "<init>", "(Landroid/app/Activity;Lkotlin/jvm/functions/Function0;Lcom/shilapi/xcertplay/HotspotJoinControls$Backend;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;)V", "root", "Landroid/widget/LinearLayout;", "result", "Lcom/shilapi/xcertplay/network/HotspotJoinRepair$Result;", "busy", "closed", "build", "display", "confirm", "action", "Lcom/shilapi/xcertplay/network/HotspotJoinRepair$Action;", "run", "close", "dp", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "value", "message", "code", "Lcom/shilapi/xcertplay/network/HotspotJoinRepair$Code;", "Backend", "AndroidBackend", "common"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class HotspotJoinControls {
    private final android.app.Activity activity;
    private final com.shilapi.xcertplay.HotspotJoinControls.Backend backend;
    private final kotlin.jvm.functions.Function0<kotlin.Unit> beforeAction;
    private boolean busy;
    private final kotlin.jvm.functions.Function2<java.lang.String, kotlin.jvm.functions.Function0<kotlin.Unit>, android.widget.Button> buttonFactory;
    private volatile boolean closed;
    private final kotlin.jvm.functions.Function1<java.lang.String, android.widget.TextView> labelFactory;
    private com.shilapi.xcertplay.network.HotspotJoinRepair.Result result;
    private android.widget.LinearLayout root;
    private final kotlin.jvm.functions.Function0<java.lang.Boolean> sessionActive;

    /* JADX INFO: compiled from: HotspotJoinControls.kt */
    @kotlin.Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u001a\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H&J\u0016\u0010\b\u001a\u00020\t2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u000bH&J\b\u0010\f\u001a\u00020\tH&¨\u0006\rÀ\u0006\u0003"}, d2 = {"Lcom/shilapi/xcertplay/HotspotJoinControls$Backend;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "run", "Lcom/shilapi/xcertplay/network/HotspotJoinRepair$Result;", "action", "Lcom/shilapi/xcertplay/network/HotspotJoinRepair$Action;", "token", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "execute", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "block", "Lkotlin/Function0;", "cancel", "common"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface Backend {
        void cancel();

        void execute(kotlin.jvm.functions.Function0<kotlin.Unit> block);

        com.shilapi.xcertplay.network.HotspotJoinRepair.Result run(com.shilapi.xcertplay.network.HotspotJoinRepair.Action action, java.lang.String token);
    }

    /* JADX INFO: compiled from: HotspotJoinControls.kt */
    @kotlin.Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[com.shilapi.xcertplay.network.HotspotJoinRepair.Code.values().length];
            try {
                iArr[com.shilapi.xcertplay.network.HotspotJoinRepair.Code.READY.ordinal()] = 1;
            } catch (java.lang.NoSuchFieldError unused) {
            }
            try {
                iArr[com.shilapi.xcertplay.network.HotspotJoinRepair.Code.ALREADY_PRESENT.ordinal()] = 2;
            } catch (java.lang.NoSuchFieldError unused2) {
            }
            try {
                iArr[com.shilapi.xcertplay.network.HotspotJoinRepair.Code.APPLIED.ordinal()] = 3;
            } catch (java.lang.NoSuchFieldError unused3) {
            }
            try {
                iArr[com.shilapi.xcertplay.network.HotspotJoinRepair.Code.RESTORED.ordinal()] = 4;
            } catch (java.lang.NoSuchFieldError unused4) {
            }
            try {
                iArr[com.shilapi.xcertplay.network.HotspotJoinRepair.Code.UNSUPPORTED.ordinal()] = 5;
            } catch (java.lang.NoSuchFieldError unused5) {
            }
            try {
                iArr[com.shilapi.xcertplay.network.HotspotJoinRepair.Code.HOTSPOT_ON.ordinal()] = 6;
            } catch (java.lang.NoSuchFieldError unused6) {
            }
            try {
                iArr[com.shilapi.xcertplay.network.HotspotJoinRepair.Code.UNKNOWN_STATE.ordinal()] = 7;
            } catch (java.lang.NoSuchFieldError unused7) {
            }
            try {
                iArr[com.shilapi.xcertplay.network.HotspotJoinRepair.Code.DRIFT.ordinal()] = 8;
            } catch (java.lang.NoSuchFieldError unused8) {
            }
            try {
                iArr[com.shilapi.xcertplay.network.HotspotJoinRepair.Code.FIRMWARE_CHANGED.ordinal()] = 9;
            } catch (java.lang.NoSuchFieldError unused9) {
            }
            try {
                iArr[com.shilapi.xcertplay.network.HotspotJoinRepair.Code.CANCELLED.ordinal()] = 10;
            } catch (java.lang.NoSuchFieldError unused10) {
            }
            try {
                iArr[com.shilapi.xcertplay.network.HotspotJoinRepair.Code.FAILED_ROLLED_BACK.ordinal()] = 11;
            } catch (java.lang.NoSuchFieldError unused11) {
            }
            try {
                iArr[com.shilapi.xcertplay.network.HotspotJoinRepair.Code.BUSY.ordinal()] = 12;
            } catch (java.lang.NoSuchFieldError unused12) {
            }
            try {
                iArr[com.shilapi.xcertplay.network.HotspotJoinRepair.Code.ADB_OFF.ordinal()] = 13;
            } catch (java.lang.NoSuchFieldError unused13) {
            }
            try {
                iArr[com.shilapi.xcertplay.network.HotspotJoinRepair.Code.NOT_APPROVED.ordinal()] = 14;
            } catch (java.lang.NoSuchFieldError unused14) {
            }
            try {
                iArr[com.shilapi.xcertplay.network.HotspotJoinRepair.Code.PAIRING_ONLY.ordinal()] = 15;
            } catch (java.lang.NoSuchFieldError unused15) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public HotspotJoinControls(android.app.Activity activity, kotlin.jvm.functions.Function0<java.lang.Boolean> function0, com.shilapi.xcertplay.HotspotJoinControls.Backend backend, kotlin.jvm.functions.Function0<kotlin.Unit> function1, kotlin.jvm.functions.Function1<? super java.lang.String, ? extends android.widget.TextView> function2, kotlin.jvm.functions.Function2<? super java.lang.String, ? super kotlin.jvm.functions.Function0<kotlin.Unit>, ? extends android.widget.Button> function3) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(activity, "activity");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(function0, "sessionActive");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(backend, "backend");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(function1, "beforeAction");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(function2, "labelFactory");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(function3, "buttonFactory");
        this.activity = activity;
        this.sessionActive = function0;
        this.backend = backend;
        this.beforeAction = function1;
        this.labelFactory = function2;
        this.buttonFactory = function3;
    }

    public /* synthetic */ HotspotJoinControls(final android.app.Activity activity, kotlin.jvm.functions.Function0 function0, com.shilapi.xcertplay.HotspotJoinControls.AndroidBackend androidBackend, kotlin.jvm.functions.Function0 function1, kotlin.jvm.functions.Function1 function2, kotlin.jvm.functions.Function2 function3, int i, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this(activity, function0, (i & 4) != 0 ? new com.shilapi.xcertplay.HotspotJoinControls.AndroidBackend(activity) : androidBackend, (i & 8) != 0 ? new kotlin.jvm.functions.Function0() { // from class: com.shilapi.xcertplay.HotspotJoinControls$$ExternalSyntheticLambda4
            public final java.lang.Object invoke() {
                return kotlin.Unit.INSTANCE;
            }
        } : function1, (i & 16) != 0 ? new kotlin.jvm.functions.Function1() { // from class: com.shilapi.xcertplay.HotspotJoinControls$$ExternalSyntheticLambda5
            public final java.lang.Object invoke(java.lang.Object obj) {
                return com.shilapi.xcertplay.HotspotJoinControls._init_$lambda$2(activity, (java.lang.String) obj);
            }
        } : function2, (i & 32) != 0 ? new kotlin.jvm.functions.Function2() { // from class: com.shilapi.xcertplay.HotspotJoinControls$$ExternalSyntheticLambda6
            public final java.lang.Object invoke(java.lang.Object obj, java.lang.Object obj2) {
                return com.shilapi.xcertplay.HotspotJoinControls._init_$lambda$5(activity, (java.lang.String) obj, (kotlin.jvm.functions.Function0) obj2);
            }
        } : function3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final android.widget.TextView _init_$lambda$2(android.app.Activity activity, java.lang.String str) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, com.shilapi.xcertplay.AppLocale.ITALIAN);
        android.widget.TextView textView = new android.widget.TextView(activity);
        textView.setText(str);
        textView.setTextSize(15.0f);
        return textView;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final android.widget.Button _init_$lambda$5(android.app.Activity activity, java.lang.String str, final kotlin.jvm.functions.Function0 function0) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "title");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(function0, "click");
        android.widget.Button button = new android.widget.Button(activity);
        button.setText(str);
        button.setOnClickListener(new android.view.View.OnClickListener() { // from class: com.shilapi.xcertplay.HotspotJoinControls$$ExternalSyntheticLambda10
            @Override // android.view.View.OnClickListener
            public final void onClick(android.view.View view) {
                function0.invoke();
            }
        });
        return button;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: HotspotJoinControls.kt */
    @kotlin.Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012H\u0016J\u0016\u0010\u0013\u001a\u00020\u00142\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u0016H\u0016J\b\u0010\u0017\u001a\u00020\u0014H\u0016R\u0016\u0010\u0006\u001a\n \b*\u0004\u0018\u00010\u00070\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"Lcom/shilapi/xcertplay/HotspotJoinControls$AndroidBackend;", "Lcom/shilapi/xcertplay/HotspotJoinControls$Backend;", "activity", "Landroid/app/Activity;", "<init>", "(Landroid/app/Activity;)V", "app", "Landroid/content/Context;", "kotlin.jvm.PlatformType", "repair", "Lcom/shilapi/xcertplay/network/HotspotJoinRepair;", com.shilapi.xcertplay.network.WifiScanPauseSession.CANCELLED, "Ljava/util/concurrent/atomic/AtomicBoolean;", "run", "Lcom/shilapi/xcertplay/network/HotspotJoinRepair$Result;", "action", "Lcom/shilapi/xcertplay/network/HotspotJoinRepair$Action;", "token", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "execute", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "block", "Lkotlin/Function0;", "cancel", "common"}, k = 1, mv = {2, 2, 0}, xi = 48)
    static final class AndroidBackend implements com.shilapi.xcertplay.HotspotJoinControls.Backend {
        private final android.content.Context app;
        private final java.util.concurrent.atomic.AtomicBoolean cancelled;
        private volatile com.shilapi.xcertplay.network.HotspotJoinRepair repair;

        public AndroidBackend(android.app.Activity activity) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(activity, "activity");
            this.app = activity.getApplicationContext();
            this.cancelled = new java.util.concurrent.atomic.AtomicBoolean();
        }

        @Override // com.shilapi.xcertplay.HotspotJoinControls.Backend
        public com.shilapi.xcertplay.network.HotspotJoinRepair.Result run(com.shilapi.xcertplay.network.HotspotJoinRepair.Action action, java.lang.String token) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(action, "action");
            com.shilapi.xcertplay.network.HotspotJoinRepair hotspotJoinRepair = new com.shilapi.xcertplay.network.HotspotJoinRepair();
            this.repair = hotspotJoinRepair;
            if (this.cancelled.get()) {
                hotspotJoinRepair.cancel();
            }
            try {
                android.content.Context context = this.app;
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(context, "app");
                return hotspotJoinRepair.run(context, action, token);
            } finally {
                this.repair = null;
            }
        }

        @Override // com.shilapi.xcertplay.HotspotJoinControls.Backend
        public void execute(final kotlin.jvm.functions.Function0<kotlin.Unit> block) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(block, "block");
            this.cancelled.set(false);
            new java.lang.Thread(new java.lang.Runnable() { // from class: com.shilapi.xcertplay.HotspotJoinControls$AndroidBackend$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    block.invoke();
                }
            }, "diplay-hotspot-join").start();
        }

        @Override // com.shilapi.xcertplay.HotspotJoinControls.Backend
        public void cancel() {
            this.cancelled.set(true);
            com.shilapi.xcertplay.network.HotspotJoinRepair hotspotJoinRepair = this.repair;
            if (hotspotJoinRepair != null) {
                hotspotJoinRepair.cancel();
            }
        }
    }

    public final android.widget.LinearLayout build() {
        android.widget.LinearLayout linearLayout = new android.widget.LinearLayout(this.activity);
        linearLayout.setOrientation(1);
        this.root = linearLayout;
        display();
        return linearLayout;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0039  */
    /* JADX WARN: Code duplicated, block: B:15:0x003e  */
    /* JADX WARN: Code duplicated, block: B:18:0x0043  */
    /* JADX WARN: Code duplicated, block: B:25:0x005c  */
    /* JADX WARN: Code duplicated, block: B:27:0x0062  */
    /* JADX WARN: Code duplicated, block: B:30:0x0070  */
    /* JADX WARN: Code duplicated, block: B:32:? A[RETURN, SYNTHETIC] */
    private final void display() {
        int iMessage;
        com.shilapi.xcertplay.network.HotspotJoinRepair.Result result;
        com.shilapi.xcertplay.network.HotspotJoinRepair.Code code;
        com.shilapi.xcertplay.network.HotspotJoinRepair.Result result2;
        com.shilapi.xcertplay.network.HotspotJoinRepair.Result result3;
        android.widget.LinearLayout linearLayout = this.root;
        if (linearLayout == null) {
            return;
        }
        linearLayout.removeAllViews();
        display$text(linearLayout, this, com.shilapi.xcertplay.host.R.string.hotspot_join_title);
        display$text(linearLayout, this, com.shilapi.xcertplay.host.R.string.hotspot_join_description);
        if (!this.busy) {
            com.shilapi.xcertplay.network.HotspotJoinRepair.Result result4 = this.result;
            if (result4 != null) {
                iMessage = message(result4.getCode());
            }
            display$button(linearLayout, this, com.shilapi.xcertplay.host.R.string.hotspot_join_check, new kotlin.jvm.functions.Function0() { // from class: com.shilapi.xcertplay.HotspotJoinControls$$ExternalSyntheticLambda0
                public final java.lang.Object invoke() {
                    return com.shilapi.xcertplay.HotspotJoinControls.display$lambda$11(this.f$0);
                }
            });
            result = this.result;
            if (result != null) {
                code = result.getCode();
            } else {
                code = null;
            }
            if (code == com.shilapi.xcertplay.network.HotspotJoinRepair.Code.READY) {
                display$button(linearLayout, this, com.shilapi.xcertplay.host.R.string.hotspot_join_apply, new kotlin.jvm.functions.Function0() { // from class: com.shilapi.xcertplay.HotspotJoinControls$$ExternalSyntheticLambda1
                    public final java.lang.Object invoke() {
                        return com.shilapi.xcertplay.HotspotJoinControls.display$lambda$12(this.f$0);
                    }
                });
            }
            result2 = this.result;
            if (result2 != null && result2.fpFetchRollback()) {
                result3 = this.result;
                if ((result3 != null ? result3.getToken() : null) != null) {
                    display$button(linearLayout, this, com.shilapi.xcertplay.host.R.string.hotspot_join_restore, new kotlin.jvm.functions.Function0() { // from class: com.shilapi.xcertplay.HotspotJoinControls$$ExternalSyntheticLambda2
                        public final java.lang.Object invoke() {
                            return com.shilapi.xcertplay.HotspotJoinControls.display$lambda$13(this.f$0);
                        }
                    });
                }
            }
            if (this.busy) {
                kotlin.jvm.functions.Function2<java.lang.String, kotlin.jvm.functions.Function0<kotlin.Unit>, android.widget.Button> function2 = this.buttonFactory;
                java.lang.String string = this.activity.getString(com.shilapi.xcertplay.host.R.string.cancel);
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                android.view.View view = (android.view.View) function2.invoke(string, new kotlin.jvm.functions.Function0() { // from class: com.shilapi.xcertplay.HotspotJoinControls$$ExternalSyntheticLambda3
                    public final java.lang.Object invoke() {
                        return com.shilapi.xcertplay.HotspotJoinControls.display$lambda$14(this.f$0);
                    }
                });
                android.widget.LinearLayout.LayoutParams layoutParams = new android.widget.LinearLayout.LayoutParams(-1, -2);
                layoutParams.topMargin = dp(8);
                kotlin.Unit unit = kotlin.Unit.INSTANCE;
                linearLayout.addView(view, layoutParams);
            }
        }
        iMessage = com.shilapi.xcertplay.host.R.string.hotspot_join_working;
        display$text(linearLayout, this, iMessage);
        display$button(linearLayout, this, com.shilapi.xcertplay.host.R.string.hotspot_join_check, new kotlin.jvm.functions.Function0() { // from class: com.shilapi.xcertplay.HotspotJoinControls$$ExternalSyntheticLambda0
            public final java.lang.Object invoke() {
                return com.shilapi.xcertplay.HotspotJoinControls.display$lambda$11(this.f$0);
            }
        });
        result = this.result;
        if (result != null) {
            code = result.getCode();
        } else {
            code = null;
        }
        if (code == com.shilapi.xcertplay.network.HotspotJoinRepair.Code.READY) {
            display$button(linearLayout, this, com.shilapi.xcertplay.host.R.string.hotspot_join_apply, new kotlin.jvm.functions.Function0() { // from class: com.shilapi.xcertplay.HotspotJoinControls$$ExternalSyntheticLambda1
                public final java.lang.Object invoke() {
                    return com.shilapi.xcertplay.HotspotJoinControls.display$lambda$12(this.f$0);
                }
            });
        }
        result2 = this.result;
        if (result2 != null) {
            result3 = this.result;
            if ((result3 != null ? result3.getToken() : null) != null) {
                display$button(linearLayout, this, com.shilapi.xcertplay.host.R.string.hotspot_join_restore, new kotlin.jvm.functions.Function0() { // from class: com.shilapi.xcertplay.HotspotJoinControls$$ExternalSyntheticLambda2
                    public final java.lang.Object invoke() {
                        return com.shilapi.xcertplay.HotspotJoinControls.display$lambda$13(this.f$0);
                    }
                });
            }
        }
        if (this.busy) {
            kotlin.jvm.functions.Function2<java.lang.String, kotlin.jvm.functions.Function0<kotlin.Unit>, android.widget.Button> function3 = this.buttonFactory;
            java.lang.String string2 = this.activity.getString(com.shilapi.xcertplay.host.R.string.cancel);
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            android.view.View view2 = (android.view.View) function3.invoke(string2, new kotlin.jvm.functions.Function0() { // from class: com.shilapi.xcertplay.HotspotJoinControls$$ExternalSyntheticLambda3
                public final java.lang.Object invoke() {
                    return com.shilapi.xcertplay.HotspotJoinControls.display$lambda$14(this.f$0);
                }
            });
            android.widget.LinearLayout.LayoutParams layoutParams2 = new android.widget.LinearLayout.LayoutParams(-1, -2);
            layoutParams2.topMargin = dp(8);
            kotlin.Unit unit2 = kotlin.Unit.INSTANCE;
            linearLayout.addView(view2, layoutParams2);
        }
    }

    private static final void display$text(android.widget.LinearLayout linearLayout, com.shilapi.xcertplay.HotspotJoinControls hotspotJoinControls, int i) {
        kotlin.jvm.functions.Function1<java.lang.String, android.widget.TextView> function1 = hotspotJoinControls.labelFactory;
        java.lang.String string = hotspotJoinControls.activity.getString(i);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        java.lang.Object objInvoke = function1.invoke(string);
        android.widget.TextView textView = (android.widget.TextView) objInvoke;
        if (i == com.shilapi.xcertplay.host.R.string.hotspot_join_title) {
            textView.setTextSize(22.0f);
        }
        textView.setPadding(0, hotspotJoinControls.dp(12), 0, hotspotJoinControls.dp(12));
        linearLayout.addView((android.view.View) objInvoke);
    }

    private static final void display$button(android.widget.LinearLayout linearLayout, com.shilapi.xcertplay.HotspotJoinControls hotspotJoinControls, int i, kotlin.jvm.functions.Function0<kotlin.Unit> function0) {
        kotlin.jvm.functions.Function2<java.lang.String, kotlin.jvm.functions.Function0<kotlin.Unit>, android.widget.Button> function2 = hotspotJoinControls.buttonFactory;
        java.lang.String string = hotspotJoinControls.activity.getString(i);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        java.lang.Object objInvoke = function2.invoke(string, function0);
        ((android.widget.Button) objInvoke).setEnabled(!hotspotJoinControls.busy);
        android.widget.LinearLayout.LayoutParams layoutParams = new android.widget.LinearLayout.LayoutParams(-1, -2);
        layoutParams.topMargin = hotspotJoinControls.dp(8);
        kotlin.Unit unit = kotlin.Unit.INSTANCE;
        linearLayout.addView((android.view.View) objInvoke, layoutParams);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.Unit display$lambda$11(com.shilapi.xcertplay.HotspotJoinControls hotspotJoinControls) {
        hotspotJoinControls.run(com.shilapi.xcertplay.network.HotspotJoinRepair.Action.CHECK);
        return kotlin.Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.Unit display$lambda$12(com.shilapi.xcertplay.HotspotJoinControls hotspotJoinControls) {
        hotspotJoinControls.fpOpConfirm(com.shilapi.xcertplay.network.HotspotJoinRepair.Action.APPLY);
        return kotlin.Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.Unit display$lambda$13(com.shilapi.xcertplay.HotspotJoinControls hotspotJoinControls) {
        hotspotJoinControls.fpOpConfirm(com.shilapi.xcertplay.network.HotspotJoinRepair.Action.RESTORE);
        return kotlin.Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.Unit display$lambda$14(com.shilapi.xcertplay.HotspotJoinControls hotspotJoinControls) {
        hotspotJoinControls.backend.cancel();
        return kotlin.Unit.INSTANCE;
    }

    private final void fpOpConfirm(final com.shilapi.xcertplay.network.HotspotJoinRepair.Action action) {
        if (this.busy || this.closed) {
            return;
        }
        if (((java.lang.Boolean) this.sessionActive.invoke()).booleanValue()) {
            com.shilapi.xcertplay.AppDialogsKt.appDialogBuilder(this.activity).setMessage(com.shilapi.xcertplay.host.R.string.hotspot_join_disconnect).setPositiveButton(android.R.string.ok, (android.content.DialogInterface.OnClickListener) null).show();
        } else {
            com.shilapi.xcertplay.AppDialogsKt.appDialogBuilder(this.activity).setTitle(action == com.shilapi.xcertplay.network.HotspotJoinRepair.Action.APPLY ? com.shilapi.xcertplay.host.R.string.hotspot_join_apply : com.shilapi.xcertplay.host.R.string.hotspot_join_restore).setMessage(com.shilapi.xcertplay.host.R.string.hotspot_join_confirm).setPositiveButton(android.R.string.ok, new android.content.DialogInterface.OnClickListener() { // from class: com.shilapi.xcertplay.HotspotJoinControls$$ExternalSyntheticLambda9
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(android.content.DialogInterface dialogInterface, int i) {
                    this.f$0.run(action);
                }
            }).setNegativeButton(com.shilapi.xcertplay.host.R.string.cancel, (android.content.DialogInterface.OnClickListener) null).show();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void run(final com.shilapi.xcertplay.network.HotspotJoinRepair.Action action) {
        if (this.busy || this.closed) {
            return;
        }
        if (action == com.shilapi.xcertplay.network.HotspotJoinRepair.Action.CHECK || !((java.lang.Boolean) this.sessionActive.invoke()).booleanValue()) {
            this.beforeAction.invoke();
            com.shilapi.xcertplay.network.HotspotJoinRepair.Result result = this.result;
            final java.lang.String token = result != null ? result.getToken() : null;
            this.busy = true;
            display();
            this.backend.execute(new kotlin.jvm.functions.Function0() { // from class: com.shilapi.xcertplay.HotspotJoinControls$$ExternalSyntheticLambda8
                public final java.lang.Object invoke() {
                    return com.shilapi.xcertplay.HotspotJoinControls.run$lambda$18(this.f$0, action, token);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.Unit run$lambda$18(final com.shilapi.xcertplay.HotspotJoinControls hotspotJoinControls, com.shilapi.xcertplay.network.HotspotJoinRepair.Action action, java.lang.String str) {
        final com.shilapi.xcertplay.network.HotspotJoinRepair.Result result;
        if (hotspotJoinControls.closed) {
            return kotlin.Unit.INSTANCE;
        }
        try {
            result = hotspotJoinControls.backend.run(action, str);
        } catch (java.lang.Exception unused) {
            result = new com.shilapi.xcertplay.network.HotspotJoinRepair.Result(com.shilapi.xcertplay.network.HotspotJoinRepair.Code.UNKNOWN, null, false, 6, null);
        }
        hotspotJoinControls.activity.runOnUiThread(new java.lang.Runnable() { // from class: com.shilapi.xcertplay.HotspotJoinControls$$ExternalSyntheticLambda7
            @Override // java.lang.Runnable
            public final void run() {
                com.shilapi.xcertplay.HotspotJoinControls.run$lambda$18$lambda$17(this.f$0, result);
            }
        });
        return kotlin.Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void run$lambda$18$lambda$17(com.shilapi.xcertplay.HotspotJoinControls hotspotJoinControls, com.shilapi.xcertplay.network.HotspotJoinRepair.Result result) {
        if (hotspotJoinControls.closed) {
            return;
        }
        hotspotJoinControls.busy = false;
        hotspotJoinControls.result = result;
        hotspotJoinControls.display();
    }

    public final void close() {
        this.closed = true;
        this.backend.cancel();
        this.root = null;
    }

    private final int dp(int value) {
        return (int) (value * this.activity.getResources().getDisplayMetrics().density);
    }

    private final int message(com.shilapi.xcertplay.network.HotspotJoinRepair.Code code) {
        switch (com.shilapi.xcertplay.HotspotJoinControls.WhenMappings.$EnumSwitchMapping$0[code.ordinal()]) {
            case 1:
                return com.shilapi.xcertplay.host.R.string.hotspot_join_ready;
            case 2:
                return com.shilapi.xcertplay.host.R.string.hotspot_join_present;
            case 3:
                return com.shilapi.xcertplay.host.R.string.hotspot_join_applied;
            case 4:
                return com.shilapi.xcertplay.host.R.string.hotspot_join_restored;
            case 5:
                return com.shilapi.xcertplay.host.R.string.hotspot_join_unsupported;
            case 6:
            case 7:
                return com.shilapi.xcertplay.host.R.string.hotspot_join_off_required;
            case 8:
                return com.shilapi.xcertplay.host.R.string.hotspot_join_drift;
            case com.shilapi.xcertplay.transport.NcmTrafficCounter.IPV4_PROTOCOL_OFFSET /* 9 */:
                return com.shilapi.xcertplay.host.R.string.hotspot_join_firmware_changed;
            case 10:
                return com.shilapi.xcertplay.host.R.string.hotspot_join_cancelled;
            case 11:
                return com.shilapi.xcertplay.host.R.string.hotspot_join_failed_restored;
            case 12:
                return com.shilapi.xcertplay.host.R.string.hotspot_join_busy;
            case 13:
            case 14:
            case 15:
                return com.shilapi.xcertplay.host.R.string.hotspot_join_adb_required;
            default:
                return com.shilapi.xcertplay.host.R.string.hotspot_join_recovery;
        }
    }
}
