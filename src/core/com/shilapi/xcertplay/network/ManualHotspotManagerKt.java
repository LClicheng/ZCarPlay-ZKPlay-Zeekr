package com.shilapi.xcertplay.network;

/* JADX INFO: compiled from: ManualHotspotManager.kt */
@kotlin.Metadata(d1 = {"\u00004\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u001a\u0010\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0002\u001a\f\u0010\u0004\u001a\u00020\u0005*\u00020\u0006H\u0002\u001a\u0014\u0010\t\u001a\u0004\u0018\u00010\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fH\u0000\u001a\u000e\u0010\r\u001a\b\u0012\u0004\u0012\u00020\n0\u000eH\u0000\u001a\u0012\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0003H\u0002\"\u000e\u0010\u0007\u001a\u00020\u0003X\u0080T¢\u0006\u0002\n\u0000\"\u000e\u0010\b\u001a\u00020\u0003X\u0080T¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"detailsDiffer", "Lcom/shilapi/xcertplay/network/WirelessStartupException;", "message", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "toIap2Security", "Lcom/shilapi/xcertplay/transport/Iap2WirelessSecurity;", "Lcom/shilapi/xcertplay/orchestration/ManualHotspotSecurity;", "ZCPLAY_PREFS", "ZCPLAY_KEY_HOTSPOT_IP", "zcplayManualHotspotIp", "Ljava/net/InetAddress;", "context", "Landroid/content/Context;", "zcplayAllLocalIpv4", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "isCandidateHotspotInterfaceName", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "name", "shared"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class ManualHotspotManagerKt {
    public static final java.lang.String ZCPLAY_KEY_HOTSPOT_IP = "manual_hotspot_ip";
    public static final java.lang.String ZCPLAY_PREFS = "zcplay";

    /* JADX INFO: compiled from: ManualHotspotManager.kt */
    @kotlin.Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[com.shilapi.xcertplay.orchestration.ManualHotspotSecurity.values().length];
            try {
                iArr[com.shilapi.xcertplay.orchestration.ManualHotspotSecurity.OPEN.ordinal()] = 1;
            } catch (java.lang.NoSuchFieldError unused) {
            }
            try {
                iArr[com.shilapi.xcertplay.orchestration.ManualHotspotSecurity.WPA2.ordinal()] = 2;
            } catch (java.lang.NoSuchFieldError unused2) {
            }
            try {
                iArr[com.shilapi.xcertplay.orchestration.ManualHotspotSecurity.WPA3_TRANSITION.ordinal()] = 3;
            } catch (java.lang.NoSuchFieldError unused3) {
            }
            try {
                iArr[com.shilapi.xcertplay.orchestration.ManualHotspotSecurity.WPA3.ordinal()] = 4;
            } catch (java.lang.NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final com.shilapi.xcertplay.network.WirelessStartupException fpInfoDiffer(java.lang.String str) {
        return new com.shilapi.xcertplay.network.WirelessStartupException(com.shilapi.xcertplay.network.WirelessStartupFailure.HOTSPOT_CONFIGURATION, str, com.shilapi.xcertplay.orchestration.ConnectionFailureCause.CAR_HOTSPOT_DETAILS_DIFFER);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final com.shilapi.xcertplay.transport.Iap2WirelessSecurity fpOpToIap2Security(com.shilapi.xcertplay.orchestration.ManualHotspotSecurity manualHotspotSecurity) throws kotlin.NoWhenBranchMatchedException {
        int i = com.shilapi.xcertplay.network.ManualHotspotManagerKt.WhenMappings.$EnumSwitchMapping$0[manualHotspotSecurity.ordinal()];
        if (i == 1) {
            return com.shilapi.xcertplay.transport.Iap2WirelessSecurity.NONE;
        }
        if (i == 2) {
            return com.shilapi.xcertplay.transport.Iap2WirelessSecurity.WPA_WPA2;
        }
        if (i == 3) {
            return com.shilapi.xcertplay.transport.Iap2WirelessSecurity.WPA3_TRANSITION;
        }
        if (i != 4) {
            throw new kotlin.NoWhenBranchMatchedException();
        }
        return com.shilapi.xcertplay.transport.Iap2WirelessSecurity.WPA3_ONLY;
    }

    public static final java.net.InetAddress fpzcplayCustomApIp(android.content.Context context) {
        java.lang.Object obj;
        java.lang.String string;
        java.lang.Object obj2;
        android.content.SharedPreferences sharedPreferences;
        try {
            kotlin.Result.Companion companion = kotlin.Result.Companion;
            obj = kotlin.Result.constructor-impl((context == null || (sharedPreferences = context.getSharedPreferences(ZCPLAY_PREFS, 0)) == null) ? null : sharedPreferences.getString(ZCPLAY_KEY_HOTSPOT_IP, null));
        } catch (java.lang.Throwable th) {
            kotlin.Result.Companion companion2 = kotlin.Result.Companion;
            obj = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th));
        }
        if (kotlin.Result.isFailure-impl(obj)) {
            obj = null;
        }
        java.lang.String str = (java.lang.String) obj;
        if (str == null || (string = kotlin.text.StringsKt.trim(str).toString()) == null) {
            return null;
        }
        if (string.length() <= 0) {
            string = null;
        }
        if (string == null) {
            return null;
        }
        try {
            kotlin.Result.Companion companion3 = kotlin.Result.Companion;
            obj2 = kotlin.Result.constructor-impl(java.net.InetAddress.getByName(string));
        } catch (java.lang.Throwable th2) {
            kotlin.Result.Companion companion4 = kotlin.Result.Companion;
            obj2 = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th2));
        }
        return (java.net.InetAddress) (kotlin.Result.isFailure-impl(obj2) ? null : obj2);
    }

    public static final java.util.List<java.net.InetAddress> fpzcplayEveryNativeIpv4() {
        java.lang.Object obj;
        try {
            kotlin.Result.Companion companion = kotlin.Result.Companion;
            java.util.ArrayList list = java.util.Collections.list(java.net.NetworkInterface.getNetworkInterfaces());
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(list, "list(...)");
            obj = kotlin.Result.constructor-impl(kotlin.sequences.SequencesKt.toList(kotlin.sequences.SequencesKt.filter(kotlin.sequences.SequencesKt.flatMap(kotlin.sequences.SequencesKt.filter(kotlin.collections.CollectionsKt.asSequence(list), new kotlin.jvm.functions.Function1() { // from class: com.shilapi.xcertplay.network.ManualHotspotManagerKt$$ExternalSyntheticLambda0
                public final java.lang.Object invoke(java.lang.Object obj2) {
                    return java.lang.Boolean.valueOf(com.shilapi.xcertplay.network.ManualHotspotManagerKt.zcplayAllLocalIpv4$lambda$7$lambda$4((java.net.NetworkInterface) obj2));
                }
            }), new kotlin.jvm.functions.Function1() { // from class: com.shilapi.xcertplay.network.ManualHotspotManagerKt$$ExternalSyntheticLambda1
                public final java.lang.Object invoke(java.lang.Object obj2) {
                    return com.shilapi.xcertplay.network.ManualHotspotManagerKt.zcplayAllLocalIpv4$lambda$7$lambda$5((java.net.NetworkInterface) obj2);
                }
            }), new kotlin.jvm.functions.Function1() { // from class: com.shilapi.xcertplay.network.ManualHotspotManagerKt$$ExternalSyntheticLambda2
                public final java.lang.Object invoke(java.lang.Object obj2) {
                    return java.lang.Boolean.valueOf(com.shilapi.xcertplay.network.ManualHotspotManagerKt.zcplayAllLocalIpv4$lambda$7$lambda$6((java.net.InetAddress) obj2));
                }
            })));
        } catch (java.lang.Throwable th) {
            kotlin.Result.Companion companion2 = kotlin.Result.Companion;
            obj = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th));
        }
        java.util.List listEmptyList = kotlin.collections.CollectionsKt.emptyList();
        if (kotlin.Result.isFailure-impl(obj)) {
            obj = listEmptyList;
        }
        return (java.util.List) obj;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean zcplayAllLocalIpv4$lambda$7$lambda$4(java.net.NetworkInterface networkInterface) {
        java.lang.Object obj;
        try {
            kotlin.Result.Companion companion = kotlin.Result.Companion;
            obj = kotlin.Result.constructor-impl(java.lang.Boolean.valueOf(networkInterface.isUp() && !networkInterface.isLoopback()));
        } catch (java.lang.Throwable th) {
            kotlin.Result.Companion companion2 = kotlin.Result.Companion;
            obj = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th));
        }
        if (kotlin.Result.isFailure-impl(obj)) {
            obj = false;
        }
        return ((java.lang.Boolean) obj).booleanValue() && fpVerifyCandidateApInterfaceTag(networkInterface.getName());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.sequences.Sequence zcplayAllLocalIpv4$lambda$7$lambda$5(java.net.NetworkInterface networkInterface) {
        java.util.ArrayList list = java.util.Collections.list(networkInterface.getInetAddresses());
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(list, "list(...)");
        return kotlin.collections.CollectionsKt.asSequence(list);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean zcplayAllLocalIpv4$lambda$7$lambda$6(java.net.InetAddress inetAddress) {
        if (!(inetAddress instanceof java.net.Inet4Address)) {
            return false;
        }
        java.net.Inet4Address inet4Address = (java.net.Inet4Address) inetAddress;
        return (inet4Address.isLoopbackAddress() || inet4Address.isAnyLocalAddress() || inet4Address.isLinkLocalAddress() || inet4Address.isMulticastAddress()) ? false : true;
    }

    private static final boolean fpVerifyCandidateApInterfaceTag(java.lang.String str) {
        if (str != null) {
            java.lang.String lowerCase = str.toLowerCase(java.util.Locale.ROOT);
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            if (lowerCase != null) {
                return kotlin.text.StringsKt.startsWith$default(lowerCase, "wl", false, 2, (java.lang.Object) null) || kotlin.text.StringsKt.startsWith$default(lowerCase, "ap", false, 2, (java.lang.Object) null) || kotlin.text.StringsKt.startsWith$default(lowerCase, "softap", false, 2, (java.lang.Object) null) || kotlin.text.StringsKt.startsWith$default(lowerCase, "swlan", false, 2, (java.lang.Object) null) || kotlin.text.StringsKt.startsWith$default(lowerCase, "sap", false, 2, (java.lang.Object) null) || kotlin.text.StringsKt.startsWith$default(lowerCase, "uap", false, 2, (java.lang.Object) null) || kotlin.text.StringsKt.startsWith$default(lowerCase, "p2p", false, 2, (java.lang.Object) null) || kotlin.text.StringsKt.startsWith$default(lowerCase, "wifi", false, 2, (java.lang.Object) null);
            }
        }
        return false;
    }
}
