package com.shilapi.xcertplay.transport;

/* JADX INFO: compiled from: Iap2WiredControlClient.kt */
@kotlin.Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u000f\u0018\u0000 \u00142\u00020\u0001:\u0001\u0014B9\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0004\u0012\u0006\u0010\b\u001a\u00020\u0004\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\n\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0007\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\b\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0013\u0010\t\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000fR\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0015"}, d2 = {"Lcom/shilapi/xcertplay/transport/Iap2WiredCarPlayEndpoint;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "ipv6Addresses", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "airPlayPort", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "publicKey", "sourceVersion", "deviceIdentifier", "<init>", "(Ljava/util/List;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getAirPlayPort", "()I", "getPublicKey", "()Ljava/lang/String;", "getSourceVersion", "getDeviceIdentifier", "getIpv6Addresses", "()Ljava/util/List;", "Companion", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class Iap2WiredCarPlayEndpoint {
    private static final com.shilapi.xcertplay.transport.Iap2WiredCarPlayEndpoint.Companion Companion = new com.shilapi.xcertplay.transport.Iap2WiredCarPlayEndpoint.Companion(null);
    private final int airPlayPort;
    private final java.lang.String deviceIdentifier;
    private final java.util.List<java.lang.String> ipv6Addresses;
    private final java.lang.String publicKey;
    private final java.lang.String sourceVersion;

    public Iap2WiredCarPlayEndpoint(java.util.List<java.lang.String> list, int i, java.lang.String str, java.lang.String str2, java.lang.String str3) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(list, "ipv6Addresses");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "publicKey");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str2, "sourceVersion");
        this.airPlayPort = i;
        this.publicKey = str;
        this.sourceVersion = str2;
        this.deviceIdentifier = str3;
        java.util.List<java.lang.String> list2 = list;
        this.ipv6Addresses = kotlin.collections.CollectionsKt.toList(list2);
        if (list.isEmpty()) {
            throw new java.lang.IllegalArgumentException("At least one wired IPv6 address is required".toString());
        }
        com.shilapi.xcertplay.transport.Iap2WiredCarPlayEndpoint.Companion companion = Companion;
        if (!(list2 instanceof java.util.Collection) || !list2.isEmpty()) {
            java.util.Iterator<T> it = list2.iterator();
            while (it.hasNext()) {
                if (!companion.fpVerifyIpv6Literal((java.lang.String) it.next())) {
                    throw new java.lang.IllegalArgumentException("Every wired address must be an IPv6 text literal".toString());
                }
            }
        }
        int i2 = this.airPlayPort;
        if (1 > i2 || i2 >= 65536) {
            throw new java.lang.IllegalArgumentException("airPlayPort must be in 1..65535".toString());
        }
        if (this.publicKey.length() <= 0) {
            throw new java.lang.IllegalArgumentException("publicKey is required and must not be empty".toString());
        }
        if (this.sourceVersion.length() <= 0) {
            throw new java.lang.IllegalArgumentException("sourceVersion is required and must not be empty".toString());
        }
        if (kotlin.text.StringsKt.contains$default(this.publicKey, (char) 0, false, 2, (java.lang.Object) null)) {
            throw new java.lang.IllegalArgumentException("publicKey must not contain U+0000".toString());
        }
        if (kotlin.text.StringsKt.contains$default(this.sourceVersion, (char) 0, false, 2, (java.lang.Object) null)) {
            throw new java.lang.IllegalArgumentException("sourceVersion must not contain U+0000".toString());
        }
        java.lang.String str4 = this.deviceIdentifier;
        if (str4 != null) {
            java.lang.String str5 = str4;
            if (str5.length() <= 0) {
                throw new java.lang.IllegalArgumentException("deviceIdentifier is optional, but must not be empty when provided".toString());
            }
            if (kotlin.text.StringsKt.contains$default(str5, (char) 0, false, 2, (java.lang.Object) null)) {
                throw new java.lang.IllegalArgumentException("deviceIdentifier must not contain U+0000".toString());
            }
        }
    }

    public /* synthetic */ Iap2WiredCarPlayEndpoint(java.util.List list, int i, java.lang.String str, java.lang.String str2, java.lang.String str3, int i2, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this(list, i, str, str2, (i2 & 16) != 0 ? null : str3);
    }

    /* JADX INFO: renamed from: fpFetchAirStreamEp, reason: from getter */
    public final int getAirPlayPort() {
        return this.airPlayPort;
    }

    public final java.lang.String getPublicKey() {
        return this.publicKey;
    }

    /* JADX INFO: renamed from: fpFetchOriginRev, reason: from getter */
    public final java.lang.String getSourceVersion() {
        return this.sourceVersion;
    }

    /* JADX INFO: renamed from: fpFetchNodeIdentifier, reason: from getter */
    public final java.lang.String getDeviceIdentifier() {
        return this.deviceIdentifier;
    }

    public final java.util.List<java.lang.String> fpFetchIpv6Addresses() {
        return this.ipv6Addresses;
    }

    /* JADX INFO: compiled from: Iap2WiredControlClient.kt */
    @kotlin.Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lcom/shilapi/xcertplay/transport/Iap2WiredCarPlayEndpoint$Companion;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", "isIpv6Literal", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "value", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final boolean fpVerifyIpv6Literal(java.lang.String str) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "value");
            java.lang.String str2 = str;
            if (!kotlin.text.StringsKt.contains$default(str2, '%', false, 2, (java.lang.Object) null) && !kotlin.text.StringsKt.contains$default(str2, (char) 0, false, 2, (java.lang.Object) null) && kotlin.text.StringsKt.contains$default(str2, ':', false, 2, (java.lang.Object) null)) {
                try {
                    return java.net.InetAddress.getByName(str) instanceof java.net.Inet6Address;
                } catch (java.lang.Exception unused) {
                }
            }
            return false;
        }
    }
}
