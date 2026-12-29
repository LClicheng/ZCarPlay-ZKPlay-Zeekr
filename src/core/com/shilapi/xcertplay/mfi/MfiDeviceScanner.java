package com.shilapi.xcertplay.mfi;

/* JADX INFO: compiled from: MfiDeviceScanner.kt */
@kotlin.Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \u001b2\u00020\u0001:\u0002\u001a\u001bB)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\u0006\u0010\u000b\u001a\u00020\fJ\u0010\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0006H\u0002J\u0010\u0010\u0010\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\bH\u0002J\u0010\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\bH\u0002J.\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00160\u0005*\u001e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00180\u0017j\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0018`\u0019H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001c"}, d2 = {"Lcom/shilapi/xcertplay/mfi/MfiDeviceScanner;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "transport", "Lcom/shilapi/xcertplay/transport/I2cTransport;", "candidateAddresses", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "probeTimeoutMillis", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "(Lcom/shilapi/xcertplay/transport/I2cTransport;Ljava/util/List;J)V", "scan", "Lcom/shilapi/xcertplay/mfi/MfiDiscoveryResult;", "readDeviceVersion", "Lcom/shilapi/xcertplay/mfi/MfiDeviceScanner$DeviceVersionRead;", "address7Bit", "deadlineAfter", "millis", "sleepMicros", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "micros", "toFailures", "Lcom/shilapi/xcertplay/mfi/MfiDiscoveryFailure;", "Ljava/util/LinkedHashMap;", "Lcom/shilapi/xcertplay/mfi/MfiDiscoveryError;", "Lkotlin/collections/LinkedHashMap;", "DeviceVersionRead", "Companion", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class MfiDeviceScanner {
    private static final int BYTE_MASK = 255;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final com.shilapi.xcertplay.mfi.MfiDeviceScanner.Companion INSTANCE = new com.shilapi.xcertplay.mfi.MfiDeviceScanner.Companion(null);
    private static final java.util.List<java.lang.Integer> DEFAULT_CANDIDATE_ADDRESSES = kotlin.collections.CollectionsKt.listOf(new java.lang.Integer[]{16, 17});
    private static final long DEFAULT_PROBE_TIMEOUT_MILLIS = 2000;
    private static final int DEVICE_VERSION_REGISTER = 0;
    private static final int MAX_ADDRESS_7_BIT = 127;
    private static final long MICROS_PER_MILLISECOND = 1000;
    private static final int MIN_ADDRESS_7_BIT = 0;
    private static final long NANOS_PER_MICROSECOND = 1000;
    private static final long NANOS_PER_MILLISECOND = 1000000;
    private static final int READ_BIT = 1;
    private static final long RETRY_DELAY_MICROS = 20000;
    private final java.util.List<java.lang.Integer> candidateAddresses;
    private final long probeTimeoutMillis;
    private final com.shilapi.xcertplay.transport.I2cTransport transport;

    public MfiDeviceScanner(com.shilapi.xcertplay.transport.I2cTransport i2cTransport, java.util.List<java.lang.Integer> list, long j) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(i2cTransport, "transport");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(list, "candidateAddresses");
        this.transport = i2cTransport;
        this.probeTimeoutMillis = j;
        this.candidateAddresses = kotlin.collections.CollectionsKt.toList(list);
        if (j <= 0) {
            throw new java.lang.IllegalArgumentException("probeTimeoutMillis must be positive".toString());
        }
    }

    public /* synthetic */ MfiDeviceScanner(com.shilapi.xcertplay.transport.I2cTransport i2cTransport, java.util.List list, long j, int i, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this(i2cTransport, (i & 2) != 0 ? DEFAULT_CANDIDATE_ADDRESSES : list, (i & 4) != 0 ? 2000L : j);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final com.shilapi.xcertplay.mfi.MfiDiscoveryResult scan() throws kotlin.NoWhenBranchMatchedException {
        java.util.LinkedHashMap<java.lang.Integer, com.shilapi.xcertplay.mfi.MfiDiscoveryError> linkedHashMap = new java.util.LinkedHashMap<>();
        java.util.List<java.lang.Integer> list = this.candidateAddresses;
        java.util.ArrayList arrayList = new java.util.ArrayList();
        for (java.lang.Object obj : list) {
            int iIntValue = ((java.lang.Number) obj).intValue();
            if (iIntValue < 0 || iIntValue >= 128) {
                linkedHashMap.put(java.lang.Integer.valueOf(iIntValue), new com.shilapi.xcertplay.mfi.MfiDiscoveryError.InvalidCandidateAddress(iIntValue));
            } else {
                arrayList.add(obj);
            }
        }
        java.util.ArrayList arrayList2 = arrayList;
        if (arrayList2.isEmpty()) {
            return new com.shilapi.xcertplay.mfi.MfiDiscoveryResult(null, fpOpToFailures(linkedHashMap), false, 4, null);
        }
        long jFpOpDeadlineAfter = fpOpDeadlineAfter(this.probeTimeoutMillis);
        do {
            java.util.Iterator it = arrayList2.iterator();
            while (it.hasNext()) {
                int iIntValue2 = ((java.lang.Number) it.next()).intValue();
                com.shilapi.xcertplay.mfi.MfiDeviceScanner.DeviceVersionRead deviceVersionReadFpScanNodeRev = fpScanNodeRev(iIntValue2);
                if (deviceVersionReadFpScanNodeRev instanceof com.shilapi.xcertplay.mfi.MfiDeviceScanner.DeviceVersionRead.Success) {
                    int i = iIntValue2 << 1;
                    return new com.shilapi.xcertplay.mfi.MfiDiscoveryResult(new com.shilapi.xcertplay.mfi.MfiDiscoveredChip(iIntValue2, i, i | 1, ((com.shilapi.xcertplay.mfi.MfiDeviceScanner.DeviceVersionRead.Success) deviceVersionReadFpScanNodeRev).getValue()), fpOpToFailures(linkedHashMap), false, 4, null);
                }
                if (!(deviceVersionReadFpScanNodeRev instanceof com.shilapi.xcertplay.mfi.MfiDeviceScanner.DeviceVersionRead.Failure)) {
                    throw new kotlin.NoWhenBranchMatchedException();
                }
                linkedHashMap.put(java.lang.Integer.valueOf(iIntValue2), ((com.shilapi.xcertplay.mfi.MfiDeviceScanner.DeviceVersionRead.Failure) deviceVersionReadFpScanNodeRev).getError());
            }
            if (java.lang.System.nanoTime() >= jFpOpDeadlineAfter) {
                return new com.shilapi.xcertplay.mfi.MfiDiscoveryResult(null, fpOpToFailures(linkedHashMap), false, 4, null);
            }
        } while (fpPauseMicros(20000L));
        return new com.shilapi.xcertplay.mfi.MfiDiscoveryResult(null, fpOpToFailures(linkedHashMap), true);
    }

    private final com.shilapi.xcertplay.mfi.MfiDeviceScanner.DeviceVersionRead fpScanNodeRev(int i) {
        try {
            byte[] bArrTransaction = this.transport.transaction(i, new byte[]{0}, 0);
            if (!(bArrTransaction.length == 0)) {
                return new com.shilapi.xcertplay.mfi.MfiDeviceScanner.DeviceVersionRead.Failure(new com.shilapi.xcertplay.mfi.MfiDiscoveryError.UnexpectedResponseLength(0, bArrTransaction.length));
            }
            byte[] bArrTransaction2 = this.transport.transaction(i, new byte[0], 1);
            if (bArrTransaction2.length != 1) {
                return new com.shilapi.xcertplay.mfi.MfiDeviceScanner.DeviceVersionRead.Failure(new com.shilapi.xcertplay.mfi.MfiDiscoveryError.UnexpectedResponseLength(1, bArrTransaction2.length));
            }
            int i2 = bArrTransaction2[0] & 255;
            if (i2 == 0 || i2 == 255) {
                return new com.shilapi.xcertplay.mfi.MfiDeviceScanner.DeviceVersionRead.Failure(new com.shilapi.xcertplay.mfi.MfiDiscoveryError.InvalidDeviceVersion(i2));
            }
            return new com.shilapi.xcertplay.mfi.MfiDeviceScanner.DeviceVersionRead.Success(i2);
        } catch (com.shilapi.xcertplay.transport.I2cTransportException e) {
            return new com.shilapi.xcertplay.mfi.MfiDeviceScanner.DeviceVersionRead.Failure(new com.shilapi.xcertplay.mfi.MfiDiscoveryError.Transport(e));
        }
    }

    private final long fpOpDeadlineAfter(long j) {
        long jNanoTime = java.lang.System.nanoTime();
        long j2 = j * 1000000;
        if (Long.MAX_VALUE - jNanoTime < j2) {
            return Long.MAX_VALUE;
        }
        return jNanoTime + j2;
    }

    private final boolean fpPauseMicros(long j) {
        try {
            java.lang.Thread.sleep(j / 1000, (int) ((j % 1000) * 1000));
            return true;
        } catch (java.lang.InterruptedException unused) {
            java.lang.Thread.currentThread().interrupt();
            return false;
        }
    }

    private final java.util.List<com.shilapi.xcertplay.mfi.MfiDiscoveryFailure> fpOpToFailures(java.util.LinkedHashMap<java.lang.Integer, com.shilapi.xcertplay.mfi.MfiDiscoveryError> linkedHashMap) {
        java.util.Set<java.util.Map.Entry<java.lang.Integer, com.shilapi.xcertplay.mfi.MfiDiscoveryError>> setEntrySet = linkedHashMap.entrySet();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(setEntrySet, "<get-entries>(...)");
        java.util.Set<java.util.Map.Entry<java.lang.Integer, com.shilapi.xcertplay.mfi.MfiDiscoveryError>> set = setEntrySet;
        java.util.ArrayList arrayList = new java.util.ArrayList(kotlin.collections.CollectionsKt.collectionSizeOrDefault(set, 10));
        java.util.Iterator<T> it = set.iterator();
        while (it.hasNext()) {
            java.util.Map.Entry entry = (java.util.Map.Entry) it.next();
            kotlin.jvm.internal.Intrinsics.checkNotNull(entry);
            java.lang.Object key = entry.getKey();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(key, "component1(...)");
            java.lang.Object value = entry.getValue();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(value, "component2(...)");
            arrayList.add(new com.shilapi.xcertplay.mfi.MfiDiscoveryFailure(((java.lang.Integer) key).intValue(), (com.shilapi.xcertplay.mfi.MfiDiscoveryError) value));
        }
        return arrayList;
    }

    /* JADX INFO: compiled from: MfiDeviceScanner.kt */
    @kotlin.Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b2\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/shilapi/xcertplay/mfi/MfiDeviceScanner$DeviceVersionRead;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", "Success", "Failure", "Lcom/shilapi/xcertplay/mfi/MfiDeviceScanner$DeviceVersionRead$Failure;", "Lcom/shilapi/xcertplay/mfi/MfiDeviceScanner$DeviceVersionRead$Success;", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static abstract class DeviceVersionRead {
        public /* synthetic */ DeviceVersionRead(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: compiled from: MfiDeviceScanner.kt */
        @kotlin.Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/shilapi/xcertplay/mfi/MfiDeviceScanner$DeviceVersionRead$Success;", "Lcom/shilapi/xcertplay/mfi/MfiDeviceScanner$DeviceVersionRead;", "value", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "(I)V", "getValue", "()I", "component1", "copy", "equals", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "other", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "hashCode", "toString", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class Success extends com.shilapi.xcertplay.mfi.MfiDeviceScanner.DeviceVersionRead {
            private final int value;

            public static /* synthetic */ com.shilapi.xcertplay.mfi.MfiDeviceScanner.DeviceVersionRead.Success copy$default(com.shilapi.xcertplay.mfi.MfiDeviceScanner.DeviceVersionRead.Success success, int i, int i2, java.lang.Object obj) {
                if ((i2 & 1) != 0) {
                    i = success.value;
                }
                return success.copy(i);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final int getValue() {
                return this.value;
            }

            public final com.shilapi.xcertplay.mfi.MfiDeviceScanner.DeviceVersionRead.Success copy(int value) {
                return new com.shilapi.xcertplay.mfi.MfiDeviceScanner.DeviceVersionRead.Success(value);
            }

            public boolean equals(java.lang.Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof com.shilapi.xcertplay.mfi.MfiDeviceScanner.DeviceVersionRead.Success) && this.value == ((com.shilapi.xcertplay.mfi.MfiDeviceScanner.DeviceVersionRead.Success) other).value;
            }

            public int hashCode() {
                return java.lang.Integer.hashCode(this.value);
            }

            public java.lang.String toString() {
                return "Success(value=" + this.value + ")";
            }

            public Success(int i) {
                super(null);
                this.value = i;
            }

            public final int getValue() {
                return this.value;
            }
        }

        private DeviceVersionRead() {
        }

        /* JADX INFO: compiled from: MfiDeviceScanner.kt */
        @kotlin.Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/shilapi/xcertplay/mfi/MfiDeviceScanner$DeviceVersionRead$Failure;", "Lcom/shilapi/xcertplay/mfi/MfiDeviceScanner$DeviceVersionRead;", com.shilapi.xcertplay.MapEmbedService.KEY_ERROR, "Lcom/shilapi/xcertplay/mfi/MfiDiscoveryError;", "<init>", "(Lcom/shilapi/xcertplay/mfi/MfiDiscoveryError;)V", "getError", "()Lcom/shilapi/xcertplay/mfi/MfiDiscoveryError;", "component1", "copy", "equals", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "other", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "hashCode", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "toString", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class Failure extends com.shilapi.xcertplay.mfi.MfiDeviceScanner.DeviceVersionRead {
            private final com.shilapi.xcertplay.mfi.MfiDiscoveryError error;

            public static /* synthetic */ com.shilapi.xcertplay.mfi.MfiDeviceScanner.DeviceVersionRead.Failure copy$default(com.shilapi.xcertplay.mfi.MfiDeviceScanner.DeviceVersionRead.Failure failure, com.shilapi.xcertplay.mfi.MfiDiscoveryError mfiDiscoveryError, int i, java.lang.Object obj) {
                if ((i & 1) != 0) {
                    mfiDiscoveryError = failure.error;
                }
                return failure.copy(mfiDiscoveryError);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final com.shilapi.xcertplay.mfi.MfiDiscoveryError getError() {
                return this.error;
            }

            public final com.shilapi.xcertplay.mfi.MfiDeviceScanner.DeviceVersionRead.Failure copy(com.shilapi.xcertplay.mfi.MfiDiscoveryError error) {
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(error, com.shilapi.xcertplay.MapEmbedService.KEY_ERROR);
                return new com.shilapi.xcertplay.mfi.MfiDeviceScanner.DeviceVersionRead.Failure(error);
            }

            public boolean equals(java.lang.Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof com.shilapi.xcertplay.mfi.MfiDeviceScanner.DeviceVersionRead.Failure) && kotlin.jvm.internal.Intrinsics.areEqual(this.error, ((com.shilapi.xcertplay.mfi.MfiDeviceScanner.DeviceVersionRead.Failure) other).error);
            }

            public int hashCode() {
                return this.error.hashCode();
            }

            public java.lang.String toString() {
                return "Failure(error=" + this.error + ")";
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Failure(com.shilapi.xcertplay.mfi.MfiDiscoveryError mfiDiscoveryError) {
                super(null);
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(mfiDiscoveryError, com.shilapi.xcertplay.MapEmbedService.KEY_ERROR);
                this.error = mfiDiscoveryError;
            }

            public final com.shilapi.xcertplay.mfi.MfiDiscoveryError getError() {
                return this.error;
            }
        }
    }

    /* JADX INFO: compiled from: MfiDeviceScanner.kt */
    @kotlin.Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\t\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u000e\u0010\t\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u000fX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u000fX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u000fX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u000fX\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/shilapi/xcertplay/mfi/MfiDeviceScanner$Companion;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", "DEFAULT_CANDIDATE_ADDRESSES", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "getDEFAULT_CANDIDATE_ADDRESSES", "()Ljava/util/List;", "MIN_ADDRESS_7_BIT", "MAX_ADDRESS_7_BIT", "DEVICE_VERSION_REGISTER", "READ_BIT", "BYTE_MASK", "DEFAULT_PROBE_TIMEOUT_MILLIS", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "RETRY_DELAY_MICROS", "MICROS_PER_MILLISECOND", "NANOS_PER_MICROSECOND", "NANOS_PER_MILLISECOND", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final java.util.List<java.lang.Integer> fpFetchAddresses() {
            return com.shilapi.xcertplay.mfi.MfiDeviceScanner.DEFAULT_CANDIDATE_ADDRESSES;
        }
    }
}
