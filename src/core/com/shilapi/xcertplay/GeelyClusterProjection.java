package com.shilapi.xcertplay;

/* JADX INFO: compiled from: GeelyClusterProjection.kt */
@kotlin.Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0002\u0010\u000eJ\u001a\u0010\u000f\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\f2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0012J\u000e\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0011\u001a\u00020\u0012J\n\u0010\u0015\u001a\u0004\u0018\u00010\u0016H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Lcom/shilapi/xcertplay/GeelyClusterProjection;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", "TAG", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "SERVICE", "DESCRIPTOR", "NOTIFY_PROJECT_SCREEN_SWITCH", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "GET_PROJECT_SCREEN_STATUS", "heldInProcess", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "status", "()Ljava/lang/Boolean;", "set", "on", "context", "Landroid/content/Context;", "releaseStale", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "service", "Landroid/os/IBinder;", "common"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class GeelyClusterProjection {
    private static final java.lang.String DESCRIPTOR = "ecarx.dimprotocol.custom.service.IDimNaviService";
    private static final int GET_PROJECT_SCREEN_STATUS = 10;
    public static final com.shilapi.xcertplay.GeelyClusterProjection INSTANCE = new com.shilapi.xcertplay.GeelyClusterProjection();
    private static final int NOTIFY_PROJECT_SCREEN_SWITCH = 9;
    private static final java.lang.String SERVICE = "DimNaviService";
    private static final java.lang.String TAG = "DiPlay-Cluster";
    private static volatile boolean heldInProcess;

    /* JADX INFO: compiled from: GeelyClusterProjection.kt */
    @kotlin.Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[com.shilapi.xcertplay.StaleProjectionAction.values().length];
            try {
                iArr[com.shilapi.xcertplay.StaleProjectionAction.NONE.ordinal()] = 1;
            } catch (java.lang.NoSuchFieldError unused) {
            }
            try {
                iArr[com.shilapi.xcertplay.StaleProjectionAction.FORGET.ordinal()] = 2;
            } catch (java.lang.NoSuchFieldError unused2) {
            }
            try {
                iArr[com.shilapi.xcertplay.StaleProjectionAction.HAND_BACK.ordinal()] = 3;
            } catch (java.lang.NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private GeelyClusterProjection() {
    }

    public final java.lang.Boolean status() {
        android.os.IBinder iBinderService = service();
        if (iBinderService == null) {
            return null;
        }
        android.os.Parcel parcelObtain = android.os.Parcel.obtain();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(parcelObtain, "obtain(...)");
        android.os.Parcel parcelObtain2 = android.os.Parcel.obtain();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(parcelObtain2, "obtain(...)");
        try {
            parcelObtain.writeInterfaceToken(DESCRIPTOR);
            iBinderService.transact(10, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
            java.lang.Boolean boolValueOf = java.lang.Boolean.valueOf(parcelObtain2.readInt() != 0);
            parcelObtain2.recycle();
            parcelObtain.recycle();
            return boolValueOf;
        } catch (java.lang.Throwable th) {
            try {
                com.shilapi.xcertplay.DiagnosticLog.w(TAG, "dim projection: getDimProjectScreenStatus() failed", th);
                return null;
            } finally {
                parcelObtain2.recycle();
                parcelObtain.recycle();
            }
        }
    }

    public static /* synthetic */ boolean set$default(com.shilapi.xcertplay.GeelyClusterProjection geelyClusterProjection, boolean z, android.content.Context context, int i, java.lang.Object obj) {
        if ((i & 2) != 0) {
            context = null;
        }
        return geelyClusterProjection.set(z, context);
    }

    public final boolean set(boolean on, android.content.Context context) {
        android.os.IBinder iBinderService = service();
        if (iBinderService == null) {
            com.shilapi.xcertplay.DiagnosticLog.i(TAG, "dim projection: DimNaviService is not registered");
            return false;
        }
        android.os.Parcel parcelObtain = android.os.Parcel.obtain();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(parcelObtain, "obtain(...)");
        android.os.Parcel parcelObtain2 = android.os.Parcel.obtain();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(parcelObtain2, "obtain(...)");
        try {
            parcelObtain.writeInterfaceToken(DESCRIPTOR);
            parcelObtain.writeInt(on ? 1 : 0);
            iBinderService.transact(9, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
            com.shilapi.xcertplay.DiagnosticLog.i(TAG, "dim projection: notifyDimProjectScreenSwitch(" + on + ") ok");
            if (context != null) {
                com.shilapi.xcertplay.AirPlayPersistence.INSTANCE.fpStoreDashProjectionHeld(context, on);
            }
            heldInProcess = on;
            parcelObtain2.recycle();
            parcelObtain.recycle();
            return true;
        } catch (java.lang.Throwable th) {
            try {
                com.shilapi.xcertplay.DiagnosticLog.w(TAG, "dim projection: notifyDimProjectScreenSwitch(" + on + ") failed", th);
                return false;
            } finally {
                parcelObtain2.recycle();
                parcelObtain.recycle();
            }
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void fpDropStale(android.content.Context context) throws kotlin.NoWhenBranchMatchedException {
        java.lang.Object obj;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        boolean z = heldInProcess;
        boolean zFpPullDashProjectionHeld = com.shilapi.xcertplay.AirPlayPersistence.INSTANCE.fpPullDashProjectionHeld(context);
        boolean zLoadClusterMapEnabled = com.shilapi.xcertplay.AirPlayPersistence.INSTANCE.loadClusterMapEnabled(context);
        try {
            kotlin.Result.Companion companion = kotlin.Result.Companion;
            com.shilapi.xcertplay.GeelyClusterProjection geelyClusterProjection = this;
            obj = kotlin.Result.constructor-impl(java.lang.Boolean.valueOf(com.shilapi.xcertplay.GeelyClusterDisplay.supported$default(com.shilapi.xcertplay.GeelyClusterDisplay.INSTANCE, null, null, null, 7, null)));
        } catch (java.lang.Throwable th) {
            kotlin.Result.Companion companion2 = kotlin.Result.Companion;
            obj = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th));
        }
        if (kotlin.Result.isFailure-impl(obj)) {
            obj = false;
        }
        int i = com.shilapi.xcertplay.GeelyClusterProjection.WhenMappings.$EnumSwitchMapping$0[com.shilapi.xcertplay.GeelyClusterProjectionKt.fpStaleProjectionOp(z, zFpPullDashProjectionHeld, zLoadClusterMapEnabled, ((java.lang.Boolean) obj).booleanValue(), new com.shilapi.xcertplay.GeelyClusterProjection$releaseStale$action$2(this)).ordinal()];
        if (i != 1) {
            if (i == 2) {
                com.shilapi.xcertplay.AirPlayPersistence.INSTANCE.fpStoreDashProjectionHeld(context, false);
            } else {
                if (i != 3) {
                    throw new kotlin.NoWhenBranchMatchedException();
                }
                com.shilapi.xcertplay.DiagnosticLog.i(TAG, "dim projection: handing back a projection left on by a previous run");
                set(false, context);
            }
        }
    }

    private final android.os.IBinder service() {
        try {
            java.lang.Object objInvoke = java.lang.Class.forName("android.os.ServiceManager").getMethod("getService", java.lang.String.class).invoke(null, SERVICE);
            if (objInvoke instanceof android.os.IBinder) {
                return (android.os.IBinder) objInvoke;
            }
            return null;
        } catch (java.lang.Throwable th) {
            com.shilapi.xcertplay.DiagnosticLog.w(TAG, "dim projection: ServiceManager.getService(DimNaviService) failed", th);
            return null;
        }
    }
}
