package com.shilapi.xcertplay;

/* JADX INFO: compiled from: ConnectionFailureGuidance.kt */
@kotlin.Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\"\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000bH\u0007J\u0010\u0010\f\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u000eH\u0007J\u0010\u0010\u000f\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u000bH\u0003J\u0010\u0010\u0010\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u000bH\u0003¨\u0006\u0011"}, d2 = {"Lcom/shilapi/xcertplay/ConnectionFailureGuidance;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", "message", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "failure", "Lcom/shilapi/xcertplay/orchestration/CarPlayStatus$Failed;", "wireless", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "mode", "Lcom/shilapi/xcertplay/orchestration/WirelessHotspotMode;", "stage", "cause", "Lcom/shilapi/xcertplay/orchestration/ConnectionFailureCause;", "network", "iphoneWifi", "common"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ConnectionFailureGuidance {
    public static final com.shilapi.xcertplay.ConnectionFailureGuidance INSTANCE = new com.shilapi.xcertplay.ConnectionFailureGuidance();

    /* JADX INFO: compiled from: ConnectionFailureGuidance.kt */
    @kotlin.Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;
        public static final /* synthetic */ int[] $EnumSwitchMapping$2;

        static {
            int[] iArr = new int[com.shilapi.xcertplay.orchestration.ConnectionFailureCause.values().length];
            try {
                iArr[com.shilapi.xcertplay.orchestration.ConnectionFailureCause.CHOSEN_IPHONE_NOT_PAIRED.ordinal()] = 1;
            } catch (java.lang.NoSuchFieldError unused) {
            }
            try {
                iArr[com.shilapi.xcertplay.orchestration.ConnectionFailureCause.NO_PAIRED_IPHONE.ordinal()] = 2;
            } catch (java.lang.NoSuchFieldError unused2) {
            }
            try {
                iArr[com.shilapi.xcertplay.orchestration.ConnectionFailureCause.IPHONE_NOT_CHOSEN.ordinal()] = 3;
            } catch (java.lang.NoSuchFieldError unused3) {
            }
            try {
                iArr[com.shilapi.xcertplay.orchestration.ConnectionFailureCause.WIFI_DIRECT_CHANNEL_UNAVAILABLE.ordinal()] = 4;
            } catch (java.lang.NoSuchFieldError unused4) {
            }
            try {
                iArr[com.shilapi.xcertplay.orchestration.ConnectionFailureCause.CAR_HOTSPOT_OFF.ordinal()] = 5;
            } catch (java.lang.NoSuchFieldError unused5) {
            }
            try {
                iArr[com.shilapi.xcertplay.orchestration.ConnectionFailureCause.CAR_HOTSPOT_DETAILS_DIFFER.ordinal()] = 6;
            } catch (java.lang.NoSuchFieldError unused6) {
            }
            try {
                iArr[com.shilapi.xcertplay.orchestration.ConnectionFailureCause.HOTSPOT_INTERFACE_NOT_FOUND.ordinal()] = 7;
            } catch (java.lang.NoSuchFieldError unused7) {
            }
            try {
                iArr[com.shilapi.xcertplay.orchestration.ConnectionFailureCause.CAR_HOTSPOT_START_TIMED_OUT.ordinal()] = 8;
            } catch (java.lang.NoSuchFieldError unused8) {
            }
            try {
                iArr[com.shilapi.xcertplay.orchestration.ConnectionFailureCause.CAR_HOTSPOT_START_FAILED.ordinal()] = 9;
            } catch (java.lang.NoSuchFieldError unused9) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[com.shilapi.xcertplay.network.WirelessStartupFailure.values().length];
            try {
                iArr2[com.shilapi.xcertplay.network.WirelessStartupFailure.BLUETOOTH_UNUSABLE.ordinal()] = 1;
            } catch (java.lang.NoSuchFieldError unused10) {
            }
            try {
                iArr2[com.shilapi.xcertplay.network.WirelessStartupFailure.WIFI_DIRECT_BESIDE_HOTSPOT.ordinal()] = 2;
            } catch (java.lang.NoSuchFieldError unused11) {
            }
            try {
                iArr2[com.shilapi.xcertplay.network.WirelessStartupFailure.HOTSPOT_NOT_READY.ordinal()] = 3;
            } catch (java.lang.NoSuchFieldError unused12) {
            }
            try {
                iArr2[com.shilapi.xcertplay.network.WirelessStartupFailure.HOTSPOT_CONFIGURATION.ordinal()] = 4;
            } catch (java.lang.NoSuchFieldError unused13) {
            }
            try {
                iArr2[com.shilapi.xcertplay.network.WirelessStartupFailure.FIRST_TCP_TIMEOUT.ordinal()] = 5;
            } catch (java.lang.NoSuchFieldError unused14) {
            }
            $EnumSwitchMapping$1 = iArr2;
            int[] iArr3 = new int[com.shilapi.xcertplay.orchestration.WirelessHotspotMode.values().length];
            try {
                iArr3[com.shilapi.xcertplay.orchestration.WirelessHotspotMode.MANUAL.ordinal()] = 1;
            } catch (java.lang.NoSuchFieldError unused15) {
            }
            try {
                iArr3[com.shilapi.xcertplay.orchestration.WirelessHotspotMode.EXISTING_WIFI.ordinal()] = 2;
            } catch (java.lang.NoSuchFieldError unused16) {
            }
            try {
                iArr3[com.shilapi.xcertplay.orchestration.WirelessHotspotMode.WIFI_P2P.ordinal()] = 3;
            } catch (java.lang.NoSuchFieldError unused17) {
            }
            try {
                iArr3[com.shilapi.xcertplay.orchestration.WirelessHotspotMode.LOCAL_ONLY_HOTSPOT.ordinal()] = 4;
            } catch (java.lang.NoSuchFieldError unused18) {
            }
            $EnumSwitchMapping$2 = iArr3;
        }
    }

    private ConnectionFailureGuidance() {
    }

    public static /* synthetic */ int message$default(com.shilapi.xcertplay.ConnectionFailureGuidance connectionFailureGuidance, com.shilapi.xcertplay.orchestration.CarPlayStatus.Failed failed, boolean z, com.shilapi.xcertplay.orchestration.WirelessHotspotMode wirelessHotspotMode, int i, java.lang.Object obj) {
        if ((i & 4) != 0) {
            wirelessHotspotMode = com.shilapi.xcertplay.orchestration.WirelessHotspotMode.MANUAL;
        }
        return connectionFailureGuidance.message(failed, z, wirelessHotspotMode);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final int message(com.shilapi.xcertplay.orchestration.CarPlayStatus.Failed failure, boolean wireless, com.shilapi.xcertplay.orchestration.WirelessHotspotMode mode) throws kotlin.NoWhenBranchMatchedException {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(failure, "failure");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(mode, "mode");
        if (failure.fpFetchWlanRewindRequired()) {
            return com.shilapi.xcertplay.host.R.string.connection_help_reset_wifi;
        }
        com.shilapi.xcertplay.orchestration.ConnectionFailureCause connectionFailureCauseFpFetchKnownCause = failure.fpFetchKnownCause();
        switch (connectionFailureCauseFpFetchKnownCause == null ? -1 : com.shilapi.xcertplay.ConnectionFailureGuidance.WhenMappings.$EnumSwitchMapping$0[connectionFailureCauseFpFetchKnownCause.ordinal()]) {
            case -1:
                com.shilapi.xcertplay.network.WirelessStartupFailure wirelessStartupFailureFpFetchStartupFailure = failure.fpFetchStartupFailure();
                int i = wirelessStartupFailureFpFetchStartupFailure == null ? -1 : com.shilapi.xcertplay.ConnectionFailureGuidance.WhenMappings.$EnumSwitchMapping$1[wirelessStartupFailureFpFetchStartupFailure.ordinal()];
                if (i != -1) {
                    if (i == 1) {
                        return com.shilapi.xcertplay.host.R.string.connection_help_bluetooth_unusable;
                    }
                    if (i == 2) {
                        return com.shilapi.xcertplay.host.R.string.connection_help_wifi_direct_beside_hotspot;
                    }
                    if (i == 3 || i == 4) {
                        return network(mode);
                    }
                    if (i != 5) {
                        throw new kotlin.NoWhenBranchMatchedException();
                    }
                    return fpHandsetWlan(mode);
                }
                java.lang.String message = failure.getMessage();
                java.util.Locale locale = java.util.Locale.ROOT;
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(locale, "ROOT");
                java.lang.String lowerCase = message.toLowerCase(locale);
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                java.lang.String str = lowerCase;
                if (kotlin.text.StringsKt.contains$default(str, "securityexception", false, 2, (java.lang.Object) null) || kotlin.text.StringsKt.contains$default(str, "lacks permission", false, 2, (java.lang.Object) null)) {
                    return com.shilapi.xcertplay.host.R.string.connection_help_general;
                }
                if (kotlin.text.StringsKt.contains$default(str, "permission", false, 2, (java.lang.Object) null) || kotlin.text.StringsKt.contains$default(str, "denied", false, 2, (java.lang.Object) null)) {
                    return com.shilapi.xcertplay.host.R.string.connection_help_permissions;
                }
                if (!wireless) {
                    java.util.List listListOf = kotlin.collections.CollectionsKt.listOf(new java.lang.String[]{"usb", "ncm", "configuration", "iphone", "cable"});
                    if (!(listListOf instanceof java.util.Collection) || !listListOf.isEmpty()) {
                        java.util.Iterator it = listListOf.iterator();
                        while (it.hasNext()) {
                            if (kotlin.text.StringsKt.contains$default(str, (java.lang.String) it.next(), false, 2, (java.lang.Object) null)) {
                                return com.shilapi.xcertplay.host.R.string.connection_help_usb;
                            }
                        }
                    }
                    return com.shilapi.xcertplay.host.R.string.connection_help_general;
                }
                if (kotlin.text.StringsKt.contains$default(str, "bluetooth", false, 2, (java.lang.Object) null) || kotlin.text.StringsKt.contains$default(str, "rfcomm", false, 2, (java.lang.Object) null) || kotlin.text.StringsKt.contains$default(str, "paired", false, 2, (java.lang.Object) null)) {
                    return com.shilapi.xcertplay.host.R.string.connection_help_bluetooth;
                }
                if (kotlin.text.StringsKt.contains$default(str, "hotspot", false, 2, (java.lang.Object) null) || kotlin.text.StringsKt.contains$default(str, "access point", false, 2, (java.lang.Object) null) || kotlin.text.StringsKt.contains$default(str, "creategroup", false, 2, (java.lang.Object) null)) {
                    return network(mode);
                }
                if (kotlin.text.StringsKt.contains$default(str, "wifi", false, 2, (java.lang.Object) null) || kotlin.text.StringsKt.contains$default(str, "wi-fi", false, 2, (java.lang.Object) null) || kotlin.text.StringsKt.contains$default(str, "tcp", false, 2, (java.lang.Object) null) || kotlin.text.StringsKt.contains$default(str, "airplay", false, 2, (java.lang.Object) null)) {
                    return fpHandsetWlan(mode);
                }
                return com.shilapi.xcertplay.host.R.string.connection_help_general;
            case 0:
            default:
                throw new kotlin.NoWhenBranchMatchedException();
            case 1:
                return com.shilapi.xcertplay.host.R.string.connection_help_chosen_iphone_not_paired;
            case 2:
                return com.shilapi.xcertplay.host.R.string.on_your_iphone_open_settings_bluetooth_and_pair_with_the_c;
            case 3:
                return com.shilapi.xcertplay.host.R.string.connection_help_choose_iphone;
            case 4:
                return com.shilapi.xcertplay.host.R.string.connection_help_wifi_direct_channel;
            case 5:
                return com.shilapi.xcertplay.host.R.string.connection_help_car_hotspot_off;
            case 6:
                return com.shilapi.xcertplay.host.R.string.connection_help_car_hotspot_details_differ;
            case 7:
                return com.shilapi.xcertplay.host.R.string.connection_help_hotspot_interface_not_found;
            case 8:
            case com.shilapi.xcertplay.transport.NcmTrafficCounter.IPV4_PROTOCOL_OFFSET /* 9 */:
                return com.shilapi.xcertplay.host.R.string.connection_help_hotspot;
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final int stage(com.shilapi.xcertplay.orchestration.ConnectionFailureCause cause) throws kotlin.NoWhenBranchMatchedException {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(cause, "cause");
        switch (com.shilapi.xcertplay.ConnectionFailureGuidance.WhenMappings.$EnumSwitchMapping$0[cause.ordinal()]) {
            case 1:
                return com.shilapi.xcertplay.host.R.string.chosen_iphone_not_paired;
            case 2:
                return com.shilapi.xcertplay.host.R.string.pair_your_iphone;
            case 3:
                return com.shilapi.xcertplay.host.R.string.choose_your_iphone;
            case 4:
                return com.shilapi.xcertplay.host.R.string.wifi_direct_channel_unavailable;
            case 5:
                return com.shilapi.xcertplay.host.R.string.car_hotspot_is_off;
            case 6:
                return com.shilapi.xcertplay.host.R.string.car_hotspot_details_differ;
            case 7:
                return com.shilapi.xcertplay.host.R.string.hotspot_interface_not_found;
            case 8:
                return com.shilapi.xcertplay.host.R.string.hotspot_control_timeout;
            case com.shilapi.xcertplay.transport.NcmTrafficCounter.IPV4_PROTOCOL_OFFSET /* 9 */:
                return com.shilapi.xcertplay.host.R.string.hotspot_control_failed;
            default:
                throw new kotlin.NoWhenBranchMatchedException();
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final int network(com.shilapi.xcertplay.orchestration.WirelessHotspotMode mode) throws kotlin.NoWhenBranchMatchedException {
        int i = com.shilapi.xcertplay.ConnectionFailureGuidance.WhenMappings.$EnumSwitchMapping$2[mode.ordinal()];
        if (i == 1) {
            return com.shilapi.xcertplay.host.R.string.connection_help_hotspot;
        }
        if (i == 2) {
            return com.shilapi.xcertplay.host.R.string.connection_help_existing_wifi;
        }
        if (i == 3 || i == 4) {
            return com.shilapi.xcertplay.host.R.string.connection_help_wifi_direct;
        }
        throw new kotlin.NoWhenBranchMatchedException();
    }

    private final int fpHandsetWlan(com.shilapi.xcertplay.orchestration.WirelessHotspotMode wirelessHotspotMode) {
        return wirelessHotspotMode == com.shilapi.xcertplay.orchestration.WirelessHotspotMode.MANUAL ? com.shilapi.xcertplay.host.R.string.connection_help_iphone_wifi : network(wirelessHotspotMode);
    }
}
