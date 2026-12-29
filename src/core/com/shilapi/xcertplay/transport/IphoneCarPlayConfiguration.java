package com.shilapi.xcertplay.transport;

/* JADX INFO: compiled from: IphoneCarPlayConfiguration.kt */
@kotlin.Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0013\u001a\u00020\u0014J\u000e\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0012J\u000e\u0010\u0018\u001a\u00020\u00052\u0006\u0010\u0017\u001a\u00020\u0012J\u0010\u0010\u0019\u001a\u0004\u0018\u00010\u001a2\u0006\u0010\u0017\u001a\u00020\u0012J\u001c\u0010\u001b\u001a\u0010\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\u001d\u0018\u00010\u001c2\u0006\u0010\u001e\u001a\u00020\u001aJ\u0010\u0010\u001f\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0012H\u0002J\u0010\u0010 \u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0012H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000¨\u0006!"}, d2 = {"Lcom/shilapi/xcertplay/transport/IphoneCarPlayConfiguration;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", "TAG", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "USBMUX_CLASS", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "USBMUX_SUBCLASS", "USBMUX_PROTOCOL", "APPLE_ETHERNET_CLASS", "APPLE_ETHERNET_SUBCLASS", "APPLE_ETHERNET_PROTOCOL", "NCM_CONTROL_CLASS", "NCM_CONTROL_SUBCLASS", "PREFERRED_USBMUX_OUT", "PREFERRED_USBMUX_IN", "find", "Landroid/hardware/usb/UsbConfiguration;", "device", "Landroid/hardware/usb/UsbDevice;", "isCarPlayMode", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "configuration", "describe", "usbMuxInterface", "Landroid/hardware/usb/UsbInterface;", "usbMuxEndpoints", "Lkotlin/Pair;", "Landroid/hardware/usb/UsbEndpoint;", "usbInterface", "hasCdcNcm", "hasAppleEthernet", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class IphoneCarPlayConfiguration {
    private static final int APPLE_ETHERNET_CLASS = 255;
    private static final int APPLE_ETHERNET_PROTOCOL = 1;
    private static final int APPLE_ETHERNET_SUBCLASS = 253;
    public static final com.shilapi.xcertplay.transport.IphoneCarPlayConfiguration INSTANCE = new com.shilapi.xcertplay.transport.IphoneCarPlayConfiguration();
    private static final int NCM_CONTROL_CLASS = 2;
    private static final int NCM_CONTROL_SUBCLASS = 13;
    private static final int PREFERRED_USBMUX_IN = 133;
    private static final int PREFERRED_USBMUX_OUT = 4;
    public static final java.lang.String TAG = "xcertplay-usb";
    private static final int USBMUX_CLASS = 255;
    private static final int USBMUX_PROTOCOL = 2;
    private static final int USBMUX_SUBCLASS = 254;

    private IphoneCarPlayConfiguration() {
    }

    public final android.hardware.usb.UsbConfiguration find(android.hardware.usb.UsbDevice device) {
        java.lang.Object next;
        java.lang.Object next2;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(device, "device");
        java.lang.Iterable iterableUntil = kotlin.ranges.RangesKt.until(0, device.getConfigurationCount());
        java.util.ArrayList arrayList = new java.util.ArrayList(kotlin.collections.CollectionsKt.collectionSizeOrDefault(iterableUntil, 10));
        kotlin.collections.IntIterator it = iterableUntil.iterator();
        while (it.hasNext()) {
            arrayList.add(device.getConfiguration(it.nextInt()));
        }
        java.util.ArrayList arrayList2 = arrayList;
        java.util.Iterator it2 = arrayList2.iterator();
        while (true) {
            if (!it2.hasNext()) {
                next = null;
                break;
            }
            next = it2.next();
            android.hardware.usb.UsbConfiguration usbConfiguration = (android.hardware.usb.UsbConfiguration) next;
            com.shilapi.xcertplay.transport.IphoneCarPlayConfiguration iphoneCarPlayConfiguration = INSTANCE;
            kotlin.jvm.internal.Intrinsics.checkNotNull(usbConfiguration);
            if (iphoneCarPlayConfiguration.fpBusMuxInterface(usbConfiguration) != null && iphoneCarPlayConfiguration.fpHoldsCdcNcm(usbConfiguration) && iphoneCarPlayConfiguration.fpHoldsAppleEthernet(usbConfiguration)) {
                break;
            }
        }
        android.hardware.usb.UsbConfiguration usbConfiguration2 = (android.hardware.usb.UsbConfiguration) next;
        if (usbConfiguration2 == null) {
            java.util.Iterator it3 = arrayList2.iterator();
            while (true) {
                if (!it3.hasNext()) {
                    next2 = null;
                    break;
                }
                next2 = it3.next();
                android.hardware.usb.UsbConfiguration usbConfiguration3 = (android.hardware.usb.UsbConfiguration) next2;
                com.shilapi.xcertplay.transport.IphoneCarPlayConfiguration iphoneCarPlayConfiguration2 = INSTANCE;
                kotlin.jvm.internal.Intrinsics.checkNotNull(usbConfiguration3);
                if (iphoneCarPlayConfiguration2.fpBusMuxInterface(usbConfiguration3) != null && iphoneCarPlayConfiguration2.fpHoldsCdcNcm(usbConfiguration3)) {
                    break;
                }
            }
            usbConfiguration2 = (android.hardware.usb.UsbConfiguration) next2;
        }
        java.lang.Integer numValueOf = usbConfiguration2 != null ? java.lang.Integer.valueOf(usbConfiguration2.getId()) : null;
        java.util.ArrayList arrayList3 = new java.util.ArrayList(kotlin.collections.CollectionsKt.collectionSizeOrDefault(arrayList2, 10));
        java.util.Iterator it4 = arrayList2.iterator();
        while (it4.hasNext()) {
            arrayList3.add(java.lang.Integer.valueOf(((android.hardware.usb.UsbConfiguration) it4.next()).getId()));
        }
        com.shilapi.xcertplay.DiagnosticLog.i("xcertplay-usb", "carplay config chosen=" + numValueOf + " available=" + arrayList3 + " detail=" + (usbConfiguration2 != null ? describe(usbConfiguration2) : null));
        return usbConfiguration2;
    }

    public final boolean fpVerifyAutoStreamProfile(android.hardware.usb.UsbConfiguration usbConfiguration) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(usbConfiguration, "configuration");
        return fpBusMuxInterface(usbConfiguration) != null && fpHoldsCdcNcm(usbConfiguration) && fpHoldsAppleEthernet(usbConfiguration);
    }

    public final java.lang.String describe(final android.hardware.usb.UsbConfiguration configuration) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(configuration, "configuration");
        return kotlin.collections.CollectionsKt.joinToString$default(kotlin.ranges.RangesKt.until(0, configuration.getInterfaceCount()), ",", (java.lang.CharSequence) null, (java.lang.CharSequence) null, 0, (java.lang.CharSequence) null, new kotlin.jvm.functions.Function1() { // from class: com.shilapi.xcertplay.transport.IphoneCarPlayConfiguration$$ExternalSyntheticLambda0
            public final java.lang.Object invoke(java.lang.Object obj) {
                return com.shilapi.xcertplay.transport.IphoneCarPlayConfiguration.describe$lambda$4(configuration, ((java.lang.Integer) obj).intValue());
            }
        }, 30, (java.lang.Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final java.lang.CharSequence describe$lambda$4(android.hardware.usb.UsbConfiguration usbConfiguration, int i) {
        android.hardware.usb.UsbInterface usbInterface = usbConfiguration.getInterface(i);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(usbInterface, "getInterface(...)");
        int id = usbInterface.getId();
        int alternateSetting = usbInterface.getAlternateSetting();
        java.lang.String string = java.lang.Integer.toString(usbInterface.getInterfaceClass(), kotlin.text.CharsKt.checkRadix(16));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        java.lang.String string2 = java.lang.Integer.toString(usbInterface.getInterfaceSubclass(), kotlin.text.CharsKt.checkRadix(16));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
        java.lang.String string3 = java.lang.Integer.toString(usbInterface.getInterfaceProtocol(), kotlin.text.CharsKt.checkRadix(16));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(string3, "toString(...)");
        return id + "/" + alternateSetting + ":" + string + "." + string2 + "." + string3 + "x" + usbInterface.getEndpointCount();
    }

    public final android.hardware.usb.UsbInterface fpBusMuxInterface(android.hardware.usb.UsbConfiguration usbConfiguration) {
        java.lang.Object next;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(usbConfiguration, "configuration");
        java.lang.Iterable iterableUntil = kotlin.ranges.RangesKt.until(0, usbConfiguration.getInterfaceCount());
        java.util.ArrayList arrayList = new java.util.ArrayList(kotlin.collections.CollectionsKt.collectionSizeOrDefault(iterableUntil, 10));
        kotlin.collections.IntIterator it = iterableUntil.iterator();
        while (it.hasNext()) {
            arrayList.add(usbConfiguration.getInterface(it.nextInt()));
        }
        java.util.Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            next = it2.next();
            android.hardware.usb.UsbInterface usbInterface = (android.hardware.usb.UsbInterface) next;
            if (usbInterface.getInterfaceClass() == 255 && usbInterface.getInterfaceSubclass() == USBMUX_SUBCLASS && usbInterface.getInterfaceProtocol() == 2) {
                return (android.hardware.usb.UsbInterface) next;
            }
        }
        next = null;
        return (android.hardware.usb.UsbInterface) next;
    }

    public final kotlin.Pair<android.hardware.usb.UsbEndpoint, android.hardware.usb.UsbEndpoint> fpBusMuxEndpoints(android.hardware.usb.UsbInterface usbInterface) {
        java.lang.Object next;
        java.lang.Object next2;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(usbInterface, "usbInterface");
        boolean z = false;
        java.lang.Iterable iterableUntil = kotlin.ranges.RangesKt.until(0, usbInterface.getEndpointCount());
        java.util.ArrayList arrayList = new java.util.ArrayList(kotlin.collections.CollectionsKt.collectionSizeOrDefault(iterableUntil, 10));
        kotlin.collections.IntIterator it = iterableUntil.iterator();
        while (it.hasNext()) {
            arrayList.add(usbInterface.getEndpoint(it.nextInt()));
        }
        java.util.ArrayList arrayList2 = arrayList;
        java.util.Iterator it2 = arrayList2.iterator();
        while (true) {
            if (!it2.hasNext()) {
                next = null;
                break;
            }
            next = it2.next();
            android.hardware.usb.UsbEndpoint usbEndpoint = (android.hardware.usb.UsbEndpoint) next;
            if (usbEndpoint.getAddress() == 4 && usbEndpoint.getDirection() == 0 && usbEndpoint.getType() == 2) {
                break;
            }
        }
        android.hardware.usb.UsbEndpoint usbEndpoint2 = (android.hardware.usb.UsbEndpoint) next;
        if (usbEndpoint2 == null) {
            java.util.Iterator it3 = arrayList2.iterator();
            boolean z2 = false;
            java.lang.Object obj = null;
            while (true) {
                if (!it3.hasNext()) {
                    if (!z2) {
                        break;
                    }
                    break;
                }
                java.lang.Object next3 = it3.next();
                android.hardware.usb.UsbEndpoint usbEndpoint3 = (android.hardware.usb.UsbEndpoint) next3;
                if (usbEndpoint3.getDirection() == 0 && usbEndpoint3.getType() == 2) {
                    if (!z2) {
                        z2 = true;
                        obj = next3;
                    }
                }
                obj = null;
                break;
            }
            usbEndpoint2 = (android.hardware.usb.UsbEndpoint) obj;
        }
        java.util.Iterator it4 = arrayList2.iterator();
        while (true) {
            if (!it4.hasNext()) {
                next2 = null;
                break;
            }
            next2 = it4.next();
            android.hardware.usb.UsbEndpoint usbEndpoint4 = (android.hardware.usb.UsbEndpoint) next2;
            if (usbEndpoint4.getAddress() == PREFERRED_USBMUX_IN && usbEndpoint4.getDirection() == 128 && usbEndpoint4.getType() == 2) {
                break;
            }
        }
        android.hardware.usb.UsbEndpoint usbEndpoint5 = (android.hardware.usb.UsbEndpoint) next2;
        if (usbEndpoint5 == null) {
            java.util.Iterator it5 = arrayList2.iterator();
            java.lang.Object obj2 = null;
            while (true) {
                if (!it5.hasNext()) {
                    if (!z) {
                        break;
                    }
                    break;
                }
                java.lang.Object next4 = it5.next();
                android.hardware.usb.UsbEndpoint usbEndpoint6 = (android.hardware.usb.UsbEndpoint) next4;
                if (usbEndpoint6.getDirection() == 128 && usbEndpoint6.getType() == 2) {
                    if (!z) {
                        z = true;
                        obj2 = next4;
                    }
                }
                obj2 = null;
                break;
            }
            usbEndpoint5 = (android.hardware.usb.UsbEndpoint) obj2;
        }
        if (usbEndpoint2 == null || usbEndpoint5 == null) {
            return null;
        }
        return kotlin.TuplesKt.to(usbEndpoint2, usbEndpoint5);
    }

    private final boolean fpHoldsCdcNcm(android.hardware.usb.UsbConfiguration usbConfiguration) {
        java.lang.Iterable iterableUntil = kotlin.ranges.RangesKt.until(0, usbConfiguration.getInterfaceCount());
        java.util.ArrayList arrayList = new java.util.ArrayList(kotlin.collections.CollectionsKt.collectionSizeOrDefault(iterableUntil, 10));
        kotlin.collections.IntIterator it = iterableUntil.iterator();
        while (it.hasNext()) {
            arrayList.add(usbConfiguration.getInterface(it.nextInt()));
        }
        java.util.ArrayList<android.hardware.usb.UsbInterface> arrayList2 = arrayList;
        if ((arrayList2 instanceof java.util.Collection) && arrayList2.isEmpty()) {
            return false;
        }
        for (android.hardware.usb.UsbInterface usbInterface : arrayList2) {
            if (usbInterface.getInterfaceClass() == 2 && usbInterface.getInterfaceSubclass() == 13) {
                return true;
            }
        }
        return false;
    }

    private final boolean fpHoldsAppleEthernet(android.hardware.usb.UsbConfiguration usbConfiguration) {
        java.lang.Iterable iterableUntil = kotlin.ranges.RangesKt.until(0, usbConfiguration.getInterfaceCount());
        java.util.ArrayList arrayList = new java.util.ArrayList(kotlin.collections.CollectionsKt.collectionSizeOrDefault(iterableUntil, 10));
        kotlin.collections.IntIterator it = iterableUntil.iterator();
        while (it.hasNext()) {
            arrayList.add(usbConfiguration.getInterface(it.nextInt()));
        }
        java.util.ArrayList<android.hardware.usb.UsbInterface> arrayList2 = arrayList;
        if ((arrayList2 instanceof java.util.Collection) && arrayList2.isEmpty()) {
            return false;
        }
        for (android.hardware.usb.UsbInterface usbInterface : arrayList2) {
            if (usbInterface.getInterfaceClass() == 255 && usbInterface.getInterfaceSubclass() == 253 && usbInterface.getInterfaceProtocol() == 1) {
                return true;
            }
        }
        return false;
    }
}
