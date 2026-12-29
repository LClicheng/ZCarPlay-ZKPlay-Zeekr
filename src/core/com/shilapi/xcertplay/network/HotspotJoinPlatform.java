package com.shilapi.xcertplay.network;

/* JADX INFO: compiled from: HotspotJoinPlatform.kt */
@kotlin.Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u0000 (2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001(B1\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0010\b\u0002\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\t¢\u0006\u0004\b\u000b\u0010\fJ\b\u0010\u0016\u001a\u00020\u0007H\u0016J\b\u0010\u0017\u001a\u00020\u0002H\u0016J\u000f\u0010\u0018\u001a\u0004\u0018\u00010\u0019H\u0016¢\u0006\u0002\u0010\u001aJ\u0010\u0010\u001b\u001a\u00020\u00192\u0006\u0010\u001c\u001a\u00020\u0002H\u0016J\u0012\u0010\u001d\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u001c\u001a\u00020\u0002H\u0016J\u0016\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00020\u001f2\u0006\u0010\u001c\u001a\u00020\u0002H\u0002J\u0010\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020\u0002H\u0002J\u001e\u0010#\u001a\u00020\u00022\u0006\u0010\u001c\u001a\u00020\u00022\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00020\u001fH\u0002R\u000e\u0010\u0003\u001a\u00020\u0002X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010\r\u001a\u0012\u0012\u0002\b\u0003 \u000f*\b\u0012\u0002\b\u0003\u0018\u00010\u000e0\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010\u0010\u001a\u0012\u0012\u0002\b\u0003 \u000f*\b\u0012\u0002\b\u0003\u0018\u00010\u000e0\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010\u0011\u001a\u0012\u0012\u0002\b\u0003 \u000f*\b\u0012\u0002\b\u0003\u0018\u00010\u000e0\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0012\u001a\n \u000f*\u0004\u0018\u00010\u00130\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0014\u001a\n \u000f*\u0004\u0018\u00010\u00130\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0015\u001a\n \u000f*\u0004\u0018\u00010\u00130\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00020%¢\u0006\b\n\u0000\u001a\u0004\b&\u0010'¨\u0006)"}, d2 = {"Lcom/shilapi/xcertplay/network/HotspotJoinPlatform;", "Lcom/shilapi/xcertplay/network/HotspotJoinTransaction$Port;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "wifi", "api", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "firmwareKey", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "capability", "Lkotlin/Function0;", "Lcom/shilapi/xcertplay/network/HotspotJoinCapability$Snapshot;", "<init>", "(Ljava/lang/Object;ILjava/lang/String;Lkotlin/jvm/functions/Function0;)V", "configType", "Ljava/lang/Class;", "kotlin.jvm.PlatformType", "builderType", "elementType", "getConfig", "Ljava/lang/reflect/Method;", "setConfig", "getState", "firmware", "read", "hotspotOff", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "()Ljava/lang/Boolean;", "write", "config", "repaired", "elements", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "description", "Lcom/shilapi/xcertplay/network/HotspotJoinElement$Element;", "element", "withElements", "codec", "Lcom/shilapi/xcertplay/network/HotspotJoinJournal$Codec;", "getCodec", "()Lcom/shilapi/xcertplay/network/HotspotJoinJournal$Codec;", "Companion", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class HotspotJoinPlatform implements com.shilapi.xcertplay.network.HotspotJoinTransaction.Port<java.lang.Object> {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final com.shilapi.xcertplay.network.HotspotJoinPlatform.Companion INSTANCE = new com.shilapi.xcertplay.network.HotspotJoinPlatform.Companion(null);
    private final int api;
    private final java.lang.Class<?> builderType;
    private final kotlin.jvm.functions.Function0<com.shilapi.xcertplay.network.HotspotJoinCapability.Snapshot> capability;
    private final com.shilapi.xcertplay.network.HotspotJoinJournal.Codec<java.lang.Object> codec;
    private final java.lang.Class<?> configType;
    private final java.lang.Class<?> elementType;
    private final java.lang.String firmwareKey;
    private final java.lang.reflect.Method getConfig;
    private final java.lang.reflect.Method getState;
    private final java.lang.reflect.Method setConfig;
    private final java.lang.Object wifi;

    public HotspotJoinPlatform(java.lang.Object obj, int i, java.lang.String str, kotlin.jvm.functions.Function0<com.shilapi.xcertplay.network.HotspotJoinCapability.Snapshot> function0) throws java.lang.ClassNotFoundException {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(obj, "wifi");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "firmwareKey");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(function0, "capability");
        this.wifi = obj;
        this.api = i;
        this.firmwareKey = str;
        this.capability = function0;
        java.lang.Class<?> cls = java.lang.Class.forName("android.net.wifi.SoftApConfiguration");
        this.configType = cls;
        this.builderType = java.lang.Class.forName("android.net.wifi.SoftApConfiguration$Builder");
        this.elementType = java.lang.Class.forName("android.net.wifi.ScanResult$InformationElement");
        this.getConfig = obj.getClass().getMethod("getSoftApConfiguration", null);
        this.setConfig = obj.getClass().getMethod("setSoftApConfiguration", cls, java.lang.String.class);
        this.getState = obj.getClass().getMethod("getWifiApEnabledState", null);
        this.codec = new com.shilapi.xcertplay.network.HotspotJoinJournal.Codec<java.lang.Object>() { // from class: com.shilapi.xcertplay.network.HotspotJoinPlatform$codec$1
            @Override // com.shilapi.xcertplay.network.HotspotJoinJournal.Codec
            public byte[] encode(java.lang.Object config) {
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(config, "config");
                android.os.Parcel parcelObtain = android.os.Parcel.obtain();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(parcelObtain, "obtain(...)");
                try {
                    ((android.os.Parcelable) config).writeToParcel(parcelObtain, 0);
                    byte[] bArrMarshall = parcelObtain.marshall();
                    kotlin.jvm.internal.Intrinsics.checkNotNull(bArrMarshall);
                    return bArrMarshall;
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // com.shilapi.xcertplay.network.HotspotJoinJournal.Codec
            public java.lang.Object decode(byte[] bytes) {
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(bytes, "bytes");
                android.os.Parcel parcelObtain = android.os.Parcel.obtain();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(parcelObtain, "obtain(...)");
                try {
                    parcelObtain.unmarshall(bytes, 0, bytes.length);
                    parcelObtain.setDataPosition(0);
                    java.lang.Object obj2 = this.this$0.configType.getField("CREATOR").get(null);
                    kotlin.jvm.internal.Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type android.os.Parcelable.Creator<*>");
                    java.lang.Object objCreateFromParcel = ((android.os.Parcelable.Creator) obj2).createFromParcel(parcelObtain);
                    if (objCreateFromParcel == null) {
                        throw new java.lang.IllegalStateException();
                    }
                    if (parcelObtain.dataAvail() != 0) {
                        throw new java.lang.IllegalStateException();
                    }
                    parcelObtain.recycle();
                    return objCreateFromParcel;
                } catch (java.lang.Throwable th) {
                    parcelObtain.recycle();
                    throw th;
                }
            }
        };
    }

    public /* synthetic */ HotspotJoinPlatform(final java.lang.Object obj, int i, java.lang.String str, kotlin.jvm.functions.Function0 function0, int i2, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this(obj, i, str, (i2 & 8) != 0 ? new kotlin.jvm.functions.Function0() { // from class: com.shilapi.xcertplay.network.HotspotJoinPlatform$$ExternalSyntheticLambda1
            public final java.lang.Object invoke() {
                return com.shilapi.xcertplay.network.HotspotJoinPlatform._init_$lambda$0(obj);
            }
        } : function0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final com.shilapi.xcertplay.network.HotspotJoinCapability.Snapshot _init_$lambda$0(java.lang.Object obj) {
        return com.shilapi.xcertplay.network.HotspotJoinCapability.INSTANCE.read(obj);
    }

    @Override // com.shilapi.xcertplay.network.HotspotJoinTransaction.Port
    /* JADX INFO: renamed from: firmware, reason: from getter */
    public java.lang.String getFirmwareKey() {
        return this.firmwareKey;
    }

    @Override // com.shilapi.xcertplay.network.HotspotJoinTransaction.Port
    public java.lang.Object read() throws java.lang.IllegalAccessException, java.lang.reflect.InvocationTargetException {
        java.lang.Object objInvoke = this.getConfig.invoke(this.wifi, null);
        if (objInvoke != null) {
            return objInvoke;
        }
        throw new java.lang.IllegalStateException();
    }

    @Override // com.shilapi.xcertplay.network.HotspotJoinTransaction.Port
    public java.lang.Boolean hotspotOff() throws java.lang.IllegalAccessException, java.lang.reflect.InvocationTargetException {
        java.lang.Object objInvoke = this.getState.invoke(this.wifi, null);
        java.lang.Integer num = objInvoke instanceof java.lang.Integer ? (java.lang.Integer) objInvoke : null;
        if (num != null && num.intValue() == 11) {
            return true;
        }
        return (num != null && num.intValue() == 13) ? false : null;
    }

    @Override // com.shilapi.xcertplay.network.HotspotJoinTransaction.Port
    public boolean write(java.lang.Object config) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(config, "config");
        return kotlin.jvm.internal.Intrinsics.areEqual(this.setConfig.invoke(this.wifi, config, com.shilapi.xcertplay.network.WifiAutojoinSwitch.SHELL_PACKAGE), true);
    }

    @Override // com.shilapi.xcertplay.network.HotspotJoinTransaction.Port
    public java.lang.Object repaired(java.lang.Object config) throws java.lang.IllegalAccessException, java.lang.InstantiationException, java.lang.reflect.InvocationTargetException {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(config, "config");
        if (this.api < 33 || !kotlin.jvm.internal.Intrinsics.areEqual(this.configType.getMethod("isUserConfiguration", null).invoke(config, null), true)) {
            return null;
        }
        java.lang.Object objInvoke = this.configType.getMethod("getBands", null).invoke(config, null);
        kotlin.jvm.internal.Intrinsics.checkNotNull(objInvoke, "null cannot be cast to non-null type kotlin.IntArray");
        int[] iArr = (int[]) objInvoke;
        java.util.List<java.lang.Object> listElements = elements(config);
        java.util.List<java.lang.Object> list = listElements;
        java.util.ArrayList arrayList = new java.util.ArrayList(kotlin.collections.CollectionsKt.collectionSizeOrDefault(list, 10));
        java.util.Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(description(it.next()));
        }
        java.util.ArrayList arrayList2 = arrayList;
        java.util.List<com.shilapi.xcertplay.network.HotspotJoinElement.Element> listMerge = com.shilapi.xcertplay.network.HotspotJoinElement.INSTANCE.merge(this.api, iArr, arrayList2);
        if (listMerge == null) {
            return null;
        }
        java.lang.Object objInvoke2 = this.configType.getMethod("getChannel", null).invoke(config, null);
        kotlin.jvm.internal.Intrinsics.checkNotNull(objInvoke2, "null cannot be cast to non-null type kotlin.Int");
        int iIntValue = ((java.lang.Integer) objInvoke2).intValue();
        com.shilapi.xcertplay.network.HotspotJoinCapability.Snapshot snapshot = (com.shilapi.xcertplay.network.HotspotJoinCapability.Snapshot) this.capability.invoke();
        if (snapshot != null && snapshot.fpOpAllows(iIntValue)) {
            if (kotlin.jvm.internal.Intrinsics.areEqual(listMerge, arrayList2)) {
                return config;
            }
            java.lang.Object objFpOpWithElements = fpOpWithElements(config, kotlin.collections.CollectionsKt.plus(listElements, this.elementType.getConstructor(java.lang.Integer.TYPE, java.lang.Integer.TYPE, byte[].class).newInstance(221, 0, new byte[]{0, -96, 64, 0, 0, 2, 0, 33})));
            if (kotlin.jvm.internal.Intrinsics.areEqual(fpOpWithElements(objFpOpWithElements, listElements), config)) {
                java.util.List<java.lang.Object> listElements2 = elements(objFpOpWithElements);
                java.util.ArrayList arrayList3 = new java.util.ArrayList(kotlin.collections.CollectionsKt.collectionSizeOrDefault(listElements2, 10));
                java.util.Iterator<T> it2 = listElements2.iterator();
                while (it2.hasNext()) {
                    arrayList3.add(description(it2.next()));
                }
                if (kotlin.jvm.internal.Intrinsics.areEqual(arrayList3, listMerge)) {
                    return objFpOpWithElements;
                }
            }
        }
        return null;
    }

    private final java.util.List<java.lang.Object> elements(java.lang.Object config) throws java.lang.IllegalAccessException, java.lang.reflect.InvocationTargetException {
        java.lang.Object objInvoke = this.configType.getMethod("getVendorElements", null).invoke(config, null);
        kotlin.jvm.internal.Intrinsics.checkNotNull(objInvoke, "null cannot be cast to non-null type kotlin.collections.List<*>");
        java.util.List list = (java.util.List) objInvoke;
        java.util.ArrayList arrayList = new java.util.ArrayList(kotlin.collections.CollectionsKt.collectionSizeOrDefault(list, 10));
        for (java.lang.Object obj : list) {
            if (obj == null) {
                throw new java.lang.IllegalStateException();
            }
            arrayList.add(obj);
        }
        return arrayList;
    }

    private final com.shilapi.xcertplay.network.HotspotJoinElement.Element description(java.lang.Object element) throws java.lang.IllegalAccessException {
        java.lang.Object obj = this.elementType.getField("bytes").get(element);
        kotlin.jvm.internal.Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.ByteArray");
        return new com.shilapi.xcertplay.network.HotspotJoinElement.Element(this.elementType.getField("id").getInt(element), this.elementType.getField("idExt").getInt(element), kotlin.collections.ArraysKt.joinToString$default((byte[]) obj, com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, (java.lang.CharSequence) null, (java.lang.CharSequence) null, 0, (java.lang.CharSequence) null, new kotlin.jvm.functions.Function1() { // from class: com.shilapi.xcertplay.network.HotspotJoinPlatform$$ExternalSyntheticLambda0
            public final java.lang.Object invoke(java.lang.Object obj2) {
                return com.shilapi.xcertplay.network.HotspotJoinPlatform.description$lambda$3(((java.lang.Byte) obj2).byteValue());
            }
        }, 30, (java.lang.Object) null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final java.lang.CharSequence description$lambda$3(byte b) {
        java.lang.String str = java.lang.String.format("%02x", java.util.Arrays.copyOf(new java.lang.Object[]{java.lang.Integer.valueOf(b & 255)}, 1));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    private final java.lang.Object fpOpWithElements(java.lang.Object obj, java.util.List<? extends java.lang.Object> list) throws java.lang.IllegalAccessException, java.lang.InstantiationException, java.lang.reflect.InvocationTargetException {
        java.lang.Object objNewInstance = this.builderType.getConstructor(this.configType).newInstance(obj);
        this.builderType.getMethod("setVendorElements", java.util.List.class).invoke(objNewInstance, list);
        java.lang.Object objInvoke = this.builderType.getMethod("build", null).invoke(objNewInstance, null);
        if (objInvoke != null) {
            return objInvoke;
        }
        throw new java.lang.IllegalStateException();
    }

    public final com.shilapi.xcertplay.network.HotspotJoinJournal.Codec<java.lang.Object> getCodec() {
        return this.codec;
    }

    /* JADX INFO: compiled from: HotspotJoinPlatform.kt */
    @kotlin.Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0004\u001a\u00020\u0005¨\u0006\u0006"}, d2 = {"Lcom/shilapi/xcertplay/network/HotspotJoinPlatform$Companion;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", "connect", "Lcom/shilapi/xcertplay/network/HotspotJoinPlatform;", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final com.shilapi.xcertplay.network.HotspotJoinPlatform connect() {
            if (android.os.Build.VERSION.SDK_INT < 33) {
                throw new java.lang.IllegalArgumentException("Failed requirement.".toString());
            }
            java.lang.Object objInvoke = java.lang.Class.forName("android.os.ServiceManager").getMethod("getService", java.lang.String.class).invoke(null, "wifi");
            kotlin.jvm.internal.Intrinsics.checkNotNull(objInvoke, "null cannot be cast to non-null type android.os.IBinder");
            java.lang.Object objInvoke2 = java.lang.Class.forName("android.net.wifi.IWifiManager$Stub").getMethod("asInterface", android.os.IBinder.class).invoke(null, (android.os.IBinder) objInvoke);
            if (objInvoke2 == null) {
                throw new java.lang.IllegalStateException();
            }
            java.lang.String strCurrent = com.shilapi.xcertplay.network.HotspotJoinFirmware.INSTANCE.current();
            if (strCurrent == null) {
                throw new java.lang.UnsupportedOperationException();
            }
            return new com.shilapi.xcertplay.network.HotspotJoinPlatform(objInvoke2, android.os.Build.VERSION.SDK_INT, strCurrent, null, 8, null);
        }
    }
}
