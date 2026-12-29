package com.shilapi.xcertplay.transport;

/* JADX INFO: compiled from: UsbPermissionActivityProbe.kt */
@kotlin.Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\bÀ\u0002\u0018\u00002\u00020\u0001:\u0002\u0017\u0018B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tJ\u0017\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\rH\u0000¢\u0006\u0002\b\u000eJ\u0015\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0000¢\u0006\u0002\b\u0013J\u0018\u0010\u0014\u001a\u00020\u000b2\u0006\u0010\u0015\u001a\u00020\r2\u0006\u0010\u0016\u001a\u00020\u000bH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0080T¢\u0006\u0002\n\u0000¨\u0006\u0019"}, d2 = {"Lcom/shilapi/xcertplay/transport/UsbPermissionActivityProbe;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", "COMPONENT", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "inspect", "Lcom/shilapi/xcertplay/transport/UsbPermissionActivityProbe$Result;", "context", "Landroid/content/Context;", "supportsProbe", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "sdk", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "supportsProbe$shared", "probe", "Lcom/shilapi/xcertplay/transport/UsbPermissionActivityProbe$State;", "manager", "Landroid/content/pm/PackageManager;", "probe$shared", "enabled", "setting", "manifestEnabled", "State", "Result", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class UsbPermissionActivityProbe {
    public static final java.lang.String COMPONENT = "com.android.systemui/com.android.systemui.usb.UsbPermissionActivity";
    public static final com.shilapi.xcertplay.transport.UsbPermissionActivityProbe INSTANCE = new com.shilapi.xcertplay.transport.UsbPermissionActivityProbe();

    /* JADX INFO: compiled from: UsbPermissionActivityProbe.kt */
    @kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/shilapi/xcertplay/transport/UsbPermissionActivityProbe$State;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "(Ljava/lang/String;I)V", "AVAILABLE", "UNAVAILABLE", "UNKNOWN", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum State {
        AVAILABLE,
        UNAVAILABLE,
        UNKNOWN;

        private static final /* synthetic */ kotlin.enums.EnumEntries $ENTRIES = kotlin.enums.EnumEntriesKt.enumEntries(values());

        public static kotlin.enums.EnumEntries<com.shilapi.xcertplay.transport.UsbPermissionActivityProbe.State> getEntries() {
            return $ENTRIES;
        }
    }

    private final boolean enabled(int setting, boolean manifestEnabled) {
        if (setting != 0) {
            manifestEnabled = true;
            if (setting != 1) {
                return false;
            }
        }
        return manifestEnabled;
    }

    public final boolean supportsProbe$shared(int sdk) {
        return 25 <= sdk && sdk < 29;
    }

    private UsbPermissionActivityProbe() {
    }

    /* JADX INFO: compiled from: UsbPermissionActivityProbe.kt */
    @kotlin.Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010\b\u001a\u00020\tJ\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\tHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/shilapi/xcertplay/transport/UsbPermissionActivityProbe$Result;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "state", "Lcom/shilapi/xcertplay/transport/UsbPermissionActivityProbe$State;", "<init>", "(Lcom/shilapi/xcertplay/transport/UsbPermissionActivityProbe$State;)V", "getState", "()Lcom/shilapi/xcertplay/transport/UsbPermissionActivityProbe$State;", "diagnostic", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "component1", "copy", "equals", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "other", "hashCode", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "toString", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class Result {
        private final com.shilapi.xcertplay.transport.UsbPermissionActivityProbe.State state;

        public static /* synthetic */ com.shilapi.xcertplay.transport.UsbPermissionActivityProbe.Result copy$default(com.shilapi.xcertplay.transport.UsbPermissionActivityProbe.Result result, com.shilapi.xcertplay.transport.UsbPermissionActivityProbe.State state, int i, java.lang.Object obj) {
            if ((i & 1) != 0) {
                state = result.state;
            }
            return result.copy(state);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final com.shilapi.xcertplay.transport.UsbPermissionActivityProbe.State getState() {
            return this.state;
        }

        public final com.shilapi.xcertplay.transport.UsbPermissionActivityProbe.Result copy(com.shilapi.xcertplay.transport.UsbPermissionActivityProbe.State state) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(state, "state");
            return new com.shilapi.xcertplay.transport.UsbPermissionActivityProbe.Result(state);
        }

        public boolean equals(java.lang.Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof com.shilapi.xcertplay.transport.UsbPermissionActivityProbe.Result) && this.state == ((com.shilapi.xcertplay.transport.UsbPermissionActivityProbe.Result) other).state;
        }

        public int hashCode() {
            return this.state.hashCode();
        }

        public java.lang.String toString() {
            return "Result(state=" + this.state + ")";
        }

        public Result(com.shilapi.xcertplay.transport.UsbPermissionActivityProbe.State state) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(state, "state");
            this.state = state;
        }

        public final com.shilapi.xcertplay.transport.UsbPermissionActivityProbe.State getState() {
            return this.state;
        }

        public final java.lang.String diagnostic() {
            return "USB permission UI state=" + this.state + " component=com.android.systemui/com.android.systemui.usb.UsbPermissionActivity";
        }
    }

    public final com.shilapi.xcertplay.transport.UsbPermissionActivityProbe.Result inspect(android.content.Context context) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        if (!supportsProbe$shared$default(this, 0, 1, null)) {
            return new com.shilapi.xcertplay.transport.UsbPermissionActivityProbe.Result(com.shilapi.xcertplay.transport.UsbPermissionActivityProbe.State.UNKNOWN);
        }
        android.content.pm.PackageManager packageManager = context.getApplicationContext().getPackageManager();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(packageManager, "getPackageManager(...)");
        return new com.shilapi.xcertplay.transport.UsbPermissionActivityProbe.Result(probe$shared(packageManager));
    }

    public static /* synthetic */ boolean supportsProbe$shared$default(com.shilapi.xcertplay.transport.UsbPermissionActivityProbe usbPermissionActivityProbe, int i, int i2, java.lang.Object obj) {
        if ((i2 & 1) != 0) {
            i = android.os.Build.VERSION.SDK_INT;
        }
        return usbPermissionActivityProbe.supportsProbe$shared(i);
    }

    public final com.shilapi.xcertplay.transport.UsbPermissionActivityProbe.State probe$shared(android.content.pm.PackageManager manager) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(manager, "manager");
        try {
            android.content.ComponentName componentNameUnflattenFromString = android.content.ComponentName.unflattenFromString(COMPONENT);
            kotlin.jvm.internal.Intrinsics.checkNotNull(componentNameUnflattenFromString);
            android.content.pm.ActivityInfo activityInfo = manager.getActivityInfo(componentNameUnflattenFromString, com.shilapi.xcertplay.IphoneCornerMask.MAX_SIDE);
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(activityInfo, "getActivityInfo(...)");
            return (enabled(manager.getComponentEnabledSetting(componentNameUnflattenFromString), activityInfo.enabled) && enabled(manager.getApplicationEnabledSetting(componentNameUnflattenFromString.getPackageName()), activityInfo.applicationInfo.enabled)) ? com.shilapi.xcertplay.transport.UsbPermissionActivityProbe.State.AVAILABLE : com.shilapi.xcertplay.transport.UsbPermissionActivityProbe.State.UNAVAILABLE;
        } catch (android.content.pm.PackageManager.NameNotFoundException unused) {
            return com.shilapi.xcertplay.transport.UsbPermissionActivityProbe.State.UNAVAILABLE;
        } catch (java.lang.Exception unused2) {
            return com.shilapi.xcertplay.transport.UsbPermissionActivityProbe.State.UNKNOWN;
        }
    }
}
