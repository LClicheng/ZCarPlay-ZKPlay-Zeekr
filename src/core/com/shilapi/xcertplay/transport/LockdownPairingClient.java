package com.shilapi.xcertplay.transport;

/* JADX INFO: compiled from: LockdownPairingClient.kt */
@kotlin.Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0007\u0018\u0000 &2\u00020\u0001:\u0002%&B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J6\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\r2\u000e\b\u0002\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fJ>\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\t2\u0006\u0010\u0015\u001a\u00020\u00162\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fH\u0002J\u0018\u0010\u0017\u001a\u00020\u00182\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u0019\u001a\u00020\u0012H\u0002J6\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\t2\u0006\u0010\u0015\u001a\u00020\u00162\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fH\u0002J6\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u001e\u001a\u00020\t2\u0006\u0010\u0015\u001a\u00020\u00162\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fH\u0002J\u0010\u0010\u001f\u001a\u0004\u0018\u00010 *\u0004\u0018\u00010\u001dH\u0002J\u000e\u0010!\u001a\u0004\u0018\u00010\t*\u00020\u0018H\u0002J\u0016\u0010\"\u001a\u00020\u001b2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fH\u0002J\u0010\u0010#\u001a\u00020\r2\u0006\u0010\u0015\u001a\u00020\u0016H\u0002J\u001e\u0010$\u001a\u00020\u001b2\u0006\u0010\u0015\u001a\u00020\u00162\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006'"}, d2 = {"Lcom/shilapi/xcertplay/transport/LockdownPairingClient;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "host", "Lcom/shilapi/xcertplay/transport/Iap2UsbMuxHost;", "<init>", "(Lcom/shilapi/xcertplay/transport/Iap2UsbMuxHost;)V", "pair", "Lcom/shilapi/xcertplay/transport/PairedRecord;", "label", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "hostId", "systemBuid", "totalTimeoutMillis", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "isCancelled", "Lkotlin/Function0;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "generatePairRecord", "Lcom/shilapi/xcertplay/transport/LockdownPairRecord;", "channel", "Lcom/shilapi/xcertplay/transport/LockdownPlistChannel;", "deadline", "Lcom/shilapi/xcertplay/transport/LockdownPairingClient$Deadline;", "pairRequest", "Lcom/shilapi/xcertplay/transport/LockdownPlistValue$Dictionary;", "pairRecord", "setUntrustedHostBuid", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "getValue", "Lcom/shilapi/xcertplay/transport/LockdownPlistValue;", "key", "asOptionalData", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "errorCodeOrNull", "checkCancelled", "stepTimeoutMillis", "waitForRetry", "Deadline", "Companion", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class LockdownPairingClient {
    private static final com.shilapi.xcertplay.transport.LockdownPairingClient.Companion Companion = new com.shilapi.xcertplay.transport.LockdownPairingClient.Companion(null);

    @java.lang.Deprecated
    public static final long MAXIMUM_STEP_TIMEOUT_MILLIS = 5000;

    @java.lang.Deprecated
    public static final long MAXIMUM_TOTAL_TIMEOUT_MILLIS = 300000;

    @java.lang.Deprecated
    public static final long NANOS_PER_MILLISECOND = 1000000;

    @java.lang.Deprecated
    public static final long RETRY_CHECK_MILLIS = 100;

    @java.lang.Deprecated
    public static final long RETRY_INTERVAL_MILLIS = 1000;

    @java.lang.Deprecated
    public static final java.lang.String TAG = "xcertplay-usb";
    private final com.shilapi.xcertplay.transport.Iap2UsbMuxHost host;

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean pair$lambda$0() {
        return false;
    }

    public LockdownPairingClient(com.shilapi.xcertplay.transport.Iap2UsbMuxHost iap2UsbMuxHost) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(iap2UsbMuxHost, "host");
        this.host = iap2UsbMuxHost;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ com.shilapi.xcertplay.transport.PairedRecord pair$default(com.shilapi.xcertplay.transport.LockdownPairingClient lockdownPairingClient, java.lang.String str, java.lang.String str2, java.lang.String str3, long j, kotlin.jvm.functions.Function0 function0, int i, java.lang.Object obj) throws java.security.GeneralSecurityException, com.shilapi.xcertplay.transport.IphoneUsbException, com.shilapi.xcertplay.transport.LockdownPairingException {
        if ((i & 16) != 0) {
            function0 = new kotlin.jvm.functions.Function0() { // from class: com.shilapi.xcertplay.transport.LockdownPairingClient$$ExternalSyntheticLambda0
                public final java.lang.Object invoke() {
                    return java.lang.Boolean.valueOf(com.shilapi.xcertplay.transport.LockdownPairingClient.pair$lambda$0());
                }
            };
        }
        return lockdownPairingClient.pair(str, str2, str3, j, function0);
    }

    public final com.shilapi.xcertplay.transport.PairedRecord pair(java.lang.String label, java.lang.String hostId, java.lang.String systemBuid, long totalTimeoutMillis, kotlin.jvm.functions.Function0<java.lang.Boolean> isCancelled) throws java.security.GeneralSecurityException, com.shilapi.xcertplay.transport.IphoneUsbException, com.shilapi.xcertplay.transport.LockdownPairingException {
        java.lang.String strFpFaultCodeOrNull;
        com.shilapi.xcertplay.transport.LockdownPairingClient lockdownPairingClient = this;
        java.lang.String str = label;
        java.lang.String str2 = hostId;
        java.lang.String str3 = systemBuid;
        kotlin.jvm.functions.Function0<java.lang.Boolean> function0 = isCancelled;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "label");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str2, "hostId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str3, "systemBuid");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(function0, "isCancelled");
        if (kotlin.text.StringsKt.isBlank(str)) {
            throw new java.lang.IllegalArgumentException("label must not be blank".toString());
        }
        if (kotlin.text.StringsKt.isBlank(str2)) {
            throw new java.lang.IllegalArgumentException("hostId must not be blank".toString());
        }
        if (kotlin.text.StringsKt.isBlank(str3)) {
            throw new java.lang.IllegalArgumentException("systemBuid must not be blank".toString());
        }
        if (1 > totalTimeoutMillis || totalTimeoutMillis >= 300001) {
            throw new java.lang.IllegalArgumentException("totalTimeoutMillis must be between 1 and 300000".toString());
        }
        com.shilapi.xcertplay.transport.LockdownPairingClient.Deadline deadline = new com.shilapi.xcertplay.transport.LockdownPairingClient.Deadline(totalTimeoutMillis);
        int i = 0;
        com.shilapi.xcertplay.transport.LockdownPairRecord lockdownPairRecordFpGeneratePairCapture = null;
        while (true) {
            lockdownPairingClient.fpAuditCancelled(function0);
            int i2 = i + 1;
            com.shilapi.xcertplay.transport.LockdownPlistChannel lockdownPlistChannel = new com.shilapi.xcertplay.transport.LockdownPlistChannel(lockdownPairingClient.host.connect(com.shilapi.xcertplay.transport.Iap2UsbMuxHost.LOCKDOWN_PORT, lockdownPairingClient.fpStepDeadlineMs(deadline)), 0, 0L, 6, null);
            com.shilapi.xcertplay.transport.LockdownPairingClient.Deadline deadline2 = deadline;
            try {
                com.shilapi.xcertplay.transport.LockdownPlistChannel lockdownPlistChannel2 = lockdownPlistChannel;
                lockdownPairingClient.fpAssignUntrustedPeerBuid(lockdownPlistChannel2, str, str3, deadline2, function0);
                if (lockdownPairRecordFpGeneratePairCapture == null) {
                    lockdownPairingClient = this;
                    str = label;
                    function0 = isCancelled;
                    lockdownPairRecordFpGeneratePairCapture = lockdownPairingClient.fpGeneratePairCapture(lockdownPlistChannel2, str, str2, systemBuid, deadline2, function0);
                    deadline2 = deadline2;
                    com.shilapi.xcertplay.DiagnosticLog.i("xcertplay-usb", "lockdown pair prepared hostId=uuid systemBuid=uuid deviceKey=" + lockdownPairRecordFpGeneratePairCapture.fpFetchNodePublicTokPem().length + " deviceCert=" + lockdownPairRecordFpGeneratePairCapture.fpFetchNodeCertificatePem().length + " hostCert=" + lockdownPairRecordFpGeneratePairCapture.fpFetchPeerCertificatePem().length + " rootCert=" + lockdownPairRecordFpGeneratePairCapture.fpFetchRootCertificatePem().length);
                } else {
                    lockdownPairingClient = this;
                    str = label;
                    function0 = isCancelled;
                }
                com.shilapi.xcertplay.DiagnosticLog.i("xcertplay-usb", "lockdown pair attempt=" + i2);
                com.shilapi.xcertplay.transport.LockdownPlistValue.Dictionary dictionaryRequest = lockdownPlistChannel2.request(lockdownPairingClient.fpPairReq(str, lockdownPairRecordFpGeneratePairCapture), lockdownPairingClient.fpStepDeadlineMs(deadline2));
                lockdownPairingClient.fpAuditCancelled(function0);
                strFpFaultCodeOrNull = lockdownPairingClient.fpFaultCodeOrNull(dictionaryRequest);
                if (strFpFaultCodeOrNull == null) {
                    com.shilapi.xcertplay.transport.PairedRecord pairedRecord = new com.shilapi.xcertplay.transport.PairedRecord(lockdownPairRecordFpGeneratePairCapture, lockdownPairingClient.fpAsOptionalPayload(dictionaryRequest.getEntries().get("EscrowBag")));
                    kotlin.io.CloseableKt.closeFinally(lockdownPlistChannel, (java.lang.Throwable) null);
                    return pairedRecord;
                }
                int iHashCode = strFpFaultCodeOrNull.hashCode();
                if (iHashCode == -1508420122) {
                    if (!strFpFaultCodeOrNull.equals("PairingDialogResponsePending")) {
                        break;
                    }
                    kotlin.Unit unit = kotlin.Unit.INSTANCE;
                    kotlin.io.CloseableKt.closeFinally(lockdownPlistChannel, (java.lang.Throwable) null);
                    com.shilapi.xcertplay.DiagnosticLog.i("xcertplay-usb", "lockdown trust pending; reconnecting before retry");
                    lockdownPairingClient.fpAwaitForReattempt(deadline2, function0);
                    str2 = hostId;
                    str3 = systemBuid;
                    deadline = deadline2;
                    i = i2;
                } else {
                    if (iHashCode == -1003499725) {
                        if (!strFpFaultCodeOrNull.equals("PasswordProtected")) {
                            break;
                        }
                        throw com.shilapi.xcertplay.transport.LockdownPairingException.PasswordProtected.INSTANCE;
                    }
                    if (iHashCode != -67814270 || !strFpFaultCodeOrNull.equals("UserDeniedPairing")) {
                        break;
                        break;
                    }
                    throw com.shilapi.xcertplay.transport.LockdownPairingException.UserDeniedPairing.INSTANCE;
                }
            } catch (java.lang.Throwable th) {
                try {
                    throw th;
                } catch (java.lang.Throwable th2) {
                    kotlin.io.CloseableKt.closeFinally(lockdownPlistChannel, th);
                    throw th2;
                }
            }
        }
        throw new com.shilapi.xcertplay.transport.LockdownPairingException.RemoteError(strFpFaultCodeOrNull);
    }

    private final com.shilapi.xcertplay.transport.LockdownPairRecord fpGeneratePairCapture(com.shilapi.xcertplay.transport.LockdownPlistChannel lockdownPlistChannel, java.lang.String str, java.lang.String str2, java.lang.String str3, com.shilapi.xcertplay.transport.LockdownPairingClient.Deadline deadline, kotlin.jvm.functions.Function0<java.lang.Boolean> function0) throws com.shilapi.xcertplay.transport.LockdownPairingException.InvalidResponse, com.shilapi.xcertplay.transport.LockdownPairingException.RemoteError, com.shilapi.xcertplay.transport.LockdownPairingException.Cancelled {
        com.shilapi.xcertplay.transport.LockdownPlistValue value = getValue(lockdownPlistChannel, str, "DevicePublicKey", deadline, function0);
        com.shilapi.xcertplay.transport.LockdownPlistValue.Data data = value instanceof com.shilapi.xcertplay.transport.LockdownPlistValue.Data ? (com.shilapi.xcertplay.transport.LockdownPlistValue.Data) value : null;
        if (data == null) {
            throw new com.shilapi.xcertplay.transport.LockdownPairingException.InvalidResponse("DevicePublicKey was not data");
        }
        com.shilapi.xcertplay.transport.LockdownPlistValue value2 = getValue(lockdownPlistChannel, str, "WiFiAddress", deadline, function0);
        com.shilapi.xcertplay.transport.LockdownPlistValue.Text text = value2 instanceof com.shilapi.xcertplay.transport.LockdownPlistValue.Text ? (com.shilapi.xcertplay.transport.LockdownPlistValue.Text) value2 : null;
        if (text == null) {
            throw new com.shilapi.xcertplay.transport.LockdownPairingException.InvalidResponse("WiFiAddress was not text");
        }
        return com.shilapi.xcertplay.transport.LockdownPairRecordGenerator.INSTANCE.generate(data.getBytes(), text.getValue(), str2, str3);
    }

    private final com.shilapi.xcertplay.transport.LockdownPlistValue.Dictionary fpPairReq(java.lang.String str, com.shilapi.xcertplay.transport.LockdownPairRecord lockdownPairRecord) {
        return new com.shilapi.xcertplay.transport.LockdownPlistValue.Dictionary(kotlin.collections.MapsKt.linkedMapOf(new kotlin.Pair[]{kotlin.TuplesKt.to("Label", new com.shilapi.xcertplay.transport.LockdownPlistValue.Text(str)), kotlin.TuplesKt.to("PairRecord", lockdownPairRecord.fpToPairReqDictionary()), kotlin.TuplesKt.to("Request", new com.shilapi.xcertplay.transport.LockdownPlistValue.Text("Pair")), kotlin.TuplesKt.to("ProtocolVersion", new com.shilapi.xcertplay.transport.LockdownPlistValue.Text("2")), kotlin.TuplesKt.to("PairingOptions", new com.shilapi.xcertplay.transport.LockdownPlistValue.Dictionary(kotlin.collections.MapsKt.linkedMapOf(new kotlin.Pair[]{kotlin.TuplesKt.to("ExtendedPairingErrors", new com.shilapi.xcertplay.transport.LockdownPlistValue.Boolean(true))})))}));
    }

    private final void fpAssignUntrustedPeerBuid(com.shilapi.xcertplay.transport.LockdownPlistChannel lockdownPlistChannel, java.lang.String str, java.lang.String str2, com.shilapi.xcertplay.transport.LockdownPairingClient.Deadline deadline, kotlin.jvm.functions.Function0<java.lang.Boolean> function0) throws com.shilapi.xcertplay.transport.LockdownPairingException.InvalidResponse, com.shilapi.xcertplay.transport.LockdownPairingException.RemoteError, com.shilapi.xcertplay.transport.LockdownPairingException.Cancelled {
        fpAuditCancelled(function0);
        com.shilapi.xcertplay.transport.LockdownPlistValue.Dictionary dictionaryRequest = lockdownPlistChannel.request(new com.shilapi.xcertplay.transport.LockdownPlistValue.Dictionary(kotlin.collections.MapsKt.linkedMapOf(new kotlin.Pair[]{kotlin.TuplesKt.to("Label", new com.shilapi.xcertplay.transport.LockdownPlistValue.Text(str)), kotlin.TuplesKt.to("Request", new com.shilapi.xcertplay.transport.LockdownPlistValue.Text("SetValue")), kotlin.TuplesKt.to("Key", new com.shilapi.xcertplay.transport.LockdownPlistValue.Text("UntrustedHostBUID")), kotlin.TuplesKt.to("Value", new com.shilapi.xcertplay.transport.LockdownPlistValue.Text(str2))})), fpStepDeadlineMs(deadline));
        fpAuditCancelled(function0);
        java.lang.String strFpFaultCodeOrNull = fpFaultCodeOrNull(dictionaryRequest);
        if (strFpFaultCodeOrNull != null) {
            throw new com.shilapi.xcertplay.transport.LockdownPairingException.RemoteError(strFpFaultCodeOrNull);
        }
        com.shilapi.xcertplay.DiagnosticLog.i("xcertplay-usb", "lockdown UntrustedHostBUID set");
    }

    private final com.shilapi.xcertplay.transport.LockdownPlistValue getValue(com.shilapi.xcertplay.transport.LockdownPlistChannel channel, java.lang.String label, java.lang.String key, com.shilapi.xcertplay.transport.LockdownPairingClient.Deadline deadline, kotlin.jvm.functions.Function0<java.lang.Boolean> isCancelled) throws com.shilapi.xcertplay.transport.LockdownPairingException.InvalidResponse, com.shilapi.xcertplay.transport.LockdownPairingException.RemoteError, com.shilapi.xcertplay.transport.LockdownPairingException.Cancelled {
        fpAuditCancelled(isCancelled);
        com.shilapi.xcertplay.transport.LockdownPlistValue.Dictionary dictionaryRequest = channel.request(new com.shilapi.xcertplay.transport.LockdownPlistValue.Dictionary(kotlin.collections.MapsKt.linkedMapOf(new kotlin.Pair[]{kotlin.TuplesKt.to("Label", new com.shilapi.xcertplay.transport.LockdownPlistValue.Text(label)), kotlin.TuplesKt.to("Request", new com.shilapi.xcertplay.transport.LockdownPlistValue.Text("GetValue")), kotlin.TuplesKt.to("Key", new com.shilapi.xcertplay.transport.LockdownPlistValue.Text(key))})), fpStepDeadlineMs(deadline));
        fpAuditCancelled(isCancelled);
        java.lang.String strFpFaultCodeOrNull = fpFaultCodeOrNull(dictionaryRequest);
        if (strFpFaultCodeOrNull != null) {
            throw new com.shilapi.xcertplay.transport.LockdownPairingException.RemoteError(strFpFaultCodeOrNull);
        }
        com.shilapi.xcertplay.transport.LockdownPlistValue lockdownPlistValue = dictionaryRequest.getEntries().get("Value");
        if (lockdownPlistValue != null) {
            return lockdownPlistValue;
        }
        throw new com.shilapi.xcertplay.transport.LockdownPairingException.InvalidResponse("GetValue response omitted Value");
    }

    private final byte[] fpAsOptionalPayload(com.shilapi.xcertplay.transport.LockdownPlistValue lockdownPlistValue) throws com.shilapi.xcertplay.transport.LockdownPairingException.InvalidResponse {
        if (lockdownPlistValue == null) {
            return null;
        }
        if (lockdownPlistValue instanceof com.shilapi.xcertplay.transport.LockdownPlistValue.Data) {
            return ((com.shilapi.xcertplay.transport.LockdownPlistValue.Data) lockdownPlistValue).getBytes();
        }
        throw new com.shilapi.xcertplay.transport.LockdownPairingException.InvalidResponse("EscrowBag was not data");
    }

    private final java.lang.String fpFaultCodeOrNull(com.shilapi.xcertplay.transport.LockdownPlistValue.Dictionary dictionary) throws com.shilapi.xcertplay.transport.LockdownPairingException.InvalidResponse {
        java.lang.String value;
        com.shilapi.xcertplay.transport.LockdownPlistValue lockdownPlistValue = dictionary.getEntries().get("Error");
        if (lockdownPlistValue == null) {
            return null;
        }
        if (lockdownPlistValue instanceof com.shilapi.xcertplay.transport.LockdownPlistValue.Text) {
            return ((com.shilapi.xcertplay.transport.LockdownPlistValue.Text) lockdownPlistValue).getValue();
        }
        if (!(lockdownPlistValue instanceof com.shilapi.xcertplay.transport.LockdownPlistValue.Integer)) {
            throw new com.shilapi.xcertplay.transport.LockdownPairingException.InvalidResponse("Error was not text or integer");
        }
        com.shilapi.xcertplay.transport.LockdownPlistValue lockdownPlistValue2 = dictionary.getEntries().get("ErrorString");
        com.shilapi.xcertplay.transport.LockdownPlistValue.Text text = lockdownPlistValue2 instanceof com.shilapi.xcertplay.transport.LockdownPlistValue.Text ? (com.shilapi.xcertplay.transport.LockdownPlistValue.Text) lockdownPlistValue2 : null;
        return (text == null || (value = text.getValue()) == null) ? java.lang.String.valueOf(((com.shilapi.xcertplay.transport.LockdownPlistValue.Integer) lockdownPlistValue).getValue()) : value;
    }

    private final void fpAuditCancelled(kotlin.jvm.functions.Function0<java.lang.Boolean> function0) throws com.shilapi.xcertplay.transport.LockdownPairingException.Cancelled {
        if (((java.lang.Boolean) function0.invoke()).booleanValue()) {
            throw com.shilapi.xcertplay.transport.LockdownPairingException.Cancelled.INSTANCE;
        }
    }

    private final long fpStepDeadlineMs(com.shilapi.xcertplay.transport.LockdownPairingClient.Deadline deadline) {
        return java.lang.Math.min(5000L, deadline.fpRemainingMs());
    }

    private final void fpAwaitForReattempt(com.shilapi.xcertplay.transport.LockdownPairingClient.Deadline deadline, kotlin.jvm.functions.Function0<java.lang.Boolean> function0) throws com.shilapi.xcertplay.transport.LockdownPairingException.Cancelled {
        long j = 1000;
        while (j > 0) {
            fpAuditCancelled(function0);
            long jMin = java.lang.Math.min(100L, java.lang.Math.min(j, deadline.fpRemainingMs()));
            try {
                java.lang.Thread.sleep(jMin);
                j -= jMin;
            } catch (java.lang.InterruptedException unused) {
                java.lang.Thread.currentThread().interrupt();
                throw com.shilapi.xcertplay.transport.LockdownPairingException.Cancelled.INSTANCE;
            }
        }
    }

    /* JADX INFO: compiled from: LockdownPairingClient.kt */
    @kotlin.Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\u0005\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010\u0007\u001a\u00020\u0003R\u000e\u0010\u0006\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"Lcom/shilapi/xcertplay/transport/LockdownPairingClient$Deadline;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "timeoutMillis", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "(J)V", "deadlineNanos", "remainingMillis", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final class Deadline {
        private final long deadlineNanos;

        public Deadline(long j) {
            this.deadlineNanos = java.lang.System.nanoTime() + (j * 1000000);
        }

        public final long fpRemainingMs() throws com.shilapi.xcertplay.transport.LockdownPairingException.TimedOut {
            long jNanoTime = this.deadlineNanos - java.lang.System.nanoTime();
            if (jNanoTime <= 0) {
                throw com.shilapi.xcertplay.transport.LockdownPairingException.TimedOut.INSTANCE;
            }
            return (jNanoTime + 999999) / 1000000;
        }
    }

    /* JADX INFO: compiled from: LockdownPairingClient.kt */
    @kotlin.Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0005\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/shilapi/xcertplay/transport/LockdownPairingClient$Companion;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", "TAG", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "RETRY_INTERVAL_MILLIS", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "RETRY_CHECK_MILLIS", "NANOS_PER_MILLISECOND", "MAXIMUM_STEP_TIMEOUT_MILLIS", "MAXIMUM_TOTAL_TIMEOUT_MILLIS", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}
