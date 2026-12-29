package com.shilapi.xcertplay;

/* JADX INFO: compiled from: MapEmbedService.kt */
@kotlin.Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 )2\u00020\u0001:\u0002()B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0014\u001a\u00020\u0013H\u0016J\u0010\u0010\u0015\u001a\u00020\n2\u0006\u0010\u0016\u001a\u00020\u0017H\u0016J\b\u0010\u0018\u001a\u00020\u0013H\u0016J\b\u0010\u0019\u001a\u00020\u0013H\u0002J\u0010\u0010\u001a\u001a\u00020\u00132\u0006\u0010\u001b\u001a\u00020\u001cH\u0002J(\u0010\u001d\u001a\u00020\u00132\u0006\u0010\u001e\u001a\u00020\u00072\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\u000e2\u0006\u0010\"\u001a\u00020#H\u0002J \u0010$\u001a\u00020\u00132\u0006\u0010\u001e\u001a\u00020\u00072\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010%\u001a\u00020 H\u0002J \u0010&\u001a\u00020\u00132\u0006\u0010\u001e\u001a\u00020\u00072\u0006\u0010'\u001a\u00020\u000e2\u0006\u0010\"\u001a\u00020#H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R2\u0010\b\u001a&\u0012\u0004\u0012\u00020\n\u0012\b\u0012\u00060\u000bR\u00020\u00000\tj\u0012\u0012\u0004\u0012\u00020\n\u0012\b\u0012\u00060\u000bR\u00020\u0000`\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u0012X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006*"}, d2 = {"Lcom/shilapi/xcertplay/MapEmbedService;", "Landroid/app/Service;", "<init>", "()V", "main", "Landroid/os/Handler;", "messenger", "Landroid/os/Messenger;", "embeds", "Ljava/util/HashMap;", "Landroid/os/IBinder;", "Lcom/shilapi/xcertplay/MapEmbedService$Embed;", "Lkotlin/collections/HashMap;", "nextId", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "destroyed", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "stopObservingSharing", "Lkotlin/Function0;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "onCreate", "onBind", "intent", "Landroid/content/Intent;", "onDestroy", "revokeSharing", "handle", "message", "Landroid/os/Message;", "attach", "client", "caller", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "uid", "data", "Landroid/os/Bundle;", "refuse", com.shilapi.xcertplay.MapEmbedService.KEY_ERROR, "send", "what", "Embed", "Companion", "common"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class MapEmbedService extends android.app.Service {
    public static final java.lang.String ACTION = "com.shihab.diplay.action.EMBED_MAP";

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final com.shilapi.xcertplay.MapEmbedService.Companion INSTANCE = new com.shilapi.xcertplay.MapEmbedService.Companion(null);
    public static final java.lang.String ERROR_BAD_REQUEST = "bad_request";
    public static final java.lang.String ERROR_DISABLED = "disabled";
    public static final java.lang.String ERROR_TOO_MANY = "too_many";
    public static final java.lang.String ERROR_UNSUPPORTED = "unsupported";
    public static final java.lang.String KEY_DISPLAY_ID = "displayId";
    public static final java.lang.String KEY_ERROR = "error";
    public static final java.lang.String KEY_HEIGHT = "height";
    public static final java.lang.String KEY_HOST_TOKEN = "hostToken";
    public static final java.lang.String KEY_STREAM_ACTIVE = "streamActive";
    public static final java.lang.String KEY_SURFACE_PACKAGE = "surfacePackage";
    public static final java.lang.String KEY_WIDTH = "width";
    private static final int MAX_EMBEDS = 8;
    private static final int MAX_EMBEDS_PER_UID = 4;
    public static final int MSG_ATTACH = 1;
    public static final int MSG_ATTACHED = 101;
    public static final int MSG_DETACH = 3;
    public static final int MSG_ERROR = 199;
    public static final int MSG_RESIZE = 2;
    public static final int MSG_STREAM_STATE = 102;
    private static final long RELEASE_DELAY_MILLIS = 1000;
    private static final java.lang.String TAG = "DiPlay-MapEmbed";
    private boolean destroyed;
    private int nextId;
    private kotlin.jvm.functions.Function0<kotlin.Unit> stopObservingSharing;
    private final android.os.Handler main = new android.os.Handler(android.os.Looper.getMainLooper());
    private final android.os.Messenger messenger = new android.os.Messenger(new android.os.Handler(android.os.Looper.getMainLooper(), new android.os.Handler.Callback() { // from class: com.shilapi.xcertplay.MapEmbedService$$ExternalSyntheticLambda3
        @Override // android.os.Handler.Callback
        public final boolean handleMessage(android.os.Message message) {
            return com.shilapi.xcertplay.MapEmbedService.messenger$lambda$0(this.f$0, message);
        }
    }));
    private final java.util.HashMap<android.os.IBinder, com.shilapi.xcertplay.MapEmbedService.Embed> embeds = new java.util.HashMap<>();

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean messenger$lambda$0(com.shilapi.xcertplay.MapEmbedService mapEmbedService, android.os.Message message) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(message, com.shilapi.xcertplay.AppLocale.ITALIAN);
        mapEmbedService.handle(message);
        return true;
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        this.stopObservingSharing = com.shilapi.xcertplay.AirPlayPersistence.INSTANCE.observeLauncherMapSharing$common(this, new kotlin.jvm.functions.Function1() { // from class: com.shilapi.xcertplay.MapEmbedService$$ExternalSyntheticLambda2
            public final java.lang.Object invoke(java.lang.Object obj) {
                return com.shilapi.xcertplay.MapEmbedService.onCreate$lambda$2(this.f$0, ((java.lang.Boolean) obj).booleanValue());
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.Unit onCreate$lambda$2(final com.shilapi.xcertplay.MapEmbedService mapEmbedService, boolean z) {
        if (!z) {
            if (kotlin.jvm.internal.Intrinsics.areEqual(android.os.Looper.myLooper(), mapEmbedService.main.getLooper())) {
                mapEmbedService.fpOpRevokeSharing();
            } else {
                mapEmbedService.main.post(new java.lang.Runnable() { // from class: com.shilapi.xcertplay.MapEmbedService$$ExternalSyntheticLambda1
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f$0.fpOpRevokeSharing();
                    }
                });
            }
        }
        return kotlin.Unit.INSTANCE;
    }

    @Override // android.app.Service
    public android.os.IBinder onBind(android.content.Intent intent) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(intent, "intent");
        android.os.IBinder binder = this.messenger.getBinder();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(binder, "getBinder(...)");
        return binder;
    }

    @Override // android.app.Service
    public void onDestroy() {
        this.destroyed = true;
        kotlin.jvm.functions.Function0<kotlin.Unit> function0 = this.stopObservingSharing;
        if (function0 != null) {
            function0.invoke();
        }
        this.stopObservingSharing = null;
        java.util.Collection<com.shilapi.xcertplay.MapEmbedService.Embed> collectionValues = this.embeds.values();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        java.util.Iterator it = kotlin.collections.CollectionsKt.toList(collectionValues).iterator();
        while (it.hasNext()) {
            ((com.shilapi.xcertplay.MapEmbedService.Embed) it.next()).release();
        }
        this.embeds.clear();
        super.onDestroy();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void fpOpRevokeSharing() {
        if (this.destroyed) {
            return;
        }
        java.util.Collection<com.shilapi.xcertplay.MapEmbedService.Embed> collectionValues = this.embeds.values();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        java.util.List list = kotlin.collections.CollectionsKt.toList(collectionValues);
        this.embeds.clear();
        java.util.Iterator it = list.iterator();
        while (it.hasNext()) {
            ((com.shilapi.xcertplay.MapEmbedService.Embed) it.next()).fpOpSharingDisabled();
        }
    }

    private final void handle(android.os.Message message) {
        com.shilapi.xcertplay.MapEmbedService.Embed embedRemove;
        android.os.Messenger messenger = message.replyTo;
        if (messenger == null) {
            return;
        }
        java.lang.String nameForUid = getPackageManager().getNameForUid(message.sendingUid);
        if (nameForUid == null) {
            nameForUid = "uid " + message.sendingUid;
        }
        int i = message.what;
        if (i == 1) {
            int i2 = message.sendingUid;
            android.os.Bundle data = message.getData();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(data, "getData(...)");
            attach(messenger, nameForUid, i2, data);
            return;
        }
        if (i != 2) {
            if (i == 3 && (embedRemove = this.embeds.remove(messenger.getBinder())) != null) {
                embedRemove.release();
                return;
            }
            return;
        }
        com.shilapi.xcertplay.MapEmbedService.Embed embed = this.embeds.get(messenger.getBinder());
        if (embed != null) {
            embed.resize(message.getData().getInt(KEY_WIDTH), message.getData().getInt(KEY_HEIGHT));
        }
    }

    private final void attach(final android.os.Messenger client, java.lang.String caller, int uid, android.os.Bundle data) {
        java.lang.String str;
        int i;
        if (android.os.Build.VERSION.SDK_INT < 30) {
            fpOpRefuse(client, caller, ERROR_UNSUPPORTED);
            return;
        }
        if (com.shilapi.xcertplay.AirPlayPersistence.INSTANCE.fpPullLauncherAtlasSharing(this)) {
            str = data.getBinder(KEY_HOST_TOKEN) == null ? ERROR_BAD_REQUEST : null;
        } else {
            str = ERROR_DISABLED;
        }
        if (str != null) {
            fpOpRefuse(client, caller, str);
            return;
        }
        com.shilapi.xcertplay.MapEmbedService.Embed embedRemove = this.embeds.remove(client.getBinder());
        if (embedRemove != null) {
            embedRemove.release();
        }
        if (this.embeds.size() < 8) {
            java.util.Collection<com.shilapi.xcertplay.MapEmbedService.Embed> collectionValues = this.embeds.values();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
            java.util.Collection<com.shilapi.xcertplay.MapEmbedService.Embed> collection = collectionValues;
            if (collection.isEmpty()) {
                i = 0;
            } else {
                java.util.Iterator<T> it = collection.iterator();
                i = 0;
                while (it.hasNext()) {
                    if ((((com.shilapi.xcertplay.MapEmbedService.Embed) it.next()).getUid() == uid) && (i = i + 1) < 0) {
                        kotlin.collections.CollectionsKt.throwCountOverflow();
                    }
                }
            }
            if (i < 4) {
                android.hardware.display.DisplayManager displayManager = (android.hardware.display.DisplayManager) getSystemService(android.hardware.display.DisplayManager.class);
                android.view.Display display = displayManager != null ? displayManager.getDisplay(data.getInt(KEY_DISPLAY_ID)) : null;
                if (display == null) {
                    android.os.Bundle bundle = new android.os.Bundle();
                    bundle.putString(KEY_ERROR, ERROR_BAD_REQUEST);
                    kotlin.Unit unit = kotlin.Unit.INSTANCE;
                    send(client, MSG_ERROR, bundle);
                    return;
                }
                android.view.Display display2 = display;
                android.content.Context contextCreateDisplayContext = createDisplayContext(display2);
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(contextCreateDisplayContext, "createDisplayContext(...)");
                int i2 = this.nextId;
                this.nextId = i2 + 1;
                android.os.IBinder binder = data.getBinder(KEY_HOST_TOKEN);
                kotlin.jvm.internal.Intrinsics.checkNotNull(binder);
                com.shilapi.xcertplay.MapEmbedService.Embed embed = new com.shilapi.xcertplay.MapEmbedService.Embed(this, contextCreateDisplayContext, client, uid, "launcher:" + i2, binder, display2, data.getInt(KEY_WIDTH), data.getInt(KEY_HEIGHT));
                this.embeds.put(client.getBinder(), embed);
                try {
                    kotlin.Result.Companion companion = kotlin.Result.Companion;
                    com.shilapi.xcertplay.MapEmbedService mapEmbedService = this;
                    android.os.IBinder.DeathRecipient deathRecipient = new android.os.IBinder.DeathRecipient() { // from class: com.shilapi.xcertplay.MapEmbedService$$ExternalSyntheticLambda0
                        @Override // android.os.IBinder.DeathRecipient
                        public final void binderDied() {
                            com.shilapi.xcertplay.MapEmbedService.attach$lambda$9$lambda$8(this.f$0, client);
                        }
                    };
                    client.getBinder().linkToDeath(deathRecipient, 0);
                    embed.attachDeathRecipient(deathRecipient);
                    kotlin.Result.constructor-impl(kotlin.Unit.INSTANCE);
                } catch (java.lang.Throwable th) {
                    kotlin.Result.Companion companion2 = kotlin.Result.Companion;
                    kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th));
                }
                com.shilapi.xcertplay.DiagnosticLog.i(TAG, caller + " shows the map " + data.getInt(KEY_WIDTH) + "x" + data.getInt(KEY_HEIGHT));
                android.os.Bundle bundle2 = new android.os.Bundle();
                bundle2.putParcelable(KEY_SURFACE_PACKAGE, embed.getSurfacePackage());
                bundle2.putBoolean(KEY_STREAM_ACTIVE, com.shilapi.xcertplay.MapMirrors.INSTANCE.getStreamActive());
                kotlin.Unit unit2 = kotlin.Unit.INSTANCE;
                send(client, 101, bundle2);
                return;
            }
        }
        fpOpRefuse(client, caller, ERROR_TOO_MANY);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void attach$lambda$9$lambda$8(final com.shilapi.xcertplay.MapEmbedService mapEmbedService, final android.os.Messenger messenger) {
        mapEmbedService.main.post(new java.lang.Runnable() { // from class: com.shilapi.xcertplay.MapEmbedService$$ExternalSyntheticLambda4
            @Override // java.lang.Runnable
            public final void run() {
                com.shilapi.xcertplay.MapEmbedService.attach$lambda$9$lambda$8$lambda$7(this.f$0, messenger);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void attach$lambda$9$lambda$8$lambda$7(com.shilapi.xcertplay.MapEmbedService mapEmbedService, android.os.Messenger messenger) {
        com.shilapi.xcertplay.MapEmbedService.Embed embedRemove = mapEmbedService.embeds.remove(messenger.getBinder());
        if (embedRemove != null) {
            embedRemove.release();
        }
    }

    private final void fpOpRefuse(android.os.Messenger messenger, java.lang.String str, java.lang.String str2) {
        com.shilapi.xcertplay.DiagnosticLog.w(TAG, str + " asked for the map: " + str2);
        android.os.Bundle bundle = new android.os.Bundle();
        bundle.putString(KEY_ERROR, str2);
        kotlin.Unit unit = kotlin.Unit.INSTANCE;
        send(messenger, MSG_ERROR, bundle);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void send(android.os.Messenger client, int what, android.os.Bundle data) {
        try {
            android.os.Message messageObtain = android.os.Message.obtain((android.os.Handler) null, what);
            messageObtain.setData(data);
            client.send(messageObtain);
        } catch (android.os.RemoteException unused) {
            com.shilapi.xcertplay.MapEmbedService.Embed embedRemove = this.embeds.remove(client.getBinder());
            if (embedRemove != null) {
                embedRemove.release();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: MapEmbedService.kt */
    @kotlin.Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0083\u0004\u0018\u00002\u00020\u0001BG\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u0007\u0012\u0006\u0010\u000f\u001a\u00020\u0007¢\u0006\u0004\b\u0010\u0010\u0011J\u0016\u0010)\u001a\u00020 2\u0006\u0010\u000e\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u0007J\u0006\u0010*\u001a\u00020 J\u0006\u0010+\u001a\u00020 R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0018\u001a\u0004\u0018\u00010\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u001bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u001dX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020 0\u001fX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010!\u001a\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020 0\"X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020$X\u0082\u0004¢\u0006\u0002\n\u0000R\u0013\u0010%\u001a\u0004\u0018\u00010&8F¢\u0006\u0006\u001a\u0004\b'\u0010(¨\u0006,"}, d2 = {"Lcom/shilapi/xcertplay/MapEmbedService$Embed;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "context", "Landroid/content/Context;", "client", "Landroid/os/Messenger;", "uid", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "key", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, com.shilapi.xcertplay.MapEmbedService.KEY_HOST_TOKEN, "Landroid/os/IBinder;", "display", "Landroid/view/Display;", com.shilapi.xcertplay.MapEmbedService.KEY_WIDTH, com.shilapi.xcertplay.MapEmbedService.KEY_HEIGHT, "<init>", "(Lcom/shilapi/xcertplay/MapEmbedService;Landroid/content/Context;Landroid/os/Messenger;ILjava/lang/String;Landroid/os/IBinder;Landroid/view/Display;II)V", "getUid", "()I", "host", "Landroid/view/SurfaceControlViewHost;", "released", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "surface", "Landroid/view/Surface;", "waiting", "Landroid/widget/TextView;", "video", "Landroid/view/TextureView;", "aspectListener", "Lkotlin/Function0;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "streamListener", "Lkotlin/Function1;", "root", "Landroid/widget/FrameLayout;", com.shilapi.xcertplay.MapEmbedService.KEY_SURFACE_PACKAGE, "Landroid/view/SurfaceControlViewHost$SurfacePackage;", "getSurfacePackage", "()Landroid/view/SurfaceControlViewHost$SurfacePackage;", "resize", "release", "sharingDisabled", "common"}, k = 1, mv = {2, 2, 0}, xi = 48)
    final class Embed {
        private final kotlin.jvm.functions.Function0<kotlin.Unit> aspectListener;
        private final android.os.Messenger client;
        private final android.view.SurfaceControlViewHost host;
        private final java.lang.String key;
        private boolean released;
        private final android.widget.FrameLayout root;
        private final kotlin.jvm.functions.Function1<java.lang.Boolean, kotlin.Unit> streamListener;
        private android.view.Surface surface;
        final /* synthetic */ com.shilapi.xcertplay.MapEmbedService this$0;
        private final int uid;
        private final android.view.TextureView video;
        private final android.widget.TextView waiting;

        public Embed(final com.shilapi.xcertplay.MapEmbedService mapEmbedService, final android.content.Context context, android.os.Messenger messenger, int i, java.lang.String str, android.os.IBinder iBinder, android.view.Display display, int i2, int i3) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(messenger, "client");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "key");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(iBinder, com.shilapi.xcertplay.MapEmbedService.KEY_HOST_TOKEN);
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(display, "display");
            this.this$0 = mapEmbedService;
            this.client = messenger;
            this.uid = i;
            this.key = str;
            android.view.SurfaceControlViewHost surfaceControlViewHost = new android.view.SurfaceControlViewHost(context, display, iBinder);
            this.host = surfaceControlViewHost;
            android.widget.TextView textView = new android.widget.TextView(context);
            textView.setText(context.getString(com.shilapi.xcertplay.host.R.string.cluster_waiting_for_map));
            textView.setTextColor(-1);
            textView.setTextSize(18.0f);
            textView.setGravity(17);
            this.waiting = textView;
            android.view.TextureView textureView = new android.view.TextureView(context);
            textureView.setSurfaceTextureListener(new com.shilapi.xcertplay.MapEmbedService$Embed$video$1$1(this, textureView, mapEmbedService));
            this.video = textureView;
            kotlin.jvm.functions.Function0<kotlin.Unit> function0 = new kotlin.jvm.functions.Function0() { // from class: com.shilapi.xcertplay.MapEmbedService$Embed$$ExternalSyntheticLambda0
                public final java.lang.Object invoke() {
                    return com.shilapi.xcertplay.MapEmbedService.Embed.aspectListener$lambda$2(this.f$0);
                }
            };
            this.aspectListener = function0;
            kotlin.jvm.functions.Function1<java.lang.Boolean, kotlin.Unit> function1 = new kotlin.jvm.functions.Function1() { // from class: com.shilapi.xcertplay.MapEmbedService$Embed$$ExternalSyntheticLambda1
                public final java.lang.Object invoke(java.lang.Object obj) {
                    return com.shilapi.xcertplay.MapEmbedService.Embed.streamListener$lambda$4(this.f$0, mapEmbedService, ((java.lang.Boolean) obj).booleanValue());
                }
            };
            this.streamListener = function1;
            android.widget.FrameLayout frameLayout = new android.widget.FrameLayout(context);
            frameLayout.setBackgroundColor(com.shilapi.xcertplay.MapTuning.NIGHT_MASK);
            frameLayout.addView(textureView, new android.widget.FrameLayout.LayoutParams(-1, -1));
            frameLayout.addView(textView, new android.widget.FrameLayout.LayoutParams(-1, -1));
            frameLayout.setOnClickListener(new android.view.View.OnClickListener() { // from class: com.shilapi.xcertplay.MapEmbedService$Embed$$ExternalSyntheticLambda2
                @Override // android.view.View.OnClickListener
                public final void onClick(android.view.View view) {
                    com.shilapi.xcertplay.MapEmbedService.Embed.root$lambda$6$lambda$5(context, view);
                }
            });
            this.root = frameLayout;
            textView.setVisibility(com.shilapi.xcertplay.MapMirrors.INSTANCE.getStreamActive() ? 8 : 0);
            com.shilapi.xcertplay.MapMirrors.INSTANCE.addStreamListener(function1);
            com.shilapi.xcertplay.MapMirrors.INSTANCE.addAspectListener(function0);
            surfaceControlViewHost.setView(frameLayout, kotlin.ranges.RangesKt.coerceAtLeast(i2, 1), kotlin.ranges.RangesKt.coerceAtLeast(i3, 1));
        }

        public final int getUid() {
            return this.uid;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final kotlin.Unit aspectListener$lambda$2(com.shilapi.xcertplay.MapEmbedService.Embed embed) {
            if (!embed.released) {
                com.shilapi.xcertplay.MapEmbedService.Companion companion = com.shilapi.xcertplay.MapEmbedService.INSTANCE;
                android.view.TextureView textureView = embed.video;
                companion.cropToFill$common(textureView, textureView.getWidth(), embed.video.getHeight());
            }
            return kotlin.Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final kotlin.Unit streamListener$lambda$4(com.shilapi.xcertplay.MapEmbedService.Embed embed, com.shilapi.xcertplay.MapEmbedService mapEmbedService, boolean z) {
            embed.waiting.setVisibility(z ? 8 : 0);
            android.os.Messenger messenger = embed.client;
            android.os.Bundle bundle = new android.os.Bundle();
            bundle.putBoolean(com.shilapi.xcertplay.MapEmbedService.KEY_STREAM_ACTIVE, z);
            kotlin.Unit unit = kotlin.Unit.INSTANCE;
            mapEmbedService.send(messenger, 102, bundle);
            return kotlin.Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void root$lambda$6$lambda$5(android.content.Context context, android.view.View view) {
            context.startActivity(com.shilapi.xcertplay.CarPlayScreen.INSTANCE.intent(context).addFlags(268435456));
        }

        public final android.view.SurfaceControlViewHost.SurfacePackage getSurfacePackage() {
            return this.host.getSurfacePackage();
        }

        public final void resize(int width, int height) {
            if (this.released || width <= 0 || height <= 0) {
                return;
            }
            this.host.relayout(width, height);
        }

        public final void release() {
            if (this.released) {
                return;
            }
            this.released = true;
            fpUnlinkDeath();
            com.shilapi.xcertplay.MapMirrors.INSTANCE.removeStreamListener(this.streamListener);
            com.shilapi.xcertplay.MapMirrors.INSTANCE.removeAspectListener(this.aspectListener);
            com.shilapi.xcertplay.MapMirrors.INSTANCE.set(this.key, (android.view.Surface) null);
            this.host.release();
        }

        private android.os.IBinder.DeathRecipient deathRecipient;

        public final void attachDeathRecipient(android.os.IBinder.DeathRecipient recipient) {
            this.deathRecipient = recipient;
        }

        private final void fpUnlinkDeath() {
            android.os.IBinder.DeathRecipient recipient = this.deathRecipient;
            this.deathRecipient = null;
            if (recipient != null) {
                try {
                    this.client.getBinder().unlinkToDeath(recipient, 0);
                } catch (Throwable ignored) {
                }
            }
        }

        public final void fpOpSharingDisabled() {
            release();
            com.shilapi.xcertplay.MapEmbedService mapEmbedService = this.this$0;
            android.os.Messenger messenger = this.client;
            android.os.Bundle bundle = new android.os.Bundle();
            bundle.putString(com.shilapi.xcertplay.MapEmbedService.KEY_ERROR, com.shilapi.xcertplay.MapEmbedService.ERROR_DISABLED);
            kotlin.Unit unit = kotlin.Unit.INSTANCE;
            mapEmbedService.send(messenger, com.shilapi.xcertplay.MapEmbedService.MSG_ERROR, bundle);
        }
    }

    /* JADX INFO: compiled from: MapEmbedService.kt */
    @kotlin.Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u0014\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\t2\u0006\u0010\"\u001a\u00020\tH\u0000¢\u0006\u0002\b#R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006$"}, d2 = {"Lcom/shilapi/xcertplay/MapEmbedService$Companion;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", "TAG", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "RELEASE_DELAY_MILLIS", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "MAX_EMBEDS_PER_UID", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "MAX_EMBEDS", "ACTION", "MSG_ATTACH", "MSG_RESIZE", "MSG_DETACH", "MSG_ATTACHED", "MSG_STREAM_STATE", "MSG_ERROR", "KEY_HOST_TOKEN", "KEY_DISPLAY_ID", "KEY_WIDTH", "KEY_HEIGHT", "KEY_SURFACE_PACKAGE", "KEY_STREAM_ACTIVE", "KEY_ERROR", "ERROR_DISABLED", "ERROR_UNSUPPORTED", "ERROR_BAD_REQUEST", "ERROR_TOO_MANY", "cropToFill", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "view", "Landroid/view/TextureView;", com.shilapi.xcertplay.MapEmbedService.KEY_WIDTH, com.shilapi.xcertplay.MapEmbedService.KEY_HEIGHT, "cropToFill$common", "common"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final void cropToFill$common(android.view.TextureView view, int width, int height) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(view, "view");
            if (width <= 0 || height <= 0) {
                return;
            }
            float f = width;
            float f2 = height;
            float f3 = f / f2;
            float streamAspect = (float) com.shilapi.xcertplay.MapMirrors.INSTANCE.getStreamAspect();
            float f4 = f3 < streamAspect ? streamAspect / f3 : 1.0f;
            float f5 = f3 > streamAspect ? f3 / streamAspect : 1.0f;
            android.graphics.Matrix matrix = new android.graphics.Matrix();
            matrix.setScale(f4, f5, f / 2.0f, f2 / 2.0f);
            view.setTransform(matrix);
        }
    }
}
