package com.shilapi.xcertplay.mfi;

/* JADX INFO: compiled from: MfiAuthenticationClient.kt */
@kotlin.Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0012\n\u0002\b\b\n\u0002\u0010\u0002\n\u0002\b\u000b\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0006\u0018\u0000 /2\u00020\u0001:\u0001/B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\b\u0010\u000e\u001a\u00020\u0005H\u0016J\u0010\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0005H\u0016J\u0010\u0010\u0012\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0010H\u0016J\u000f\u0010\u0014\u001a\u0004\u0018\u00010\u0005H\u0002¢\u0006\u0002\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u00052\u0006\u0010\u0017\u001a\u00020\u0005H\u0002J\u0018\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u0017\u001a\u00020\u00052\u0006\u0010\u001a\u001a\u00020\u0005H\u0002J\u0010\u0010\u001b\u001a\u00020\u00052\u0006\u0010\u0017\u001a\u00020\u0005H\u0002J\u0018\u0010\u001c\u001a\u00020\u00102\u0006\u0010\u0017\u001a\u00020\u00052\u0006\u0010\u001d\u001a\u00020\u0005H\u0002J\u0010\u0010\u001e\u001a\u00020\u00192\u0006\u0010\u0017\u001a\u00020\u0005H\u0002J\u0010\u0010\u001f\u001a\u00020\u00192\u0006\u0010\u0017\u001a\u00020\u0005H\u0002J\u0018\u0010 \u001a\u00020\u00192\u0006\u0010\u0017\u001a\u00020\u00052\u0006\u0010!\u001a\u00020\u0010H\u0002J)\u0010\"\u001a\u0002H#\"\u0004\b\u0000\u0010#2\u0006\u0010$\u001a\u00020%2\f\u0010&\u001a\b\u0012\u0004\u0012\u0002H#0'H\u0002¢\u0006\u0002\u0010(J\u0010\u0010)\u001a\u00020*2\u0006\u0010+\u001a\u00020*H\u0002J\u0010\u0010,\u001a\u00020\u00192\u0006\u0010-\u001a\u00020*H\u0002J\u0010\u0010.\u001a\u00020\u00192\u0006\u0010+\u001a\u00020*H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u000bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u00060"}, d2 = {"Lcom/shilapi/xcertplay/mfi/MfiAuthenticationClient;", "Lcom/shilapi/xcertplay/mfi/MfiAuthenticator;", "transport", "Lcom/shilapi/xcertplay/transport/I2cTransport;", "address7Bit", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "(Lcom/shilapi/xcertplay/transport/I2cTransport;I)V", "getAddress7Bit", "()I", "certificateType", "Lcom/shilapi/xcertplay/mfi/MfiCertificateType;", "getCertificateType", "()Lcom/shilapi/xcertplay/mfi/MfiCertificateType;", "protocolMajor", "readCertificate", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "maximumOutputLength", "signChallenge", "challenge", "bestEffortErrorCode", "()Ljava/lang/Integer;", "readUnsignedBigEndianShort", "register", "writeUnsignedBigEndianShort", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "value", "readByte", "readRegister", "length", "selectRegister", "selectRegisterOnce", "writeRegister", "data", "retryIo", "T", "operation", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "action", "Lkotlin/Function0;", "(Ljava/lang/String;Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;", "deadlineAfter", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "millis", "sleepMicros", "micros", "sleepMillis", "Companion", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class MfiAuthenticationClient implements com.shilapi.xcertplay.mfi.MfiAuthenticator {
    private static final int AUTH_CONTROL_STATUS_REGISTER = 16;
    private static final long AUTH_POLL_MILLIS = 10;
    private static final int AUTH_START_COMMAND = 1;
    private static final int AUTH_SUCCESS_STATUS = 16;
    private static final long AUTH_TIMEOUT_MILLIS = 3000;
    private static final int BYTE_MASK = 255;
    private static final int CERTIFICATE_DATA_REGISTER = 49;
    private static final int CERTIFICATE_LENGTH_REGISTER = 48;
    private static final int CERTIFICATE_REGISTER_WINDOW_BYTES = 128;
    private static final int CHALLENGE_DATA_REGISTER = 33;
    private static final int CHALLENGE_LENGTH_REGISTER = 32;
    public static final int DEFAULT_MAXIMUM_CERTIFICATE_OUTPUT_LENGTH = 65525;
    private static final int ERROR_REGISTER = 5;
    private static final long INITIAL_AUTH_DELAY_MILLIS = 10;
    private static final long IO_RETRY_DELAY_MICROS = 20000;
    private static final long IO_RETRY_TIMEOUT_MILLIS = 2000;
    private static final int MAXIMUM_CHALLENGE_BYTES = 128;
    private static final int MAX_REGISTER_READ_BYTES = 65525;
    private static final long MICROS_PER_MILLISECOND = 1000;
    private static final int MINIMUM_CHALLENGE_BYTES = 1;
    private static final long NANOS_PER_MICROSECOND = 1000;
    private static final long NANOS_PER_MILLISECOND = 1000000;
    private static final int PROTOCOL_MAJOR_REGISTER = 2;
    private static final int RESPONSE_DATA_REGISTER = 18;
    private static final int RESPONSE_LENGTH_REGISTER = 17;
    private final int address7Bit;
    private final com.shilapi.xcertplay.mfi.MfiCertificateType certificateType;
    private final com.shilapi.xcertplay.transport.I2cTransport transport;
    private static final java.lang.Object COPROCESSOR_LOCK = new java.lang.Object();

    public MfiAuthenticationClient(com.shilapi.xcertplay.transport.I2cTransport i2cTransport, int i) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(i2cTransport, "transport");
        this.transport = i2cTransport;
        this.address7Bit = i;
        this.certificateType = com.shilapi.xcertplay.mfi.MfiCertificateType.MFI;
        if (i < 0 || i >= 128) {
            throw new java.lang.IllegalArgumentException("address7Bit must be in 0x00..0x7f".toString());
        }
    }

    @Override // com.shilapi.xcertplay.mfi.MfiAuthenticator
    public com.shilapi.xcertplay.mfi.BaaCertificatePair baaCertificates() {
        return super.baaCertificates();
    }

    /* JADX INFO: renamed from: fpFetchAddr7Bit, reason: from getter */
    public final int getAddress7Bit() {
        return this.address7Bit;
    }

    @Override // com.shilapi.xcertplay.mfi.MfiAuthenticator
    public com.shilapi.xcertplay.mfi.MfiCertificateType getCertificateType() {
        return this.certificateType;
    }

    @Override // com.shilapi.xcertplay.mfi.MfiAuthenticator
    public int protocolMajor() {
        int i;
        synchronized (COPROCESSOR_LOCK) {
            i = readByte(2);
        }
        return i;
    }

    @Override // com.shilapi.xcertplay.mfi.MfiAuthenticator
    public byte[] readCertificate(int maximumOutputLength) {
        byte[] bArr;
        synchronized (COPROCESSOR_LOCK) {
            try {
                if (1 > maximumOutputLength || maximumOutputLength >= 65526) {
                    throw new java.lang.IllegalArgumentException("maximumOutputLength must be in 1..65525".toString());
                }
                int iFpScanUnsignedBigEndianShort = fpScanUnsignedBigEndianShort(48);
                if (1 > iFpScanUnsignedBigEndianShort || iFpScanUnsignedBigEndianShort > maximumOutputLength) {
                    throw new com.shilapi.xcertplay.mfi.MfiInvalidDataException("Certificate length " + iFpScanUnsignedBigEndianShort + " is outside 1.." + maximumOutputLength, null, 2, null);
                }
                bArr = new byte[iFpScanUnsignedBigEndianShort];
                int i = CERTIFICATE_DATA_REGISTER;
                int i2 = 0;
                while (i2 < iFpScanUnsignedBigEndianShort) {
                    int iMin = java.lang.Math.min(128, iFpScanUnsignedBigEndianShort - i2);
                    kotlin.collections.ArraysKt.copyInto$default(fpScanEnroll(i, iMin), bArr, i2, 0, 0, 12, (java.lang.Object) null);
                    i2 += iMin;
                    i++;
                }
            } catch (java.lang.Throwable th) {
                throw th;
            }
        }
        return bArr;
    }

    @Override // com.shilapi.xcertplay.mfi.MfiAuthenticator
    public byte[] signChallenge(byte[] challenge) {
        byte[] bArrFpScanEnroll;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(challenge, "challenge");
        synchronized (COPROCESSOR_LOCK) {
            int length = challenge.length;
            if (1 > length || length >= 129) {
                throw new com.shilapi.xcertplay.mfi.MfiInvalidDataException("challenge must be 1..128 bytes", null, 2, null);
            }
            byte[] bArrCopyOf = java.util.Arrays.copyOf(challenge, challenge.length);
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(bArrCopyOf, "copyOf(...)");
            fpEmitUnsignedBigEndianShort(32, bArrCopyOf.length);
            fpEmitEnroll(CHALLENGE_DATA_REGISTER, bArrCopyOf);
            fpEmitEnroll(16, new byte[]{1});
            fpPauseMs(10L);
            long jFpOpDeadlineAfter = fpOpDeadlineAfter(3000L);
            while (readByte(16) != 16) {
                if (java.lang.System.nanoTime() >= jFpOpDeadlineAfter) {
                    throw new com.shilapi.xcertplay.mfi.MfiAuthenticationFailedException(fpBestEffortFaultCode(), null, 2, null);
                }
                fpPauseMs(10L);
            }
            int iFpScanUnsignedBigEndianShort = fpScanUnsignedBigEndianShort(17);
            if (1 > iFpScanUnsignedBigEndianShort || iFpScanUnsignedBigEndianShort >= 65526) {
                throw new com.shilapi.xcertplay.mfi.MfiInvalidDataException("Invalid signature length " + iFpScanUnsignedBigEndianShort, null, 2, null);
            }
            bArrFpScanEnroll = fpScanEnroll(18, iFpScanUnsignedBigEndianShort);
        }
        return bArrFpScanEnroll;
    }

    private final java.lang.Integer fpBestEffortFaultCode() throws com.shilapi.xcertplay.mfi.MfiAuthenticationFailedException {
        try {
            fpSelectEnroll(5);
            byte[] bArrTransaction = this.transport.transaction(this.address7Bit, new byte[0], 1);
            if (bArrTransaction.length == 1) {
                return java.lang.Integer.valueOf(bArrTransaction[0] & 255);
            }
        } catch (com.shilapi.xcertplay.transport.I2cTransportException unused) {
        }
        return null;
    }

    private final int fpScanUnsignedBigEndianShort(int i) {
        byte[] bArrFpScanEnroll = fpScanEnroll(i, 2);
        return (bArrFpScanEnroll[1] & 255) | ((bArrFpScanEnroll[0] & 255) << 8);
    }

    private final void fpEmitUnsignedBigEndianShort(int i, int i2) throws com.shilapi.xcertplay.transport.I2cTransportException, com.shilapi.xcertplay.mfi.MfiAuthenticationFailedException {
        if (i2 < 0 || i2 >= 65536) {
            throw new java.lang.IllegalArgumentException("value must be in 0..65535".toString());
        }
        fpEmitEnroll(i, new byte[]{(byte) (i2 >>> 8), (byte) i2});
    }

    private final int readByte(int register) {
        return fpScanEnroll(register, 1)[0] & 255;
    }

    private final byte[] fpScanEnroll(final int i, final int i2) {
        if (1 > i2 || i2 >= 65526) {
            throw new java.lang.IllegalArgumentException("read length must be in 1..65525".toString());
        }
        java.lang.String string = java.lang.Integer.toString(i, kotlin.text.CharsKt.checkRadix(16));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return (byte[]) fpReattemptIo("read at 0x" + kotlin.text.StringsKt.padStart(string, 2, '0'), new kotlin.jvm.functions.Function0() { // from class: com.shilapi.xcertplay.mfi.MfiAuthenticationClient$$ExternalSyntheticLambda0
            public final java.lang.Object invoke() {
                return com.shilapi.xcertplay.mfi.MfiAuthenticationClient.readRegister$lambda$7(this.f$0, i, i2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final byte[] readRegister$lambda$7(com.shilapi.xcertplay.mfi.MfiAuthenticationClient mfiAuthenticationClient, int i, int i2) throws com.shilapi.xcertplay.transport.I2cTransportException, com.shilapi.xcertplay.mfi.MfiInvalidDataException {
        mfiAuthenticationClient.fpSelectEnrollOnce(i);
        byte[] bArrTransaction = mfiAuthenticationClient.transport.transaction(mfiAuthenticationClient.address7Bit, new byte[0], i2);
        if (bArrTransaction.length != i2) {
            java.lang.String string = java.lang.Integer.toString(i, kotlin.text.CharsKt.checkRadix(16));
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            throw new com.shilapi.xcertplay.mfi.MfiInvalidDataException("Register 0x" + string + " returned " + bArrTransaction.length + " bytes; expected " + i2, null, 2, null);
        }
        byte[] bArrCopyOf = java.util.Arrays.copyOf(bArrTransaction, bArrTransaction.length);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(bArrCopyOf, "copyOf(...)");
        return bArrCopyOf;
    }

    private final void fpSelectEnroll(final int i) throws com.shilapi.xcertplay.transport.I2cTransportException, com.shilapi.xcertplay.mfi.MfiAuthenticationFailedException {
        java.lang.String string = java.lang.Integer.toString(i, kotlin.text.CharsKt.checkRadix(16));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        fpReattemptIo("register select 0x" + kotlin.text.StringsKt.padStart(string, 2, '0'), new kotlin.jvm.functions.Function0() { // from class: com.shilapi.xcertplay.mfi.MfiAuthenticationClient$$ExternalSyntheticLambda2
            public final java.lang.Object invoke() {
                return com.shilapi.xcertplay.mfi.MfiAuthenticationClient.selectRegister$lambda$8(this.f$0, i);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.Unit selectRegister$lambda$8(com.shilapi.xcertplay.mfi.MfiAuthenticationClient mfiAuthenticationClient, int i) throws com.shilapi.xcertplay.mfi.MfiInvalidDataException {
        mfiAuthenticationClient.fpSelectEnrollOnce(i);
        return kotlin.Unit.INSTANCE;
    }

    private final void fpSelectEnrollOnce(int i) throws com.shilapi.xcertplay.mfi.MfiInvalidDataException {
        if (this.transport.transaction(this.address7Bit, new byte[]{(byte) i}, 0).length == 0) {
            return;
        }
        java.lang.String string = java.lang.Integer.toString(i, kotlin.text.CharsKt.checkRadix(16));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        throw new com.shilapi.xcertplay.mfi.MfiInvalidDataException("Register select 0x" + string + " returned data", null, 2, null);
    }

    private final void fpEmitEnroll(final int i, byte[] bArr) throws com.shilapi.xcertplay.transport.I2cTransportException, com.shilapi.xcertplay.mfi.MfiAuthenticationFailedException {
        final byte[] bArr2 = new byte[bArr.length + 1];
        bArr2[0] = (byte) i;
        kotlin.collections.ArraysKt.copyInto$default(bArr, bArr2, 1, 0, 0, 12, (java.lang.Object) null);
        java.lang.String string = java.lang.Integer.toString(i, kotlin.text.CharsKt.checkRadix(16));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        fpReattemptIo("write at 0x" + kotlin.text.StringsKt.padStart(string, 2, '0'), new kotlin.jvm.functions.Function0() { // from class: com.shilapi.xcertplay.mfi.MfiAuthenticationClient$$ExternalSyntheticLambda1
            public final java.lang.Object invoke() {
                return com.shilapi.xcertplay.mfi.MfiAuthenticationClient.writeRegister$lambda$9(this.f$0, bArr2, i);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.Unit writeRegister$lambda$9(com.shilapi.xcertplay.mfi.MfiAuthenticationClient mfiAuthenticationClient, byte[] bArr, int i) throws com.shilapi.xcertplay.mfi.MfiInvalidDataException {
        if (!(mfiAuthenticationClient.transport.transaction(mfiAuthenticationClient.address7Bit, bArr, 0).length == 0)) {
            java.lang.String string = java.lang.Integer.toString(i, kotlin.text.CharsKt.checkRadix(16));
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            throw new com.shilapi.xcertplay.mfi.MfiInvalidDataException("Write to register 0x" + string + " returned data", null, 2, null);
        }
        return kotlin.Unit.INSTANCE;
    }

    private final <T> T fpReattemptIo(java.lang.String str, kotlin.jvm.functions.Function0<? extends T> function0) throws com.shilapi.xcertplay.transport.I2cTransportException, com.shilapi.xcertplay.mfi.MfiAuthenticationFailedException {
        long jFpOpDeadlineAfter = fpOpDeadlineAfter(2000L);
        while (true) {
            try {
                return (T) function0.invoke();
            } catch (com.shilapi.xcertplay.transport.I2cTransportException e) {
                if (java.lang.System.nanoTime() >= jFpOpDeadlineAfter) {
                    throw e;
                }
                fpPauseMicros(20000L);
            }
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

    private final void fpPauseMicros(long j) throws com.shilapi.xcertplay.mfi.MfiAuthenticationFailedException {
        try {
            java.lang.Thread.sleep(j / 1000, (int) ((j % 1000) * 1000));
        } catch (java.lang.InterruptedException e) {
            java.lang.Thread.currentThread().interrupt();
            throw new com.shilapi.xcertplay.mfi.MfiAuthenticationFailedException(null, e);
        }
    }

    private final void fpPauseMs(long j) throws com.shilapi.xcertplay.mfi.MfiAuthenticationFailedException {
        try {
            java.lang.Thread.sleep(j);
        } catch (java.lang.InterruptedException e) {
            java.lang.Thread.currentThread().interrupt();
            throw new com.shilapi.xcertplay.mfi.MfiAuthenticationFailedException(null, e);
        }
    }
}
