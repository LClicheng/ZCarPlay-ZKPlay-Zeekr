package com.shilapi.xcertplay.mfi;

/* JADX INFO: compiled from: MfiSelfCheck.kt */
@kotlin.Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010\u0006\u001a\u00020\u0007R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"Lcom/shilapi/xcertplay/mfi/MfiSelfCheck;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "transport", "Lcom/shilapi/xcertplay/transport/I2cTransport;", "<init>", "(Lcom/shilapi/xcertplay/transport/I2cTransport;)V", "run", "Lcom/shilapi/xcertplay/mfi/MfiSelfCheckResult;", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class MfiSelfCheck {
    private final com.shilapi.xcertplay.transport.I2cTransport transport;

    public MfiSelfCheck(com.shilapi.xcertplay.transport.I2cTransport i2cTransport) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(i2cTransport, "transport");
        this.transport = i2cTransport;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final com.shilapi.xcertplay.mfi.MfiSelfCheckResult run() throws kotlin.NoWhenBranchMatchedException {
        com.shilapi.xcertplay.mfi.MfiProtocolMajorResult.TransportFailure transportFailure;
        com.shilapi.xcertplay.mfi.MfiDiscoveryResult mfiDiscoveryResultScan = new com.shilapi.xcertplay.mfi.MfiDeviceScanner(this.transport, null, 0L, 6, null).scan();
        com.shilapi.xcertplay.mfi.MfiDiscoveredChip mfiDiscoveredChipFpFetchChip = mfiDiscoveryResultScan.fpFetchChip();
        if (mfiDiscoveredChipFpFetchChip == null) {
            return new com.shilapi.xcertplay.mfi.MfiSelfCheckResult(mfiDiscoveryResultScan, null);
        }
        int iFpFetchAddr7Bit = mfiDiscoveredChipFpFetchChip.fpFetchAddr7Bit();
        int iFpFetchNodeRev = mfiDiscoveredChipFpFetchChip.fpFetchNodeRev();
        try {
            transportFailure = new com.shilapi.xcertplay.mfi.MfiProtocolMajorResult.Value(mfiDiscoveredChipFpFetchChip.fpFetchAddr7Bit(), new com.shilapi.xcertplay.mfi.MfiAuthenticationClient(this.transport, mfiDiscoveredChipFpFetchChip.fpFetchAddr7Bit()).protocolMajor());
        } catch (com.shilapi.xcertplay.mfi.MfiException e) {
            transportFailure = new com.shilapi.xcertplay.mfi.MfiProtocolMajorResult.MfiFailure(mfiDiscoveredChipFpFetchChip.fpFetchAddr7Bit(), e);
        } catch (com.shilapi.xcertplay.transport.I2cTransportException e2) {
            transportFailure = new com.shilapi.xcertplay.mfi.MfiProtocolMajorResult.TransportFailure(mfiDiscoveredChipFpFetchChip.fpFetchAddr7Bit(), e2);
        }
        return new com.shilapi.xcertplay.mfi.MfiSelfCheckResult(mfiDiscoveryResultScan, new com.shilapi.xcertplay.mfi.MfiSelfCheckChip(iFpFetchAddr7Bit, iFpFetchNodeRev, transportFailure));
    }
}
