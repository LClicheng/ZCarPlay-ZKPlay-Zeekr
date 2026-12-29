package com.shilapi.xcertplay.hotspot;

/* JADX INFO: compiled from: HotspotAutoFillSession.kt */
@kotlin.Metadata(d1 = {"\u0000\u009b\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u000b\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000*\u0001-\b\u0000\u0018\u00002\u00020\u0001B¹\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012$\u0010\u0007\u001a \u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\u0005\u0012\u0004\u0012\u00020\f0\b\u0012$\u0010\r\u001a \u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00100\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u000f\u0012\u0006\u0010\u0012\u001a\u00020\u000f\u0012\u0006\u0010\u0013\u001a\u00020\u000f\u0012\u0006\u0010\u0014\u001a\u00020\u000f\u0012\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\n0\u0005\u0012\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0005\u0012\u0012\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u000b0\u0018¢\u0006\u0004\b\u001a\u0010\u001bJ\u0006\u0010/\u001a\u00020\u0000J\b\u00100\u001a\u00020\u000bH\u0002J\b\u00101\u001a\u00020\u000bH\u0002J\u001e\u00102\u001a\u0010\u0012\u0004\u0012\u000204\u0012\u0006\u0012\u0004\u0018\u000105032\u0006\u00106\u001a\u000207H\u0002J\u0018\u00108\u001a\u00020\u000b2\u0006\u00109\u001a\u00020\t2\u0006\u0010:\u001a\u00020\nH\u0002J\u0010\u0010;\u001a\u00020\u000b2\u0006\u0010<\u001a\u00020\u0019H\u0002J\b\u0010=\u001a\u00020\u000bH\u0016J\b\u0010>\u001a\u00020?H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R,\u0010\u0007\u001a \u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\u0005\u0012\u0004\u0012\u00020\f0\bX\u0082\u0004¢\u0006\u0002\n\u0000R,\u0010\r\u001a \u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00100\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\n0\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u000b0\u0018X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u001dX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u001fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020\u001fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\"\u001a\u0004\u0018\u00010#X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010$\u001a\u0004\u0018\u00010%X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010&\u001a\u00020'X\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010(\u001a\u0004\u0018\u00010)X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010*\u001a\u00020+X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010,\u001a\u00020-X\u0082\u0004¢\u0006\u0004\n\u0002\u0010.¨\u0006@"}, d2 = {"Lcom/shilapi/xcertplay/hotspot/HotspotAutoFillSession;", "Ljava/io/Closeable;", "activity", "Landroid/app/Activity;", "dialogBuilderFactory", "Lkotlin/Function0;", "Landroid/app/AlertDialog$Builder;", "buttonFactory", "Lkotlin/Function3;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "Landroid/widget/Button;", "labelFactory", "Lkotlin/Function4;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "Landroid/widget/TextView;", "textColor", "mutedColor", "accentColor", "warningColor", "hasActiveCarPlaySession", "openHotspotPage", "onCredentialsImported", "Lkotlin/Function1;", "Lcom/shilapi/xcertplay/network/CarHotspotSavedCredentials;", "<init>", "(Landroid/app/Activity;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function4;IIIILkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;)V", "mainHandler", "Landroid/os/Handler;", "closed", "Ljava/util/concurrent/atomic/AtomicBoolean;", "iapCancelled", "iapBusy", "dialog", "Landroid/app/Dialog;", "addressDialog", "Landroid/app/AlertDialog;", "panel", "Lcom/shilapi/xcertplay/hotspot/HotspotAutoFillPanel;", "lanEndpoint", "Lcom/shilapi/xcertplay/hotspot/HotspotLanEndpoint;", "lanServer", "Lcom/shilapi/xcertplay/hotspot/HotspotLanAssistServer;", "ipRefreshRunnable", "com/shilapi/xcertplay/hotspot/HotspotAutoFillSession$ipRefreshRunnable$1", "Lcom/shilapi/xcertplay/hotspot/HotspotAutoFillSession$ipRefreshRunnable$1;", "show", "refreshLanQr", "startIap2WifiQuery", "resolveMfiAuthenticator", "Lkotlin/Pair;", "Lcom/shilapi/xcertplay/mfi/MfiAuthenticator;", "Lcom/shilapi/xcertplay/transport/Ch341UsbSession;", "context", "Landroid/content/Context;", "showIapStatus", "message", "warning", "deliverCredentials", "credentials", "close", "currentLocale", "Ljava/util/Locale;", "common"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class HotspotAutoFillSession implements java.io.Closeable {
    private final int accentColor;
    private final android.app.Activity activity;
    private android.app.AlertDialog addressDialog;
    private final kotlin.jvm.functions.Function3<java.lang.String, java.lang.Boolean, kotlin.jvm.functions.Function0<kotlin.Unit>, android.widget.Button> buttonFactory;
    private final java.util.concurrent.atomic.AtomicBoolean closed;
    private android.app.Dialog dialog;
    private final kotlin.jvm.functions.Function0<android.app.AlertDialog.Builder> dialogBuilderFactory;
    private final kotlin.jvm.functions.Function0<java.lang.Boolean> hasActiveCarPlaySession;
    private volatile boolean iapBusy;
    private final java.util.concurrent.atomic.AtomicBoolean iapCancelled;
    private final com.shilapi.xcertplay.hotspot.HotspotAutoFillSession$ipRefreshRunnable$1 ipRefreshRunnable;
    private final kotlin.jvm.functions.Function4<java.lang.String, java.lang.Integer, java.lang.Integer, java.lang.Boolean, android.widget.TextView> labelFactory;
    private com.shilapi.xcertplay.hotspot.HotspotLanEndpoint lanEndpoint;
    private final com.shilapi.xcertplay.hotspot.HotspotLanAssistServer lanServer;
    private final android.os.Handler mainHandler;
    private final int mutedColor;
    private final kotlin.jvm.functions.Function1<com.shilapi.xcertplay.network.CarHotspotSavedCredentials, kotlin.Unit> onCredentialsImported;
    private final kotlin.jvm.functions.Function0<kotlin.Unit> openHotspotPage;
    private com.shilapi.xcertplay.hotspot.HotspotAutoFillPanel panel;
    private final int textColor;
    private final int warningColor;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v4, types: [com.shilapi.xcertplay.hotspot.HotspotAutoFillSession$ipRefreshRunnable$1] */
    public HotspotAutoFillSession(android.app.Activity activity, kotlin.jvm.functions.Function0<? extends android.app.AlertDialog.Builder> function0, kotlin.jvm.functions.Function3<? super java.lang.String, ? super java.lang.Boolean, ? super kotlin.jvm.functions.Function0<kotlin.Unit>, ? extends android.widget.Button> function3, kotlin.jvm.functions.Function4<? super java.lang.String, ? super java.lang.Integer, ? super java.lang.Integer, ? super java.lang.Boolean, ? extends android.widget.TextView> function4, int i, int i2, int i3, int i4, kotlin.jvm.functions.Function0<java.lang.Boolean> function1, kotlin.jvm.functions.Function0<kotlin.Unit> function2, kotlin.jvm.functions.Function1<? super com.shilapi.xcertplay.network.CarHotspotSavedCredentials, kotlin.Unit> function5) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(activity, "activity");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(function0, "dialogBuilderFactory");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(function3, "buttonFactory");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(function4, "labelFactory");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(function1, "hasActiveCarPlaySession");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(function2, "openHotspotPage");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(function5, "onCredentialsImported");
        this.activity = activity;
        this.dialogBuilderFactory = function0;
        this.buttonFactory = function3;
        this.labelFactory = function4;
        this.textColor = i;
        this.mutedColor = i2;
        this.accentColor = i3;
        this.warningColor = i4;
        this.hasActiveCarPlaySession = function1;
        this.openHotspotPage = function2;
        this.onCredentialsImported = function5;
        this.mainHandler = new android.os.Handler(android.os.Looper.getMainLooper());
        this.closed = new java.util.concurrent.atomic.AtomicBoolean(false);
        this.iapCancelled = new java.util.concurrent.atomic.AtomicBoolean(false);
        this.lanServer = new com.shilapi.xcertplay.hotspot.HotspotLanAssistServer(null, new kotlin.jvm.functions.Function0() { // from class: com.shilapi.xcertplay.hotspot.HotspotAutoFillSession$$ExternalSyntheticLambda1
            public final java.lang.Object invoke() {
                return java.lang.Boolean.valueOf(com.shilapi.xcertplay.hotspot.HotspotAutoFillSession.lanServer$lambda$1(this.f$0));
            }
        }, new kotlin.jvm.functions.Function2() { // from class: com.shilapi.xcertplay.hotspot.HotspotAutoFillSession$$ExternalSyntheticLambda2
            public final java.lang.Object invoke(java.lang.Object obj, java.lang.Object obj2) {
                return com.shilapi.xcertplay.hotspot.HotspotAutoFillSession.lanServer$lambda$2(this.f$0, (com.shilapi.xcertplay.network.CarHotspotSavedCredentials) obj, (com.shilapi.xcertplay.hotspot.HotspotLanAssistServer.Source) obj2);
            }
        }, 1, null);
        this.ipRefreshRunnable = new java.lang.Runnable() { // from class: com.shilapi.xcertplay.hotspot.HotspotAutoFillSession$ipRefreshRunnable$1
            @Override // java.lang.Runnable
            public void run() {
                if (this.this$0.closed.get()) {
                    return;
                }
                this.this$0.fpSyncLanQr();
                this.this$0.mainHandler.postDelayed(this, 1500L);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean lanServer$lambda$1(final com.shilapi.xcertplay.hotspot.HotspotAutoFillSession hotspotAutoFillSession) {
        if (hotspotAutoFillSession.closed.get()) {
            return false;
        }
        hotspotAutoFillSession.mainHandler.post(new java.lang.Runnable() { // from class: com.shilapi.xcertplay.hotspot.HotspotAutoFillSession$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                com.shilapi.xcertplay.hotspot.HotspotAutoFillSession.lanServer$lambda$1$lambda$0(this.f$0);
            }
        });
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void lanServer$lambda$1$lambda$0(com.shilapi.xcertplay.hotspot.HotspotAutoFillSession hotspotAutoFillSession) {
        if (hotspotAutoFillSession.closed.get() || hotspotAutoFillSession.activity.isFinishing() || hotspotAutoFillSession.activity.isDestroyed()) {
            return;
        }
        hotspotAutoFillSession.openHotspotPage.invoke();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.Unit lanServer$lambda$2(com.shilapi.xcertplay.hotspot.HotspotAutoFillSession hotspotAutoFillSession, com.shilapi.xcertplay.network.CarHotspotSavedCredentials carHotspotSavedCredentials, com.shilapi.xcertplay.hotspot.HotspotLanAssistServer.Source source) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(carHotspotSavedCredentials, "credentials");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(source, "source");
        com.shilapi.xcertplay.DiagnosticLog.i("DiPlay-Hotspot", "hotspot auto-fill received via LAN (" + source + "): ssid=" + carHotspotSavedCredentials.getSsid() + " security=" + carHotspotSavedCredentials.fpFetchSecurity());
        hotspotAutoFillSession.fpOpDeliverCredentials(carHotspotSavedCredentials);
        return kotlin.Unit.INSTANCE;
    }

    public final com.shilapi.xcertplay.hotspot.HotspotAutoFillSession show() {
        java.util.Locale localeFpActiveLocale = fpActiveLocale();
        boolean zFpVerifyZeekrMirrorInstalled = com.shilapi.xcertplay.ZeekrCastHotspotLauncher.INSTANCE.fpVerifyZeekrMirrorInstalled(this.activity);
        com.shilapi.xcertplay.hotspot.HotspotAutoFillPanel hotspotAutoFillPanel = null;
        this.lanEndpoint = com.shilapi.xcertplay.hotspot.HotspotLanAssistServer.start$default(this.lanServer, 0, 1, null);
        final com.shilapi.xcertplay.hotspot.HotspotAutoFillCopy.Panel panel = new com.shilapi.xcertplay.hotspot.HotspotAutoFillCopy.Panel(localeFpActiveLocale, zFpVerifyZeekrMirrorInstalled);
        this.panel = new com.shilapi.xcertplay.hotspot.HotspotAutoFillPanel(this.activity, panel, this.buttonFactory, this.labelFactory, this.textColor, this.mutedColor, this.openHotspotPage, new com.shilapi.xcertplay.hotspot.HotspotAutoFillSession.AnonymousClass1(this), new kotlin.jvm.functions.Function1() { // from class: com.shilapi.xcertplay.hotspot.HotspotAutoFillSession$$ExternalSyntheticLambda10
            public final java.lang.Object invoke(java.lang.Object obj) {
                return com.shilapi.xcertplay.hotspot.HotspotAutoFillSession.show$lambda$4(this.f$0, panel, (java.lang.String) obj);
            }
        }, new com.shilapi.xcertplay.hotspot.HotspotAutoFillSession.AnonymousClass3(this));
        android.app.Dialog dialogFpClientModal = com.shilapi.xcertplay.AppDialogsKt.fpClientModal(this.activity);
        dialogFpClientModal.requestWindowFeature(1);
        android.view.Window window = dialogFpClientModal.getWindow();
        if (window != null) {
            window.setBackgroundDrawable(new android.graphics.drawable.ColorDrawable(0));
        }
        com.shilapi.xcertplay.hotspot.HotspotAutoFillPanel hotspotAutoFillPanel2 = this.panel;
        if (hotspotAutoFillPanel2 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("panel");
        } else {
            hotspotAutoFillPanel = hotspotAutoFillPanel2;
        }
        dialogFpClientModal.setContentView(hotspotAutoFillPanel);
        dialogFpClientModal.setOnDismissListener(new android.content.DialogInterface.OnDismissListener() { // from class: com.shilapi.xcertplay.hotspot.HotspotAutoFillSession$$ExternalSyntheticLambda11
            @Override // android.content.DialogInterface.OnDismissListener
            public final void onDismiss(android.content.DialogInterface dialogInterface) {
                this.f$0.close();
            }
        });
        this.dialog = dialogFpClientModal;
        dialogFpClientModal.show();
        android.view.Window window2 = dialogFpClientModal.getWindow();
        if (window2 != null) {
            window2.setLayout(-1, -1);
        }
        fpSyncLanQr();
        this.mainHandler.postDelayed(this.ipRefreshRunnable, 1500L);
        return this;
    }

    /* JADX INFO: renamed from: com.shilapi.xcertplay.hotspot.HotspotAutoFillSession$show$1, reason: invalid class name */
    /* JADX INFO: compiled from: HotspotAutoFillSession.kt */
    @kotlin.Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    static final /* synthetic */ class AnonymousClass1 extends kotlin.jvm.internal.FunctionReferenceImpl implements kotlin.jvm.functions.Function0<kotlin.Unit> {
        AnonymousClass1(java.lang.Object obj) {
            super(0, obj, com.shilapi.xcertplay.hotspot.HotspotAutoFillSession.class, "startIap2WifiQuery", "startIap2WifiQuery()V", 0);
        }

        public /* bridge */ /* synthetic */ java.lang.Object invoke() {
            m511invoke();
            return kotlin.Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m511invoke() {
            ((com.shilapi.xcertplay.hotspot.HotspotAutoFillSession) this.receiver).startIap2WifiQuery();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.Unit show$lambda$4(final com.shilapi.xcertplay.hotspot.HotspotAutoFillSession hotspotAutoFillSession, com.shilapi.xcertplay.hotspot.HotspotAutoFillCopy.Panel panel, java.lang.String str) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "url");
        if (!hotspotAutoFillSession.closed.get() && hotspotAutoFillSession.addressDialog == null) {
            hotspotAutoFillSession.addressDialog = ((android.app.AlertDialog.Builder) hotspotAutoFillSession.dialogBuilderFactory.invoke()).setTitle(panel.getAddress()).setMessage(str).setPositiveButton(android.R.string.ok, (android.content.DialogInterface.OnClickListener) null).setOnDismissListener(new android.content.DialogInterface.OnDismissListener() { // from class: com.shilapi.xcertplay.hotspot.HotspotAutoFillSession$$ExternalSyntheticLambda12
                @Override // android.content.DialogInterface.OnDismissListener
                public final void onDismiss(android.content.DialogInterface dialogInterface) {
                    this.f$0.addressDialog = null;
                }
            }).show();
        }
        return kotlin.Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.shilapi.xcertplay.hotspot.HotspotAutoFillSession$show$3, reason: invalid class name */
    /* JADX INFO: compiled from: HotspotAutoFillSession.kt */
    @kotlin.Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    static final /* synthetic */ class AnonymousClass3 extends kotlin.jvm.internal.FunctionReferenceImpl implements kotlin.jvm.functions.Function0<kotlin.Unit> {
        AnonymousClass3(java.lang.Object obj) {
            super(0, obj, com.shilapi.xcertplay.hotspot.HotspotAutoFillSession.class, "close", "close()V", 0);
        }

        public /* bridge */ /* synthetic */ java.lang.Object invoke() {
            m512invoke();
            return kotlin.Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m512invoke() {
            ((com.shilapi.xcertplay.hotspot.HotspotAutoFillSession) this.receiver).close();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:4:0x0005  */
    public final void fpSyncLanQr() {
        java.lang.String strUrl;
        android.app.AlertDialog alertDialog;
        com.shilapi.xcertplay.hotspot.HotspotLanEndpoint hotspotLanEndpoint = this.lanEndpoint;
        com.shilapi.xcertplay.hotspot.HotspotAutoFillPanel hotspotAutoFillPanel = null;
        if (hotspotLanEndpoint != null && !this.lanServer.isRunning()) {
            this.lanEndpoint = null;
            this.mainHandler.removeCallbacks(this.ipRefreshRunnable);
            hotspotLanEndpoint = null;
        }
        if (hotspotLanEndpoint == null) {
            strUrl = null;
        } else {
            java.lang.String str = (java.lang.String) kotlin.collections.CollectionsKt.firstOrNull(com.shilapi.xcertplay.hotspot.HotspotLanAssistServer.INSTANCE.fpApLanAddresses(com.shilapi.xcertplay.AirPlayPersistence.INSTANCE.fpPullCustomApInterface(this.activity)));
            if (str != null) {
                strUrl = hotspotLanEndpoint.url(str);
            } else {
                strUrl = null;
            }
        }
        com.shilapi.xcertplay.hotspot.HotspotAutoFillPanel hotspotAutoFillPanel2 = this.panel;
        if (hotspotAutoFillPanel2 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("panel");
            hotspotAutoFillPanel2 = null;
        }
        if (!kotlin.jvm.internal.Intrinsics.areEqual(hotspotAutoFillPanel2.getAddress(), strUrl) && (alertDialog = this.addressDialog) != null) {
            alertDialog.dismiss();
        }
        com.shilapi.xcertplay.hotspot.HotspotAutoFillPanel hotspotAutoFillPanel3 = this.panel;
        if (hotspotAutoFillPanel3 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("panel");
        } else {
            hotspotAutoFillPanel = hotspotAutoFillPanel3;
        }
        hotspotAutoFillPanel.fpAssignEndpoint(strUrl, hotspotLanEndpoint != null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void startIap2WifiQuery() {
        if (this.iapBusy || this.closed.get()) {
            return;
        }
        final java.util.Locale localeFpActiveLocale = fpActiveLocale();
        if (((java.lang.Boolean) this.hasActiveCarPlaySession.invoke()).booleanValue()) {
            fpPresentIapState(com.shilapi.xcertplay.hotspot.HotspotAutoFillCopy.INSTANCE.fpIapSessBusyState(localeFpActiveLocale), true);
            return;
        }
        this.iapBusy = true;
        this.iapCancelled.set(false);
        com.shilapi.xcertplay.hotspot.HotspotAutoFillPanel hotspotAutoFillPanel = this.panel;
        if (hotspotAutoFillPanel == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("panel");
            hotspotAutoFillPanel = null;
        }
        hotspotAutoFillPanel.fpAssignSyncing(true);
        fpPresentIapState(com.shilapi.xcertplay.hotspot.HotspotAutoFillCopy.INSTANCE.fpIapConnectingState(localeFpActiveLocale), false);
        final android.content.Context applicationContext = this.activity.getApplicationContext();
        com.shilapi.xcertplay.DiPlayPreferences diPlayPreferences = com.shilapi.xcertplay.DiPlayPreferences.INSTANCE;
        kotlin.jvm.internal.Intrinsics.checkNotNull(applicationContext);
        final java.lang.String strFpHandsetAddr = diPlayPreferences.fpHandsetAddr(applicationContext);
        java.lang.Thread thread = new java.lang.Thread(new java.lang.Runnable() { // from class: com.shilapi.xcertplay.hotspot.HotspotAutoFillSession$$ExternalSyntheticLambda4
            @Override // java.lang.Runnable
            public final void run() {
                com.shilapi.xcertplay.hotspot.HotspotAutoFillSession.startIap2WifiQuery$lambda$16(this.f$0, applicationContext, localeFpActiveLocale, strFpHandsetAddr);
            }
        }, "diplay-iap2-wifi-sharing");
        thread.setDaemon(true);
        thread.start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:13:0x005f  */
    /* JADX WARN: Code duplicated, block: B:23:0x007f  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v6, types: [com.shilapi.xcertplay.transport.Iap2WifiSharingClient$Outcome] */
    /* JADX WARN: Type inference failed for: r2v9 */
    public static final void startIap2WifiQuery$lambda$16(final com.shilapi.xcertplay.hotspot.HotspotAutoFillSession hotspotAutoFillSession, android.content.Context context, java.util.Locale locale, java.lang.String str) {
        com.shilapi.xcertplay.transport.Ch341UsbSession ch341UsbSession;
        final ?? r2;
        java.lang.String string;
        java.lang.String string2;
        java.lang.String str2 = "iAP2 Wi-Fi sharing query error: ";
        kotlin.Unit unit = null;
        try {
            try {
                kotlin.jvm.internal.Intrinsics.checkNotNull(context);
                kotlin.Pair<com.shilapi.xcertplay.mfi.MfiAuthenticator, com.shilapi.xcertplay.transport.Ch341UsbSession> pairFpLocateMfiAuthenticator = hotspotAutoFillSession.fpLocateMfiAuthenticator(context);
                com.shilapi.xcertplay.mfi.MfiAuthenticator mfiAuthenticator = (com.shilapi.xcertplay.mfi.MfiAuthenticator) pairFpLocateMfiAuthenticator.component1();
                ch341UsbSession = (com.shilapi.xcertplay.transport.Ch341UsbSession) pairFpLocateMfiAuthenticator.component2();
                try {
                    java.lang.String strDeviceId = com.shilapi.xcertplay.DiPlayBootstrap.INSTANCE.deviceId(com.shilapi.xcertplay.AirPlayPersistence.INSTANCE.loadIdentity(context));
                    java.lang.String str3 = "ZCARPLAY-" + kotlin.text.StringsKt.replace$default(strDeviceId, ":", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, false, 4, (java.lang.Object) null);
                    java.lang.String str4 = android.os.Build.MODEL;
                    if (str4 == null || (string = kotlin.text.StringsKt.trim(str4).toString()) == null) {
                        string = "HeadUnit";
                    } else {
                        if (string.length() <= 0) {
                            string = null;
                        }
                        if (string == null) {
                            string = "HeadUnit";
                        }
                    }
                    java.lang.String str5 = string;
                    java.lang.String str6 = android.os.Build.MANUFACTURER;
                    if (str6 == null || (string2 = kotlin.text.StringsKt.trim(str6).toString()) == null) {
                        string2 = com.shilapi.xcertplay.AirPlayPersistence.DEFAULT_OEM_LABEL;
                    } else {
                        if (string2.length() <= 0) {
                            string2 = null;
                        }
                        if (string2 == null) {
                            string2 = com.shilapi.xcertplay.AirPlayPersistence.DEFAULT_OEM_LABEL;
                        }
                    }
                    java.lang.String str7 = string2;
                    java.lang.String language = locale.getLanguage();
                    if (kotlin.text.StringsKt.isBlank(language)) {
                        language = com.shilapi.xcertplay.AppLocale.SIMPLIFIED_CHINESE;
                    }
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(language, "ifBlank(...)");
                    com.shilapi.xcertplay.transport.Iap2WifiSharingClient.Outcome outcomeFpProbeOverBt = com.shilapi.xcertplay.transport.Iap2WifiSharingClient.INSTANCE.fpProbeOverBt(context, str, mfiAuthenticator, new com.shilapi.xcertplay.transport.Iap2IdentificationConfig(com.freeplay.analytics.AnalyticsConfig.APP_DISPLAY_NAME, str5, str7, str3, "0.5.0", "1.0", 3, language, null, null, false, false, null, false, 16128, null), (32 & 16) != 0 ? null : strDeviceId, (32 & 32) != 0 ? 30000L : 0L, (32 & 64) != 0 ? new kotlin.jvm.functions.Function0() { // from class: com.shilapi.xcertplay.transport.Iap2WifiSharingClient$Companion$$ExternalSyntheticLambda4
                        public final java.lang.Object invoke() {
                            return java.lang.Boolean.valueOf(com.shilapi.xcertplay.transport.Iap2WifiSharingClient.Companion.queryOverBluetooth$lambda$10());
                        }
                    } : new kotlin.jvm.functions.Function0() { // from class: com.shilapi.xcertplay.hotspot.HotspotAutoFillSession$$ExternalSyntheticLambda5
                        public final java.lang.Object invoke() {
                            return java.lang.Boolean.valueOf(com.shilapi.xcertplay.hotspot.HotspotAutoFillSession.startIap2WifiQuery$lambda$16$lambda$10(this.f$0));
                        }
                    }, (32 & 128) != 0 ? new kotlin.jvm.functions.Function0() { // from class: com.shilapi.xcertplay.transport.Iap2WifiSharingClient$Companion$$ExternalSyntheticLambda5
                        public final java.lang.Object invoke() {
                            return kotlin.Unit.INSTANCE;
                        }
                    } : new kotlin.jvm.functions.Function0() { // from class: com.shilapi.xcertplay.hotspot.HotspotAutoFillSession$$ExternalSyntheticLambda6
                        public final java.lang.Object invoke() {
                            return com.shilapi.xcertplay.hotspot.HotspotAutoFillSession.startIap2WifiQuery$lambda$16$lambda$12(this.f$0);
                        }
                    }, (32 & com.shilapi.xcertplay.transport.Ntb16Codec.MAX_ENTRIES_PER_BLOCK) != 0 ? new kotlin.jvm.functions.Function1() { // from class: com.shilapi.xcertplay.transport.Iap2WifiSharingClient$Companion$$ExternalSyntheticLambda6
                        public final java.lang.Object invoke(java.lang.Object obj) {
                            return com.shilapi.xcertplay.transport.Iap2WifiSharingClient.Companion.queryOverBluetooth$lambda$12((java.lang.String) obj);
                        }
                    } : new kotlin.jvm.functions.Function1() { // from class: com.shilapi.xcertplay.hotspot.HotspotAutoFillSession$$ExternalSyntheticLambda7
                        public final java.lang.Object invoke(java.lang.Object obj) {
                            return com.shilapi.xcertplay.hotspot.HotspotAutoFillSession.startIap2WifiQuery$lambda$16$lambda$13((java.lang.String) obj);
                        }
                    });
                    kotlin.Result.Companion companion = kotlin.Result.Companion;
                    if (ch341UsbSession != null) {
                        ch341UsbSession.close();
                        unit = kotlin.Unit.INSTANCE;
                    }
                    kotlin.Result.constructor-impl(unit);
                    r2 = outcomeFpProbeOverBt;
                } catch (java.lang.Throwable th) {
                    th = th;
                    try {
                        com.shilapi.xcertplay.DiagnosticLog.w("DiPlay-Hotspot", "iAP2 Wi-Fi sharing query error: " + th.getMessage());
                        java.lang.String message = th.getMessage();
                        if (message == null) {
                            message = th.getClass().getSimpleName();
                        }
                        kotlin.jvm.internal.Intrinsics.checkNotNull(message);
                        com.shilapi.xcertplay.transport.Iap2WifiSharingClient.Outcome.Unavailable unavailable = new com.shilapi.xcertplay.transport.Iap2WifiSharingClient.Outcome.Unavailable(-1, message);
                        kotlin.Result.Companion companion2 = kotlin.Result.Companion;
                        if (ch341UsbSession != null) {
                            ch341UsbSession.close();
                            unit = kotlin.Unit.INSTANCE;
                        }
                        kotlin.Result.constructor-impl(unit);
                        r2 = unavailable;
                    } catch (java.lang.Throwable th2) {
                        try {
                            kotlin.Result.Companion companion3 = kotlin.Result.Companion;
                            if (ch341UsbSession != null) {
                                ch341UsbSession.close();
                                unit = kotlin.Unit.INSTANCE;
                            }
                            kotlin.Result.constructor-impl(unit);
                            throw th2;
                        } catch (java.lang.Throwable th3) {
                            kotlin.Result.Companion companion4 = kotlin.Result.Companion;
                            kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th3));
                            throw th2;
                        }
                    }
                }
            } catch (java.lang.Throwable th4) {
                kotlin.Result.Companion companion5 = kotlin.Result.Companion;
                kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th4));
                r2 = str2;
            }
        } catch (java.lang.Throwable th5) {
            th = th5;
            ch341UsbSession = null;
        }
        hotspotAutoFillSession.mainHandler.post(new java.lang.Runnable() { // from class: com.shilapi.xcertplay.hotspot.HotspotAutoFillSession$$ExternalSyntheticLambda8
            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
            @Override // java.lang.Runnable
            public final void run() throws kotlin.NoWhenBranchMatchedException {
                com.shilapi.xcertplay.hotspot.HotspotAutoFillSession.startIap2WifiQuery$lambda$16$lambda$15(this.f$0, r2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean startIap2WifiQuery$lambda$16$lambda$10(com.shilapi.xcertplay.hotspot.HotspotAutoFillSession hotspotAutoFillSession) {
        return hotspotAutoFillSession.closed.get() || hotspotAutoFillSession.iapCancelled.get();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.Unit startIap2WifiQuery$lambda$16$lambda$12(final com.shilapi.xcertplay.hotspot.HotspotAutoFillSession hotspotAutoFillSession) {
        hotspotAutoFillSession.mainHandler.post(new java.lang.Runnable() { // from class: com.shilapi.xcertplay.hotspot.HotspotAutoFillSession$$ExternalSyntheticLambda3
            @Override // java.lang.Runnable
            public final void run() {
                com.shilapi.xcertplay.hotspot.HotspotAutoFillSession.startIap2WifiQuery$lambda$16$lambda$12$lambda$11(this.f$0);
            }
        });
        return kotlin.Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void startIap2WifiQuery$lambda$16$lambda$12$lambda$11(com.shilapi.xcertplay.hotspot.HotspotAutoFillSession hotspotAutoFillSession) {
        if (hotspotAutoFillSession.closed.get()) {
            return;
        }
        hotspotAutoFillSession.fpPresentIapState(com.shilapi.xcertplay.hotspot.HotspotAutoFillCopy.INSTANCE.fpIapAwaitingApprovalState(hotspotAutoFillSession.fpActiveLocale()), false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.Unit startIap2WifiQuery$lambda$16$lambda$13(java.lang.String str) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "msg");
        com.shilapi.xcertplay.DiagnosticLog.i("DiPlay-Hotspot", str);
        return kotlin.Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final void startIap2WifiQuery$lambda$16$lambda$15(com.shilapi.xcertplay.hotspot.HotspotAutoFillSession hotspotAutoFillSession, com.shilapi.xcertplay.transport.Iap2WifiSharingClient.Outcome outcome) throws kotlin.NoWhenBranchMatchedException {
        if (hotspotAutoFillSession.closed.get()) {
            return;
        }
        hotspotAutoFillSession.iapBusy = false;
        java.util.Locale localeFpActiveLocale = hotspotAutoFillSession.fpActiveLocale();
        com.shilapi.xcertplay.hotspot.HotspotAutoFillPanel hotspotAutoFillPanel = hotspotAutoFillSession.panel;
        if (hotspotAutoFillPanel == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("panel");
            hotspotAutoFillPanel = null;
        }
        hotspotAutoFillPanel.fpAssignSyncing(false);
        if (outcome instanceof com.shilapi.xcertplay.transport.Iap2WifiSharingClient.Outcome.Received) {
            com.shilapi.xcertplay.transport.Iap2WifiSharingClient.Outcome.Received received = (com.shilapi.xcertplay.transport.Iap2WifiSharingClient.Outcome.Received) outcome;
            com.shilapi.xcertplay.DiagnosticLog.i("DiPlay-Hotspot", "hotspot auto-fill received via iAP2 0x5701: ssid=" + received.getSsid() + " security=" + received.fpFetchSecurity());
            hotspotAutoFillSession.fpOpDeliverCredentials(new com.shilapi.xcertplay.network.CarHotspotSavedCredentials(received.getSsid(), received.getPassphrase(), received.fpFetchSecurity()));
            return;
        }
        if (kotlin.jvm.internal.Intrinsics.areEqual(outcome, com.shilapi.xcertplay.transport.Iap2WifiSharingClient.Outcome.UnsupportedByPhoneOrCertificate.INSTANCE)) {
            hotspotAutoFillSession.fpPresentIapState(com.shilapi.xcertplay.hotspot.HotspotAutoFillCopy.INSTANCE.fpIapUnsupportedState(localeFpActiveLocale), true);
            return;
        }
        if (kotlin.jvm.internal.Intrinsics.areEqual(outcome, com.shilapi.xcertplay.transport.Iap2WifiSharingClient.Outcome.DeclinedByUser.INSTANCE)) {
            hotspotAutoFillSession.fpPresentIapState(com.shilapi.xcertplay.hotspot.HotspotAutoFillCopy.INSTANCE.fpIapDeclinedState(localeFpActiveLocale), true);
            return;
        }
        if (kotlin.jvm.internal.Intrinsics.areEqual(outcome, com.shilapi.xcertplay.transport.Iap2WifiSharingClient.Outcome.PhoneNotOnWifi.INSTANCE)) {
            hotspotAutoFillSession.fpPresentIapState(com.shilapi.xcertplay.hotspot.HotspotAutoFillCopy.INSTANCE.fpIapHandsetNotOnWlanState(localeFpActiveLocale), true);
            return;
        }
        if (kotlin.jvm.internal.Intrinsics.areEqual(outcome, com.shilapi.xcertplay.transport.Iap2WifiSharingClient.Outcome.NoPairedIphone.INSTANCE) || kotlin.jvm.internal.Intrinsics.areEqual(outcome, com.shilapi.xcertplay.transport.Iap2WifiSharingClient.Outcome.BluetoothUnavailable.INSTANCE) || kotlin.jvm.internal.Intrinsics.areEqual(outcome, com.shilapi.xcertplay.transport.Iap2WifiSharingClient.Outcome.BluetoothPermissionMissing.INSTANCE)) {
            hotspotAutoFillSession.fpPresentIapState(com.shilapi.xcertplay.hotspot.HotspotAutoFillCopy.INSTANCE.fpIapNoHandsetState(localeFpActiveLocale), true);
            return;
        }
        if (kotlin.jvm.internal.Intrinsics.areEqual(outcome, com.shilapi.xcertplay.transport.Iap2WifiSharingClient.Outcome.Cancelled.INSTANCE)) {
            return;
        }
        if (kotlin.jvm.internal.Intrinsics.areEqual(outcome, com.shilapi.xcertplay.transport.Iap2WifiSharingClient.Outcome.TimedOut.INSTANCE)) {
            hotspotAutoFillSession.fpPresentIapState(com.shilapi.xcertplay.hotspot.HotspotAutoFillCopy.iapTimeoutOrFailedStatus$default(com.shilapi.xcertplay.hotspot.HotspotAutoFillCopy.INSTANCE, localeFpActiveLocale, null, 2, null), true);
        } else {
            if (!(outcome instanceof com.shilapi.xcertplay.transport.Iap2WifiSharingClient.Outcome.Unavailable)) {
                throw new kotlin.NoWhenBranchMatchedException();
            }
            hotspotAutoFillSession.fpPresentIapState(com.shilapi.xcertplay.hotspot.HotspotAutoFillCopy.INSTANCE.fpIapDeadlineOrFailedState(localeFpActiveLocale, ((com.shilapi.xcertplay.transport.Iap2WifiSharingClient.Outcome.Unavailable) outcome).getDetail()), true);
        }
    }

    private final kotlin.Pair<com.shilapi.xcertplay.mfi.MfiAuthenticator, com.shilapi.xcertplay.transport.Ch341UsbSession> fpLocateMfiAuthenticator(android.content.Context context) throws java.lang.Throwable {
        android.content.Context context2;
        android.hardware.usb.UsbManager usbManager;
        java.lang.Object next;
        com.shilapi.xcertplay.transport.Ch341UsbSession ch341UsbSession;
        if (com.shilapi.xcertplay.AirPlayPersistence.INSTANCE.fpPullMfiDest(context) != com.shilapi.xcertplay.orchestration.MfiTarget.USB_CH341 || (usbManager = (android.hardware.usb.UsbManager) context.getSystemService(android.hardware.usb.UsbManager.class)) == null) {
            context2 = context;
        } else {
            context2 = context;
            com.shilapi.xcertplay.transport.Ch341UsbHost ch341UsbHost = new com.shilapi.xcertplay.transport.Ch341UsbHost(context2, usbManager, new com.shilapi.xcertplay.transport.Ch341DeviceMatcher(kotlin.collections.CollectionsKt.listOf(new com.shilapi.xcertplay.transport.UsbDeviceId(6790, 21778))), null, 8, null);
            java.util.Iterator<T> it = ch341UsbHost.fpOpDiscover().iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!usbManager.hasPermission((android.hardware.usb.UsbDevice) next));
            android.hardware.usb.UsbDevice usbDevice = (android.hardware.usb.UsbDevice) next;
            if (usbDevice != null) {
                final java.util.concurrent.atomic.AtomicReference atomicReference = new java.util.concurrent.atomic.AtomicReference();
                final java.util.concurrent.CountDownLatch countDownLatch = new java.util.concurrent.CountDownLatch(1);
                ch341UsbHost.fpEnterAsync(usbDevice, new java.util.concurrent.Executor() { // from class: com.shilapi.xcertplay.hotspot.HotspotAutoFillSession$$ExternalSyntheticLambda13
                    @Override // java.util.concurrent.Executor
                    public final void execute(java.lang.Runnable runnable) {
                        runnable.run();
                    }
                }, new kotlin.jvm.functions.Function1() { // from class: com.shilapi.xcertplay.hotspot.HotspotAutoFillSession$$ExternalSyntheticLambda14
                    public final java.lang.Object invoke(java.lang.Object obj) {
                        return com.shilapi.xcertplay.hotspot.HotspotAutoFillSession.resolveMfiAuthenticator$lambda$20(atomicReference, countDownLatch, (com.shilapi.xcertplay.transport.Ch341UsbHost.OpenResult) obj);
                    }
                });
                countDownLatch.await(3L, java.util.concurrent.TimeUnit.SECONDS);
                com.shilapi.xcertplay.transport.Ch341UsbSession ch341UsbSession2 = (com.shilapi.xcertplay.transport.Ch341UsbSession) atomicReference.get();
                if (ch341UsbSession2 != null) {
                    try {
                        ch341UsbSession = ch341UsbSession2;
                        try {
                            return kotlin.TuplesKt.to(com.shilapi.xcertplay.orchestration.MfiRuntime.INSTANCE.scan(new com.shilapi.xcertplay.transport.Ch341I2cTransport(ch341UsbSession, null, 0, 6, null)), ch341UsbSession);
                        } catch (java.lang.Throwable th) {
                            th = th;
                            java.lang.Throwable th2 = th;
                            try {
                                kotlin.Result.Companion companion = kotlin.Result.Companion;
                                ch341UsbSession.close();
                                kotlin.Result.constructor-impl(kotlin.Unit.INSTANCE);
                                throw th2;
                            } catch (java.lang.Throwable th3) {
                                kotlin.Result.Companion companion2 = kotlin.Result.Companion;
                                kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th3));
                                throw th2;
                            }
                        }
                    } catch (java.lang.Throwable th4) {
                        th = th4;
                        ch341UsbSession = ch341UsbSession2;
                    }
                }
            }
        }
        com.shilapi.xcertplay.DiPlayBootstrap.INSTANCE.fpGuard(context2, com.shilapi.xcertplay.orchestration.MfiTarget.LOCAL);
        return kotlin.TuplesKt.to(com.shilapi.xcertplay.mfi.LocalMfiAuthenticationClient.Companion.load$default(com.shilapi.xcertplay.mfi.LocalMfiAuthenticationClient.INSTANCE, new java.io.File(context2.getNoBackupFilesDir(), com.shilapi.xcertplay.mfi.LocalMfiAuthenticationClient.DIRECTORY), null, 2, null), (java.lang.Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.Unit resolveMfiAuthenticator$lambda$20(java.util.concurrent.atomic.AtomicReference atomicReference, java.util.concurrent.CountDownLatch countDownLatch, com.shilapi.xcertplay.transport.Ch341UsbHost.OpenResult openResult) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(openResult, "res");
        if (openResult instanceof com.shilapi.xcertplay.transport.Ch341UsbHost.OpenResult.Connected) {
            atomicReference.set(((com.shilapi.xcertplay.transport.Ch341UsbHost.OpenResult.Connected) openResult).getSession());
        }
        countDownLatch.countDown();
        return kotlin.Unit.INSTANCE;
    }

    private final void fpPresentIapState(java.lang.String str, boolean z) {
        com.shilapi.xcertplay.hotspot.HotspotAutoFillPanel hotspotAutoFillPanel = this.panel;
        if (hotspotAutoFillPanel == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("panel");
            hotspotAutoFillPanel = null;
        }
        hotspotAutoFillPanel.fpPresentState(str, z ? this.warningColor : this.accentColor);
    }

    private final void fpOpDeliverCredentials(final com.shilapi.xcertplay.network.CarHotspotSavedCredentials carHotspotSavedCredentials) {
        this.mainHandler.post(new java.lang.Runnable() { // from class: com.shilapi.xcertplay.hotspot.HotspotAutoFillSession$$ExternalSyntheticLambda16
            @Override // java.lang.Runnable
            public final void run() {
                com.shilapi.xcertplay.hotspot.HotspotAutoFillSession.deliverCredentials$lambda$25(this.f$0, carHotspotSavedCredentials);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void deliverCredentials$lambda$25(final com.shilapi.xcertplay.hotspot.HotspotAutoFillSession hotspotAutoFillSession, com.shilapi.xcertplay.network.CarHotspotSavedCredentials carHotspotSavedCredentials) {
        kotlin.Unit unit;
        kotlin.Unit unit2;
        if (hotspotAutoFillSession.closed.getAndSet(true)) {
            return;
        }
        hotspotAutoFillSession.iapCancelled.set(true);
        hotspotAutoFillSession.mainHandler.removeCallbacks(hotspotAutoFillSession.ipRefreshRunnable);
        hotspotAutoFillSession.lanServer.fpHaltAccepting();
        hotspotAutoFillSession.mainHandler.postDelayed(new java.lang.Runnable() { // from class: com.shilapi.xcertplay.hotspot.HotspotAutoFillSession$$ExternalSyntheticLambda15
            @Override // java.lang.Runnable
            public final void run() {
                com.shilapi.xcertplay.hotspot.HotspotAutoFillSession.deliverCredentials$lambda$25$lambda$22(this.f$0);
            }
        }, 1500L);
        try {
            kotlin.Result.Companion companion = kotlin.Result.Companion;
            android.app.AlertDialog alertDialog = hotspotAutoFillSession.addressDialog;
            if (alertDialog != null) {
                alertDialog.dismiss();
                unit2 = kotlin.Unit.INSTANCE;
            } else {
                unit2 = null;
            }
            kotlin.Result.constructor-impl(unit2);
        } catch (java.lang.Throwable th) {
            kotlin.Result.Companion companion2 = kotlin.Result.Companion;
            kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th));
        }
        try {
            kotlin.Result.Companion companion3 = kotlin.Result.Companion;
            android.app.Dialog dialog = hotspotAutoFillSession.dialog;
            if (dialog != null) {
                dialog.dismiss();
                unit = kotlin.Unit.INSTANCE;
            } else {
                unit = null;
            }
            kotlin.Result.constructor-impl(unit);
        } catch (java.lang.Throwable th2) {
            kotlin.Result.Companion companion4 = kotlin.Result.Companion;
            kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th2));
        }
        hotspotAutoFillSession.dialog = null;
        hotspotAutoFillSession.onCredentialsImported.invoke(carHotspotSavedCredentials);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void deliverCredentials$lambda$25$lambda$22(com.shilapi.xcertplay.hotspot.HotspotAutoFillSession hotspotAutoFillSession) {
        hotspotAutoFillSession.lanServer.stop();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        if (this.closed.getAndSet(true)) {
            return;
        }
        this.iapCancelled.set(true);
        this.mainHandler.removeCallbacks(this.ipRefreshRunnable);
        this.lanServer.stop();
        final android.app.Dialog dialog = this.dialog;
        this.dialog = null;
        if (this.addressDialog != null || (dialog != null && dialog.isShowing())) {
            this.mainHandler.post(new java.lang.Runnable() { // from class: com.shilapi.xcertplay.hotspot.HotspotAutoFillSession$$ExternalSyntheticLambda9
                @Override // java.lang.Runnable
                public final void run() {
                    com.shilapi.xcertplay.hotspot.HotspotAutoFillSession.close$lambda$28(this.f$0, dialog);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void close$lambda$28(com.shilapi.xcertplay.hotspot.HotspotAutoFillSession hotspotAutoFillSession, android.app.Dialog dialog) {
        kotlin.Unit unit;
        kotlin.Unit unit2 = null;
        try {
            kotlin.Result.Companion companion = kotlin.Result.Companion;
            android.app.AlertDialog alertDialog = hotspotAutoFillSession.addressDialog;
            if (alertDialog != null) {
                alertDialog.dismiss();
                unit = kotlin.Unit.INSTANCE;
            } else {
                unit = null;
            }
            kotlin.Result.constructor-impl(unit);
        } catch (java.lang.Throwable th) {
            kotlin.Result.Companion companion2 = kotlin.Result.Companion;
            kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th));
        }
        try {
            kotlin.Result.Companion companion3 = kotlin.Result.Companion;
            if (dialog != null) {
                dialog.dismiss();
                unit2 = kotlin.Unit.INSTANCE;
            }
            kotlin.Result.constructor-impl(unit2);
        } catch (java.lang.Throwable th2) {
            kotlin.Result.Companion companion4 = kotlin.Result.Companion;
            kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th2));
        }
    }

    private final java.util.Locale fpActiveLocale() {
        java.util.Locale locale = this.activity.getResources().getConfiguration().getLocales().get(0);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(locale, "get(...)");
        return locale;
    }
}
