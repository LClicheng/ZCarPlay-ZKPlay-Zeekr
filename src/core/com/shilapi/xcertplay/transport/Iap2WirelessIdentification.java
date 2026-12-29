package com.shilapi.xcertplay.transport;

/* JADX INFO: compiled from: Iap2IdentificationClient.kt */
@kotlin.Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u0012\n\u0002\b\u0004\u0018\u0000 \u000e2\u00020\u0001:\u0001\u000eB\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\r\u0010\f\u001a\u00020\u000bH\u0000¢\u0006\u0002\b\rR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\bR\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/shilapi/xcertplay/transport/Iap2WirelessIdentification;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "bluetoothMac", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "ssid", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getBluetoothMac", "()Ljava/lang/String;", "getSsid", "macBytes", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "bluetoothMacBytes", "bluetoothMacBytes$shared", "Companion", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class Iap2WirelessIdentification {
    private static final com.shilapi.xcertplay.transport.Iap2WirelessIdentification.Companion Companion = new com.shilapi.xcertplay.transport.Iap2WirelessIdentification.Companion(null);
    private static final kotlin.text.Regex MAC_ADDRESS = new kotlin.text.Regex("^[0-9A-Fa-f]{2}(:[0-9A-Fa-f]{2}){5}$");
    private final java.lang.String bluetoothMac;
    private final byte[] macBytes;
    private final java.lang.String ssid;

    public Iap2WirelessIdentification(java.lang.String str, java.lang.String str2) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "bluetoothMac");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str2, "ssid");
        this.bluetoothMac = str;
        this.ssid = str2;
        if (!MAC_ADDRESS.matches(str)) {
            throw new java.lang.IllegalArgumentException("bluetoothMac must be six colon-separated hexadecimal bytes".toString());
        }
        if (kotlin.text.StringsKt.isBlank(str2)) {
            throw new java.lang.IllegalArgumentException("Wireless SSID must not be blank".toString());
        }
        if (kotlin.text.StringsKt.contains$default(str2, (char) 0, false, 2, (java.lang.Object) null)) {
            throw new java.lang.IllegalArgumentException("Wireless SSID must not contain U+0000".toString());
        }
        byte[] bArr = new byte[6];
        for (int i = 0; i < 6; i++) {
            int i2 = i * 3;
            java.lang.String strSubstring = this.bluetoothMac.substring(i2, i2 + 2);
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            bArr[i] = (byte) java.lang.Integer.parseInt(strSubstring, kotlin.text.CharsKt.checkRadix(16));
        }
        this.macBytes = bArr;
    }

    /* JADX INFO: renamed from: fpFetchBtMac, reason: from getter */
    public final java.lang.String getBluetoothMac() {
        return this.bluetoothMac;
    }

    public final java.lang.String getSsid() {
        return this.ssid;
    }

    public final byte[] bluetoothMacBytes$shared() {
        byte[] bArr = this.macBytes;
        byte[] bArrCopyOf = java.util.Arrays.copyOf(bArr, bArr.length);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(bArrCopyOf, "copyOf(...)");
        return bArrCopyOf;
    }

    /* JADX INFO: compiled from: Iap2IdentificationClient.kt */
    @kotlin.Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lcom/shilapi/xcertplay/transport/Iap2WirelessIdentification$Companion;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", "MAC_ADDRESS", "Lkotlin/text/Regex;", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}
