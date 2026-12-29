package com.shilapi.xcertplay;

/* JADX INFO: compiled from: StreamingMirrorPresenter.kt */
@kotlin.Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0014\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u000b\bÆ\u0002\u0018\u00002\u00020\u0001:\u00044567B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u001a\u001a\u00020\u001bJ\u000e\u0010\u001c\u001a\u00020\u00142\u0006\u0010\u001d\u001a\u00020\u001eJ\u0014\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\u001d\u001a\u00020\u001eJ\u0014\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00100\t2\u0006\u0010\u001d\u001a\u00020\u001eJ\u0018\u0010!\u001a\u00020\u001b2\u0006\u0010\"\u001a\u00020#2\b\b\u0002\u0010$\u001a\u00020%J.\u0010&\u001a\u00020'2\u0006\u0010\"\u001a\u00020#2\u0006\u0010(\u001a\u00020)2\u0006\u0010*\u001a\u00020+2\u0006\u0010,\u001a\u00020-2\u0006\u0010.\u001a\u00020\u0014J\u0016\u0010/\u001a\u00020\u001b2\u0006\u0010,\u001a\u00020-2\u0006\u0010.\u001a\u00020\u0014J\u0010\u00100\u001a\u00020\u001b2\b\b\u0002\u00101\u001a\u00020\u0014J\u000e\u00102\u001a\u00020\u001b2\u0006\u0010\"\u001a\u00020#J\u0006\u00103\u001a\u00020\u0014R\u0011\u0010\u0004\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007R\"\u0010\b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\"\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\f\"\u0004\b\u0012\u0010\u000eR\u001e\u0010\u0013\u001a\u0004\u0018\u00010\u0014X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0019\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018¨\u00068"}, d2 = {"Lcom/shilapi/xcertplay/StreamingMirrorPresenter;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", "CROP_PRESETS", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "getCROP_PRESETS", "()[F", "testCamerasOverride", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "Lcom/shilapi/xcertplay/StreamingMirrorPresenter$CameraOption;", "getTestCamerasOverride", "()Ljava/util/List;", "setTestCamerasOverride", "(Ljava/util/List;)V", "testDisplaysOverride", "Lcom/shilapi/xcertplay/StreamingMirrorPresenter$DisplayOption;", "getTestDisplaysOverride", "setTestDisplaysOverride", "testCameraPermissionOverride", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "getTestCameraPermissionOverride", "()Ljava/lang/Boolean;", "setTestCameraPermissionOverride", "(Ljava/lang/Boolean;)V", "Ljava/lang/Boolean;", "invalidateDeviceCache", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "hasCameraPermission", "context", "Landroid/content/Context;", "listCameras", "listSecondaryDisplays", "ensureStartedIfEnabled", "activity", "Landroid/app/Activity;", "delayMs", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "start", "Lcom/shilapi/xcertplay/StreamingMirrorPresenter$StartResult;", "cameraId", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, com.shilapi.xcertplay.MapEmbedService.KEY_DISPLAY_ID, com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "cropScale", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "horizontalFlip", "updateTransform", "stop", "stopService", "onActivityDestroyed", "isRunning", "CameraFacing", "CameraOption", "DisplayOption", "StartResult", "common"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class StreamingMirrorPresenter {
    public static final com.shilapi.xcertplay.StreamingMirrorPresenter INSTANCE = new com.shilapi.xcertplay.StreamingMirrorPresenter();
    private static volatile java.lang.Boolean testCameraPermissionOverride;
    private static volatile java.util.List<com.shilapi.xcertplay.StreamingMirrorPresenter.CameraOption> testCamerasOverride;
    private static volatile java.util.List<com.shilapi.xcertplay.StreamingMirrorPresenter.DisplayOption> testDisplaysOverride;

    /* JADX INFO: compiled from: StreamingMirrorPresenter.kt */
    @kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/shilapi/xcertplay/StreamingMirrorPresenter$CameraFacing;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "(Ljava/lang/String;I)V", "BACK", "FRONT", "EXTERNAL", "UNKNOWN", "common"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum CameraFacing {
        BACK,
        FRONT,
        EXTERNAL,
        UNKNOWN;

        private static final /* synthetic */ kotlin.enums.EnumEntries $ENTRIES = kotlin.enums.EnumEntriesKt.enumEntries(values());

        public static kotlin.enums.EnumEntries<com.shilapi.xcertplay.StreamingMirrorPresenter.CameraFacing> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: compiled from: StreamingMirrorPresenter.kt */
    @kotlin.Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[com.zcplay.plugin.sdk.MirrorCameraFacing.values().length];
            try {
                iArr[com.zcplay.plugin.sdk.MirrorCameraFacing.BACK.ordinal()] = 1;
            } catch (java.lang.NoSuchFieldError unused) {
            }
            try {
                iArr[com.zcplay.plugin.sdk.MirrorCameraFacing.FRONT.ordinal()] = 2;
            } catch (java.lang.NoSuchFieldError unused2) {
            }
            try {
                iArr[com.zcplay.plugin.sdk.MirrorCameraFacing.EXTERNAL.ordinal()] = 3;
            } catch (java.lang.NoSuchFieldError unused3) {
            }
            try {
                iArr[com.zcplay.plugin.sdk.MirrorCameraFacing.UNKNOWN.ordinal()] = 4;
            } catch (java.lang.NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private StreamingMirrorPresenter() {
    }

    /* JADX INFO: compiled from: StreamingMirrorPresenter.kt */
    @kotlin.Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/shilapi/xcertplay/StreamingMirrorPresenter$CameraOption;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "id", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "facing", "Lcom/shilapi/xcertplay/StreamingMirrorPresenter$CameraFacing;", "<init>", "(Ljava/lang/String;Lcom/shilapi/xcertplay/StreamingMirrorPresenter$CameraFacing;)V", "getId", "()Ljava/lang/String;", "getFacing", "()Lcom/shilapi/xcertplay/StreamingMirrorPresenter$CameraFacing;", "component1", "component2", "copy", "equals", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "other", "hashCode", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "toString", "common"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class CameraOption {
        private final com.shilapi.xcertplay.StreamingMirrorPresenter.CameraFacing facing;
        private final java.lang.String id;

        public static /* synthetic */ com.shilapi.xcertplay.StreamingMirrorPresenter.CameraOption copy$default(com.shilapi.xcertplay.StreamingMirrorPresenter.CameraOption cameraOption, java.lang.String str, com.shilapi.xcertplay.StreamingMirrorPresenter.CameraFacing cameraFacing, int i, java.lang.Object obj) {
            if ((i & 1) != 0) {
                str = cameraOption.id;
            }
            if ((i & 2) != 0) {
                cameraFacing = cameraOption.facing;
            }
            return cameraOption.copy(str, cameraFacing);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final java.lang.String getId() {
            return this.id;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final com.shilapi.xcertplay.StreamingMirrorPresenter.CameraFacing getFacing() {
            return this.facing;
        }

        public final com.shilapi.xcertplay.StreamingMirrorPresenter.CameraOption copy(java.lang.String id, com.shilapi.xcertplay.StreamingMirrorPresenter.CameraFacing facing) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(id, "id");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(facing, "facing");
            return new com.shilapi.xcertplay.StreamingMirrorPresenter.CameraOption(id, facing);
        }

        public boolean equals(java.lang.Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof com.shilapi.xcertplay.StreamingMirrorPresenter.CameraOption)) {
                return false;
            }
            com.shilapi.xcertplay.StreamingMirrorPresenter.CameraOption cameraOption = (com.shilapi.xcertplay.StreamingMirrorPresenter.CameraOption) other;
            return kotlin.jvm.internal.Intrinsics.areEqual(this.id, cameraOption.id) && this.facing == cameraOption.facing;
        }

        public int hashCode() {
            return (this.id.hashCode() * 31) + this.facing.hashCode();
        }

        public java.lang.String toString() {
            return "CameraOption(id=" + this.id + ", facing=" + this.facing + ")";
        }

        public CameraOption(java.lang.String str, com.shilapi.xcertplay.StreamingMirrorPresenter.CameraFacing cameraFacing) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "id");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(cameraFacing, "facing");
            this.id = str;
            this.facing = cameraFacing;
        }

        public final java.lang.String getId() {
            return this.id;
        }

        public final com.shilapi.xcertplay.StreamingMirrorPresenter.CameraFacing getFacing() {
            return this.facing;
        }
    }

    /* JADX INFO: compiled from: StreamingMirrorPresenter.kt */
    @kotlin.Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J1\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000bR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000b¨\u0006\u001a"}, d2 = {"Lcom/shilapi/xcertplay/StreamingMirrorPresenter$DisplayOption;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, com.shilapi.xcertplay.MapEmbedService.KEY_DISPLAY_ID, com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "name", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, com.shilapi.xcertplay.MapEmbedService.KEY_WIDTH, com.shilapi.xcertplay.MapEmbedService.KEY_HEIGHT, "<init>", "(ILjava/lang/String;II)V", "getDisplayId", "()I", "getName", "()Ljava/lang/String;", "getWidth", "getHeight", "component1", "component2", "component3", "component4", "copy", "equals", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "other", "hashCode", "toString", "common"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class DisplayOption {
        private final int displayId;
        private final int height;
        private final java.lang.String name;
        private final int width;

        public static /* synthetic */ com.shilapi.xcertplay.StreamingMirrorPresenter.DisplayOption copy$default(com.shilapi.xcertplay.StreamingMirrorPresenter.DisplayOption displayOption, int i, java.lang.String str, int i2, int i3, int i4, java.lang.Object obj) {
            if ((i4 & 1) != 0) {
                i = displayOption.displayId;
            }
            if ((i4 & 2) != 0) {
                str = displayOption.name;
            }
            if ((i4 & 4) != 0) {
                i2 = displayOption.width;
            }
            if ((i4 & 8) != 0) {
                i3 = displayOption.height;
            }
            return displayOption.copy(i, str, i2, i3);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getDisplayId() {
            return this.displayId;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final java.lang.String getName() {
            return this.name;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final int getWidth() {
            return this.width;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final int getHeight() {
            return this.height;
        }

        public final com.shilapi.xcertplay.StreamingMirrorPresenter.DisplayOption copy(int displayId, java.lang.String name, int width, int height) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(name, "name");
            return new com.shilapi.xcertplay.StreamingMirrorPresenter.DisplayOption(displayId, name, width, height);
        }

        public boolean equals(java.lang.Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof com.shilapi.xcertplay.StreamingMirrorPresenter.DisplayOption)) {
                return false;
            }
            com.shilapi.xcertplay.StreamingMirrorPresenter.DisplayOption displayOption = (com.shilapi.xcertplay.StreamingMirrorPresenter.DisplayOption) other;
            return this.displayId == displayOption.displayId && kotlin.jvm.internal.Intrinsics.areEqual(this.name, displayOption.name) && this.width == displayOption.width && this.height == displayOption.height;
        }

        public int hashCode() {
            return (((((java.lang.Integer.hashCode(this.displayId) * 31) + this.name.hashCode()) * 31) + java.lang.Integer.hashCode(this.width)) * 31) + java.lang.Integer.hashCode(this.height);
        }

        public java.lang.String toString() {
            return "DisplayOption(displayId=" + this.displayId + ", name=" + this.name + ", width=" + this.width + ", height=" + this.height + ")";
        }

        public DisplayOption(int i, java.lang.String str, int i2, int i3) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "name");
            this.displayId = i;
            this.name = str;
            this.width = i2;
            this.height = i3;
        }

        public final int getDisplayId() {
            return this.displayId;
        }

        public final java.lang.String getName() {
            return this.name;
        }

        public final int getWidth() {
            return this.width;
        }

        public final int getHeight() {
            return this.height;
        }
    }

    /* JADX INFO: compiled from: StreamingMirrorPresenter.kt */
    @kotlin.Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u001f\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00032\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0014"}, d2 = {"Lcom/shilapi/xcertplay/StreamingMirrorPresenter$StartResult;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "started", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "errorCode", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "(ZLjava/lang/String;)V", "getStarted", "()Z", "getErrorCode", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "other", "hashCode", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "toString", "common"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class StartResult {
        private final java.lang.String errorCode;
        private final boolean started;

        public static /* synthetic */ com.shilapi.xcertplay.StreamingMirrorPresenter.StartResult copy$default(com.shilapi.xcertplay.StreamingMirrorPresenter.StartResult startResult, boolean z, java.lang.String str, int i, java.lang.Object obj) {
            if ((i & 1) != 0) {
                z = startResult.started;
            }
            if ((i & 2) != 0) {
                str = startResult.errorCode;
            }
            return startResult.copy(z, str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final boolean getStarted() {
            return this.started;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final java.lang.String getErrorCode() {
            return this.errorCode;
        }

        public final com.shilapi.xcertplay.StreamingMirrorPresenter.StartResult copy(boolean started, java.lang.String errorCode) {
            return new com.shilapi.xcertplay.StreamingMirrorPresenter.StartResult(started, errorCode);
        }

        public boolean equals(java.lang.Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof com.shilapi.xcertplay.StreamingMirrorPresenter.StartResult)) {
                return false;
            }
            com.shilapi.xcertplay.StreamingMirrorPresenter.StartResult startResult = (com.shilapi.xcertplay.StreamingMirrorPresenter.StartResult) other;
            return this.started == startResult.started && kotlin.jvm.internal.Intrinsics.areEqual(this.errorCode, startResult.errorCode);
        }

        public int hashCode() {
            int iHashCode = java.lang.Boolean.hashCode(this.started) * 31;
            java.lang.String str = this.errorCode;
            return iHashCode + (str == null ? 0 : str.hashCode());
        }

        public java.lang.String toString() {
            return "StartResult(started=" + this.started + ", errorCode=" + this.errorCode + ")";
        }

        public StartResult(boolean z, java.lang.String str) {
            this.started = z;
            this.errorCode = str;
        }

        public /* synthetic */ StartResult(boolean z, java.lang.String str, int i, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this(z, (i & 2) != 0 ? null : str);
        }

        public final boolean getStarted() {
            return this.started;
        }

        public final java.lang.String getErrorCode() {
            return this.errorCode;
        }
    }

    public final float[] getCROP_PRESETS() {
        java.util.List cropPresets;
        float[] floatArray;
        com.zcplay.plugin.sdk.StreamingMirrorController streamingMirrorControllerStreamingMirror = com.zcplay.plugin.sdk.PluginRegistry.INSTANCE.streamingMirror();
        return (streamingMirrorControllerStreamingMirror == null || (cropPresets = streamingMirrorControllerStreamingMirror.getCropPresets()) == null || (floatArray = kotlin.collections.CollectionsKt.toFloatArray(cropPresets)) == null) ? new float[]{1.0f, 1.1f, 1.25f, 1.45f} : floatArray;
    }

    public final void fpAssignTestCamerasOverride(java.util.List<com.shilapi.xcertplay.StreamingMirrorPresenter.CameraOption> list) {
        testCamerasOverride = list;
    }

    public final java.util.List<com.shilapi.xcertplay.StreamingMirrorPresenter.CameraOption> fpFetchTestCamerasOverride() {
        return testCamerasOverride;
    }

    public final void fpAssignTestDisplaysOverride(java.util.List<com.shilapi.xcertplay.StreamingMirrorPresenter.DisplayOption> list) {
        testDisplaysOverride = list;
    }

    public final java.util.List<com.shilapi.xcertplay.StreamingMirrorPresenter.DisplayOption> fpFetchTestDisplaysOverride() {
        return testDisplaysOverride;
    }

    public final void fpAssignTestLensGrantOverride(java.lang.Boolean bool) {
        testCameraPermissionOverride = bool;
    }

    public final java.lang.Boolean fpFetchTestLensGrantOverride() {
        return testCameraPermissionOverride;
    }

    public final void invalidateDeviceCache() {
        com.zcplay.plugin.sdk.StreamingMirrorController streamingMirrorControllerStreamingMirror = com.zcplay.plugin.sdk.PluginRegistry.INSTANCE.streamingMirror();
        if (streamingMirrorControllerStreamingMirror != null) {
            streamingMirrorControllerStreamingMirror.invalidateDeviceCache();
        }
    }

    public final boolean hasCameraPermission(android.content.Context context) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        java.lang.Boolean bool = testCameraPermissionOverride;
        if (bool != null) {
            return bool.booleanValue();
        }
        com.zcplay.plugin.sdk.StreamingMirrorController streamingMirrorControllerStreamingMirror = com.zcplay.plugin.sdk.PluginRegistry.INSTANCE.streamingMirror();
        if (streamingMirrorControllerStreamingMirror != null) {
            return streamingMirrorControllerStreamingMirror.hasCameraPermission(context);
        }
        return false;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final java.util.List<com.shilapi.xcertplay.StreamingMirrorPresenter.CameraOption> listCameras(android.content.Context context) throws kotlin.NoWhenBranchMatchedException {
        java.util.ArrayList arrayList;
        java.util.List listListCameras;
        com.shilapi.xcertplay.StreamingMirrorPresenter.CameraFacing cameraFacing;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        java.util.List<com.shilapi.xcertplay.StreamingMirrorPresenter.CameraOption> list = testCamerasOverride;
        if (list != null) {
            return list;
        }
        com.zcplay.plugin.sdk.StreamingMirrorController streamingMirrorControllerStreamingMirror = com.zcplay.plugin.sdk.PluginRegistry.INSTANCE.streamingMirror();
        if (streamingMirrorControllerStreamingMirror == null || (listListCameras = streamingMirrorControllerStreamingMirror.listCameras(context)) == null) {
            arrayList = null;
        } else {
            java.util.List<com.zcplay.plugin.sdk.MirrorCameraOption> list2 = listListCameras;
            java.util.ArrayList arrayList2 = new java.util.ArrayList(kotlin.collections.CollectionsKt.collectionSizeOrDefault(list2, 10));
            for (com.zcplay.plugin.sdk.MirrorCameraOption mirrorCameraOption : list2) {
                int i = com.shilapi.xcertplay.StreamingMirrorPresenter.WhenMappings.$EnumSwitchMapping$0[mirrorCameraOption.getFacing().ordinal()];
                if (i == 1) {
                    cameraFacing = com.shilapi.xcertplay.StreamingMirrorPresenter.CameraFacing.BACK;
                } else if (i == 2) {
                    cameraFacing = com.shilapi.xcertplay.StreamingMirrorPresenter.CameraFacing.FRONT;
                } else if (i == 3) {
                    cameraFacing = com.shilapi.xcertplay.StreamingMirrorPresenter.CameraFacing.EXTERNAL;
                } else {
                    if (i != 4) {
                        throw new kotlin.NoWhenBranchMatchedException();
                    }
                    cameraFacing = com.shilapi.xcertplay.StreamingMirrorPresenter.CameraFacing.UNKNOWN;
                }
                arrayList2.add(new com.shilapi.xcertplay.StreamingMirrorPresenter.CameraOption(mirrorCameraOption.getId(), cameraFacing));
            }
            arrayList = arrayList2;
        }
        return arrayList == null ? kotlin.collections.CollectionsKt.emptyList() : arrayList;
    }

    public final java.util.List<com.shilapi.xcertplay.StreamingMirrorPresenter.DisplayOption> listSecondaryDisplays(android.content.Context context) {
        java.util.ArrayList arrayList;
        java.util.List listListSecondaryDisplays;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        java.util.List<com.shilapi.xcertplay.StreamingMirrorPresenter.DisplayOption> list = testDisplaysOverride;
        if (list != null) {
            return list;
        }
        com.zcplay.plugin.sdk.StreamingMirrorController streamingMirrorControllerStreamingMirror = com.zcplay.plugin.sdk.PluginRegistry.INSTANCE.streamingMirror();
        if (streamingMirrorControllerStreamingMirror == null || (listListSecondaryDisplays = streamingMirrorControllerStreamingMirror.listSecondaryDisplays(context)) == null) {
            arrayList = null;
        } else {
            java.util.List<com.zcplay.plugin.sdk.MirrorDisplayOption> list2 = listListSecondaryDisplays;
            java.util.ArrayList arrayList2 = new java.util.ArrayList(kotlin.collections.CollectionsKt.collectionSizeOrDefault(list2, 10));
            for (com.zcplay.plugin.sdk.MirrorDisplayOption mirrorDisplayOption : list2) {
                arrayList2.add(new com.shilapi.xcertplay.StreamingMirrorPresenter.DisplayOption(mirrorDisplayOption.getDisplayId(), mirrorDisplayOption.getName(), mirrorDisplayOption.getWidth(), mirrorDisplayOption.getHeight()));
            }
            arrayList = arrayList2;
        }
        return arrayList == null ? kotlin.collections.CollectionsKt.emptyList() : arrayList;
    }

    public static /* synthetic */ void ensureStartedIfEnabled$default(com.shilapi.xcertplay.StreamingMirrorPresenter streamingMirrorPresenter, android.app.Activity activity, long j, int i, java.lang.Object obj) {
        if ((i & 2) != 0) {
            j = 550;
        }
        streamingMirrorPresenter.ensureStartedIfEnabled(activity, j);
    }

    public final void ensureStartedIfEnabled(android.app.Activity activity, long delayMs) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(activity, "activity");
        com.zcplay.plugin.sdk.StreamingMirrorController streamingMirrorControllerStreamingMirror = com.zcplay.plugin.sdk.PluginRegistry.INSTANCE.streamingMirror();
        if (streamingMirrorControllerStreamingMirror != null) {
            streamingMirrorControllerStreamingMirror.ensureStartedIfEnabled(activity, delayMs);
        }
    }

    public final com.shilapi.xcertplay.StreamingMirrorPresenter.StartResult start(android.app.Activity activity, java.lang.String cameraId, int displayId, float cropScale, boolean horizontalFlip) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(activity, "activity");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(cameraId, "cameraId");
        com.zcplay.plugin.sdk.StreamingMirrorController streamingMirrorControllerStreamingMirror = com.zcplay.plugin.sdk.PluginRegistry.INSTANCE.streamingMirror();
        if (streamingMirrorControllerStreamingMirror == null) {
            return new com.shilapi.xcertplay.StreamingMirrorPresenter.StartResult(false, "plugin_not_installed");
        }
        com.zcplay.plugin.sdk.MirrorStartResult mirrorStartResultStart = streamingMirrorControllerStreamingMirror.start(activity, cameraId, displayId, cropScale, horizontalFlip);
        return new com.shilapi.xcertplay.StreamingMirrorPresenter.StartResult(mirrorStartResultStart.getStarted(), mirrorStartResultStart.getErrorCode());
    }

    public final void updateTransform(float cropScale, boolean horizontalFlip) {
        com.zcplay.plugin.sdk.StreamingMirrorController streamingMirrorControllerStreamingMirror = com.zcplay.plugin.sdk.PluginRegistry.INSTANCE.streamingMirror();
        if (streamingMirrorControllerStreamingMirror != null) {
            streamingMirrorControllerStreamingMirror.updateTransform(cropScale, horizontalFlip);
        }
    }

    public static /* synthetic */ void stop$default(com.shilapi.xcertplay.StreamingMirrorPresenter streamingMirrorPresenter, boolean z, int i, java.lang.Object obj) {
        if ((i & 1) != 0) {
            z = true;
        }
        streamingMirrorPresenter.stop(z);
    }

    public final void stop(boolean stopService) {
        com.zcplay.plugin.sdk.StreamingMirrorController streamingMirrorControllerStreamingMirror = com.zcplay.plugin.sdk.PluginRegistry.INSTANCE.streamingMirror();
        if (streamingMirrorControllerStreamingMirror != null) {
            streamingMirrorControllerStreamingMirror.stop(stopService);
        }
    }

    public final void onActivityDestroyed(android.app.Activity activity) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(activity, "activity");
        com.zcplay.plugin.sdk.StreamingMirrorController streamingMirrorControllerStreamingMirror = com.zcplay.plugin.sdk.PluginRegistry.INSTANCE.streamingMirror();
        if (streamingMirrorControllerStreamingMirror != null) {
            streamingMirrorControllerStreamingMirror.onActivityDestroyed(activity);
        }
    }

    public final boolean isRunning() {
        com.zcplay.plugin.sdk.StreamingMirrorController streamingMirrorControllerStreamingMirror = com.zcplay.plugin.sdk.PluginRegistry.INSTANCE.streamingMirror();
        return streamingMirrorControllerStreamingMirror != null && streamingMirrorControllerStreamingMirror.isRunning();
    }
}
