package com.shilapi.xcertplay.mfi;

/* JADX INFO: compiled from: Iap2MfiAuthenticationClient.kt */
@kotlin.Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0004\u0018\u0000 \u00192\u00020\u0001:\u0001\u0019B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J.\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\r2\u0014\b\u0002\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\t0\u000fJ \u0010\u0011\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\rH\u0002J\u0010\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0012\u001a\u00020\u0013H\u0002J\u0010\u0010\u0017\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\rH\u0002J\u0010\u0010\u0018\u001a\u00020\r2\u0006\u0010\u0014\u001a\u00020\rH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001a"}, d2 = {"Lcom/shilapi/xcertplay/mfi/Iap2MfiAuthenticationClient;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "authentication", "Lcom/shilapi/xcertplay/mfi/MfiAuthenticator;", "maximumCertificateLength", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "(Lcom/shilapi/xcertplay/mfi/MfiAuthenticator;I)V", "run", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "session", "Lcom/shilapi/xcertplay/iap2/session/Iap2Session;", "timeoutMillis", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "onProgress", "Lkotlin/Function1;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "send", "frame", "Lcom/shilapi/xcertplay/iap2/wire/Iap2Frame;", "deadlineNanos", "requireParameterZero", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "deadlineAfter", "remainingMillis", "Companion", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class Iap2MfiAuthenticationClient {
    private static final int AUTHENTICATION_FAILED = 43524;
    private static final int AUTHENTICATION_SUCCEEDED = 43525;
    private static final int CERTIFICATE = 43521;
    private static final long DEFAULT_TIMEOUT_MILLIS = 30000;
    private static final int MAXIMUM_CHALLENGE_BYTES = 128;
    private static final int MAX_CSM_CERTIFICATE_BYTES = 65525;
    private static final long MAX_TIMEOUT_MILLIS = 300000;
    private static final long NANOS_PER_MILLISECOND = 1000000;
    private static final int REQUEST_CERTIFICATE = 43520;
    private static final int REQUEST_CHALLENGE = 43522;
    private static final int RESPONSE = 43523;
    private final com.shilapi.xcertplay.mfi.MfiAuthenticator authentication;
    private final int maximumCertificateLength;

    /* JADX INFO: compiled from: Iap2MfiAuthenticationClient.kt */
    @kotlin.Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[com.shilapi.xcertplay.mfi.MfiCertificateType.values().length];
            try {
                iArr[com.shilapi.xcertplay.mfi.MfiCertificateType.MFI.ordinal()] = 1;
            } catch (java.lang.NoSuchFieldError unused) {
            }
            try {
                iArr[com.shilapi.xcertplay.mfi.MfiCertificateType.BAA.ordinal()] = 2;
            } catch (java.lang.NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public Iap2MfiAuthenticationClient(com.shilapi.xcertplay.mfi.MfiAuthenticator mfiAuthenticator, int i) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(mfiAuthenticator, "authentication");
        this.authentication = mfiAuthenticator;
        this.maximumCertificateLength = i;
        if (1 > i || i >= 65526) {
            throw new java.lang.IllegalArgumentException("maximumCertificateLength must be in 1..65525".toString());
        }
    }

    public /* synthetic */ Iap2MfiAuthenticationClient(com.shilapi.xcertplay.mfi.MfiAuthenticator mfiAuthenticator, int i, int i2, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this(mfiAuthenticator, (i2 & 2) != 0 ? 65525 : i);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void run$default(com.shilapi.xcertplay.mfi.Iap2MfiAuthenticationClient iap2MfiAuthenticationClient, com.shilapi.xcertplay.iap2.session.Iap2Session iap2Session, long j, kotlin.jvm.functions.Function1 function1, int i, java.lang.Object obj) {
        if ((i & 2) != 0) {
            j = 30000;
        }
        if ((i & 4) != 0) {
            function1 = new kotlin.jvm.functions.Function1() { // from class: com.shilapi.xcertplay.mfi.Iap2MfiAuthenticationClient$$ExternalSyntheticLambda0
                public final java.lang.Object invoke(java.lang.Object obj2) {
                    return com.shilapi.xcertplay.mfi.Iap2MfiAuthenticationClient.run$lambda$1((java.lang.String) obj2);
                }
            };
        }
        iap2MfiAuthenticationClient.run(iap2Session, j, function1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.Unit run$lambda$1(java.lang.String str) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, com.shilapi.xcertplay.AppLocale.ITALIAN);
        return kotlin.Unit.INSTANCE;
    }

    public final void run(com.shilapi.xcertplay.iap2.session.Iap2Session session, long timeoutMillis, kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> onProgress) {
        com.shilapi.xcertplay.iap2.wire.Iap2Frame iap2FrameFpOpAccessoryCertificate;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(session, "session");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(onProgress, "onProgress");
        if (1 > timeoutMillis || timeoutMillis >= 300001) {
            throw new java.lang.IllegalArgumentException("timeoutMillis must be in 1..300000".toString());
        }
        long jFpOpDeadlineAfter = fpOpDeadlineAfter(timeoutMillis);
        byte[] certificate = this.authentication.readCertificate(this.maximumCertificateLength);
        int i = com.shilapi.xcertplay.mfi.Iap2MfiAuthenticationClient.WhenMappings.$EnumSwitchMapping$0[this.authentication.getCertificateType().ordinal()];
        if (i == 1) {
            iap2FrameFpOpAccessoryCertificate = com.shilapi.xcertplay.iap2.message.Iap2AuthenticationMessages.INSTANCE.fpOpAccessoryCertificate(certificate);
        } else {
            if (i != 2) {
                throw new kotlin.NoWhenBranchMatchedException();
            }
            iap2FrameFpOpAccessoryCertificate = com.shilapi.xcertplay.iap2.message.Iap2AuthenticationMessages.INSTANCE.fpOpAccessoryCertificateBody(certificate);
        }
        int length = iap2FrameFpOpAccessoryCertificate.getPayload().length;
        onProgress.invoke("mfi type=" + this.authentication.getCertificateType() + " certificate loaded bytes=" + certificate.length + " payload bytes=" + length);
        while (true) {
            long jFpRemainingMs = fpRemainingMs(jFpOpDeadlineAfter);
            if (jFpRemainingMs == 0) {
                throw new com.shilapi.xcertplay.mfi.Iap2MfiAuthenticationException("Timed out waiting for iAP2 MFi authentication", null, 2, null);
            }
            com.shilapi.xcertplay.iap2.wire.Iap2Frame iap2FrameRecv = session.recv(jFpRemainingMs);
            if (iap2FrameRecv == null) {
                throw new com.shilapi.xcertplay.mfi.Iap2MfiAuthenticationException("Timed out waiting for iAP2 MFi authentication", null, 2, null);
            }
            switch (iap2FrameRecv.getMessageId()) {
                case REQUEST_CERTIFICATE /* 43520 */:
                    onProgress.invoke("iap2 mfi rx=0xaa00 request-certificate");
                    send(session, iap2FrameFpOpAccessoryCertificate, jFpOpDeadlineAfter);
                    onProgress.invoke("iap2 mfi tx=0xaa01 certificate bytes=" + length);
                    break;
                case CERTIFICATE /* 43521 */:
                case RESPONSE /* 43523 */:
                default:
                    java.lang.String string = java.lang.Integer.toString(iap2FrameRecv.getMessageId(), kotlin.text.CharsKt.checkRadix(16));
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                    throw new com.shilapi.xcertplay.mfi.Iap2MfiAuthenticationException("Unexpected iAP2 MFi message 0x" + kotlin.text.StringsKt.padStart(string, 4, '0'), null, 2, null);
                case REQUEST_CHALLENGE /* 43522 */:
                    byte[] bArrFpOpRequireParameterZero = fpOpRequireParameterZero(iap2FrameRecv);
                    int length2 = bArrFpOpRequireParameterZero.length;
                    if (1 > length2 || length2 >= 129) {
                        throw new com.shilapi.xcertplay.mfi.Iap2MfiAuthenticationException("Invalid iAP2 MFi challenge length " + bArrFpOpRequireParameterZero.length, null, 2, null);
                    }
                    onProgress.invoke("iap2 mfi rx=0xaa02 challenge bytes=" + bArrFpOpRequireParameterZero.length);
                    byte[] bArrSignChallenge = this.authentication.signChallenge(bArrFpOpRequireParameterZero);
                    send(session, com.shilapi.xcertplay.iap2.message.Iap2AuthenticationMessages.INSTANCE.response(bArrSignChallenge), jFpOpDeadlineAfter);
                    onProgress.invoke("iap2 mfi tx=0xaa03 signature bytes=" + bArrSignChallenge.length);
                    break;
                    break;
                case AUTHENTICATION_FAILED /* 43524 */:
                    throw new com.shilapi.xcertplay.mfi.Iap2MfiAuthenticationException("iPhone sent AuthenticationFailed", null, 2, null);
                case AUTHENTICATION_SUCCEEDED /* 43525 */:
                    onProgress.invoke("iap2 mfi rx=0xaa05 authentication-succeeded");
                    return;
            }
        }
    }

    private final void send(com.shilapi.xcertplay.iap2.session.Iap2Session session, com.shilapi.xcertplay.iap2.wire.Iap2Frame frame, long deadlineNanos) throws com.shilapi.xcertplay.mfi.Iap2MfiAuthenticationException {
        long jFpRemainingMs = fpRemainingMs(deadlineNanos);
        if (jFpRemainingMs == 0) {
            throw new com.shilapi.xcertplay.mfi.Iap2MfiAuthenticationException("Timed out sending iAP2 MFi authentication reply", null, 2, null);
        }
        session.send(frame, jFpRemainingMs);
    }

    private final byte[] fpOpRequireParameterZero(com.shilapi.xcertplay.iap2.wire.Iap2Frame iap2Frame) throws com.shilapi.xcertplay.mfi.Iap2MfiAuthenticationException {
        try {
            return com.shilapi.xcertplay.iap2.message.Iap2AuthenticationMessages.INSTANCE.challenge(iap2Frame);
        } catch (java.lang.Exception e) {
            throw new com.shilapi.xcertplay.mfi.Iap2MfiAuthenticationException("iAP2 MFi challenge is missing parameter 0", e);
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

    private final long fpRemainingMs(long j) {
        long jNanoTime = j - java.lang.System.nanoTime();
        if (jNanoTime <= 0) {
            return 0L;
        }
        return kotlin.ranges.RangesKt.coerceAtMost((jNanoTime + 999999) / 1000000, 300000L);
    }
}
