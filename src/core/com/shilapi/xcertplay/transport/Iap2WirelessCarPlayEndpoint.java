package com.shilapi.xcertplay.transport;

/* JADX INFO: compiled from: Iap2WirelessControlClient.kt */
@kotlin.Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0010\u0012\n\u0002\b\u0012\u0018\u00002\u00020\u0001Ba\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00030\n\u0012\u0006\u0010\u000b\u001a\u00020\u0006\u0012\u0006\u0010\f\u001a\u00020\u0003\u0012\u0006\u0010\r\u001a\u00020\u0003\u0012\u0006\u0010\u000e\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\u000b\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0017R\u0011\u0010\f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0014R\u0011\u0010\r\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0014R\u0011\u0010\u000e\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0014R\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00030\n¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0010¢\u0006\b\n\u0000\u001a\u0004\b \u0010!¨\u0006\""}, d2 = {"Lcom/shilapi/xcertplay/transport/Iap2WirelessCarPlayEndpoint;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "ssid", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "passphrase", "channel", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "security", "Lcom/shilapi/xcertplay/transport/Iap2WirelessSecurity;", "ipAddresses", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "airPlayPort", "deviceIdentifier", "publicKey", "sourceVersion", "accessPointBssid", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "(Ljava/lang/String;Ljava/lang/String;ILcom/shilapi/xcertplay/transport/Iap2WirelessSecurity;Ljava/util/List;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;[B)V", "getSsid", "()Ljava/lang/String;", "getPassphrase", "getChannel", "()I", "getSecurity", "()Lcom/shilapi/xcertplay/transport/Iap2WirelessSecurity;", "getAirPlayPort", "getDeviceIdentifier", "getPublicKey", "getSourceVersion", "getIpAddresses", "()Ljava/util/List;", "getAccessPointBssid", "()[B", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class Iap2WirelessCarPlayEndpoint {
    private final byte[] accessPointBssid;
    private final int airPlayPort;
    private final int channel;
    private final java.lang.String deviceIdentifier;
    private final java.util.List<java.lang.String> ipAddresses;
    private final java.lang.String passphrase;
    private final java.lang.String publicKey;
    private final com.shilapi.xcertplay.transport.Iap2WirelessSecurity security;
    private final java.lang.String sourceVersion;
    private final java.lang.String ssid;

    public Iap2WirelessCarPlayEndpoint(java.lang.String str, java.lang.String str2, int i, com.shilapi.xcertplay.transport.Iap2WirelessSecurity iap2WirelessSecurity, java.util.List<java.lang.String> list, int i2, java.lang.String str3, java.lang.String str4, java.lang.String str5, byte[] bArr) {
        byte[] bArrCopyOf;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "ssid");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str2, "passphrase");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(iap2WirelessSecurity, "security");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(list, "ipAddresses");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str3, "deviceIdentifier");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str4, "publicKey");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str5, "sourceVersion");
        this.ssid = str;
        this.passphrase = str2;
        this.channel = i;
        this.security = iap2WirelessSecurity;
        this.airPlayPort = i2;
        this.deviceIdentifier = str3;
        this.publicKey = str4;
        this.sourceVersion = str5;
        java.util.List<java.lang.String> list2 = list;
        this.ipAddresses = kotlin.collections.CollectionsKt.toList(list2);
        if (bArr != null) {
            bArrCopyOf = java.util.Arrays.copyOf(bArr, bArr.length);
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(bArrCopyOf, "copyOf(...)");
        } else {
            bArrCopyOf = null;
        }
        this.accessPointBssid = bArrCopyOf;
        if (bArr != null && bArr.length != 6) {
            throw new java.lang.IllegalArgumentException("AP address must contain six bytes".toString());
        }
        if (kotlin.text.StringsKt.isBlank(str)) {
            throw new java.lang.IllegalArgumentException("ssid is required and must not be blank".toString());
        }
        if (kotlin.text.StringsKt.contains$default(str, (char) 0, false, 2, (java.lang.Object) null)) {
            throw new java.lang.IllegalArgumentException("ssid must not contain U+0000".toString());
        }
        if (kotlin.text.StringsKt.contains$default(str2, (char) 0, false, 2, (java.lang.Object) null)) {
            throw new java.lang.IllegalArgumentException("passphrase must not contain U+0000".toString());
        }
        if (iap2WirelessSecurity != com.shilapi.xcertplay.transport.Iap2WirelessSecurity.NONE && str2.length() <= 0) {
            throw new java.lang.IllegalArgumentException("passphrase is required for secured Wi-Fi".toString());
        }
        if (i < 0 || i >= 256) {
            throw new java.lang.IllegalArgumentException("channel must be in 0..255".toString());
        }
        if (list.isEmpty()) {
            throw new java.lang.IllegalArgumentException("At least one wireless IP address is required".toString());
        }
        if (!(list2 instanceof java.util.Collection) || !list2.isEmpty()) {
            for (java.lang.String str6 : list2) {
                if (kotlin.text.StringsKt.isBlank(str6) || kotlin.text.StringsKt.contains$default(str6, (char) 0, false, 2, (java.lang.Object) null)) {
                    throw new java.lang.IllegalArgumentException("Every wireless IP address must be non-blank and must not contain U+0000".toString());
                }
            }
        }
        int i3 = this.airPlayPort;
        if (1 > i3 || i3 >= 65536) {
            throw new java.lang.IllegalArgumentException("airPlayPort must be in 1..65535".toString());
        }
        if (kotlin.text.StringsKt.isBlank(this.deviceIdentifier)) {
            throw new java.lang.IllegalArgumentException("deviceIdentifier is required and must not be blank".toString());
        }
        if (kotlin.text.StringsKt.contains$default(this.deviceIdentifier, (char) 0, false, 2, (java.lang.Object) null)) {
            throw new java.lang.IllegalArgumentException("deviceIdentifier must not contain U+0000".toString());
        }
        if (this.publicKey.length() <= 0) {
            throw new java.lang.IllegalArgumentException("publicKey is required and must not be empty".toString());
        }
        if (kotlin.text.StringsKt.contains$default(this.publicKey, (char) 0, false, 2, (java.lang.Object) null)) {
            throw new java.lang.IllegalArgumentException("publicKey must not contain U+0000".toString());
        }
        if (this.sourceVersion.length() <= 0) {
            throw new java.lang.IllegalArgumentException("sourceVersion is required and must not be empty".toString());
        }
        if (kotlin.text.StringsKt.contains$default(this.sourceVersion, (char) 0, false, 2, (java.lang.Object) null)) {
            throw new java.lang.IllegalArgumentException("sourceVersion must not contain U+0000".toString());
        }
    }

    public /* synthetic */ Iap2WirelessCarPlayEndpoint(java.lang.String str, java.lang.String str2, int i, com.shilapi.xcertplay.transport.Iap2WirelessSecurity iap2WirelessSecurity, java.util.List list, int i2, java.lang.String str3, java.lang.String str4, java.lang.String str5, byte[] bArr, int i3, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, i, iap2WirelessSecurity, list, i2, str3, str4, str5, (i3 & com.shilapi.xcertplay.IphoneCornerMask.MAX_SIDE) != 0 ? null : bArr);
    }

    public final java.lang.String getSsid() {
        return this.ssid;
    }

    public final java.lang.String getPassphrase() {
        return this.passphrase;
    }

    public final int getChannel() {
        return this.channel;
    }

    /* JADX INFO: renamed from: fpFetchSecurity, reason: from getter */
    public final com.shilapi.xcertplay.transport.Iap2WirelessSecurity getSecurity() {
        return this.security;
    }

    /* JADX INFO: renamed from: fpFetchAirStreamEp, reason: from getter */
    public final int getAirPlayPort() {
        return this.airPlayPort;
    }

    /* JADX INFO: renamed from: fpFetchNodeIdentifier, reason: from getter */
    public final java.lang.String getDeviceIdentifier() {
        return this.deviceIdentifier;
    }

    public final java.lang.String getPublicKey() {
        return this.publicKey;
    }

    /* JADX INFO: renamed from: fpFetchOriginRev, reason: from getter */
    public final java.lang.String getSourceVersion() {
        return this.sourceVersion;
    }

    public final java.util.List<java.lang.String> fpFetchIpAddresses() {
        return this.ipAddresses;
    }

    /* JADX INFO: renamed from: fpFetchAccessPointBssid, reason: from getter */
    public final byte[] getAccessPointBssid() {
        return this.accessPointBssid;
    }
}
