package com.shilapi.xcertplay.transport;

/* JADX INFO: compiled from: Iap2WirelessControlClient.kt */
@kotlin.Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\u0018\u0000 &2\u00020\u0001:\u0001&B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007Jª\u0001\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\b\b\u0002\u0010\u0014\u001a\u00020\u00152\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00172\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00192\u000e\b\u0002\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001b2\u000e\b\u0002\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001b2\u0014\b\u0002\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020 \u0012\u0004\u0012\u00020\u001c0\u001f2\u0014\b\u0002\u0010!\u001a\u000e\u0012\u0004\u0012\u00020\"\u0012\u0004\u0012\u00020\u001c0\u001f2\u000e\b\u0002\u0010#\u001a\b\u0012\u0004\u0012\u00020\t0\u001b2\u0014\b\u0002\u0010$\u001a\u000e\u0012\u0004\u0012\u00020%\u0012\u0004\u0012\u00020\u001c0\u001fR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\b\u001a\u00020\tX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\r¨\u0006'"}, d2 = {"Lcom/shilapi/xcertplay/transport/Iap2WirelessControlClient;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "session", "Lcom/shilapi/xcertplay/iap2/session/Iap2Session;", "mfi", "Lcom/shilapi/xcertplay/mfi/Iap2MfiAuthenticationClient;", "<init>", "(Lcom/shilapi/xcertplay/iap2/session/Iap2Session;Lcom/shilapi/xcertplay/mfi/Iap2MfiAuthenticationClient;)V", "runtimeTunnel", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "getRuntimeTunnel$shared", "()Z", "setRuntimeTunnel$shared", "(Z)V", "run", "Lcom/shilapi/xcertplay/transport/Iap2WirelessControlResult;", "identification", "Lcom/shilapi/xcertplay/transport/Iap2IdentificationConfig;", "endpoint", "Lcom/shilapi/xcertplay/transport/Iap2WirelessCarPlayEndpoint;", "timeoutMillis", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "locationProvider", "Lcom/shilapi/xcertplay/transport/Iap2LocationProvider;", "vehicleStatusProvider", "Lcom/shilapi/xcertplay/transport/VehicleStatusProvider;", "onReady", "Lkotlin/Function0;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "beforeStartSession", "onStartSessionSent", "Lkotlin/Function1;", "Lcom/shilapi/xcertplay/transport/Iap2StartSessionSent;", "onIncoming", "Lcom/shilapi/xcertplay/iap2/wire/Iap2Frame;", "keepAliveAfterDeadline", "onProgress", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "Companion", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class Iap2WirelessControlClient {
    private static final int ACCESSORY_WIFI_CONFIGURATION = 22275;
    private static final int CARPLAY_AVAILABILITY = 17152;
    private static final int CARPLAY_START_SESSION = 17153;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final com.shilapi.xcertplay.transport.Iap2WirelessControlClient.Companion INSTANCE = new com.shilapi.xcertplay.transport.Iap2WirelessControlClient.Companion(null);
    private static final long DEFAULT_TIMEOUT_MILLIS = 60000;
    private static final int DEVICE_TRANSPORT_IDENTIFIER_NOTIFICATION = 19982;
    private static final int MAX_POST_TRANSPORT_WIFI_CONFIGURATION_SENDS = 2;
    private static final int MAX_PRE_TRANSPORT_WIFI_CONFIGURATION_SENDS = 5;
    private static final long MAX_TIMEOUT_MILLIS = 86400000;
    public static final long NO_TIMEOUT_MILLIS = Long.MAX_VALUE;
    private static final int REQUEST_ACCESSORY_WIFI_CONFIGURATION = 22274;
    private static final int WIRELESS_CARPLAY_UPDATE = 19981;
    private final com.shilapi.xcertplay.mfi.Iap2MfiAuthenticationClient mfi;
    private boolean runtimeTunnel;
    private final com.shilapi.xcertplay.iap2.session.Iap2Session session;

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean run$lambda$4() {
        return false;
    }

    public Iap2WirelessControlClient(com.shilapi.xcertplay.iap2.session.Iap2Session iap2Session, com.shilapi.xcertplay.mfi.Iap2MfiAuthenticationClient iap2MfiAuthenticationClient) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(iap2Session, "session");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(iap2MfiAuthenticationClient, "mfi");
        this.session = iap2Session;
        this.mfi = iap2MfiAuthenticationClient;
    }

    /* JADX INFO: renamed from: getRuntimeTunnel$shared, reason: from getter */
    public final boolean getRuntimeTunnel() {
        return this.runtimeTunnel;
    }

    public final void setRuntimeTunnel$shared(boolean z) {
        this.runtimeTunnel = z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.Unit run$lambda$2(com.shilapi.xcertplay.transport.Iap2StartSessionSent iap2StartSessionSent) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(iap2StartSessionSent, com.shilapi.xcertplay.AppLocale.ITALIAN);
        return kotlin.Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.Unit run$lambda$3(com.shilapi.xcertplay.iap2.wire.Iap2Frame iap2Frame) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(iap2Frame, com.shilapi.xcertplay.AppLocale.ITALIAN);
        return kotlin.Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.Unit run$lambda$5(java.lang.String str) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, com.shilapi.xcertplay.AppLocale.ITALIAN);
        return kotlin.Unit.INSTANCE;
    }

    public final com.shilapi.xcertplay.transport.Iap2WirelessControlResult run(com.shilapi.xcertplay.transport.Iap2IdentificationConfig identification, com.shilapi.xcertplay.transport.Iap2WirelessCarPlayEndpoint endpoint, long timeoutMillis, com.shilapi.xcertplay.transport.Iap2LocationProvider locationProvider, com.shilapi.xcertplay.transport.VehicleStatusProvider vehicleStatusProvider, kotlin.jvm.functions.Function0<kotlin.Unit> onReady, kotlin.jvm.functions.Function0<kotlin.Unit> beforeStartSession, kotlin.jvm.functions.Function1<? super com.shilapi.xcertplay.transport.Iap2StartSessionSent, kotlin.Unit> onStartSessionSent, kotlin.jvm.functions.Function1<? super com.shilapi.xcertplay.iap2.wire.Iap2Frame, kotlin.Unit> onIncoming, kotlin.jvm.functions.Function0<java.lang.Boolean> keepAliveAfterDeadline, kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> onProgress) throws com.shilapi.xcertplay.transport.Iap2IdentificationException, com.shilapi.xcertplay.transport.IphoneUsbException {
        com.shilapi.xcertplay.transport.Iap2WirelessControlStage iap2WirelessControlStage;
        int i;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(identification, "identification");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(endpoint, "endpoint");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(onReady, "onReady");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(beforeStartSession, "beforeStartSession");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(onStartSessionSent, "onStartSessionSent");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(onIncoming, "onIncoming");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(keepAliveAfterDeadline, "keepAliveAfterDeadline");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(onProgress, "onProgress");
        if (identification.fpFetchRadio() == null) {
            throw new java.lang.IllegalArgumentException("Wireless control requires an Iap2IdentificationConfig with wireless transport".toString());
        }
        if (timeoutMillis != Long.MAX_VALUE && (1 > timeoutMillis || timeoutMillis >= 86400001)) {
            throw new java.lang.IllegalArgumentException("timeoutMillis must be in 1..86400000 or NO_TIMEOUT_MILLIS".toString());
        }
        com.shilapi.xcertplay.transport.WirelessControlDeadline wirelessControlDeadline = new com.shilapi.xcertplay.transport.WirelessControlDeadline(timeoutMillis, null, 2, null);
        com.shilapi.xcertplay.transport.Iap2IdentificationConfig iap2IdentificationConfigFpWithCarStateFrom = com.shilapi.xcertplay.transport.Iap2VehicleStatusKt.fpWithCarStateFrom(identification, vehicleStatusProvider);
        if (iap2IdentificationConfigFpWithCarStateFrom.fpFetchCarStateEnabled() != identification.fpFetchCarStateEnabled()) {
            onProgress.invoke("iap2 no battery reading: not declaring an electric vehicle");
        }
        new com.shilapi.xcertplay.transport.Iap2IdentificationClient(this.session).fpOpIdentify(iap2IdentificationConfigFpWithCarStateFrom, com.shilapi.xcertplay.transport.WirelessControlDeadline.requireRemaining$default(wirelessControlDeadline, null, 1, null), onProgress);
        onProgress.invoke("iap2 identification accepted");
        com.shilapi.xcertplay.transport.Iap2WirelessControlStage iap2WirelessControlStage2 = com.shilapi.xcertplay.transport.Iap2WirelessControlStage.IDENTIFIED;
        this.mfi.run(this.session, com.shilapi.xcertplay.transport.WirelessControlDeadline.requireRemaining$default(wirelessControlDeadline, null, 1, null), onProgress);
        com.shilapi.xcertplay.transport.Iap2WirelessControlStage iap2WirelessControlStage3 = com.shilapi.xcertplay.transport.Iap2WirelessControlStage.AUTHENTICATED;
        onProgress.invoke("iap2 authentication accepted");
        java.util.Iterator<com.shilapi.xcertplay.iap2.wire.Iap2Frame> it = com.shilapi.xcertplay.transport.Iap2WiredControlClient.INSTANCE.fpOpSubscriptions().iterator();
        while (it.hasNext()) {
            this.session.send(it.next(), com.shilapi.xcertplay.transport.WirelessControlDeadline.requireRemaining$default(wirelessControlDeadline, null, 1, null));
        }
        com.shilapi.xcertplay.transport.Iap2WirelessControlStage iap2WirelessControlStage4 = com.shilapi.xcertplay.transport.Iap2WirelessControlStage.SUBSCRIBED;
        onProgress.invoke("iap2 subscriptions sent");
        onReady.invoke();
        com.shilapi.xcertplay.transport.Iap2RxLog iap2RxLog = new com.shilapi.xcertplay.transport.Iap2RxLog(0, 0, 3, null);
        com.shilapi.xcertplay.transport.Iap2LocationReporter iap2LocationReporter = new com.shilapi.xcertplay.transport.Iap2LocationReporter(locationProvider, onProgress, null, 4, null);
        com.shilapi.xcertplay.transport.Iap2VehicleStatusReporter iap2VehicleStatusReporter = new com.shilapi.xcertplay.transport.Iap2VehicleStatusReporter(vehicleStatusProvider, onProgress, null, 4, null);
        com.shilapi.xcertplay.transport.Iap2WirelessControlStage iap2WirelessControlStageFpOpLater = iap2WirelessControlStage4;
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        int i5 = 0;
        boolean z = false;
        int i6 = 0;
        boolean z2 = false;
        while (true) {
            try {
                long jFpRemainingMs = wirelessControlDeadline.fpRemainingMs(keepAliveAfterDeadline);
                if (jFpRemainingMs == 0) {
                    com.shilapi.xcertplay.transport.Iap2WirelessControlResult iap2WirelessControlResult = new com.shilapi.xcertplay.transport.Iap2WirelessControlResult(com.shilapi.xcertplay.transport.Iap2WirelessControlTerminal.TIMED_OUT, iap2WirelessControlStageFpOpLater, i3, i4, i5, z, i6, z2);
                    if (locationProvider != null) {
                        locationProvider.stop();
                    }
                    return iap2WirelessControlResult;
                }
                iap2LocationReporter.tick(new com.shilapi.xcertplay.transport.Iap2WirelessControlClient.AnonymousClass9(wirelessControlDeadline, keepAliveAfterDeadline));
                iap2VehicleStatusReporter.tick(new com.shilapi.xcertplay.transport.Iap2WirelessControlClient.AnonymousClass10(wirelessControlDeadline, keepAliveAfterDeadline));
                com.shilapi.xcertplay.iap2.wire.Iap2Frame iap2FrameRecv = this.session.recv(iap2VehicleStatusReporter.fpSampleDeadline(iap2LocationReporter.fpSampleDeadline(jFpRemainingMs)));
                if (iap2FrameRecv != null) {
                    iap2WirelessControlStage = iap2WirelessControlStageFpOpLater;
                    i = i6;
                    switch (iap2FrameRecv.getMessageId()) {
                        case CARPLAY_AVAILABILITY /* 17152 */:
                            iap2VehicleStatusReporter = iap2VehicleStatusReporter;
                            onProgress.invoke("iap2 rx=0x4300 carplay-availability");
                            com.shilapi.xcertplay.transport.Iap2WirelessControlClient.Companion companion = INSTANCE;
                            onProgress.invoke(companion.carPlayAvailabilityDiagnostic$shared(iap2FrameRecv));
                            beforeStartSession.invoke();
                            com.shilapi.xcertplay.transport.Iap2WirelessControlClientKt.fpTransmitLaunchSess(endpoint, new com.shilapi.xcertplay.transport.Iap2WirelessControlClient.AnonymousClass11(wirelessControlDeadline, keepAliveAfterDeadline), onStartSessionSent);
                            iap2WirelessControlStageFpOpLater = companion.fpOpLater(iap2WirelessControlStage, com.shilapi.xcertplay.transport.Iap2WirelessControlStage.CARPLAY_START_SENT);
                            i5++;
                            onProgress.invoke("iap2 tx=0x4301 carplay-start-session");
                            i2 = i2;
                            i6 = i;
                            iap2VehicleStatusReporter = iap2VehicleStatusReporter;
                            break;
                        case WIRELESS_CARPLAY_UPDATE /* 19981 */:
                            boolean zFpRadioAutoStreamAvailability = com.shilapi.xcertplay.iap2.message.Iap2WirelessMessages.INSTANCE.fpRadioAutoStreamAvailability(iap2FrameRecv);
                            if (zFpRadioAutoStreamAvailability) {
                                z2 = true;
                            }
                            onProgress.invoke("iap2 rx=0x4e0d wireless-carplay-update available=" + zFpRadioAutoStreamAvailability);
                            i2 = i2;
                            iap2WirelessControlStageFpOpLater = iap2WirelessControlStage;
                            i6 = i;
                            iap2VehicleStatusReporter = iap2VehicleStatusReporter;
                            break;
                        case DEVICE_TRANSPORT_IDENTIFIER_NOTIFICATION /* 19982 */:
                            com.shilapi.xcertplay.iap2.message.Iap2DeviceTransportIdentifier iap2DeviceTransportIdentifierFpNodeLinkIdentifier = com.shilapi.xcertplay.iap2.message.Iap2WirelessMessages.INSTANCE.fpNodeLinkIdentifier(iap2FrameRecv);
                            com.shilapi.xcertplay.transport.Iap2WirelessControlClient.Companion companion2 = INSTANCE;
                            com.shilapi.xcertplay.transport.Iap2WirelessControlStage iap2WirelessControlStageFpOpLater2 = companion2.fpOpLater(iap2WirelessControlStage, com.shilapi.xcertplay.transport.Iap2WirelessControlStage.TRANSPORT_NOTIFIED);
                            java.lang.String strFpFetchBtMac = iap2DeviceTransportIdentifierFpNodeLinkIdentifier.fpFetchBtMac();
                            if (strFpFetchBtMac == null) {
                                strFpFetchBtMac = "none";
                            }
                            java.lang.String strFpFetchBusLinkIdentifier = iap2DeviceTransportIdentifierFpNodeLinkIdentifier.fpFetchBusLinkIdentifier();
                            if (strFpFetchBusLinkIdentifier == null) {
                                strFpFetchBusLinkIdentifier = "none";
                            }
                            com.shilapi.xcertplay.transport.Iap2VehicleStatusReporter iap2VehicleStatusReporter2 = iap2VehicleStatusReporter;
                            java.lang.StringBuilder sb = new java.lang.StringBuilder();
                            i2 = i2;
                            sb.append("iap2 rx=0x4e0e device-transport-identifier bluetooth=");
                            sb.append(strFpFetchBtMac);
                            sb.append(" usb=");
                            sb.append(strFpFetchBusLinkIdentifier);
                            sb.append("; resending 0x5703");
                            onProgress.invoke(sb.toString());
                            if (i >= 2) {
                                onProgress.invoke("iap2 post-transport 0x5703 ignored: maximum Wi-Fi configuration sends reached");
                                iap2WirelessControlStageFpOpLater = iap2WirelessControlStageFpOpLater2;
                                i6 = i;
                            } else {
                                run$sendControl(this, wirelessControlDeadline, keepAliveAfterDeadline, companion2.fpAccessoryWiFiSpec(endpoint));
                                iap2WirelessControlStageFpOpLater = companion2.fpOpLater(iap2WirelessControlStageFpOpLater2, com.shilapi.xcertplay.transport.Iap2WirelessControlStage.POST_TRANSPORT_WIFI_CONFIG_SENT);
                                i4++;
                                i6 = i + 1;
                                onProgress.invoke("iap2 tx=0x5703 post-transport accessory-wifi-configuration");
                            }
                            iap2VehicleStatusReporter = iap2VehicleStatusReporter2;
                            z = true;
                            break;
                        case REQUEST_ACCESSORY_WIFI_CONFIGURATION /* 22274 */:
                            onProgress.invoke("iap2 rx=0x5702 request-wifi-configuration");
                            if ((z ? i : i2) >= (z ? 2 : 5)) {
                                onProgress.invoke("iap2 0x5703 ignored: maximum Wi-Fi configuration sends reached");
                            } else {
                                com.shilapi.xcertplay.transport.Iap2WirelessControlClient.Companion companion3 = INSTANCE;
                                run$sendControl(this, wirelessControlDeadline, keepAliveAfterDeadline, companion3.fpAccessoryWiFiSpec(endpoint));
                                iap2WirelessControlStageFpOpLater = companion3.fpOpLater(iap2WirelessControlStage, z ? com.shilapi.xcertplay.transport.Iap2WirelessControlStage.POST_TRANSPORT_WIFI_CONFIG_SENT : com.shilapi.xcertplay.transport.Iap2WirelessControlStage.WIFI_CONFIG_SENT);
                                i4++;
                                if (z) {
                                    i6 = i + 1;
                                } else {
                                    i2++;
                                    i6 = i;
                                }
                                onProgress.invoke("iap2 tx=0x5703 accessory-wifi-configuration");
                            }
                            break;
                        case com.shilapi.xcertplay.transport.Iap2VehicleStatus.START_VEHICLE_STATUS_UPDATES /* 41216 */:
                        case com.shilapi.xcertplay.transport.Iap2VehicleStatus.STOP_VEHICLE_STATUS_UPDATES /* 41218 */:
                            iap2VehicleStatusReporter.handle(iap2FrameRecv, new com.shilapi.xcertplay.transport.Iap2WirelessControlClient.AnonymousClass12(wirelessControlDeadline, keepAliveAfterDeadline));
                            break;
                        case com.shilapi.xcertplay.transport.Iap2LocationMessages.START_LOCATION_INFORMATION /* 65530 */:
                        case com.shilapi.xcertplay.transport.Iap2LocationMessages.STOP_LOCATION_INFORMATION /* 65532 */:
                            iap2LocationReporter.handle(iap2FrameRecv, new com.shilapi.xcertplay.transport.Iap2WirelessControlClient.AnonymousClass13(wirelessControlDeadline, keepAliveAfterDeadline));
                            break;
                        default:
                            java.lang.String strLine = iap2RxLog.line(iap2FrameRecv.getMessageId());
                            if (strLine != null) {
                                onProgress.invoke(strLine);
                            }
                            onIncoming.invoke(iap2FrameRecv);
                            i3++;
                            i2 = i2;
                            iap2WirelessControlStageFpOpLater = iap2WirelessControlStage;
                            i6 = i;
                            iap2VehicleStatusReporter = iap2VehicleStatusReporter;
                            break;
                    }
                } else {
                    if (this.session.isClosed()) {
                        com.shilapi.xcertplay.transport.Iap2WirelessControlResult iap2WirelessControlResult2 = new com.shilapi.xcertplay.transport.Iap2WirelessControlResult(com.shilapi.xcertplay.transport.Iap2WirelessControlTerminal.CHANNEL_CLOSED, iap2WirelessControlStageFpOpLater, i3, i4, i5, z, i6, z2);
                        if (locationProvider != null) {
                            locationProvider.stop();
                        }
                        return iap2WirelessControlResult2;
                    }
                    if (wirelessControlDeadline.fpRemainingMs(keepAliveAfterDeadline) == 0) {
                        com.shilapi.xcertplay.transport.Iap2WirelessControlResult iap2WirelessControlResult3 = new com.shilapi.xcertplay.transport.Iap2WirelessControlResult(com.shilapi.xcertplay.transport.Iap2WirelessControlTerminal.TIMED_OUT, iap2WirelessControlStageFpOpLater, i3, i4, i5, z, i6, z2);
                        if (locationProvider != null) {
                            locationProvider.stop();
                        }
                        return iap2WirelessControlResult3;
                    }
                    iap2WirelessControlStage = iap2WirelessControlStageFpOpLater;
                    i = i6;
                }
                iap2WirelessControlStageFpOpLater = iap2WirelessControlStage;
                i6 = i;
            } catch (java.lang.Throwable th) {
                if (locationProvider != null) {
                    locationProvider.stop();
                }
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void run$sendControl(com.shilapi.xcertplay.transport.Iap2WirelessControlClient iap2WirelessControlClient, com.shilapi.xcertplay.transport.WirelessControlDeadline wirelessControlDeadline, kotlin.jvm.functions.Function0<java.lang.Boolean> function0, com.shilapi.xcertplay.iap2.wire.Iap2Frame iap2Frame) {
        iap2WirelessControlClient.session.send(iap2Frame, wirelessControlDeadline.fpOpRequireRemaining(function0));
    }

    /* JADX INFO: renamed from: com.shilapi.xcertplay.transport.Iap2WirelessControlClient$run$9, reason: invalid class name */
    /* JADX INFO: compiled from: Iap2WirelessControlClient.kt */
    @kotlin.Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    static final /* synthetic */ class AnonymousClass9 extends kotlin.jvm.internal.FunctionReferenceImpl implements kotlin.jvm.functions.Function1<com.shilapi.xcertplay.iap2.wire.Iap2Frame, kotlin.Unit> {
        final /* synthetic */ com.shilapi.xcertplay.transport.WirelessControlDeadline $deadline;
        final /* synthetic */ kotlin.jvm.functions.Function0<java.lang.Boolean> $keepAliveAfterDeadline;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass9(com.shilapi.xcertplay.transport.WirelessControlDeadline wirelessControlDeadline, kotlin.jvm.functions.Function0<java.lang.Boolean> function0) {
            super(1, kotlin.jvm.internal.Intrinsics.Kotlin.class, "sendControl", "run$sendControl(Lcom/shilapi/xcertplay/transport/Iap2WirelessControlClient;Lcom/shilapi/xcertplay/transport/WirelessControlDeadline;Lkotlin/jvm/functions/Function0;Lcom/shilapi/xcertplay/iap2/wire/Iap2Frame;)V", 0);
            this.$deadline = wirelessControlDeadline;
            this.$keepAliveAfterDeadline = function0;
        }

        public /* bridge */ /* synthetic */ java.lang.Object invoke(java.lang.Object obj) {
            invoke((com.shilapi.xcertplay.iap2.wire.Iap2Frame) obj);
            return kotlin.Unit.INSTANCE;
        }

        public final void invoke(com.shilapi.xcertplay.iap2.wire.Iap2Frame iap2Frame) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(iap2Frame, "p0");
            com.shilapi.xcertplay.transport.Iap2WirelessControlClient.run$sendControl(com.shilapi.xcertplay.transport.Iap2WirelessControlClient.this, this.$deadline, this.$keepAliveAfterDeadline, iap2Frame);
        }
    }

    /* JADX INFO: renamed from: com.shilapi.xcertplay.transport.Iap2WirelessControlClient$run$10, reason: invalid class name */
    /* JADX INFO: compiled from: Iap2WirelessControlClient.kt */
    @kotlin.Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    static final /* synthetic */ class AnonymousClass10 extends kotlin.jvm.internal.FunctionReferenceImpl implements kotlin.jvm.functions.Function1<com.shilapi.xcertplay.iap2.wire.Iap2Frame, kotlin.Unit> {
        final /* synthetic */ com.shilapi.xcertplay.transport.WirelessControlDeadline $deadline;
        final /* synthetic */ kotlin.jvm.functions.Function0<java.lang.Boolean> $keepAliveAfterDeadline;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass10(com.shilapi.xcertplay.transport.WirelessControlDeadline wirelessControlDeadline, kotlin.jvm.functions.Function0<java.lang.Boolean> function0) {
            super(1, kotlin.jvm.internal.Intrinsics.Kotlin.class, "sendControl", "run$sendControl(Lcom/shilapi/xcertplay/transport/Iap2WirelessControlClient;Lcom/shilapi/xcertplay/transport/WirelessControlDeadline;Lkotlin/jvm/functions/Function0;Lcom/shilapi/xcertplay/iap2/wire/Iap2Frame;)V", 0);
            this.$deadline = wirelessControlDeadline;
            this.$keepAliveAfterDeadline = function0;
        }

        public /* bridge */ /* synthetic */ java.lang.Object invoke(java.lang.Object obj) {
            invoke((com.shilapi.xcertplay.iap2.wire.Iap2Frame) obj);
            return kotlin.Unit.INSTANCE;
        }

        public final void invoke(com.shilapi.xcertplay.iap2.wire.Iap2Frame iap2Frame) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(iap2Frame, "p0");
            com.shilapi.xcertplay.transport.Iap2WirelessControlClient.run$sendControl(com.shilapi.xcertplay.transport.Iap2WirelessControlClient.this, this.$deadline, this.$keepAliveAfterDeadline, iap2Frame);
        }
    }

    /* JADX INFO: renamed from: com.shilapi.xcertplay.transport.Iap2WirelessControlClient$run$11, reason: invalid class name */
    /* JADX INFO: compiled from: Iap2WirelessControlClient.kt */
    @kotlin.Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    static final /* synthetic */ class AnonymousClass11 extends kotlin.jvm.internal.FunctionReferenceImpl implements kotlin.jvm.functions.Function1<com.shilapi.xcertplay.iap2.wire.Iap2Frame, kotlin.Unit> {
        final /* synthetic */ com.shilapi.xcertplay.transport.WirelessControlDeadline $deadline;
        final /* synthetic */ kotlin.jvm.functions.Function0<java.lang.Boolean> $keepAliveAfterDeadline;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass11(com.shilapi.xcertplay.transport.WirelessControlDeadline wirelessControlDeadline, kotlin.jvm.functions.Function0<java.lang.Boolean> function0) {
            super(1, kotlin.jvm.internal.Intrinsics.Kotlin.class, "sendControl", "run$sendControl(Lcom/shilapi/xcertplay/transport/Iap2WirelessControlClient;Lcom/shilapi/xcertplay/transport/WirelessControlDeadline;Lkotlin/jvm/functions/Function0;Lcom/shilapi/xcertplay/iap2/wire/Iap2Frame;)V", 0);
            this.$deadline = wirelessControlDeadline;
            this.$keepAliveAfterDeadline = function0;
        }

        public /* bridge */ /* synthetic */ java.lang.Object invoke(java.lang.Object obj) {
            invoke((com.shilapi.xcertplay.iap2.wire.Iap2Frame) obj);
            return kotlin.Unit.INSTANCE;
        }

        public final void invoke(com.shilapi.xcertplay.iap2.wire.Iap2Frame iap2Frame) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(iap2Frame, "p0");
            com.shilapi.xcertplay.transport.Iap2WirelessControlClient.run$sendControl(com.shilapi.xcertplay.transport.Iap2WirelessControlClient.this, this.$deadline, this.$keepAliveAfterDeadline, iap2Frame);
        }
    }

    /* JADX INFO: renamed from: com.shilapi.xcertplay.transport.Iap2WirelessControlClient$run$12, reason: invalid class name */
    /* JADX INFO: compiled from: Iap2WirelessControlClient.kt */
    @kotlin.Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    static final /* synthetic */ class AnonymousClass12 extends kotlin.jvm.internal.FunctionReferenceImpl implements kotlin.jvm.functions.Function1<com.shilapi.xcertplay.iap2.wire.Iap2Frame, kotlin.Unit> {
        final /* synthetic */ com.shilapi.xcertplay.transport.WirelessControlDeadline $deadline;
        final /* synthetic */ kotlin.jvm.functions.Function0<java.lang.Boolean> $keepAliveAfterDeadline;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass12(com.shilapi.xcertplay.transport.WirelessControlDeadline wirelessControlDeadline, kotlin.jvm.functions.Function0<java.lang.Boolean> function0) {
            super(1, kotlin.jvm.internal.Intrinsics.Kotlin.class, "sendControl", "run$sendControl(Lcom/shilapi/xcertplay/transport/Iap2WirelessControlClient;Lcom/shilapi/xcertplay/transport/WirelessControlDeadline;Lkotlin/jvm/functions/Function0;Lcom/shilapi/xcertplay/iap2/wire/Iap2Frame;)V", 0);
            this.$deadline = wirelessControlDeadline;
            this.$keepAliveAfterDeadline = function0;
        }

        public /* bridge */ /* synthetic */ java.lang.Object invoke(java.lang.Object obj) {
            invoke((com.shilapi.xcertplay.iap2.wire.Iap2Frame) obj);
            return kotlin.Unit.INSTANCE;
        }

        public final void invoke(com.shilapi.xcertplay.iap2.wire.Iap2Frame iap2Frame) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(iap2Frame, "p0");
            com.shilapi.xcertplay.transport.Iap2WirelessControlClient.run$sendControl(com.shilapi.xcertplay.transport.Iap2WirelessControlClient.this, this.$deadline, this.$keepAliveAfterDeadline, iap2Frame);
        }
    }

    /* JADX INFO: renamed from: com.shilapi.xcertplay.transport.Iap2WirelessControlClient$run$13, reason: invalid class name */
    /* JADX INFO: compiled from: Iap2WirelessControlClient.kt */
    @kotlin.Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    static final /* synthetic */ class AnonymousClass13 extends kotlin.jvm.internal.FunctionReferenceImpl implements kotlin.jvm.functions.Function1<com.shilapi.xcertplay.iap2.wire.Iap2Frame, kotlin.Unit> {
        final /* synthetic */ com.shilapi.xcertplay.transport.WirelessControlDeadline $deadline;
        final /* synthetic */ kotlin.jvm.functions.Function0<java.lang.Boolean> $keepAliveAfterDeadline;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass13(com.shilapi.xcertplay.transport.WirelessControlDeadline wirelessControlDeadline, kotlin.jvm.functions.Function0<java.lang.Boolean> function0) {
            super(1, kotlin.jvm.internal.Intrinsics.Kotlin.class, "sendControl", "run$sendControl(Lcom/shilapi/xcertplay/transport/Iap2WirelessControlClient;Lcom/shilapi/xcertplay/transport/WirelessControlDeadline;Lkotlin/jvm/functions/Function0;Lcom/shilapi/xcertplay/iap2/wire/Iap2Frame;)V", 0);
            this.$deadline = wirelessControlDeadline;
            this.$keepAliveAfterDeadline = function0;
        }

        public /* bridge */ /* synthetic */ java.lang.Object invoke(java.lang.Object obj) {
            invoke((com.shilapi.xcertplay.iap2.wire.Iap2Frame) obj);
            return kotlin.Unit.INSTANCE;
        }

        public final void invoke(com.shilapi.xcertplay.iap2.wire.Iap2Frame iap2Frame) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(iap2Frame, "p0");
            com.shilapi.xcertplay.transport.Iap2WirelessControlClient.run$sendControl(com.shilapi.xcertplay.transport.Iap2WirelessControlClient.this, this.$deadline, this.$keepAliveAfterDeadline, iap2Frame);
        }
    }

    /* JADX INFO: compiled from: Iap2WirelessControlClient.kt */
    @kotlin.Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0014H\u0000¢\u0006\u0002\b\u0015J\u000e\u0010\u0016\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u0018J\u000e\u0010\u0019\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u0018J\u0018\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001d\u001a\u00020\u001bH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\fX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\fX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u001e"}, d2 = {"Lcom/shilapi/xcertplay/transport/Iap2WirelessControlClient$Companion;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", "REQUEST_ACCESSORY_WIFI_CONFIGURATION", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "ACCESSORY_WIFI_CONFIGURATION", "CARPLAY_AVAILABILITY", "CARPLAY_START_SESSION", "WIRELESS_CARPLAY_UPDATE", "DEVICE_TRANSPORT_IDENTIFIER_NOTIFICATION", "NO_TIMEOUT_MILLIS", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "DEFAULT_TIMEOUT_MILLIS", "MAX_TIMEOUT_MILLIS", "MAX_PRE_TRANSPORT_WIFI_CONFIGURATION_SENDS", "MAX_POST_TRANSPORT_WIFI_CONFIGURATION_SENDS", "carPlayAvailabilityDiagnostic", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "frame", "Lcom/shilapi/xcertplay/iap2/wire/Iap2Frame;", "carPlayAvailabilityDiagnostic$shared", "accessoryWiFiConfiguration", "endpoint", "Lcom/shilapi/xcertplay/transport/Iap2WirelessCarPlayEndpoint;", "carPlayStartSession", "later", "Lcom/shilapi/xcertplay/transport/Iap2WirelessControlStage;", "current", "next", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final java.lang.String carPlayAvailabilityDiagnostic$shared(com.shilapi.xcertplay.iap2.wire.Iap2Frame frame) {
            java.lang.Object available;
            java.lang.Object available2;
            java.lang.Boolean available3;
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(frame, "frame");
            try {
                com.shilapi.xcertplay.iap2.message.Iap2CarPlayAvailability iap2CarPlayAvailabilityAvailability = com.shilapi.xcertplay.iap2.message.Iap2CarPlayMessages.INSTANCE.availability(frame);
                com.shilapi.xcertplay.iap2.message.Iap2AvailabilityState iap2AvailabilityStateFpFetchCable = iap2CarPlayAvailabilityAvailability.fpFetchCable();
                java.lang.Object obj = "unknown";
                if (iap2AvailabilityStateFpFetchCable == null || (available = iap2AvailabilityStateFpFetchCable.getAvailable()) == null) {
                    available = "unknown";
                }
                com.shilapi.xcertplay.iap2.message.Iap2AvailabilityState iap2AvailabilityStateFpFetchRadio = iap2CarPlayAvailabilityAvailability.fpFetchRadio();
                if (iap2AvailabilityStateFpFetchRadio == null || (available2 = iap2AvailabilityStateFpFetchRadio.getAvailable()) == null) {
                    available2 = "unknown";
                }
                com.shilapi.xcertplay.iap2.message.Iap2AvailabilityState iap2AvailabilityStateFpFetchPaletteAssets = iap2CarPlayAvailabilityAvailability.fpFetchPaletteAssets();
                if (iap2AvailabilityStateFpFetchPaletteAssets != null && (available3 = iap2AvailabilityStateFpFetchPaletteAssets.getAvailable()) != null) {
                    obj = available3;
                }
                return "iap2 availability wired=" + available + " wireless=" + available2 + " themeAssets=" + obj;
            } catch (java.lang.Exception e) {
                return "iap2 availability decode=failed failureClass=" + e.getClass().getSimpleName();
            }
        }

        public final com.shilapi.xcertplay.iap2.wire.Iap2Frame fpAccessoryWiFiSpec(com.shilapi.xcertplay.transport.Iap2WirelessCarPlayEndpoint iap2WirelessCarPlayEndpoint) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(iap2WirelessCarPlayEndpoint, "endpoint");
            return com.shilapi.xcertplay.iap2.message.Iap2WirelessMessages.INSTANCE.fpAccessoryWiFiSpec(iap2WirelessCarPlayEndpoint.getSsid(), iap2WirelessCarPlayEndpoint.getPassphrase(), iap2WirelessCarPlayEndpoint.getChannel(), iap2WirelessCarPlayEndpoint.getSecurity().getWireValue(), iap2WirelessCarPlayEndpoint.getAccessPointBssid());
        }

        public final com.shilapi.xcertplay.iap2.wire.Iap2Frame fpAutoStreamLaunchSess(com.shilapi.xcertplay.transport.Iap2WirelessCarPlayEndpoint iap2WirelessCarPlayEndpoint) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(iap2WirelessCarPlayEndpoint, "endpoint");
            com.shilapi.xcertplay.iap2.message.Iap2CarPlayMessages iap2CarPlayMessages = com.shilapi.xcertplay.iap2.message.Iap2CarPlayMessages.INSTANCE;
            com.shilapi.xcertplay.iap2.message.Iap2WirelessSessionParameters iap2WirelessSessionParameters = new com.shilapi.xcertplay.iap2.message.Iap2WirelessSessionParameters(iap2WirelessCarPlayEndpoint.getSsid(), iap2WirelessCarPlayEndpoint.getPassphrase(), iap2WirelessCarPlayEndpoint.getChannel(), iap2WirelessCarPlayEndpoint.fpFetchIpAddresses(), iap2WirelessCarPlayEndpoint.getSecurity().getWireValue());
            return iap2CarPlayMessages.startSession(iap2WirelessCarPlayEndpoint.getAirPlayPort(), iap2WirelessCarPlayEndpoint.getPublicKey(), iap2WirelessCarPlayEndpoint.getSourceVersion(), (920 & 8) != 0 ? kotlin.collections.CollectionsKt.emptyList() : null, (920 & 16) != 0 ? null : null, (920 & 32) != 0 ? null : iap2WirelessSessionParameters, (920 & 64) != 0 ? null : iap2WirelessCarPlayEndpoint.getDeviceIdentifier(), (920 & 128) != 0 ? null : null, (920 & com.shilapi.xcertplay.transport.Ntb16Codec.MAX_ENTRIES_PER_BLOCK) != 0 ? null : null, (920 & com.shilapi.xcertplay.IphoneCornerMask.MAX_SIDE) != 0 ? null : null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final com.shilapi.xcertplay.transport.Iap2WirelessControlStage fpOpLater(com.shilapi.xcertplay.transport.Iap2WirelessControlStage iap2WirelessControlStage, com.shilapi.xcertplay.transport.Iap2WirelessControlStage iap2WirelessControlStage2) {
            return iap2WirelessControlStage.ordinal() >= iap2WirelessControlStage2.ordinal() ? iap2WirelessControlStage : iap2WirelessControlStage2;
        }
    }
}
