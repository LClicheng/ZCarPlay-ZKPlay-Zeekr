package com.shilapi.xcertplay.transport;

/* JADX INFO: compiled from: NcmFunctionDiscovery.kt */
@kotlin.Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\u0018B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\f\u001a\u0004\u0018\u00010\r2\u0006\u0010\u000e\u001a\u00020\u000fJ\u0012\u0010\u0010\u001a\u0004\u0018\u00010\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0002J\u0016\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00130\u00122\u0006\u0010\u000e\u001a\u00020\u000fH\u0002J\u001e\u0010\u0014\u001a\u0010\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u00152\u0006\u0010\u0017\u001a\u00020\u0013H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0019"}, d2 = {"Lcom/shilapi/xcertplay/transport/NcmFunctionDiscovery;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", "CONTROL_CLASS", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "CONTROL_SUBCLASS", "DATA_CLASS", "APPLE_ETHERNET_CLASS", "APPLE_ETHERNET_SUBCLASS", "APPLE_ETHERNET_PROTOCOL", "DATA_ALTERNATE_SETTING", "find", "Lcom/shilapi/xcertplay/transport/NcmFunctionDiscovery$NcmFunction;", "configuration", "Landroid/hardware/usb/UsbConfiguration;", "findCdcNcm", "interfaces", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "Landroid/hardware/usb/UsbInterface;", "bulkEndpoints", "Lkotlin/Pair;", "Landroid/hardware/usb/UsbEndpoint;", "usbInterface", "NcmFunction", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class NcmFunctionDiscovery {
    public static final int APPLE_ETHERNET_CLASS = 255;
    public static final int APPLE_ETHERNET_PROTOCOL = 1;
    public static final int APPLE_ETHERNET_SUBCLASS = 253;
    public static final int CONTROL_CLASS = 2;
    public static final int CONTROL_SUBCLASS = 13;
    public static final int DATA_ALTERNATE_SETTING = 1;
    public static final int DATA_CLASS = 10;
    public static final com.shilapi.xcertplay.transport.NcmFunctionDiscovery INSTANCE = new com.shilapi.xcertplay.transport.NcmFunctionDiscovery();

    private NcmFunctionDiscovery() {
    }

    /* JADX INFO: compiled from: NcmFunctionDiscovery.kt */
    @kotlin.Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B=\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0006HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003JI\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001e\u001a\u00020\u001fHÖ\u0001J\t\u0010 \u001a\u00020!HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0007\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0011\u0010\b\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0010R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\r¨\u0006\""}, d2 = {"Lcom/shilapi/xcertplay/transport/NcmFunctionDiscovery$NcmFunction;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "control", "Landroid/hardware/usb/UsbInterface;", "data", "statusIn", "Landroid/hardware/usb/UsbEndpoint;", "bulkIn", "bulkOut", "dataIdle", "<init>", "(Landroid/hardware/usb/UsbInterface;Landroid/hardware/usb/UsbInterface;Landroid/hardware/usb/UsbEndpoint;Landroid/hardware/usb/UsbEndpoint;Landroid/hardware/usb/UsbEndpoint;Landroid/hardware/usb/UsbInterface;)V", "getControl", "()Landroid/hardware/usb/UsbInterface;", "getData", "getStatusIn", "()Landroid/hardware/usb/UsbEndpoint;", "getBulkIn", "getBulkOut", "getDataIdle", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "other", "hashCode", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "toString", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class NcmFunction {
        private final android.hardware.usb.UsbEndpoint bulkIn;
        private final android.hardware.usb.UsbEndpoint bulkOut;
        private final android.hardware.usb.UsbInterface control;
        private final android.hardware.usb.UsbInterface data;
        private final android.hardware.usb.UsbInterface dataIdle;
        private final android.hardware.usb.UsbEndpoint statusIn;

        public static /* synthetic */ com.shilapi.xcertplay.transport.NcmFunctionDiscovery.NcmFunction copy$default(com.shilapi.xcertplay.transport.NcmFunctionDiscovery.NcmFunction ncmFunction, android.hardware.usb.UsbInterface usbInterface, android.hardware.usb.UsbInterface usbInterface2, android.hardware.usb.UsbEndpoint usbEndpoint, android.hardware.usb.UsbEndpoint usbEndpoint2, android.hardware.usb.UsbEndpoint usbEndpoint3, android.hardware.usb.UsbInterface usbInterface3, int i, java.lang.Object obj) {
            if ((i & 1) != 0) {
                usbInterface = ncmFunction.control;
            }
            if ((i & 2) != 0) {
                usbInterface2 = ncmFunction.data;
            }
            if ((i & 4) != 0) {
                usbEndpoint = ncmFunction.statusIn;
            }
            if ((i & 8) != 0) {
                usbEndpoint2 = ncmFunction.bulkIn;
            }
            if ((i & 16) != 0) {
                usbEndpoint3 = ncmFunction.bulkOut;
            }
            if ((i & 32) != 0) {
                usbInterface3 = ncmFunction.dataIdle;
            }
            android.hardware.usb.UsbEndpoint usbEndpoint4 = usbEndpoint3;
            android.hardware.usb.UsbInterface usbInterface4 = usbInterface3;
            return ncmFunction.copy(usbInterface, usbInterface2, usbEndpoint, usbEndpoint2, usbEndpoint4, usbInterface4);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final android.hardware.usb.UsbInterface getControl() {
            return this.control;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final android.hardware.usb.UsbInterface getData() {
            return this.data;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final android.hardware.usb.UsbEndpoint getStatusIn() {
            return this.statusIn;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final android.hardware.usb.UsbEndpoint getBulkIn() {
            return this.bulkIn;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final android.hardware.usb.UsbEndpoint getBulkOut() {
            return this.bulkOut;
        }

        /* JADX INFO: renamed from: component6, reason: from getter */
        public final android.hardware.usb.UsbInterface getDataIdle() {
            return this.dataIdle;
        }

        public final com.shilapi.xcertplay.transport.NcmFunctionDiscovery.NcmFunction copy(android.hardware.usb.UsbInterface control, android.hardware.usb.UsbInterface data, android.hardware.usb.UsbEndpoint statusIn, android.hardware.usb.UsbEndpoint bulkIn, android.hardware.usb.UsbEndpoint bulkOut, android.hardware.usb.UsbInterface dataIdle) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(control, "control");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(data, "data");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(bulkIn, "bulkIn");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(bulkOut, "bulkOut");
            return new com.shilapi.xcertplay.transport.NcmFunctionDiscovery.NcmFunction(control, data, statusIn, bulkIn, bulkOut, dataIdle);
        }

        public boolean equals(java.lang.Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof com.shilapi.xcertplay.transport.NcmFunctionDiscovery.NcmFunction)) {
                return false;
            }
            com.shilapi.xcertplay.transport.NcmFunctionDiscovery.NcmFunction ncmFunction = (com.shilapi.xcertplay.transport.NcmFunctionDiscovery.NcmFunction) other;
            return kotlin.jvm.internal.Intrinsics.areEqual(this.control, ncmFunction.control) && kotlin.jvm.internal.Intrinsics.areEqual(this.data, ncmFunction.data) && kotlin.jvm.internal.Intrinsics.areEqual(this.statusIn, ncmFunction.statusIn) && kotlin.jvm.internal.Intrinsics.areEqual(this.bulkIn, ncmFunction.bulkIn) && kotlin.jvm.internal.Intrinsics.areEqual(this.bulkOut, ncmFunction.bulkOut) && kotlin.jvm.internal.Intrinsics.areEqual(this.dataIdle, ncmFunction.dataIdle);
        }

        public int hashCode() {
            int iHashCode = ((this.control.hashCode() * 31) + this.data.hashCode()) * 31;
            android.hardware.usb.UsbEndpoint usbEndpoint = this.statusIn;
            int iHashCode2 = (((((iHashCode + (usbEndpoint == null ? 0 : usbEndpoint.hashCode())) * 31) + this.bulkIn.hashCode()) * 31) + this.bulkOut.hashCode()) * 31;
            android.hardware.usb.UsbInterface usbInterface = this.dataIdle;
            return iHashCode2 + (usbInterface != null ? usbInterface.hashCode() : 0);
        }

        public java.lang.String toString() {
            return "NcmFunction(control=" + this.control + ", data=" + this.data + ", statusIn=" + this.statusIn + ", bulkIn=" + this.bulkIn + ", bulkOut=" + this.bulkOut + ", dataIdle=" + this.dataIdle + ")";
        }

        public NcmFunction(android.hardware.usb.UsbInterface usbInterface, android.hardware.usb.UsbInterface usbInterface2, android.hardware.usb.UsbEndpoint usbEndpoint, android.hardware.usb.UsbEndpoint usbEndpoint2, android.hardware.usb.UsbEndpoint usbEndpoint3, android.hardware.usb.UsbInterface usbInterface3) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(usbInterface, "control");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(usbInterface2, "data");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(usbEndpoint2, "bulkIn");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(usbEndpoint3, "bulkOut");
            this.control = usbInterface;
            this.data = usbInterface2;
            this.statusIn = usbEndpoint;
            this.bulkIn = usbEndpoint2;
            this.bulkOut = usbEndpoint3;
            this.dataIdle = usbInterface3;
        }

        public /* synthetic */ NcmFunction(android.hardware.usb.UsbInterface usbInterface, android.hardware.usb.UsbInterface usbInterface2, android.hardware.usb.UsbEndpoint usbEndpoint, android.hardware.usb.UsbEndpoint usbEndpoint2, android.hardware.usb.UsbEndpoint usbEndpoint3, android.hardware.usb.UsbInterface usbInterface3, int i, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this(usbInterface, usbInterface2, usbEndpoint, usbEndpoint2, usbEndpoint3, (i & 32) != 0 ? null : usbInterface3);
        }

        public final android.hardware.usb.UsbInterface getControl() {
            return this.control;
        }

        public final android.hardware.usb.UsbInterface getData() {
            return this.data;
        }

        public final android.hardware.usb.UsbEndpoint fpFetchStateIn() {
            return this.statusIn;
        }

        public final android.hardware.usb.UsbEndpoint fpFetchBulkIn() {
            return this.bulkIn;
        }

        public final android.hardware.usb.UsbEndpoint fpFetchBulkOut() {
            return this.bulkOut;
        }

        public final android.hardware.usb.UsbInterface fpFetchPayloadIdle() {
            return this.dataIdle;
        }
    }

    public final com.shilapi.xcertplay.transport.NcmFunctionDiscovery.NcmFunction find(android.hardware.usb.UsbConfiguration configuration) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(configuration, "configuration");
        return fpLookupCdcNcm(configuration);
    }

    private final com.shilapi.xcertplay.transport.NcmFunctionDiscovery.NcmFunction fpLookupCdcNcm(android.hardware.usb.UsbConfiguration usbConfiguration) {
        java.lang.Object obj;
        java.lang.Object next;
        java.lang.Object next2;
        java.lang.Object next3;
        java.util.List<android.hardware.usb.UsbInterface> listInterfaces = interfaces(usbConfiguration);
        java.util.Iterator<T> it = listInterfaces.iterator();
        while (true) {
            obj = null;
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            android.hardware.usb.UsbInterface usbInterface = (android.hardware.usb.UsbInterface) next;
            if (usbInterface.getInterfaceClass() == 2 && usbInterface.getInterfaceSubclass() == 13) {
                break;
            }
        }
        android.hardware.usb.UsbInterface usbInterface2 = (android.hardware.usb.UsbInterface) next;
        if (usbInterface2 == null) {
            return null;
        }
        java.util.ArrayList arrayList = new java.util.ArrayList();
        for (java.lang.Object obj2 : listInterfaces) {
            android.hardware.usb.UsbInterface usbInterface3 = (android.hardware.usb.UsbInterface) obj2;
            if (usbInterface3.getInterfaceClass() == 10 && INSTANCE.fpOpBulkEndpoints(usbInterface3) != null) {
                arrayList.add(obj2);
            }
        }
        java.util.Iterator it2 = arrayList.iterator();
        boolean z = false;
        if (it2.hasNext()) {
            next2 = it2.next();
            if (it2.hasNext()) {
                char c = ((android.hardware.usb.UsbInterface) next2).getAlternateSetting() == 1 ? (char) 0 : (char) 1;
                do {
                    java.lang.Object next4 = it2.next();
                    char c2 = ((android.hardware.usb.UsbInterface) next4).getAlternateSetting() == 1 ? (char) 0 : (char) 1;
                    if (c > c2) {
                        next2 = next4;
                        c = c2;
                    }
                } while (it2.hasNext());
            }
        } else {
            next2 = null;
        }
        android.hardware.usb.UsbInterface usbInterface4 = (android.hardware.usb.UsbInterface) next2;
        if (usbInterface4 == null) {
            return null;
        }
        java.util.Iterator<T> it3 = listInterfaces.iterator();
        while (true) {
            if (!it3.hasNext()) {
                next3 = null;
                break;
            }
            next3 = it3.next();
            android.hardware.usb.UsbInterface usbInterface5 = (android.hardware.usb.UsbInterface) next3;
            if (usbInterface5.getId() == usbInterface4.getId() && usbInterface5.getAlternateSetting() == 0 && usbInterface5.getAlternateSetting() != usbInterface4.getAlternateSetting()) {
                break;
            }
        }
        android.hardware.usb.UsbInterface usbInterface6 = (android.hardware.usb.UsbInterface) next3;
        kotlin.Pair<android.hardware.usb.UsbEndpoint, android.hardware.usb.UsbEndpoint> pairFpOpBulkEndpoints = fpOpBulkEndpoints(usbInterface4);
        if (pairFpOpBulkEndpoints == null) {
            return null;
        }
        java.lang.Iterable iterableUntil = kotlin.ranges.RangesKt.until(0, usbInterface2.getEndpointCount());
        java.util.ArrayList arrayList2 = new java.util.ArrayList(kotlin.collections.CollectionsKt.collectionSizeOrDefault(iterableUntil, 10));
        kotlin.collections.IntIterator it4 = iterableUntil.iterator();
        while (it4.hasNext()) {
            arrayList2.add(usbInterface2.getEndpoint(it4.nextInt()));
        }
        java.lang.Object obj3 = null;
        for (java.lang.Object obj4 : arrayList2) {
            android.hardware.usb.UsbEndpoint usbEndpoint = (android.hardware.usb.UsbEndpoint) obj4;
            if (usbEndpoint.getDirection() == 128 && usbEndpoint.getType() == 3) {
                if (z) {
                    return new com.shilapi.xcertplay.transport.NcmFunctionDiscovery.NcmFunction(usbInterface2, usbInterface4, (android.hardware.usb.UsbEndpoint) obj, (android.hardware.usb.UsbEndpoint) pairFpOpBulkEndpoints.getFirst(), (android.hardware.usb.UsbEndpoint) pairFpOpBulkEndpoints.getSecond(), usbInterface6);
                }
                z = true;
                obj3 = obj4;
            }
        }
        if (z) {
            obj = obj3;
        }
        return new com.shilapi.xcertplay.transport.NcmFunctionDiscovery.NcmFunction(usbInterface2, usbInterface4, (android.hardware.usb.UsbEndpoint) obj, (android.hardware.usb.UsbEndpoint) pairFpOpBulkEndpoints.getFirst(), (android.hardware.usb.UsbEndpoint) pairFpOpBulkEndpoints.getSecond(), usbInterface6);
    }

    private final java.util.List<android.hardware.usb.UsbInterface> interfaces(android.hardware.usb.UsbConfiguration configuration) {
        java.lang.Iterable iterableUntil = kotlin.ranges.RangesKt.until(0, configuration.getInterfaceCount());
        java.util.ArrayList arrayList = new java.util.ArrayList(kotlin.collections.CollectionsKt.collectionSizeOrDefault(iterableUntil, 10));
        kotlin.collections.IntIterator it = iterableUntil.iterator();
        while (it.hasNext()) {
            arrayList.add(configuration.getInterface(it.nextInt()));
        }
        return arrayList;
    }

    private final kotlin.Pair<android.hardware.usb.UsbEndpoint, android.hardware.usb.UsbEndpoint> fpOpBulkEndpoints(android.hardware.usb.UsbInterface usbInterface) {
        boolean z = false;
        java.lang.Iterable iterableUntil = kotlin.ranges.RangesKt.until(0, usbInterface.getEndpointCount());
        java.util.ArrayList arrayList = new java.util.ArrayList(kotlin.collections.CollectionsKt.collectionSizeOrDefault(iterableUntil, 10));
        kotlin.collections.IntIterator it = iterableUntil.iterator();
        while (it.hasNext()) {
            arrayList.add(usbInterface.getEndpoint(it.nextInt()));
        }
        java.util.ArrayList arrayList2 = arrayList;
        java.util.Iterator it2 = arrayList2.iterator();
        java.lang.Object obj = null;
        boolean z2 = false;
        while (true) {
            if (!it2.hasNext()) {
                if (!z2) {
                    break;
                }
                break;
            }
            java.lang.Object next = it2.next();
            android.hardware.usb.UsbEndpoint usbEndpoint = (android.hardware.usb.UsbEndpoint) next;
            if (usbEndpoint.getDirection() == 128 && usbEndpoint.getType() == 2) {
                if (!z2) {
                    obj = next;
                    z2 = true;
                }
            }
            obj = null;
            break;
        }
        android.hardware.usb.UsbEndpoint usbEndpoint2 = (android.hardware.usb.UsbEndpoint) obj;
        java.util.Iterator it3 = arrayList2.iterator();
        java.lang.Object obj2 = null;
        while (true) {
            if (!it3.hasNext()) {
                if (!z) {
                    break;
                }
                break;
            }
            java.lang.Object next2 = it3.next();
            android.hardware.usb.UsbEndpoint usbEndpoint3 = (android.hardware.usb.UsbEndpoint) next2;
            if (usbEndpoint3.getDirection() == 0 && usbEndpoint3.getType() == 2) {
                if (!z) {
                    obj2 = next2;
                    z = true;
                }
            }
            obj2 = null;
            break;
        }
        android.hardware.usb.UsbEndpoint usbEndpoint4 = (android.hardware.usb.UsbEndpoint) obj2;
        if (usbEndpoint2 == null || usbEndpoint4 == null) {
            return null;
        }
        return kotlin.TuplesKt.to(usbEndpoint2, usbEndpoint4);
    }
}
