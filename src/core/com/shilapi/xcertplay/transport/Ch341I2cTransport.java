package com.shilapi.xcertplay.transport;

/* JADX INFO: compiled from: Ch341I2cTransport.kt */
@kotlin.Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\u0018\u0000 &2\u00020\u0001:\u0002%&B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ \u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u0007H\u0016J\"\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00072\b\b\u0002\u0010\u0014\u001a\u00020\u00152\b\b\u0002\u0010\u0016\u001a\u00020\u0017J\u0010\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\rH\u0002J\u0010\u0010\u001b\u001a\u00020\u00072\u0006\u0010\u001c\u001a\u00020\u0007H\u0002J\u0018\u0010\u001d\u001a\u00020\u00122\u0006\u0010\u001e\u001a\u00020\r2\u0006\u0010\u001f\u001a\u00020\u0007H\u0002J\u0010\u0010 \u001a\u00020\u00122\u0006\u0010!\u001a\u00020\u0015H\u0002J\b\u0010\"\u001a\u00020\u0012H\u0002J\u0018\u0010#\u001a\u00020\u00072\u0006\u0010$\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u0007H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006'"}, d2 = {"Lcom/shilapi/xcertplay/transport/Ch341I2cTransport;", "Lcom/shilapi/xcertplay/transport/I2cTransport;", "session", "Lcom/shilapi/xcertplay/transport/Ch341UsbSession;", "speed", "Lcom/shilapi/xcertplay/transport/Ch341I2cSpeed;", "timeoutMillis", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "(Lcom/shilapi/xcertplay/transport/Ch341UsbSession;Lcom/shilapi/xcertplay/transport/Ch341I2cSpeed;I)V", "lock", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "transaction", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "address7Bit", "writeData", "readLength", "pulseActiveLowReset", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "gpio", "lowMillis", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "driveHigh", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "instructionLengths", "Lcom/shilapi/xcertplay/transport/Ch341I2cTransport$InstructionLengths;", "segment", "encodedLength", "command", "checkStatusBytes", "received", "statusCount", "sleepBusIdle", "millis", "configure", "minimumTransferTimeoutMillis", "writeLength", "InstructionLengths", "Companion", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class Ch341I2cTransport implements com.shilapi.xcertplay.transport.I2cTransport {

    @java.lang.Deprecated
    public static final int ACK_BIT = 128;

    @java.lang.Deprecated
    public static final long BITS_PER_I2C_BYTE = 9;
    private static final com.shilapi.xcertplay.transport.Ch341I2cTransport.Companion Companion = new com.shilapi.xcertplay.transport.Ch341I2cTransport.Companion(null);

    @java.lang.Deprecated
    public static final int DEFAULT_TIMEOUT_MILLIS = 1000;

    @java.lang.Deprecated
    public static final long I2C_TRANSACTION_OVERHEAD_BYTES = 8;

    @java.lang.Deprecated
    public static final int LENGTH_MASK = 63;

    @java.lang.Deprecated
    public static final long MFI_RESET_LOW_MILLIS = 10;

    @java.lang.Deprecated
    public static final long MFI_RESET_STARTUP_MILLIS = 11;

    @java.lang.Deprecated
    public static final long MILLIS_PER_SECOND = 1000;

    @java.lang.Deprecated
    public static final int READ_MAX = 255;

    @java.lang.Deprecated
    public static final int READ_MIN = 192;

    @java.lang.Deprecated
    public static final int RESPONSE_QUIET_MILLIS = 25;

    @java.lang.Deprecated
    public static final long SELECT_TO_READ_GAP_MILLIS = 5;

    @java.lang.Deprecated
    public static final int SET_MAX = 99;

    @java.lang.Deprecated
    public static final int SET_MIN = 96;

    @java.lang.Deprecated
    public static final int START = 116;

    @java.lang.Deprecated
    public static final int STOP = 117;

    @java.lang.Deprecated
    public static final int STREAM_END = 0;

    @java.lang.Deprecated
    public static final long TRANSFER_MARGIN_MILLIS = 1000;

    @java.lang.Deprecated
    public static final int UIO_DIR = 64;

    @java.lang.Deprecated
    public static final int UIO_END = 32;

    @java.lang.Deprecated
    public static final int UIO_OUT = 128;

    @java.lang.Deprecated
    public static final int UIO_STREAM = 171;

    @java.lang.Deprecated
    public static final int WRITE_MAX = 191;

    @java.lang.Deprecated
    public static final int WRITE_MIN = 128;
    private final java.lang.Object lock;
    private final com.shilapi.xcertplay.transport.Ch341UsbSession session;
    private final com.shilapi.xcertplay.transport.Ch341I2cSpeed speed;
    private final int timeoutMillis;

    private final int encodedLength(int command) {
        int i = command & 63;
        if (i == 0) {
            return 1;
        }
        return i;
    }

    public Ch341I2cTransport(com.shilapi.xcertplay.transport.Ch341UsbSession ch341UsbSession, com.shilapi.xcertplay.transport.Ch341I2cSpeed ch341I2cSpeed, int i) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(ch341UsbSession, "session");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(ch341I2cSpeed, "speed");
        this.session = ch341UsbSession;
        this.speed = ch341I2cSpeed;
        this.timeoutMillis = i;
        this.lock = new java.lang.Object();
        if (i <= 0) {
            throw new java.lang.IllegalArgumentException("timeoutMillis must be positive".toString());
        }
    }

    public /* synthetic */ Ch341I2cTransport(com.shilapi.xcertplay.transport.Ch341UsbSession ch341UsbSession, com.shilapi.xcertplay.transport.Ch341I2cSpeed ch341I2cSpeed, int i, int i2, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this(ch341UsbSession, (i2 & 2) != 0 ? com.shilapi.xcertplay.transport.Ch341I2cSpeed.KHZ_100 : ch341I2cSpeed, (i2 & 4) != 0 ? 1000 : i);
    }

    @Override // com.shilapi.xcertplay.transport.I2cTransport
    public byte[] transaction(int address7Bit, byte[] writeData, int readLength) throws com.shilapi.xcertplay.transport.I2cTransportException.InvalidRequest {
        byte[] byteArray;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(writeData, "writeData");
        byte[] bArrTransaction = com.shilapi.xcertplay.transport.Ch341I2cStreamEncoder.INSTANCE.transaction(address7Bit, writeData, readLength);
        int iMax = java.lang.Math.max(this.timeoutMillis, fpMinimumTransferDeadlineMs(writeData.length, readLength));
        synchronized (this.lock) {
            configure();
            if (writeData.length == 0 && readLength > 0) {
                fpPauseBusIdle(5L);
            }
            java.io.ByteArrayOutputStream byteArrayOutputStream = new java.io.ByteArrayOutputStream(readLength);
            int i = 0;
            while (i < bArrTransaction.length) {
                int iMin = java.lang.Math.min(i + 32, bArrTransaction.length);
                byte[] bArrCopyOfRange = kotlin.collections.ArraysKt.copyOfRange(bArrTransaction, i, iMin);
                this.session.bulkWrite$shared(bArrCopyOfRange, iMax);
                com.shilapi.xcertplay.transport.Ch341I2cTransport.InstructionLengths instructionLengthsFpOpInstructionLengths = fpOpInstructionLengths(bArrCopyOfRange);
                int writtenBytes = instructionLengthsFpOpInstructionLengths.getWrittenBytes();
                int dataBytes = instructionLengthsFpOpInstructionLengths.getDataBytes();
                int i2 = writtenBytes + dataBytes;
                if (i2 > 0) {
                    byte[] bArrBulkReadAtMost$shared = this.session.bulkReadAtMost$shared(i2, dataBytes > 0 ? iMax : java.lang.Math.min(25, iMax), 25, dataBytes == 0);
                    if (bArrBulkReadAtMost$shared.length < dataBytes) {
                        throw new com.shilapi.xcertplay.transport.I2cTransportException.DeviceUnavailable("CH341 stream packet answered " + bArrBulkReadAtMost$shared.length + " bytes; expected " + dataBytes + " data bytes", null, 2, null);
                    }
                    int length = bArrBulkReadAtMost$shared.length - dataBytes;
                    fpAuditStateBytes(bArrBulkReadAtMost$shared, length);
                    if (dataBytes > 0) {
                        byteArrayOutputStream.write(bArrBulkReadAtMost$shared, length, dataBytes);
                    }
                }
                i = iMin;
            }
            byteArray = byteArrayOutputStream.toByteArray();
            if (byteArray.length != readLength) {
                throw new com.shilapi.xcertplay.transport.I2cTransportException.Protocol("CH341 transaction returned " + byteArray.length + " bytes; expected " + readLength, null, 2, null);
            }
        }
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(byteArray, "synchronized(...)");
        return byteArray;
    }

    public static /* synthetic */ void pulseActiveLowReset$default(com.shilapi.xcertplay.transport.Ch341I2cTransport ch341I2cTransport, int i, long j, boolean z, int i2, java.lang.Object obj) {
        if ((i2 & 2) != 0) {
            j = 10;
        }
        if ((i2 & 4) != 0) {
            z = true;
        }
        ch341I2cTransport.fpPulseLiveLowRewind(i, j, z);
    }

    public final void fpPulseLiveLowRewind(int i, long j, boolean z) {
        if (i < 0 || i >= 6) {
            throw new java.lang.IllegalArgumentException("CH341 output GPIO must be D0..D5".toString());
        }
        if (j <= 0) {
            throw new java.lang.IllegalArgumentException("reset pulse must be positive".toString());
        }
        int i2 = 1 << i;
        byte b = (byte) (i2 | 64);
        byte[] bArr = {-85, -128, b, 32};
        byte b2 = z ? (byte) (i2 | 128) : (byte) -128;
        if (!z) {
            b = 64;
        }
        byte[] bArr2 = {-85, b2, b, 32};
        synchronized (this.lock) {
            this.session.bulkWrite$shared(bArr, this.timeoutMillis);
            fpPauseBusIdle(j);
            this.session.bulkWrite$shared(bArr2, this.timeoutMillis);
            fpPauseBusIdle(11L);
            kotlin.Unit unit = kotlin.Unit.INSTANCE;
        }
    }

    private final com.shilapi.xcertplay.transport.Ch341I2cTransport.InstructionLengths fpOpInstructionLengths(byte[] bArr) throws com.shilapi.xcertplay.transport.I2cTransportException.Protocol {
        int i = 1;
        int i2 = 0;
        int iEncodedLength = 0;
        while (i < bArr.length) {
            byte b = bArr[i];
            int i3 = b & 255;
            i++;
            if (i3 == 0) {
                return new com.shilapi.xcertplay.transport.Ch341I2cTransport.InstructionLengths(i2, iEncodedLength);
            }
            if (i3 != 116 && i3 != 117) {
                if (128 <= i3 && i3 < 192) {
                    int iEncodedLength2 = encodedLength(i3);
                    if ((b & 63) == 0) {
                        i2 += iEncodedLength2;
                    }
                    i += iEncodedLength2;
                } else if (192 <= i3 && i3 < 256) {
                    iEncodedLength += encodedLength(i3);
                } else if (96 > i3 || i3 >= 100) {
                    java.lang.String string = java.lang.Integer.toString(i3, kotlin.text.CharsKt.checkRadix(16));
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                    throw new com.shilapi.xcertplay.transport.I2cTransportException.Protocol("Unexpected CH341 I2C stream command 0x" + string, null, 2, null);
                }
            }
            if (i > bArr.length) {
                throw new com.shilapi.xcertplay.transport.I2cTransportException.Protocol("Truncated CH341 I2C stream command", null, 2, null);
            }
        }
        return new com.shilapi.xcertplay.transport.Ch341I2cTransport.InstructionLengths(i2, iEncodedLength);
    }

    private final void fpAuditStateBytes(byte[] bArr, int i) throws com.shilapi.xcertplay.transport.I2cTransportException.Nack {
        int iMin = java.lang.Math.min(i, bArr.length);
        for (int i2 = 0; i2 < iMin; i2++) {
            if ((bArr[i2] & 128) != 0) {
                throw new com.shilapi.xcertplay.transport.I2cTransportException.Nack("CH341 reported an I2C NACK on byte " + i2 + " of this stream packet");
            }
        }
    }

    private final void fpPauseBusIdle(long j) throws com.shilapi.xcertplay.transport.I2cTransportException.DeviceUnavailable {
        try {
            java.lang.Thread.sleep(j);
        } catch (java.lang.InterruptedException e) {
            java.lang.Thread.currentThread().interrupt();
            throw new com.shilapi.xcertplay.transport.I2cTransportException.DeviceUnavailable("Interrupted while holding the I2C bus idle", e);
        }
    }

    /* JADX INFO: compiled from: Ch341I2cTransport.kt */
    @kotlin.Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0082\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/shilapi/xcertplay/transport/Ch341I2cTransport$InstructionLengths;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "writtenBytes", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "dataBytes", "<init>", "(II)V", "getWrittenBytes", "()I", "getDataBytes", "component1", "component2", "copy", "equals", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "other", "hashCode", "toString", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final /* data */ class InstructionLengths {
        private final int dataBytes;
        private final int writtenBytes;

        public static /* synthetic */ com.shilapi.xcertplay.transport.Ch341I2cTransport.InstructionLengths copy$default(com.shilapi.xcertplay.transport.Ch341I2cTransport.InstructionLengths instructionLengths, int i, int i2, int i3, java.lang.Object obj) {
            if ((i3 & 1) != 0) {
                i = instructionLengths.writtenBytes;
            }
            if ((i3 & 2) != 0) {
                i2 = instructionLengths.dataBytes;
            }
            return instructionLengths.copy(i, i2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getWrittenBytes() {
            return this.writtenBytes;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final int getDataBytes() {
            return this.dataBytes;
        }

        public final com.shilapi.xcertplay.transport.Ch341I2cTransport.InstructionLengths copy(int writtenBytes, int dataBytes) {
            return new com.shilapi.xcertplay.transport.Ch341I2cTransport.InstructionLengths(writtenBytes, dataBytes);
        }

        public boolean equals(java.lang.Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof com.shilapi.xcertplay.transport.Ch341I2cTransport.InstructionLengths)) {
                return false;
            }
            com.shilapi.xcertplay.transport.Ch341I2cTransport.InstructionLengths instructionLengths = (com.shilapi.xcertplay.transport.Ch341I2cTransport.InstructionLengths) other;
            return this.writtenBytes == instructionLengths.writtenBytes && this.dataBytes == instructionLengths.dataBytes;
        }

        public int hashCode() {
            return (java.lang.Integer.hashCode(this.writtenBytes) * 31) + java.lang.Integer.hashCode(this.dataBytes);
        }

        public java.lang.String toString() {
            return "InstructionLengths(writtenBytes=" + this.writtenBytes + ", dataBytes=" + this.dataBytes + ")";
        }

        public InstructionLengths(int i, int i2) {
            this.writtenBytes = i;
            this.dataBytes = i2;
        }

        public final int fpFetchWrittenBytes() {
            return this.writtenBytes;
        }

        public final int getDataBytes() {
            return this.dataBytes;
        }
    }

    private final void configure() throws java.lang.Throwable {
        this.session.bulkWrite$shared(com.shilapi.xcertplay.transport.Ch341I2cStreamEncoder.INSTANCE.configuration(this.speed), this.timeoutMillis);
    }

    private final int fpMinimumTransferDeadlineMs(int i, int i2) {
        return (int) kotlin.ranges.RangesKt.coerceAtMost(((((((((long) i) + ((long) i2)) + 8) * 9000) + ((long) this.speed.getBitsPerSecond())) - 1) / ((long) this.speed.getBitsPerSecond())) + 1000, 2147483647L);
    }

    /* JADX INFO: compiled from: Ch341I2cTransport.kt */
    @kotlin.Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0017\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u001e"}, d2 = {"Lcom/shilapi/xcertplay/transport/Ch341I2cTransport$Companion;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", "DEFAULT_TIMEOUT_MILLIS", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "I2C_TRANSACTION_OVERHEAD_BYTES", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "BITS_PER_I2C_BYTE", "MILLIS_PER_SECOND", "TRANSFER_MARGIN_MILLIS", "STREAM_END", "START", "STOP", "SET_MIN", "SET_MAX", "WRITE_MIN", "WRITE_MAX", "READ_MIN", "READ_MAX", "LENGTH_MASK", "ACK_BIT", "SELECT_TO_READ_GAP_MILLIS", "RESPONSE_QUIET_MILLIS", "UIO_STREAM", "UIO_OUT", "UIO_DIR", "UIO_END", "MFI_RESET_LOW_MILLIS", "MFI_RESET_STARTUP_MILLIS", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}
