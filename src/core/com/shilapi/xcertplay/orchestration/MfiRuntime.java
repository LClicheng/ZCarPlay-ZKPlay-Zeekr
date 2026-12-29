package com.shilapi.xcertplay.orchestration;

/* JADX INFO: compiled from: MfiRuntime.kt */
@kotlin.Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007R\u000e\u0010\b\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/shilapi/xcertplay/orchestration/MfiRuntime;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", "scan", "Lcom/shilapi/xcertplay/mfi/MfiAuthenticationClient;", "transport", "Lcom/shilapi/xcertplay/transport/I2cTransport;", "MFI_STARTUP_PROBE_TIMEOUT_MILLIS", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class MfiRuntime {
    public static final com.shilapi.xcertplay.orchestration.MfiRuntime INSTANCE = new com.shilapi.xcertplay.orchestration.MfiRuntime();
    private static final long MFI_STARTUP_PROBE_TIMEOUT_MILLIS = 15000;

    private MfiRuntime() {
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final com.shilapi.xcertplay.mfi.MfiAuthenticationClient scan(com.shilapi.xcertplay.transport.I2cTransport transport) throws kotlin.NoWhenBranchMatchedException, com.shilapi.xcertplay.orchestration.MfiCoprocessorNotFoundException {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(transport, "transport");
        com.shilapi.xcertplay.mfi.MfiDiscoveryResult mfiDiscoveryResultScan = new com.shilapi.xcertplay.mfi.MfiDeviceScanner(transport, null, 15000L, 2, null).scan();
        com.shilapi.xcertplay.mfi.MfiDiscoveredChip mfiDiscoveredChipFpFetchChip = mfiDiscoveryResultScan.fpFetchChip();
        if (mfiDiscoveredChipFpFetchChip == null) {
            throw new com.shilapi.xcertplay.orchestration.MfiCoprocessorNotFoundException("No MFi authentication coprocessor responded: " + kotlin.collections.CollectionsKt.joinToString$default(mfiDiscoveryResultScan.getFailures(), (java.lang.CharSequence) null, (java.lang.CharSequence) null, (java.lang.CharSequence) null, 0, (java.lang.CharSequence) null, new kotlin.jvm.functions.Function1() { // from class: com.shilapi.xcertplay.orchestration.MfiRuntime$$ExternalSyntheticLambda0
                public final java.lang.Object invoke(java.lang.Object obj) {
                    return com.shilapi.xcertplay.orchestration.MfiRuntime.scan$lambda$0((com.shilapi.xcertplay.mfi.MfiDiscoveryFailure) obj);
                }
            }, 31, (java.lang.Object) null));
        }
        return new com.shilapi.xcertplay.mfi.MfiAuthenticationClient(transport, mfiDiscoveredChipFpFetchChip.fpFetchAddr7Bit());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final java.lang.CharSequence scan$lambda$0(com.shilapi.xcertplay.mfi.MfiDiscoveryFailure mfiDiscoveryFailure) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(mfiDiscoveryFailure, com.shilapi.xcertplay.AppLocale.ITALIAN);
        java.lang.String string = java.lang.Integer.toString(mfiDiscoveryFailure.fpFetchAddr7Bit(), kotlin.text.CharsKt.checkRadix(16));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return "0x" + string + "=" + mfiDiscoveryFailure.getError();
    }
}
