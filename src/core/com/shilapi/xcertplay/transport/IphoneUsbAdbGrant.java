package com.shilapi.xcertplay.transport;

/* JADX INFO: compiled from: IphoneUsbAdbGrant.kt */
@kotlin.Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u0011\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001:\u0002\u001e\u001fB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u0007J\u0016\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010J.\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u00072\u0006\u0010\u0015\u001a\u00020\u00072\u0006\u0010\u0016\u001a\u00020\u0007J\u0010\u0010\u0017\u001a\u00020\f2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0005J/\u0010\u0019\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u00072\u000e\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u001bH\u0000¢\u0006\u0004\b\u001c\u0010\u001dR\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000¨\u0006 "}, d2 = {"Lcom/shilapi/xcertplay/transport/IphoneUsbAdbGrant;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", "HEADER", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "ANY_PRODUCT_ID", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "supported", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "sdk", "grant", "Lcom/shilapi/xcertplay/transport/IphoneUsbAdbGrant$Result;", "context", "Landroid/content/Context;", "device", "Landroid/hardware/usb/UsbDevice;", "command", "apk", "packageName", "targetUid", "vendorId", "productId", "parse", "output", "packageMatchesUid", "packagesForUid", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "packageMatchesUid$shared", "(Ljava/lang/String;I[Ljava/lang/String;)Z", "Code", "Result", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class IphoneUsbAdbGrant {
    public static final int ANY_PRODUCT_ID = -1;
    public static final java.lang.String HEADER = "DIPLAY_USB_GRANT_V1";
    public static final com.shilapi.xcertplay.transport.IphoneUsbAdbGrant INSTANCE = new com.shilapi.xcertplay.transport.IphoneUsbAdbGrant();

    /* JADX INFO: compiled from: IphoneUsbAdbGrant.kt */
    @kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, d2 = {"Lcom/shilapi/xcertplay/transport/IphoneUsbAdbGrant$Code;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "(Ljava/lang/String;I)V", "GRANTED", "NO_DEVICE", "ADB_UNAVAILABLE", "UNSUPPORTED", "DENIED", "ERROR", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum Code {
        GRANTED,
        NO_DEVICE,
        ADB_UNAVAILABLE,
        UNSUPPORTED,
        DENIED,
        ERROR;

        private static final /* synthetic */ kotlin.enums.EnumEntries $ENTRIES = kotlin.enums.EnumEntriesKt.enumEntries(values());

        public static kotlin.enums.EnumEntries<com.shilapi.xcertplay.transport.IphoneUsbAdbGrant.Code> getEntries() {
            return $ENTRIES;
        }
    }

    public final boolean supported(int sdk) {
        return sdk >= 25;
    }

    private IphoneUsbAdbGrant() {
    }

    /* JADX INFO: compiled from: IphoneUsbAdbGrant.kt */
    @kotlin.Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0005HÆ\u0003J'\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u000f2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0005HÖ\u0001J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u000e\u001a\u00020\u000f8F¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u001b"}, d2 = {"Lcom/shilapi/xcertplay/transport/IphoneUsbAdbGrant$Result;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "code", "Lcom/shilapi/xcertplay/transport/IphoneUsbAdbGrant$Code;", "attached", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "granted", "<init>", "(Lcom/shilapi/xcertplay/transport/IphoneUsbAdbGrant$Code;II)V", "getCode", "()Lcom/shilapi/xcertplay/transport/IphoneUsbAdbGrant$Code;", "getAttached", "()I", "getGranted", "permissionGranted", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "getPermissionGranted", "()Z", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "toString", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class Result {
        private final int attached;
        private final com.shilapi.xcertplay.transport.IphoneUsbAdbGrant.Code code;
        private final int granted;

        public static /* synthetic */ com.shilapi.xcertplay.transport.IphoneUsbAdbGrant.Result copy$default(com.shilapi.xcertplay.transport.IphoneUsbAdbGrant.Result result, com.shilapi.xcertplay.transport.IphoneUsbAdbGrant.Code code, int i, int i2, int i3, java.lang.Object obj) {
            if ((i3 & 1) != 0) {
                code = result.code;
            }
            if ((i3 & 2) != 0) {
                i = result.attached;
            }
            if ((i3 & 4) != 0) {
                i2 = result.granted;
            }
            return result.copy(code, i, i2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final com.shilapi.xcertplay.transport.IphoneUsbAdbGrant.Code getCode() {
            return this.code;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final int getAttached() {
            return this.attached;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final int getGranted() {
            return this.granted;
        }

        public final com.shilapi.xcertplay.transport.IphoneUsbAdbGrant.Result copy(com.shilapi.xcertplay.transport.IphoneUsbAdbGrant.Code code, int attached, int granted) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(code, "code");
            return new com.shilapi.xcertplay.transport.IphoneUsbAdbGrant.Result(code, attached, granted);
        }

        public boolean equals(java.lang.Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof com.shilapi.xcertplay.transport.IphoneUsbAdbGrant.Result)) {
                return false;
            }
            com.shilapi.xcertplay.transport.IphoneUsbAdbGrant.Result result = (com.shilapi.xcertplay.transport.IphoneUsbAdbGrant.Result) other;
            return this.code == result.code && this.attached == result.attached && this.granted == result.granted;
        }

        public int hashCode() {
            return (((this.code.hashCode() * 31) + java.lang.Integer.hashCode(this.attached)) * 31) + java.lang.Integer.hashCode(this.granted);
        }

        public java.lang.String toString() {
            return "Result(code=" + this.code + ", attached=" + this.attached + ", granted=" + this.granted + ")";
        }

        public Result(com.shilapi.xcertplay.transport.IphoneUsbAdbGrant.Code code, int i, int i2) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(code, "code");
            this.code = code;
            this.attached = i;
            this.granted = i2;
        }

        public /* synthetic */ Result(com.shilapi.xcertplay.transport.IphoneUsbAdbGrant.Code code, int i, int i2, int i3, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this(code, (i3 & 2) != 0 ? 0 : i, (i3 & 4) != 0 ? 0 : i2);
        }

        public final com.shilapi.xcertplay.transport.IphoneUsbAdbGrant.Code getCode() {
            return this.code;
        }

        public final int fpFetchAttached() {
            return this.attached;
        }

        public final int fpFetchGranted() {
            return this.granted;
        }

        public final boolean fpFetchGrantGranted() {
            return this.granted > 0;
        }
    }

    public static /* synthetic */ boolean supported$default(com.shilapi.xcertplay.transport.IphoneUsbAdbGrant iphoneUsbAdbGrant, int i, int i2, java.lang.Object obj) {
        if ((i2 & 1) != 0) {
            i = android.os.Build.VERSION.SDK_INT;
        }
        return iphoneUsbAdbGrant.supported(i);
    }

    public final com.shilapi.xcertplay.transport.IphoneUsbAdbGrant.Result grant(android.content.Context context, android.hardware.usb.UsbDevice device) {
        com.shilapi.xcertplay.transport.IphoneUsbAdbGrant.Result result;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(device, "device");
        if (!supported$default(this, 0, 1, null)) {
            return new com.shilapi.xcertplay.transport.IphoneUsbAdbGrant.Result(com.shilapi.xcertplay.transport.IphoneUsbAdbGrant.Code.UNSUPPORTED, 0, 0, 6, null);
        }
        if (device.getVendorId() != 1452) {
            return new com.shilapi.xcertplay.transport.IphoneUsbAdbGrant.Result(com.shilapi.xcertplay.transport.IphoneUsbAdbGrant.Code.DENIED, 0, 0, 6, null);
        }
        android.content.Context applicationContext = context.getApplicationContext();
        com.shilapi.xcertplay.adb.AdbKeys adbKeys = com.shilapi.xcertplay.adb.AdbKeys.INSTANCE;
        kotlin.jvm.internal.Intrinsics.checkNotNull(applicationContext);
        java.security.KeyPair keyPairFpPullExisting = adbKeys.fpPullExisting(applicationContext);
        if (keyPairFpPullExisting == null) {
            return new com.shilapi.xcertplay.transport.IphoneUsbAdbGrant.Result(com.shilapi.xcertplay.transport.IphoneUsbAdbGrant.Code.ADB_UNAVAILABLE, 0, 0, 6, null);
        }
        com.shilapi.xcertplay.adb.LocalAdb localAdb = new com.shilapi.xcertplay.adb.LocalAdb(keyPairFpPullExisting, null, 0, 6, null);
        try {
            com.shilapi.xcertplay.adb.LocalAdb localAdb2 = localAdb;
            if (localAdb2.connect(false) != com.shilapi.xcertplay.adb.LocalAdb.Access.READY) {
                result = new com.shilapi.xcertplay.transport.IphoneUsbAdbGrant.Result(com.shilapi.xcertplay.transport.IphoneUsbAdbGrant.Code.ADB_UNAVAILABLE, 0, 0, 6, null);
            } else {
                com.shilapi.xcertplay.transport.IphoneUsbAdbGrant iphoneUsbAdbGrant = INSTANCE;
                java.lang.String strAdbHelperClasspath = com.zcplay.shell.runtime.CoreBootLoader.INSTANCE.adbHelperClasspath(applicationContext);
                java.lang.String packageName = applicationContext.getPackageName();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(packageName, "getPackageName(...)");
                result = iphoneUsbAdbGrant.parse(localAdb2.shell(iphoneUsbAdbGrant.command(strAdbHelperClasspath, packageName, applicationContext.getApplicationInfo().uid, device.getVendorId(), device.getProductId()), com.shilapi.xcertplay.CarPlayVideo.SKIP_MILLIS));
            }
            kotlin.io.CloseableKt.closeFinally(localAdb, (java.lang.Throwable) null);
            return result;
        } catch (java.lang.Throwable th) {
            try {
                throw th;
            } catch (java.lang.Throwable th2) {
                kotlin.io.CloseableKt.closeFinally(localAdb, th);
                throw th2;
            }
        }
    }

    public final java.lang.String command(java.lang.String apk, java.lang.String packageName, int targetUid, int vendorId, int productId) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(apk, "apk");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(packageName, "packageName");
        if (!new kotlin.text.Regex("[a-zA-Z][a-zA-Z0-9_]*(?:\\.[a-zA-Z0-9_]+)+").matches(packageName)) {
            throw new java.lang.IllegalArgumentException("Failed requirement.".toString());
        }
        if (targetUid < 10000) {
            throw new java.lang.IllegalArgumentException("Failed requirement.".toString());
        }
        if (vendorId != 1452 || (productId != -1 && (productId < 0 || productId >= 65536))) {
            throw new java.lang.IllegalArgumentException("Failed requirement.".toString());
        }
        return "CLASSPATH=" + ("'" + kotlin.text.StringsKt.replace$default(apk, "'", "'\"'\"'", false, 4, (java.lang.Object) null) + "'") + " app_process /system/bin " + com.shilapi.xcertplay.transport.IphoneUsbGrantTool.class.getName() + " " + packageName + " " + targetUid + " " + vendorId + " " + productId;
    }

    /* JADX WARN: Code duplicated, block: B:56:0x0115  */
    public final com.shilapi.xcertplay.transport.IphoneUsbAdbGrant.Result parse(java.lang.String output) {
        java.lang.String string;
        kotlin.sequences.Sequence sequenceLineSequence;
        java.lang.String str;
        java.util.List listSplit$default;
        java.lang.Object next;
        if (output == null || (string = kotlin.text.StringsKt.trim(output).toString()) == null || (sequenceLineSequence = kotlin.text.StringsKt.lineSequence(string)) == null || (str = (java.lang.String) kotlin.sequences.SequencesKt.lastOrNull(sequenceLineSequence)) == null || (listSplit$default = kotlin.text.StringsKt.split$default(str, new char[]{'|'}, false, 0, 6, (java.lang.Object) null)) == null) {
            return new com.shilapi.xcertplay.transport.IphoneUsbAdbGrant.Result(com.shilapi.xcertplay.transport.IphoneUsbAdbGrant.Code.ERROR, 0, 0, 6, null);
        }
        if (listSplit$default.size() != 4 || !kotlin.jvm.internal.Intrinsics.areEqual(listSplit$default.get(0), HEADER)) {
            return new com.shilapi.xcertplay.transport.IphoneUsbAdbGrant.Result(com.shilapi.xcertplay.transport.IphoneUsbAdbGrant.Code.ERROR, 0, 0, 6, null);
        }
        java.util.Iterator it = com.shilapi.xcertplay.transport.IphoneUsbAdbGrant.Code.getEntries().iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!kotlin.jvm.internal.Intrinsics.areEqual(((com.shilapi.xcertplay.transport.IphoneUsbAdbGrant.Code) next).name(), listSplit$default.get(1)));
        com.shilapi.xcertplay.transport.IphoneUsbAdbGrant.Code code = (com.shilapi.xcertplay.transport.IphoneUsbAdbGrant.Code) next;
        if (code == null) {
            return new com.shilapi.xcertplay.transport.IphoneUsbAdbGrant.Result(com.shilapi.xcertplay.transport.IphoneUsbAdbGrant.Code.ERROR, 0, 0, 6, null);
        }
        java.util.List listDrop = kotlin.collections.CollectionsKt.drop(listSplit$default, 2);
        java.util.ArrayList arrayList = new java.util.ArrayList(kotlin.collections.CollectionsKt.collectionSizeOrDefault(listDrop, 10));
        java.util.Iterator it2 = listDrop.iterator();
        while (it2.hasNext()) {
            java.lang.Integer intOrNull = kotlin.text.StringsKt.toIntOrNull((java.lang.String) it2.next());
            if (intOrNull == null) {
                return new com.shilapi.xcertplay.transport.IphoneUsbAdbGrant.Result(com.shilapi.xcertplay.transport.IphoneUsbAdbGrant.Code.ERROR, 0, 0, 6, null);
            }
            intOrNull.intValue();
            arrayList.add(intOrNull);
        }
        java.util.ArrayList arrayList2 = arrayList;
        java.util.ArrayList arrayList3 = arrayList2;
        if ((arrayList3 instanceof java.util.Collection) && arrayList3.isEmpty()) {
            if (((java.lang.Number) arrayList2.get(1)).intValue() <= ((java.lang.Number) arrayList2.get(0)).intValue()) {
                if (code == com.shilapi.xcertplay.transport.IphoneUsbAdbGrant.Code.GRANTED) {
                }
            }
        } else {
            java.util.Iterator it3 = arrayList3.iterator();
            while (it3.hasNext()) {
                int iIntValue = ((java.lang.Number) it3.next()).intValue();
                if (!(iIntValue >= 0 && iIntValue < 17)) {
                }
            }
            if (((java.lang.Number) arrayList2.get(1)).intValue() <= ((java.lang.Number) arrayList2.get(0)).intValue()) {
                return (code == com.shilapi.xcertplay.transport.IphoneUsbAdbGrant.Code.GRANTED || ((java.lang.Number) arrayList2.get(1)).intValue() != 0) ? new com.shilapi.xcertplay.transport.IphoneUsbAdbGrant.Result(code, ((java.lang.Number) arrayList2.get(0)).intValue(), ((java.lang.Number) arrayList2.get(1)).intValue()) : new com.shilapi.xcertplay.transport.IphoneUsbAdbGrant.Result(com.shilapi.xcertplay.transport.IphoneUsbAdbGrant.Code.ERROR, 0, 0, 6, null);
            }
        }
        return new com.shilapi.xcertplay.transport.IphoneUsbAdbGrant.Result(com.shilapi.xcertplay.transport.IphoneUsbAdbGrant.Code.ERROR, 0, 0, 6, null);
    }

    public final boolean packageMatchesUid$shared(java.lang.String packageName, int targetUid, java.lang.String[] packagesForUid) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(packageName, "packageName");
        if (targetUid >= 10000) {
            if (packagesForUid == null) {
                packagesForUid = new java.lang.String[0];
            }
            if (kotlin.collections.ArraysKt.contains(packagesForUid, packageName)) {
                return true;
            }
        }
        return false;
    }
}
