package com.shilapi.xcertplay.network;

/* JADX INFO: compiled from: CarPlayBonjour.kt */
@kotlin.Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0000¢\u0006\u0002\b\bJ\"\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eJ&\u0010\u000f\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u0005¨\u0006\u0015"}, d2 = {"Lcom/shilapi/xcertplay/network/CarPlayBonjourProtocol;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", "featuresTxt", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "features", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "featuresTxt$shared", "airPlayTxtRecords", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "config", "Lcom/shilapi/xcertplay/airplay/AirPlayConfig;", "identity", "Lcom/shilapi/xcertplay/airplay/AirPlayIdentity;", "connectProbeRequest", "host", "port", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "sourceVersion", "deviceId", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class CarPlayBonjourProtocol {
    public static final com.shilapi.xcertplay.network.CarPlayBonjourProtocol INSTANCE = new com.shilapi.xcertplay.network.CarPlayBonjourProtocol();

    private CarPlayBonjourProtocol() {
    }

    public final java.lang.String featuresTxt$shared(long features) {
        java.lang.String string = java.lang.Long.toString(4294967295L & features, kotlin.text.CharsKt.checkRadix(16));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        java.lang.String str = "0x" + string;
        long j = features >>> 32;
        if (j == 0) {
            return str;
        }
        java.lang.String string2 = java.lang.Long.toString(j, kotlin.text.CharsKt.checkRadix(16));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
        return str + ",0x" + string2;
    }

    public final java.util.Map<java.lang.String, java.lang.String> fpAirStreamTxtRecords(com.shilapi.xcertplay.airplay.AirPlayConfig airPlayConfig, com.shilapi.xcertplay.airplay.AirPlayIdentity airPlayIdentity) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(airPlayConfig, "config");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(airPlayIdentity, "identity");
        return kotlin.collections.MapsKt.linkedMapOf(new kotlin.Pair[]{kotlin.TuplesKt.to("deviceid", airPlayConfig.getDeviceId()), kotlin.TuplesKt.to("features", featuresTxt$shared(com.shilapi.xcertplay.airplay.AirPlayInfoPlist.INSTANCE.features(airPlayConfig))), kotlin.TuplesKt.to("flags", "0x4"), kotlin.TuplesKt.to("model", airPlayConfig.getModel()), kotlin.TuplesKt.to("srcvers", airPlayConfig.fpFetchOriginRev()), kotlin.TuplesKt.to("protovers", "1.1"), kotlin.TuplesKt.to("pi", airPlayIdentity.fpFetchPairingUid()), kotlin.TuplesKt.to("pk", airPlayIdentity.getPublicKeyHex())});
    }

    public final java.lang.String fpAttachProbeReq(java.lang.String str, int i, java.lang.String str2, java.lang.String str3) {
        java.lang.String str4;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "host");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str2, "sourceVersion");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str3, "deviceId");
        java.lang.String strSubstringBefore$default = kotlin.text.StringsKt.substringBefore$default(kotlin.text.StringsKt.removeSurrounding(str, "[", "]"), '%', (java.lang.String) null, 2, (java.lang.Object) null);
        java.lang.String str5 = strSubstringBefore$default;
        if (kotlin.text.StringsKt.isBlank(str5)) {
            throw new java.lang.IllegalArgumentException("host must not be blank".toString());
        }
        if (1 > i || i >= 65536) {
            throw new java.lang.IllegalArgumentException("port must be in 1..65535".toString());
        }
        java.lang.String str6 = str2;
        if (str6.length() <= 0) {
            throw new java.lang.IllegalArgumentException("sourceVersion must not be empty".toString());
        }
        if (kotlin.text.StringsKt.contains$default(str6, '\r', false, 2, (java.lang.Object) null) || kotlin.text.StringsKt.contains$default(str6, '\n', false, 2, (java.lang.Object) null)) {
            throw new java.lang.IllegalArgumentException("sourceVersion must not contain a line break".toString());
        }
        if (kotlin.text.StringsKt.contains$default(str5, '\r', false, 2, (java.lang.Object) null) || kotlin.text.StringsKt.contains$default(str5, '\n', false, 2, (java.lang.Object) null)) {
            throw new java.lang.IllegalArgumentException("host must not contain a line break".toString());
        }
        java.lang.String strReplace$default = kotlin.text.StringsKt.replace$default(str3, ":", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, false, 4, (java.lang.Object) null);
        java.lang.String str7 = strReplace$default;
        if (str7.length() <= 0) {
            throw new java.lang.IllegalArgumentException("deviceId must contain a hexadecimal value".toString());
        }
        if (kotlin.text.StringsKt.contains$default(str7, '\r', false, 2, (java.lang.Object) null) || kotlin.text.StringsKt.contains$default(str7, '\n', false, 2, (java.lang.Object) null)) {
            throw new java.lang.IllegalArgumentException("deviceId must not contain a line break".toString());
        }
        if (kotlin.text.StringsKt.contains$default(str5, ':', false, 2, (java.lang.Object) null)) {
            str4 = "[" + strSubstringBefore$default + "]:" + i;
        } else {
            str4 = strSubstringBefore$default + ":" + i;
        }
        return "GET /ctrl-int/1/connect HTTP/1.1\r\nHost: " + str4 + "\r\nUser-Agent: AirPlay/" + str2 + "\r\nAirPlay-Receiver-Device-ID: " + strReplace$default + "\r\nConnection: close\r\n\r\n";
    }
}
