package com.shilapi.xcertplay;

/* JADX INFO: compiled from: CarPlayHostActivity.kt */
@kotlin.Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010!\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\bÀ\u0002\u0018\u00002\u00020\u0001:\u00016B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u001f\u001a\u00020\u00052\u0006\u0010 \u001a\u00020\u0001J\u0006\u0010!\u001a\u00020\u0005J\u0016\u0010$\u001a\u00020\u001c2\u000e\b\u0002\u0010%\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001bJ\b\u0010/\u001a\u0004\u0018\u000100JP\u00101\u001a\u00020\u001c2\u0006\u0010&\u001a\u00020'2\u0006\u0010(\u001a\u00020)2\u0006\u0010*\u001a\u00020+2\u0006\u0010,\u001a\u00020+2\u0006\u0010\u001e\u001a\u00020\u00012\u0006\u0010-\u001a\u00020.2\u0018\u0010$\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001c0\u001b\u0012\u0004\u0012\u00020\u001c0\u001aJ0\u00102\u001a\u00020\u001c2\b\u00103\u001a\u0004\u0018\u00010'2\u0006\u0010 \u001a\u00020\u00012\u0006\u0010*\u001a\u00020+2\u0006\u0010,\u001a\u00020+2\u0006\u0010-\u001a\u00020.J\u001c\u00104\u001a\u00020\u001c2\n\b\u0002\u00103\u001a\u0004\u0018\u00010'2\b\b\u0002\u00105\u001a\u00020\u0005R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001a\u0010\n\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\u0007\"\u0004\b\f\u0010\tR\u001c\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u0014X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\"\u0010\u0019\u001a\u0016\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001c0\u001b\u0012\u0004\u0012\u00020\u001c\u0018\u00010\u001aX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001e\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\"\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001c0\u001b0#X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010&\u001a\u0004\u0018\u00010'X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010(\u001a\u0004\u0018\u00010)X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010*\u001a\u00020+X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010,\u001a\u00020+X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010-\u001a\u0004\u0018\u00010.X\u0082\u000e¢\u0006\u0002\n\u0000¨\u00067"}, d2 = {"Lcom/shilapi/xcertplay/CarPlayBackgroundSession;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", "active", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "getActive", "()Z", "setActive", "(Z)V", "callPopupReady", "getCallPopupReady", "setCallPopupReady", "hotspotReady", "Lcom/shilapi/xcertplay/orchestration/CarPlayStatus$HotspotReady;", "getHotspotReady", "()Lcom/shilapi/xcertplay/orchestration/CarPlayStatus$HotspotReady;", "setHotspotReady", "(Lcom/shilapi/xcertplay/orchestration/CarPlayStatus$HotspotReady;)V", "connectedDeviceName", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "getConnectedDeviceName", "()Ljava/lang/String;", "setConnectedDeviceName", "(Ljava/lang/String;)V", "stopAction", "Lkotlin/Function1;", "Lkotlin/Function0;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "stopping", "owner", "isOwner", "candidate", "hasSession", "stopWaiters", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "stop", "completion", "controller", "Lcom/shilapi/xcertplay/orchestration/CarPlayController;", "sink", "Lcom/shilapi/xcertplay/media/AndroidMediaSink;", com.shilapi.xcertplay.MapEmbedService.KEY_WIDTH, com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, com.shilapi.xcertplay.MapEmbedService.KEY_HEIGHT, "display", "Lcom/shilapi/xcertplay/CarPlaySessionDisplay;", "snapshot", "Lcom/shilapi/xcertplay/CarPlayBackgroundSession$Snapshot;", "store", "updateDisplay", "expected", "clear", "keepOwner", "Snapshot", "common"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class CarPlayBackgroundSession {
    private static volatile boolean active;
    private static volatile boolean callPopupReady;
    private static volatile java.lang.String connectedDeviceName;
    private static com.shilapi.xcertplay.orchestration.CarPlayController controller;
    private static com.shilapi.xcertplay.CarPlaySessionDisplay display;
    private static int height;
    private static volatile com.shilapi.xcertplay.orchestration.CarPlayStatus.HotspotReady hotspotReady;
    private static java.lang.Object owner;
    private static com.shilapi.xcertplay.media.AndroidMediaSink sink;
    private static kotlin.jvm.functions.Function1<? super kotlin.jvm.functions.Function0<kotlin.Unit>, kotlin.Unit> stopAction;
    private static boolean stopping;
    private static int width;
    public static final com.shilapi.xcertplay.CarPlayBackgroundSession INSTANCE = new com.shilapi.xcertplay.CarPlayBackgroundSession();
    private static final java.util.List<kotlin.jvm.functions.Function0<kotlin.Unit>> stopWaiters = new java.util.ArrayList();

    private CarPlayBackgroundSession() {
    }

    public final boolean getActive() {
        return active;
    }

    public final void setActive(boolean z) {
        active = z;
    }

    public final void fpAssignCallPopupPrimed(boolean z) {
        callPopupReady = z;
    }

    public final boolean fpFetchCallPopupPrimed() {
        return callPopupReady;
    }

    public final void fpAssignApPrimed(com.shilapi.xcertplay.orchestration.CarPlayStatus.HotspotReady hotspotReady2) {
        hotspotReady = hotspotReady2;
    }

    public final com.shilapi.xcertplay.orchestration.CarPlayStatus.HotspotReady fpFetchApPrimed() {
        return hotspotReady;
    }

    public final void fpAssignConnectedNodeTag(java.lang.String str) {
        connectedDeviceName = str;
    }

    public final java.lang.String fpFetchConnectedNodeTag() {
        return connectedDeviceName;
    }

    public final synchronized boolean isOwner(java.lang.Object candidate) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(candidate, "candidate");
        return owner == candidate;
    }

    public final synchronized boolean fpHoldsSess() {
        return stopAction != null || stopping;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void stop$default(com.shilapi.xcertplay.CarPlayBackgroundSession carPlayBackgroundSession, kotlin.jvm.functions.Function0 function0, int i, java.lang.Object obj) {
        if ((i & 1) != 0) {
            function0 = new kotlin.jvm.functions.Function0() { // from class: com.shilapi.xcertplay.CarPlayBackgroundSession$$ExternalSyntheticLambda1
                public final java.lang.Object invoke() {
                    return kotlin.Unit.INSTANCE;
                }
            };
        }
        carPlayBackgroundSession.stop(function0);
    }

    public final void stop(kotlin.jvm.functions.Function0<kotlin.Unit> completion) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(completion, "completion");
        kotlin.jvm.functions.Function1<? super kotlin.jvm.functions.Function0<kotlin.Unit>, kotlin.Unit> function1;
        synchronized (this) {
            if (stopping) {
                stopWaiters.add(completion);
                return;
            }
            function1 = stopAction;
            if (function1 != null) {
                stopping = true;
                stopWaiters.add(completion);
            }
            kotlin.Unit unit = kotlin.Unit.INSTANCE;
        }
        if (function1 == null) {
            completion.invoke();
        } else {
            try {
                function1.invoke(new kotlin.jvm.functions.Function0() { // from class: com.shilapi.xcertplay.CarPlayBackgroundSession$$ExternalSyntheticLambda0
                    public final java.lang.Object invoke() {
                        return com.shilapi.xcertplay.CarPlayBackgroundSession.stop$lambda$5();
                    }
                });
            } catch (java.lang.Throwable th) {
                com.shilapi.xcertplay.DiagnosticLog.w("DiPlaySession", "background session stop callback threw; releasing stop waiters", th);
                stop$lambda$5();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.Unit stop$lambda$5() {
        java.util.List list;
        synchronized (INSTANCE) {
            stopping = false;
            java.util.List<kotlin.jvm.functions.Function0<kotlin.Unit>> list2 = stopWaiters;
            list = kotlin.collections.CollectionsKt.toList(list2);
            list2.clear();
        }
        java.util.Iterator it = list.iterator();
        while (it.hasNext()) {
            ((kotlin.jvm.functions.Function0) it.next()).invoke();
        }
        return kotlin.Unit.INSTANCE;
    }

    /* JADX INFO: compiled from: CarPlayHostActivity.kt */
    @kotlin.Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0007HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0007HÆ\u0003J\t\u0010\u001a\u001a\u00020\nHÆ\u0003J;\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\nHÆ\u0001J\u0013\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001f\u001a\u00020\u0007HÖ\u0001J\t\u0010 \u001a\u00020!HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015¨\u0006\""}, d2 = {"Lcom/shilapi/xcertplay/CarPlayBackgroundSession$Snapshot;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "controller", "Lcom/shilapi/xcertplay/orchestration/CarPlayController;", "sink", "Lcom/shilapi/xcertplay/media/AndroidMediaSink;", com.shilapi.xcertplay.MapEmbedService.KEY_WIDTH, com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, com.shilapi.xcertplay.MapEmbedService.KEY_HEIGHT, "display", "Lcom/shilapi/xcertplay/CarPlaySessionDisplay;", "<init>", "(Lcom/shilapi/xcertplay/orchestration/CarPlayController;Lcom/shilapi/xcertplay/media/AndroidMediaSink;IILcom/shilapi/xcertplay/CarPlaySessionDisplay;)V", "getController", "()Lcom/shilapi/xcertplay/orchestration/CarPlayController;", "getSink", "()Lcom/shilapi/xcertplay/media/AndroidMediaSink;", "getWidth", "()I", "getHeight", "getDisplay", "()Lcom/shilapi/xcertplay/CarPlaySessionDisplay;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "other", "hashCode", "toString", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "common"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class Snapshot {
        private final com.shilapi.xcertplay.orchestration.CarPlayController controller;
        private final com.shilapi.xcertplay.CarPlaySessionDisplay display;
        private final int height;
        private final com.shilapi.xcertplay.media.AndroidMediaSink sink;
        private final int width;

        public static /* synthetic */ com.shilapi.xcertplay.CarPlayBackgroundSession.Snapshot copy$default(com.shilapi.xcertplay.CarPlayBackgroundSession.Snapshot snapshot, com.shilapi.xcertplay.orchestration.CarPlayController carPlayController, com.shilapi.xcertplay.media.AndroidMediaSink androidMediaSink, int i, int i2, com.shilapi.xcertplay.CarPlaySessionDisplay carPlaySessionDisplay, int i3, java.lang.Object obj) {
            if ((i3 & 1) != 0) {
                carPlayController = snapshot.controller;
            }
            if ((i3 & 2) != 0) {
                androidMediaSink = snapshot.sink;
            }
            if ((i3 & 4) != 0) {
                i = snapshot.width;
            }
            if ((i3 & 8) != 0) {
                i2 = snapshot.height;
            }
            if ((i3 & 16) != 0) {
                carPlaySessionDisplay = snapshot.display;
            }
            com.shilapi.xcertplay.CarPlaySessionDisplay carPlaySessionDisplay2 = carPlaySessionDisplay;
            int i4 = i;
            return snapshot.copy(carPlayController, androidMediaSink, i4, i2, carPlaySessionDisplay2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final com.shilapi.xcertplay.orchestration.CarPlayController getController() {
            return this.controller;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final com.shilapi.xcertplay.media.AndroidMediaSink getSink() {
            return this.sink;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final int getWidth() {
            return this.width;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final int getHeight() {
            return this.height;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final com.shilapi.xcertplay.CarPlaySessionDisplay getDisplay() {
            return this.display;
        }

        public final com.shilapi.xcertplay.CarPlayBackgroundSession.Snapshot copy(com.shilapi.xcertplay.orchestration.CarPlayController controller, com.shilapi.xcertplay.media.AndroidMediaSink sink, int width, int height, com.shilapi.xcertplay.CarPlaySessionDisplay display) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(controller, "controller");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(sink, "sink");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(display, "display");
            return new com.shilapi.xcertplay.CarPlayBackgroundSession.Snapshot(controller, sink, width, height, display);
        }

        public boolean equals(java.lang.Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof com.shilapi.xcertplay.CarPlayBackgroundSession.Snapshot)) {
                return false;
            }
            com.shilapi.xcertplay.CarPlayBackgroundSession.Snapshot snapshot = (com.shilapi.xcertplay.CarPlayBackgroundSession.Snapshot) other;
            return kotlin.jvm.internal.Intrinsics.areEqual(this.controller, snapshot.controller) && kotlin.jvm.internal.Intrinsics.areEqual(this.sink, snapshot.sink) && this.width == snapshot.width && this.height == snapshot.height && kotlin.jvm.internal.Intrinsics.areEqual(this.display, snapshot.display);
        }

        public int hashCode() {
            return (((((((this.controller.hashCode() * 31) + this.sink.hashCode()) * 31) + java.lang.Integer.hashCode(this.width)) * 31) + java.lang.Integer.hashCode(this.height)) * 31) + this.display.hashCode();
        }

        public java.lang.String toString() {
            return "Snapshot(controller=" + this.controller + ", sink=" + this.sink + ", width=" + this.width + ", height=" + this.height + ", display=" + this.display + ")";
        }

        public Snapshot(com.shilapi.xcertplay.orchestration.CarPlayController carPlayController, com.shilapi.xcertplay.media.AndroidMediaSink androidMediaSink, int i, int i2, com.shilapi.xcertplay.CarPlaySessionDisplay carPlaySessionDisplay) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(carPlayController, "controller");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(androidMediaSink, "sink");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(carPlaySessionDisplay, "display");
            this.controller = carPlayController;
            this.sink = androidMediaSink;
            this.width = i;
            this.height = i2;
            this.display = carPlaySessionDisplay;
        }

        public final com.shilapi.xcertplay.orchestration.CarPlayController getController() {
            return this.controller;
        }

        public final com.shilapi.xcertplay.media.AndroidMediaSink getSink() {
            return this.sink;
        }

        public final int getWidth() {
            return this.width;
        }

        public final int getHeight() {
            return this.height;
        }

        public final com.shilapi.xcertplay.CarPlaySessionDisplay getDisplay() {
            return this.display;
        }
    }

    public final synchronized com.shilapi.xcertplay.CarPlayBackgroundSession.Snapshot snapshot() {
        com.shilapi.xcertplay.orchestration.CarPlayController carPlayController = controller;
        if (carPlayController == null) {
            return null;
        }
        com.shilapi.xcertplay.media.AndroidMediaSink androidMediaSink = sink;
        if (androidMediaSink == null) {
            return null;
        }
        com.shilapi.xcertplay.CarPlaySessionDisplay carPlaySessionDisplay = display;
        if (carPlaySessionDisplay == null) {
            return null;
        }
        return new com.shilapi.xcertplay.CarPlayBackgroundSession.Snapshot(carPlayController, androidMediaSink, width, height, carPlaySessionDisplay);
    }

    public final synchronized void store(com.shilapi.xcertplay.orchestration.CarPlayController controller2, com.shilapi.xcertplay.media.AndroidMediaSink sink2, int width2, int height2, java.lang.Object owner2, com.shilapi.xcertplay.CarPlaySessionDisplay display2, kotlin.jvm.functions.Function1<? super kotlin.jvm.functions.Function0<kotlin.Unit>, kotlin.Unit> stop) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(controller2, "controller");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(sink2, "sink");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(owner2, "owner");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(display2, "display");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(stop, "stop");
        if (controller != controller2) {
            callPopupReady = false;
            hotspotReady = null;
            connectedDeviceName = null;
        }
        stopAction = stop;
        owner = owner2;
        controller = controller2;
        sink = sink2;
        width = width2;
        height = height2;
        display = display2;
    }

    public final synchronized void fpPatchPanel(com.shilapi.xcertplay.orchestration.CarPlayController carPlayController, java.lang.Object obj, int i, int i2, com.shilapi.xcertplay.CarPlaySessionDisplay carPlaySessionDisplay) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(obj, "candidate");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(carPlaySessionDisplay, "display");
        if (carPlayController != null && controller == carPlayController && owner == obj) {
            width = i;
            height = i2;
            display = carPlaySessionDisplay;
        }
    }

    public static /* synthetic */ void clear$default(com.shilapi.xcertplay.CarPlayBackgroundSession carPlayBackgroundSession, com.shilapi.xcertplay.orchestration.CarPlayController carPlayController, boolean z, int i, java.lang.Object obj) {
        if ((i & 1) != 0) {
            carPlayController = null;
        }
        if ((i & 2) != 0) {
            z = false;
        }
        carPlayBackgroundSession.clear(carPlayController, z);
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0010 A[Catch: all -> 0x0025, TryCatch #0 {, blocks: (B:4:0x0003, B:9:0x000a, B:11:0x0010, B:12:0x0014), top: B:18:0x0003 }] */
    public final synchronized void clear(com.shilapi.xcertplay.orchestration.CarPlayController expected, boolean keepOwner) {
        if (expected != null) {
            if (controller != expected) {
                return;
            }
            controller = null;
            sink = null;
            if (!keepOwner) {
                stopAction = null;
                owner = null;
            }
            active = false;
            callPopupReady = false;
            hotspotReady = null;
            connectedDeviceName = null;
            width = 0;
            height = 0;
            display = null;
            return;
        }
        controller = null;
        sink = null;
        if (!keepOwner) {
            stopAction = null;
            owner = null;
        }
        active = false;
        callPopupReady = false;
        hotspotReady = null;
        connectedDeviceName = null;
        width = 0;
        height = 0;
        display = null;
        return;
        throw th;
    }
}
