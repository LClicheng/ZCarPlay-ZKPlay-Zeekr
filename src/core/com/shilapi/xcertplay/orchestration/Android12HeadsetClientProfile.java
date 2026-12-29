package com.shilapi.xcertplay.orchestration;

/* JADX INFO: compiled from: Android12HeadsetClientProfile.kt */
@kotlin.Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0001\u0018\u0000 \u00122\u00020\u0001:\u0001\u0012B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\b\u0010\n\u001a\u00020\u000bH\u0016J\b\u0010\f\u001a\u00020\rH\u0016J\b\u0010\u000e\u001a\u00020\u000fH\u0016J\u0010\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u000bH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/shilapi/xcertplay/orchestration/Android12HeadsetClientProfile;", "Lcom/shilapi/xcertplay/orchestration/CarPlayBluetoothMediaHandoff$Profile;", "api", "Landroid/os/IBinder;", "target", "Landroid/bluetooth/BluetoothDevice;", "context", "Landroid/content/Context;", "<init>", "(Landroid/os/IBinder;Landroid/bluetooth/BluetoothDevice;Landroid/content/Context;)V", "connectionState", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "disconnect", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "close", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "call", "code", "Companion", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class Android12HeadsetClientProfile implements com.shilapi.xcertplay.orchestration.CarPlayBluetoothMediaHandoff.Profile {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final com.shilapi.xcertplay.orchestration.Android12HeadsetClientProfile.Companion INSTANCE = new com.shilapi.xcertplay.orchestration.Android12HeadsetClientProfile.Companion(null);
    public static final java.lang.String DESCRIPTOR = "android.bluetooth.IBluetoothHeadsetClient";
    private final android.os.IBinder api;
    private final android.content.Context context;
    private final android.bluetooth.BluetoothDevice target;

    @Override // java.lang.AutoCloseable
    public void close() {
    }

    public Android12HeadsetClientProfile(android.os.IBinder iBinder, android.bluetooth.BluetoothDevice bluetoothDevice, android.content.Context context) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(iBinder, "api");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(bluetoothDevice, "target");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        this.api = iBinder;
        this.target = bluetoothDevice;
        this.context = context;
    }

    @Override // com.shilapi.xcertplay.orchestration.CarPlayBluetoothMediaHandoff.Profile
    public int connectionState() {
        return call(5);
    }

    @Override // com.shilapi.xcertplay.orchestration.CarPlayBluetoothMediaHandoff.Profile
    public boolean disconnect() {
        return call(2) != 0;
    }

    private final int call(int code) {
        if (!kotlin.jvm.internal.Intrinsics.areEqual(this.api.getInterfaceDescriptor(), DESCRIPTOR)) {
            throw new java.lang.IllegalStateException("Check failed.");
        }
        android.os.Parcel parcelObtain = android.os.Parcel.obtain();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(parcelObtain, "obtain(...)");
        android.os.Parcel parcelObtain2 = android.os.Parcel.obtain();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(parcelObtain2, "obtain(...)");
        try {
            parcelObtain.writeInterfaceToken(DESCRIPTOR);
            parcelObtain.writeInt(1);
            this.target.writeToParcel(parcelObtain, 0);
            parcelObtain.writeInt(1);
            this.context.getAttributionSource().writeToParcel(parcelObtain, 0);
            if (!this.api.transact(code, parcelObtain, parcelObtain2, 0)) {
                throw new java.lang.IllegalStateException("Check failed.");
            }
            parcelObtain2.readException();
            if (parcelObtain2.dataAvail() < 4) {
                throw new java.lang.IllegalStateException("Check failed.");
            }
            int i = parcelObtain2.readInt();
            parcelObtain.recycle();
            parcelObtain2.recycle();
            return i;
        } catch (java.lang.Throwable th) {
            parcelObtain.recycle();
            parcelObtain2.recycle();
            throw th;
        }
    }

    /* JADX INFO: compiled from: Android12HeadsetClientProfile.kt */
    @kotlin.Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J2\u0010\u0006\u001a\n\u0018\u00010\u0007j\u0004\u0018\u0001`\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00100\u000eR\u000e\u0010\u0004\u001a\u00020\u0005X\u0080T¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/shilapi/xcertplay/orchestration/Android12HeadsetClientProfile$Companion;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", "DESCRIPTOR", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "bind", "Ljava/lang/AutoCloseable;", "Lkotlin/AutoCloseable;", "context", "Landroid/content/Context;", "target", "Landroid/bluetooth/BluetoothDevice;", "connected", "Lkotlin/Function1;", "Lcom/shilapi/xcertplay/orchestration/CarPlayBluetoothMediaHandoff$Profile;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX WARN: Type inference failed for: r0v3, types: [com.shilapi.xcertplay.orchestration.Android12HeadsetClientProfile$Companion$bind$connection$1] */
        public final java.lang.AutoCloseable bind(final android.content.Context context, final android.bluetooth.BluetoothDevice target, final kotlin.jvm.functions.Function1<? super com.shilapi.xcertplay.orchestration.CarPlayBluetoothMediaHandoff.Profile, kotlin.Unit> connected) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(target, "target");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(connected, "connected");
            final ?? r0 = new android.content.ServiceConnection() { // from class: com.shilapi.xcertplay.orchestration.Android12HeadsetClientProfile$Companion$bind$connection$1
                @Override // android.content.ServiceConnection
                public void onServiceDisconnected(android.content.ComponentName name) {
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(name, "name");
                }

                @Override // android.content.ServiceConnection
                public void onServiceConnected(android.content.ComponentName name, android.os.IBinder service) {
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(name, "name");
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(service, "service");
                    connected.invoke(new com.shilapi.xcertplay.orchestration.Android12HeadsetClientProfile(service, target, context));
                }
            };
            android.content.Intent component = new android.content.Intent(com.shilapi.xcertplay.orchestration.Android12HeadsetClientProfile.DESCRIPTOR).setComponent(new android.content.ComponentName("com.android.bluetooth", "com.android.bluetooth.hfpclient.HeadsetClientService"));
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(component, "setComponent(...)");
            if (context.bindService(component, (android.content.ServiceConnection) r0, 1)) {
                return new java.lang.AutoCloseable() { // from class: com.shilapi.xcertplay.orchestration.Android12HeadsetClientProfile$Companion$$ExternalSyntheticLambda0
                    @Override // java.lang.AutoCloseable
                    public final void close() {
                        com.shilapi.xcertplay.orchestration.Android12HeadsetClientProfile.Companion.bind$lambda$0(context, r0);
                    }
                };
            }
            return null;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void bind$lambda$0(android.content.Context context, com.shilapi.xcertplay.orchestration.Android12HeadsetClientProfile$Companion$bind$connection$1 android12HeadsetClientProfile$Companion$bind$connection$1) {
            context.unbindService(android12HeadsetClientProfile$Companion$bind$connection$1);
        }
    }
}
