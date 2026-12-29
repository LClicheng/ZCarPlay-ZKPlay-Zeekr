package com.shilapi.xcertplay.transport;

/* JADX INFO: compiled from: IphoneUsbHost.kt */
@kotlin.Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u001e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u0000 \u000f2\u00020\u0001:\u0001\u000fB!\b\u0002\u0012\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bB\u0017\b\u0016\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\t¢\u0006\u0004\b\u0007\u0010\nJ\u0016\u0010\u000b\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\rR\u0016\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/shilapi/xcertplay/transport/IphoneUsbMatcher;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "allowedDevices", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "Lcom/shilapi/xcertplay/transport/UsbDeviceId;", "allowAnyAppleProduct", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "(Ljava/util/Set;Z)V", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "(Ljava/util/Collection;)V", "matches", "vendorId", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "productId", "Companion", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class IphoneUsbMatcher {
    public static final int APPLE_VENDOR_ID = 1452;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final com.shilapi.xcertplay.transport.IphoneUsbMatcher.Companion INSTANCE = new com.shilapi.xcertplay.transport.IphoneUsbMatcher.Companion(null);
    private final boolean allowAnyAppleProduct;
    private final java.util.Set<com.shilapi.xcertplay.transport.UsbDeviceId> allowedDevices;

    public /* synthetic */ IphoneUsbMatcher(java.util.Set set, boolean z, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this(set, z);
    }

    private IphoneUsbMatcher(java.util.Set<com.shilapi.xcertplay.transport.UsbDeviceId> set, boolean z) {
        this.allowedDevices = set;
        this.allowAnyAppleProduct = z;
        if (set != null && set.isEmpty()) {
            throw new java.lang.IllegalArgumentException("At least one iPhone USB identity is required when not using Apple-vendor discovery".toString());
        }
        if (set != null) {
            java.util.Set<com.shilapi.xcertplay.transport.UsbDeviceId> set2 = set;
            if ((set2 instanceof java.util.Collection) && set2.isEmpty()) {
                return;
            }
            java.util.Iterator<T> it = set2.iterator();
            while (it.hasNext()) {
                if (((com.shilapi.xcertplay.transport.UsbDeviceId) it.next()).getVendorId() != 1452) {
                    java.lang.String string = java.lang.Integer.toString(1452, kotlin.text.CharsKt.checkRadix(16));
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                    throw new java.lang.IllegalArgumentException(("iPhone USB identities must use Apple vendor ID 0x" + string).toString());
                }
            }
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public IphoneUsbMatcher(java.util.Collection<com.shilapi.xcertplay.transport.UsbDeviceId> collection) {
        this(kotlin.collections.CollectionsKt.toSet(collection), false);
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(collection, "allowedDevices");
    }

    public final boolean matches(int vendorId, int productId) {
        if (this.allowAnyAppleProduct) {
            return vendorId == 1452;
        }
        java.util.Set<com.shilapi.xcertplay.transport.UsbDeviceId> setEmptySet = this.allowedDevices;
        if (setEmptySet == null) {
            setEmptySet = kotlin.collections.SetsKt.emptySet();
        }
        return setEmptySet.contains(new com.shilapi.xcertplay.transport.UsbDeviceId(vendorId, productId));
    }

    /* JADX INFO: compiled from: IphoneUsbHost.kt */
    @kotlin.Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0006\u001a\u00020\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"Lcom/shilapi/xcertplay/transport/IphoneUsbMatcher$Companion;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", "APPLE_VENDOR_ID", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "appleVendor", "Lcom/shilapi/xcertplay/transport/IphoneUsbMatcher;", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final com.shilapi.xcertplay.transport.IphoneUsbMatcher fpOpAppleVendor() {
            java.util.Set set = null;
            return new com.shilapi.xcertplay.transport.IphoneUsbMatcher(set, true, set);
        }
    }
}
