package com.shilapi.xcertplay.transport;

/* JADX INFO: compiled from: Iap2WiredControlClient.kt */
@kotlin.Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 $2\u00020\u0001:\u0002#$B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J|\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\u00112\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00132\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00152\u0014\b\u0002\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u00190\u00172\u0014\b\u0002\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\u00190\u00172\u000e\b\u0002\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001dJ\u0018\u0010\u001f\u001a\u00020\u00192\u0006\u0010 \u001a\u00020\u00182\u0006\u0010!\u001a\u00020\"H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006%"}, d2 = {"Lcom/shilapi/xcertplay/transport/Iap2WiredControlClient;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "session", "Lcom/shilapi/xcertplay/iap2/session/Iap2Session;", "mfi", "Lcom/shilapi/xcertplay/mfi/Iap2MfiAuthenticationClient;", "<init>", "(Lcom/shilapi/xcertplay/iap2/session/Iap2Session;Lcom/shilapi/xcertplay/mfi/Iap2MfiAuthenticationClient;)V", "run", "Lcom/shilapi/xcertplay/transport/Iap2WiredControlResult;", "identification", "Lcom/shilapi/xcertplay/transport/Iap2IdentificationConfig;", "endpoint", "Lcom/shilapi/xcertplay/transport/Iap2WiredCarPlayEndpoint;", "availableCurrentMilliAmps", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "timeoutMillis", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "locationProvider", "Lcom/shilapi/xcertplay/transport/Iap2LocationProvider;", "vehicleStatusProvider", "Lcom/shilapi/xcertplay/transport/VehicleStatusProvider;", "onIncoming", "Lkotlin/Function1;", "Lcom/shilapi/xcertplay/iap2/wire/Iap2Frame;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "onProgress", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "startSessionAgain", "Lkotlin/Function0;", "Lcom/shilapi/xcertplay/transport/Iap2WiredControlClient$StartAgain;", "send", "frame", "deadlineNanos", "Lcom/shilapi/xcertplay/transport/Iap2ControlDeadline;", "StartAgain", "Companion", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class Iap2WiredControlClient {
    private static final int CARPLAY_AVAILABILITY = 17152;
    private static final int CARPLAY_START_SESSION = 17153;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final com.shilapi.xcertplay.transport.Iap2WiredControlClient.Companion INSTANCE = new com.shilapi.xcertplay.transport.Iap2WiredControlClient.Companion(null);
    private static final long DEFAULT_TIMEOUT_MILLIS = 60000;
    private static final long MAX_RECV_TIMEOUT_MILLIS = 300000;
    private static final int MAX_START_AGAIN_RETRIES = 5;
    private static final long MAX_TIMEOUT_MILLIS = 86400000;
    private static final long NANOS_PER_MILLISECOND = 1000000;
    public static final long NO_TIMEOUT_MILLIS = Long.MAX_VALUE;
    private static final long START_AGAIN_POLL_MILLIS = 100;
    public static final java.lang.String START_SESSION_AGAIN_PROGRESS = "iap2 tx=0x4301 carplay-start-session again: no AirPlay connection since the USB network opened";
    private final com.shilapi.xcertplay.mfi.Iap2MfiAuthenticationClient mfi;
    private final com.shilapi.xcertplay.iap2.session.Iap2Session session;

    /* JADX INFO: compiled from: Iap2WiredControlClient.kt */
    @kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/shilapi/xcertplay/transport/Iap2WiredControlClient$StartAgain;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "(Ljava/lang/String;I)V", "WAIT", "SEND", "DONE", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum StartAgain {
        WAIT,
        SEND,
        DONE;

        private static final /* synthetic */ kotlin.enums.EnumEntries $ENTRIES = kotlin.enums.EnumEntriesKt.enumEntries(values());

        public static kotlin.enums.EnumEntries<com.shilapi.xcertplay.transport.Iap2WiredControlClient.StartAgain> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: compiled from: Iap2WiredControlClient.kt */
    @kotlin.Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[com.shilapi.xcertplay.transport.Iap2WiredControlClient.StartAgain.values().length];
            try {
                iArr[com.shilapi.xcertplay.transport.Iap2WiredControlClient.StartAgain.WAIT.ordinal()] = 1;
            } catch (java.lang.NoSuchFieldError unused) {
            }
            try {
                iArr[com.shilapi.xcertplay.transport.Iap2WiredControlClient.StartAgain.DONE.ordinal()] = 2;
            } catch (java.lang.NoSuchFieldError unused2) {
            }
            try {
                iArr[com.shilapi.xcertplay.transport.Iap2WiredControlClient.StartAgain.SEND.ordinal()] = 3;
            } catch (java.lang.NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public Iap2WiredControlClient(com.shilapi.xcertplay.iap2.session.Iap2Session iap2Session, com.shilapi.xcertplay.mfi.Iap2MfiAuthenticationClient iap2MfiAuthenticationClient) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(iap2Session, "session");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(iap2MfiAuthenticationClient, "mfi");
        this.session = iap2Session;
        this.mfi = iap2MfiAuthenticationClient;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.Unit run$lambda$0(com.shilapi.xcertplay.iap2.wire.Iap2Frame iap2Frame) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(iap2Frame, com.shilapi.xcertplay.AppLocale.ITALIAN);
        return kotlin.Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.Unit run$lambda$1(java.lang.String str) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, com.shilapi.xcertplay.AppLocale.ITALIAN);
        return kotlin.Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:54:0x0184 A[Catch: all -> 0x0228, TryCatch #0 {all -> 0x0228, blocks: (B:23:0x00f0, B:25:0x00fe, B:29:0x010b, B:33:0x0127, B:35:0x012b, B:41:0x0144, B:45:0x0150, B:52:0x0178, B:54:0x0184, B:56:0x0193, B:58:0x019b, B:60:0x01a3, B:64:0x01b0, B:66:0x01b8, B:70:0x01c5, B:71:0x01c9, B:72:0x01cc, B:77:0x0210, B:79:0x0216, B:80:0x0219, B:73:0x01d3, B:74:0x01dc, B:76:0x01ef, B:44:0x014b, B:46:0x0164, B:47:0x0169, B:49:0x016e), top: B:88:0x00f0 }] */
    /* JADX WARN: Code duplicated, block: B:55:0x018f  */
    /* JADX WARN: Code duplicated, block: B:62:0x01ac  */
    /* JADX WARN: Code duplicated, block: B:64:0x01b0 A[Catch: all -> 0x0228, TRY_ENTER, TryCatch #0 {all -> 0x0228, blocks: (B:23:0x00f0, B:25:0x00fe, B:29:0x010b, B:33:0x0127, B:35:0x012b, B:41:0x0144, B:45:0x0150, B:52:0x0178, B:54:0x0184, B:56:0x0193, B:58:0x019b, B:60:0x01a3, B:64:0x01b0, B:66:0x01b8, B:70:0x01c5, B:71:0x01c9, B:72:0x01cc, B:77:0x0210, B:79:0x0216, B:80:0x0219, B:73:0x01d3, B:74:0x01dc, B:76:0x01ef, B:44:0x014b, B:46:0x0164, B:47:0x0169, B:49:0x016e), top: B:88:0x00f0 }] */
    /* JADX WARN: Code duplicated, block: B:68:0x01c1  */
    /* JADX WARN: Code duplicated, block: B:70:0x01c5 A[Catch: all -> 0x0228, TRY_ENTER, TryCatch #0 {all -> 0x0228, blocks: (B:23:0x00f0, B:25:0x00fe, B:29:0x010b, B:33:0x0127, B:35:0x012b, B:41:0x0144, B:45:0x0150, B:52:0x0178, B:54:0x0184, B:56:0x0193, B:58:0x019b, B:60:0x01a3, B:64:0x01b0, B:66:0x01b8, B:70:0x01c5, B:71:0x01c9, B:72:0x01cc, B:77:0x0210, B:79:0x0216, B:80:0x0219, B:73:0x01d3, B:74:0x01dc, B:76:0x01ef, B:44:0x014b, B:46:0x0164, B:47:0x0169, B:49:0x016e), top: B:88:0x00f0 }] */
    /* JADX WARN: Code duplicated, block: B:79:0x0216 A[Catch: all -> 0x0228, TryCatch #0 {all -> 0x0228, blocks: (B:23:0x00f0, B:25:0x00fe, B:29:0x010b, B:33:0x0127, B:35:0x012b, B:41:0x0144, B:45:0x0150, B:52:0x0178, B:54:0x0184, B:56:0x0193, B:58:0x019b, B:60:0x01a3, B:64:0x01b0, B:66:0x01b8, B:70:0x01c5, B:71:0x01c9, B:72:0x01cc, B:77:0x0210, B:79:0x0216, B:80:0x0219, B:73:0x01d3, B:74:0x01dc, B:76:0x01ef, B:44:0x014b, B:46:0x0164, B:47:0x0169, B:49:0x016e), top: B:88:0x00f0 }] */
    /* JADX WARN: Code duplicated, block: B:90:0x01b8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:91:0x01cc A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:94:0x01a3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:95:0x01d3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:96:0x01dc A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:97:0x01ef A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:98:0x019b A[SYNTHETIC] */
    public final com.shilapi.xcertplay.transport.Iap2WiredControlResult run(com.shilapi.xcertplay.transport.Iap2IdentificationConfig identification, com.shilapi.xcertplay.transport.Iap2WiredCarPlayEndpoint endpoint, int availableCurrentMilliAmps, long timeoutMillis, com.shilapi.xcertplay.transport.Iap2LocationProvider locationProvider, com.shilapi.xcertplay.transport.VehicleStatusProvider vehicleStatusProvider, kotlin.jvm.functions.Function1<? super com.shilapi.xcertplay.iap2.wire.Iap2Frame, kotlin.Unit> onIncoming, kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> onProgress, kotlin.jvm.functions.Function0<? extends com.shilapi.xcertplay.transport.Iap2WiredControlClient.StartAgain> startSessionAgain) throws com.shilapi.xcertplay.transport.Iap2IdentificationException, com.shilapi.xcertplay.transport.IphoneUsbException {
        boolean z;
        long jFpSampleDeadline;
        com.shilapi.xcertplay.iap2.wire.Iap2Frame iap2FrameRecv;
        java.lang.String strLine;
        boolean z2;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(identification, "identification");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(endpoint, "endpoint");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(onIncoming, "onIncoming");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(onProgress, "onProgress");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(startSessionAgain, "startSessionAgain");
        if (availableCurrentMilliAmps < 0 || availableCurrentMilliAmps >= 65536) {
            throw new java.lang.IllegalArgumentException("availableCurrentMilliAmps must be in 0..65535".toString());
        }
        if (timeoutMillis != Long.MAX_VALUE && (1 > timeoutMillis || timeoutMillis >= 86400001)) {
            throw new java.lang.IllegalArgumentException("timeoutMillis must be in 1..86400000 or NO_TIMEOUT_MILLIS".toString());
        }
        final com.shilapi.xcertplay.transport.Iap2ControlDeadline iap2ControlDeadline = new com.shilapi.xcertplay.transport.Iap2ControlDeadline(timeoutMillis, null, 2, null);
        com.shilapi.xcertplay.transport.Iap2IdentificationConfig iap2IdentificationConfigFpWithCarStateFrom = com.shilapi.xcertplay.transport.Iap2VehicleStatusKt.fpWithCarStateFrom(identification, vehicleStatusProvider);
        if (iap2IdentificationConfigFpWithCarStateFrom.fpFetchCarStateEnabled() != identification.fpFetchCarStateEnabled()) {
            onProgress.invoke("iap2 no battery reading: not declaring an electric vehicle");
        }
        com.shilapi.xcertplay.transport.Iap2IdentificationClient iap2IdentificationClient = new com.shilapi.xcertplay.transport.Iap2IdentificationClient(this.session);
        com.shilapi.xcertplay.transport.Iap2WiredControlClient.Companion companion = INSTANCE;
        iap2IdentificationClient.fpOpIdentify(iap2IdentificationConfigFpWithCarStateFrom, companion.fpOpRequireRemaining(iap2ControlDeadline), onProgress);
        onProgress.invoke("iap2 identification accepted");
        com.shilapi.xcertplay.transport.Iap2WiredControlStage iap2WiredControlStage = com.shilapi.xcertplay.transport.Iap2WiredControlStage.IDENTIFIED;
        this.mfi.run(this.session, companion.fpOpRequireRemaining(iap2ControlDeadline), onProgress);
        com.shilapi.xcertplay.transport.Iap2WiredControlStage iap2WiredControlStage2 = com.shilapi.xcertplay.transport.Iap2WiredControlStage.AUTHENTICATED;
        onProgress.invoke("iap2 authentication accepted");
        iap2ControlDeadline.fpOpAuthenticated();
        send(companion.fpPowerOriginPatch(availableCurrentMilliAmps), iap2ControlDeadline);
        java.util.Iterator<com.shilapi.xcertplay.iap2.wire.Iap2Frame> it = companion.fpOpSubscriptions().iterator();
        while (it.hasNext()) {
            send(it.next(), iap2ControlDeadline);
        }
        com.shilapi.xcertplay.transport.Iap2WiredControlStage iap2WiredControlStage3 = com.shilapi.xcertplay.transport.Iap2WiredControlStage.SUBSCRIBED;
        onProgress.invoke("iap2 power/subscriptions sent availableCurrentMa=" + availableCurrentMilliAmps);
        int i = 0;
        com.shilapi.xcertplay.transport.Iap2RxLog iap2RxLog = new com.shilapi.xcertplay.transport.Iap2RxLog(0, 0, 3, null);
        com.shilapi.xcertplay.transport.Iap2LocationReporter iap2LocationReporter = new com.shilapi.xcertplay.transport.Iap2LocationReporter(locationProvider, onProgress, null, 4, null);
        com.shilapi.xcertplay.transport.Iap2VehicleStatusReporter iap2VehicleStatusReporter = new com.shilapi.xcertplay.transport.Iap2VehicleStatusReporter(vehicleStatusProvider, onProgress, null, 4, null);
        int i2 = 0;
        boolean z3 = false;
        int i3 = 0;
        while (true) {
            try {
                com.shilapi.xcertplay.transport.Iap2WiredControlClient.Companion companion2 = INSTANCE;
                com.shilapi.xcertplay.transport.Iap2RxLog iap2RxLog2 = iap2RxLog;
                long jFpRemainingMs = companion2.fpRemainingMs(iap2ControlDeadline);
                if (jFpRemainingMs == 0) {
                    com.shilapi.xcertplay.transport.Iap2WiredControlResult iap2WiredControlResult = new com.shilapi.xcertplay.transport.Iap2WiredControlResult(com.shilapi.xcertplay.transport.Iap2WiredControlTerminal.TIMED_OUT, iap2WiredControlStage3, i, i2);
                    if (locationProvider != null) {
                        locationProvider.stop();
                    }
                    return iap2WiredControlResult;
                }
                iap2LocationReporter.tick(new kotlin.jvm.functions.Function1() { // from class: com.shilapi.xcertplay.transport.Iap2WiredControlClient$$ExternalSyntheticLambda3
                    public final java.lang.Object invoke(java.lang.Object obj) {
                        return com.shilapi.xcertplay.transport.Iap2WiredControlClient.run$lambda$5(this.f$0, iap2ControlDeadline, (com.shilapi.xcertplay.iap2.wire.Iap2Frame) obj);
                    }
                });
                iap2VehicleStatusReporter.tick(new kotlin.jvm.functions.Function1() { // from class: com.shilapi.xcertplay.transport.Iap2WiredControlClient$$ExternalSyntheticLambda4
                    public final java.lang.Object invoke(java.lang.Object obj) {
                        return com.shilapi.xcertplay.transport.Iap2WiredControlClient.run$lambda$6(this.f$0, iap2ControlDeadline, (com.shilapi.xcertplay.iap2.wire.Iap2Frame) obj);
                    }
                });
                kotlin.jvm.internal.Ref.BooleanRef booleanRef = new kotlin.jvm.internal.Ref.BooleanRef();
                int i4 = i2;
                if (z3 || i3 >= 5 || iap2WiredControlStage3 != com.shilapi.xcertplay.transport.Iap2WiredControlStage.CARPLAY_START_SENT) {
                    z = z3;
                } else {
                    int i5 = com.shilapi.xcertplay.transport.Iap2WiredControlClient.WhenMappings.$EnumSwitchMapping$0[((com.shilapi.xcertplay.transport.Iap2WiredControlClient.StartAgain) startSessionAgain.invoke()).ordinal()];
                    z = z3;
                    if (i5 == 1) {
                        booleanRef.element = true;
                    } else if (i5 == 2) {
                        i2 = i4;
                        z3 = true;
                    } else {
                        if (i5 != 3) {
                            throw new kotlin.NoWhenBranchMatchedException();
                        }
                        i3++;
                        if (i3 >= 5) {
                            z2 = true;
                        } else {
                            booleanRef.element = true;
                            z2 = z;
                        }
                        send(companion2.fpAutoStreamLaunchSess(endpoint), iap2ControlDeadline);
                        boolean z4 = z2;
                        onProgress.invoke(START_SESSION_AGAIN_PROGRESS);
                        i2 = i4 + 1;
                        z3 = z4;
                    }
                    jFpSampleDeadline = iap2VehicleStatusReporter.fpSampleDeadline(iap2LocationReporter.fpSampleDeadline(jFpRemainingMs));
                    if (booleanRef.element) {
                        jFpSampleDeadline = java.lang.Math.min(jFpSampleDeadline, 100L);
                    }
                    iap2FrameRecv = this.session.recv(jFpSampleDeadline);
                    if (iap2FrameRecv == null) {
                        switch (iap2FrameRecv.getMessageId()) {
                            case CARPLAY_AVAILABILITY /* 17152 */:
                                onProgress.invoke("iap2 rx=0x4300 carplay-availability");
                                onProgress.invoke(companion2.fpAutoStreamAvailabilityBrief(iap2FrameRecv.getPayload()));
                                send(companion2.fpAutoStreamLaunchSess(endpoint), iap2ControlDeadline);
                                iap2WiredControlStage3 = com.shilapi.xcertplay.transport.Iap2WiredControlStage.CARPLAY_START_SENT;
                                i2++;
                                onProgress.invoke("iap2 tx=0x4301 carplay-start-session");
                                break;
                            case com.shilapi.xcertplay.transport.Iap2VehicleStatus.START_VEHICLE_STATUS_UPDATES /* 41216 */:
                            case com.shilapi.xcertplay.transport.Iap2VehicleStatus.STOP_VEHICLE_STATUS_UPDATES /* 41218 */:
                                iap2VehicleStatusReporter.handle(iap2FrameRecv, new kotlin.jvm.functions.Function1() { // from class: com.shilapi.xcertplay.transport.Iap2WiredControlClient$$ExternalSyntheticLambda6
                                    public final java.lang.Object invoke(java.lang.Object obj) {
                                        return com.shilapi.xcertplay.transport.Iap2WiredControlClient.run$lambda$9(this.f$0, iap2ControlDeadline, (com.shilapi.xcertplay.iap2.wire.Iap2Frame) obj);
                                    }
                                });
                                break;
                            case com.shilapi.xcertplay.transport.Iap2LocationMessages.START_LOCATION_INFORMATION /* 65530 */:
                            case com.shilapi.xcertplay.transport.Iap2LocationMessages.STOP_LOCATION_INFORMATION /* 65532 */:
                                iap2LocationReporter.handle(iap2FrameRecv, new kotlin.jvm.functions.Function1() { // from class: com.shilapi.xcertplay.transport.Iap2WiredControlClient$$ExternalSyntheticLambda5
                                    public final java.lang.Object invoke(java.lang.Object obj) {
                                        return com.shilapi.xcertplay.transport.Iap2WiredControlClient.run$lambda$8(this.f$0, iap2ControlDeadline, (com.shilapi.xcertplay.iap2.wire.Iap2Frame) obj);
                                    }
                                });
                                break;
                            default:
                                strLine = iap2RxLog2.line(iap2FrameRecv.getMessageId());
                                if (strLine != null) {
                                    onProgress.invoke(strLine);
                                }
                                onIncoming.invoke(iap2FrameRecv);
                                i++;
                                iap2RxLog = iap2RxLog2;
                                continue;
                                continue;
                        }
                    } else {
                        if (this.session.isClosed()) {
                            com.shilapi.xcertplay.transport.Iap2WiredControlResult iap2WiredControlResult2 = new com.shilapi.xcertplay.transport.Iap2WiredControlResult(com.shilapi.xcertplay.transport.Iap2WiredControlTerminal.CHANNEL_CLOSED, iap2WiredControlStage3, i, i2);
                            if (locationProvider != null) {
                                locationProvider.stop();
                            }
                            return iap2WiredControlResult2;
                        }
                        if (companion2.fpRemainingMs(iap2ControlDeadline) == 0) {
                            com.shilapi.xcertplay.transport.Iap2WiredControlResult iap2WiredControlResult3 = new com.shilapi.xcertplay.transport.Iap2WiredControlResult(com.shilapi.xcertplay.transport.Iap2WiredControlTerminal.TIMED_OUT, iap2WiredControlStage3, i, i2);
                            if (locationProvider != null) {
                                locationProvider.stop();
                            }
                            return iap2WiredControlResult3;
                        }
                    }
                    iap2RxLog = iap2RxLog2;
                }
                z3 = z;
                i2 = i4;
                jFpSampleDeadline = iap2VehicleStatusReporter.fpSampleDeadline(iap2LocationReporter.fpSampleDeadline(jFpRemainingMs));
                if (booleanRef.element) {
                    jFpSampleDeadline = java.lang.Math.min(jFpSampleDeadline, 100L);
                }
                iap2FrameRecv = this.session.recv(jFpSampleDeadline);
                if (iap2FrameRecv == null) {
                    switch (iap2FrameRecv.getMessageId()) {
                        case CARPLAY_AVAILABILITY /* 17152 */:
                            onProgress.invoke("iap2 rx=0x4300 carplay-availability");
                            onProgress.invoke(companion2.fpAutoStreamAvailabilityBrief(iap2FrameRecv.getPayload()));
                            send(companion2.fpAutoStreamLaunchSess(endpoint), iap2ControlDeadline);
                            iap2WiredControlStage3 = com.shilapi.xcertplay.transport.Iap2WiredControlStage.CARPLAY_START_SENT;
                            i2++;
                            onProgress.invoke("iap2 tx=0x4301 carplay-start-session");
                            break;
                        case com.shilapi.xcertplay.transport.Iap2VehicleStatus.START_VEHICLE_STATUS_UPDATES /* 41216 */:
                        case com.shilapi.xcertplay.transport.Iap2VehicleStatus.STOP_VEHICLE_STATUS_UPDATES /* 41218 */:
                            iap2VehicleStatusReporter.handle(iap2FrameRecv, new kotlin.jvm.functions.Function1() { // from class: com.shilapi.xcertplay.transport.Iap2WiredControlClient$$ExternalSyntheticLambda6
                                public final java.lang.Object invoke(java.lang.Object obj) {
                                    return com.shilapi.xcertplay.transport.Iap2WiredControlClient.run$lambda$9(this.f$0, iap2ControlDeadline, (com.shilapi.xcertplay.iap2.wire.Iap2Frame) obj);
                                }
                            });
                            break;
                        case com.shilapi.xcertplay.transport.Iap2LocationMessages.START_LOCATION_INFORMATION /* 65530 */:
                        case com.shilapi.xcertplay.transport.Iap2LocationMessages.STOP_LOCATION_INFORMATION /* 65532 */:
                            iap2LocationReporter.handle(iap2FrameRecv, new kotlin.jvm.functions.Function1() { // from class: com.shilapi.xcertplay.transport.Iap2WiredControlClient$$ExternalSyntheticLambda5
                                public final java.lang.Object invoke(java.lang.Object obj) {
                                    return com.shilapi.xcertplay.transport.Iap2WiredControlClient.run$lambda$8(this.f$0, iap2ControlDeadline, (com.shilapi.xcertplay.iap2.wire.Iap2Frame) obj);
                                }
                            });
                            break;
                        default:
                            strLine = iap2RxLog2.line(iap2FrameRecv.getMessageId());
                            if (strLine != null) {
                                onProgress.invoke(strLine);
                            }
                            onIncoming.invoke(iap2FrameRecv);
                            i++;
                            iap2RxLog = iap2RxLog2;
                            continue;
                            continue;
                    }
                } else {
                    if (this.session.isClosed()) {
                        com.shilapi.xcertplay.transport.Iap2WiredControlResult iap2WiredControlResult4 = new com.shilapi.xcertplay.transport.Iap2WiredControlResult(com.shilapi.xcertplay.transport.Iap2WiredControlTerminal.CHANNEL_CLOSED, iap2WiredControlStage3, i, i2);
                        if (locationProvider != null) {
                            locationProvider.stop();
                        }
                        return iap2WiredControlResult4;
                    }
                    if (companion2.fpRemainingMs(iap2ControlDeadline) == 0) {
                        com.shilapi.xcertplay.transport.Iap2WiredControlResult iap2WiredControlResult5 = new com.shilapi.xcertplay.transport.Iap2WiredControlResult(com.shilapi.xcertplay.transport.Iap2WiredControlTerminal.TIMED_OUT, iap2WiredControlStage3, i, i2);
                        if (locationProvider != null) {
                            locationProvider.stop();
                        }
                        return iap2WiredControlResult5;
                    }
                }
                iap2RxLog = iap2RxLog2;
            } catch (java.lang.Throwable th) {
                if (locationProvider != null) {
                    locationProvider.stop();
                }
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.Unit run$lambda$5(com.shilapi.xcertplay.transport.Iap2WiredControlClient iap2WiredControlClient, com.shilapi.xcertplay.transport.Iap2ControlDeadline iap2ControlDeadline, com.shilapi.xcertplay.iap2.wire.Iap2Frame iap2Frame) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(iap2Frame, com.shilapi.xcertplay.AppLocale.ITALIAN);
        iap2WiredControlClient.send(iap2Frame, iap2ControlDeadline);
        return kotlin.Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.Unit run$lambda$6(com.shilapi.xcertplay.transport.Iap2WiredControlClient iap2WiredControlClient, com.shilapi.xcertplay.transport.Iap2ControlDeadline iap2ControlDeadline, com.shilapi.xcertplay.iap2.wire.Iap2Frame iap2Frame) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(iap2Frame, com.shilapi.xcertplay.AppLocale.ITALIAN);
        iap2WiredControlClient.send(iap2Frame, iap2ControlDeadline);
        return kotlin.Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.Unit run$lambda$8(com.shilapi.xcertplay.transport.Iap2WiredControlClient iap2WiredControlClient, com.shilapi.xcertplay.transport.Iap2ControlDeadline iap2ControlDeadline, com.shilapi.xcertplay.iap2.wire.Iap2Frame iap2Frame) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(iap2Frame, com.shilapi.xcertplay.AppLocale.ITALIAN);
        iap2WiredControlClient.send(iap2Frame, iap2ControlDeadline);
        return kotlin.Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.Unit run$lambda$9(com.shilapi.xcertplay.transport.Iap2WiredControlClient iap2WiredControlClient, com.shilapi.xcertplay.transport.Iap2ControlDeadline iap2ControlDeadline, com.shilapi.xcertplay.iap2.wire.Iap2Frame iap2Frame) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(iap2Frame, com.shilapi.xcertplay.AppLocale.ITALIAN);
        iap2WiredControlClient.send(iap2Frame, iap2ControlDeadline);
        return kotlin.Unit.INSTANCE;
    }

    private final void send(com.shilapi.xcertplay.iap2.wire.Iap2Frame frame, com.shilapi.xcertplay.transport.Iap2ControlDeadline deadlineNanos) {
        this.session.send(frame, INSTANCE.fpOpRequireRemaining(deadlineNanos));
    }

    /* JADX INFO: compiled from: Iap2WiredControlClient.kt */
    @kotlin.Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\nJ\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00120\u0015J\u000e\u0010\u0016\u001a\u00020\u00122\u0006\u0010\u0017\u001a\u00020\u0018J\u000e\u0010\u0019\u001a\u00020\u00072\u0006\u0010\u001a\u001a\u00020\u001bJ\u0010\u0010\u001c\u001a\u00020\u00052\u0006\u0010\u001d\u001a\u00020\u001eH\u0002J\u0010\u0010\u001f\u001a\u00020\u00052\u0006\u0010\u001d\u001a\u00020\u001eH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\nX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\nX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006 "}, d2 = {"Lcom/shilapi/xcertplay/transport/Iap2WiredControlClient$Companion;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", "NO_TIMEOUT_MILLIS", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "START_SESSION_AGAIN_PROGRESS", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "START_AGAIN_POLL_MILLIS", "MAX_START_AGAIN_RETRIES", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "CARPLAY_AVAILABILITY", "CARPLAY_START_SESSION", "DEFAULT_TIMEOUT_MILLIS", "MAX_TIMEOUT_MILLIS", "MAX_RECV_TIMEOUT_MILLIS", "NANOS_PER_MILLISECOND", "powerSourceUpdate", "Lcom/shilapi/xcertplay/iap2/wire/Iap2Frame;", "availableCurrentMilliAmps", "subscriptions", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "carPlayStartSession", "endpoint", "Lcom/shilapi/xcertplay/transport/Iap2WiredCarPlayEndpoint;", "carPlayAvailabilitySummary", "payload", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "requireRemaining", "deadlineNanos", "Lcom/shilapi/xcertplay/transport/Iap2ControlDeadline;", "remainingMillis", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final com.shilapi.xcertplay.iap2.wire.Iap2Frame fpPowerOriginPatch(int i) {
            return com.shilapi.xcertplay.iap2.message.Iap2ControlMessages.powerSourceUpdate$default(com.shilapi.xcertplay.iap2.message.Iap2ControlMessages.INSTANCE, i, true, null, null, false, 28, null);
        }

        public final java.util.List<com.shilapi.xcertplay.iap2.wire.Iap2Frame> fpOpSubscriptions() {
            return com.shilapi.xcertplay.iap2.message.Iap2ControlMessages.INSTANCE.fpOpSubscriptions();
        }

        public final com.shilapi.xcertplay.iap2.wire.Iap2Frame fpAutoStreamLaunchSess(com.shilapi.xcertplay.transport.Iap2WiredCarPlayEndpoint iap2WiredCarPlayEndpoint) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(iap2WiredCarPlayEndpoint, "endpoint");
            com.shilapi.xcertplay.iap2.message.Iap2CarPlayMessages iap2CarPlayMessages = com.shilapi.xcertplay.iap2.message.Iap2CarPlayMessages.INSTANCE;
            java.util.List<java.lang.String> listFpFetchIpv6Addresses = iap2WiredCarPlayEndpoint.fpFetchIpv6Addresses();
            return iap2CarPlayMessages.startSession(iap2WiredCarPlayEndpoint.getAirPlayPort(), iap2WiredCarPlayEndpoint.getPublicKey(), iap2WiredCarPlayEndpoint.getSourceVersion(), (920 & 8) != 0 ? kotlin.collections.CollectionsKt.emptyList() : listFpFetchIpv6Addresses, (920 & 16) != 0 ? null : null, (920 & 32) != 0 ? null : null, (920 & 64) != 0 ? null : iap2WiredCarPlayEndpoint.getDeviceIdentifier(), (920 & 128) != 0 ? null : null, (920 & com.shilapi.xcertplay.transport.Ntb16Codec.MAX_ENTRIES_PER_BLOCK) != 0 ? null : null, (920 & com.shilapi.xcertplay.IphoneCornerMask.MAX_SIDE) != 0 ? null : null);
        }

        public final java.lang.String fpAutoStreamAvailabilityBrief(byte[] bArr) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(bArr, "payload");
            try {
                com.shilapi.xcertplay.iap2.message.Iap2AvailabilityState iap2AvailabilityStateFpFetchCable = com.shilapi.xcertplay.iap2.message.Iap2CarPlayMessages.INSTANCE.availability(bArr).fpFetchCable();
                java.lang.Boolean available = iap2AvailabilityStateFpFetchCable != null ? iap2AvailabilityStateFpFetchCable.getAvailable() : null;
                java.lang.String identifier = iap2AvailabilityStateFpFetchCable != null ? iap2AvailabilityStateFpFetchCable.getIdentifier() : null;
                if (identifier == null) {
                    identifier = "none";
                }
                return "iap2 4300 wiredAvailable=" + available + " usbTransport=" + identifier;
            } catch (java.lang.RuntimeException e) {
                return "iap2 4300 decode failed: " + e.getMessage();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final long fpOpRequireRemaining(com.shilapi.xcertplay.transport.Iap2ControlDeadline iap2ControlDeadline) throws com.shilapi.xcertplay.transport.IphoneUsbException.TimedOut {
            long jFpRemainingMs = fpRemainingMs(iap2ControlDeadline);
            if (jFpRemainingMs != 0) {
                return jFpRemainingMs;
            }
            throw new com.shilapi.xcertplay.transport.IphoneUsbException.TimedOut("Timed out during wired iAP2 control bring-up", null, 2, null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final long fpRemainingMs(com.shilapi.xcertplay.transport.Iap2ControlDeadline iap2ControlDeadline) {
            return iap2ControlDeadline.fpRemainingMs();
        }
    }
}
