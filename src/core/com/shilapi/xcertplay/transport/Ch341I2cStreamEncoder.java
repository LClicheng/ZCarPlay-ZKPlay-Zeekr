package com.shilapi.xcertplay.transport;

/* JADX INFO: compiled from: Ch341I2cStreamEncoder.kt */
@kotlin.Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0005\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001#B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bJ\u001e\u0010\f\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\u0005J\"\u0010\u0010\u001a\u0004\u0018\u00010\t2\u0006\u0010\r\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\u0005H\u0002J \u0010\u0011\u001a\u00020\u00122\u0006\u0010\r\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u0005H\u0002J\u0018\u0010\u0014\u001a\u00020\u00152\u0006\u0010\r\u001a\u00020\u00052\u0006\u0010\u0016\u001a\u00020\u0017H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006$"}, d2 = {"Lcom/shilapi/xcertplay/transport/Ch341I2cStreamEncoder;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", "MAX_STREAM_PACKET_BYTES", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "MAX_TRANSACTION_DATA_BYTES", "MAX_READ_BYTES", "configuration", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "speed", "Lcom/shilapi/xcertplay/transport/Ch341I2cSpeed;", "transaction", "address7Bit", "writeData", "readLength", "legacyTransaction", "validateRequest", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "writeLength", "addressByte", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "read", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "STREAM_START", "START", "WRITE", "READ", "STOP", "STREAM_END", "STREAM_END_BYTES", "STOP_AND_END_BYTES", "START_AND_ADDRESS_BYTES", "MAX_WRITE_COMMAND_BYTES", "MAX_READ_BLOCK_BYTES", "SegmentedStream", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class Ch341I2cStreamEncoder {
    public static final com.shilapi.xcertplay.transport.Ch341I2cStreamEncoder INSTANCE = new com.shilapi.xcertplay.transport.Ch341I2cStreamEncoder();
    private static final int MAX_READ_BLOCK_BYTES = 32;
    public static final int MAX_READ_BYTES = 65535;
    public static final int MAX_STREAM_PACKET_BYTES = 32;
    public static final int MAX_TRANSACTION_DATA_BYTES = 65535;
    private static final int MAX_WRITE_COMMAND_BYTES = 63;
    private static final int READ = 192;
    private static final int START = 116;
    private static final int START_AND_ADDRESS_BYTES = 3;
    private static final int STOP = 117;
    private static final int STOP_AND_END_BYTES = 2;
    private static final int STREAM_END = 0;
    private static final int STREAM_END_BYTES = 1;
    private static final int STREAM_START = 170;
    private static final int WRITE = 128;

    private final byte fpAddrByte(int i, boolean z) {
        return ((i << 1) | (z ? 1 : 0)) == true ? (byte) 1 : (byte) 0;
    }

    private Ch341I2cStreamEncoder() {
    }

    public final byte[] configuration(com.shilapi.xcertplay.transport.Ch341I2cSpeed speed) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(speed, "speed");
        return new byte[]{-86, (byte) speed.getCommand(), 0};
    }

    public final byte[] transaction(int address7Bit, byte[] writeData, int readLength) throws com.shilapi.xcertplay.transport.I2cTransportException.InvalidRequest {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(writeData, "writeData");
        fpInspectReq(address7Bit, writeData.length, readLength);
        byte[] bArrFpOpLegacyTransaction = fpOpLegacyTransaction(address7Bit, writeData, readLength);
        if (bArrFpOpLegacyTransaction != null) {
            return bArrFpOpLegacyTransaction;
        }
        com.shilapi.xcertplay.transport.Ch341I2cStreamEncoder.SegmentedStream segmentedStream = new com.shilapi.xcertplay.transport.Ch341I2cStreamEncoder.SegmentedStream();
        if (!(writeData.length == 0)) {
            segmentedStream.fpLaunchAndEmit(fpAddrByte(address7Bit, false), writeData);
        }
        if (readLength > 0) {
            segmentedStream.fpLaunchAndEmit(fpAddrByte(address7Bit, true), new byte[0]);
            segmentedStream.read(readLength);
        }
        return segmentedStream.finish();
    }

    private final byte[] fpOpLegacyTransaction(int i, byte[] bArr, int i2) {
        if (i2 <= 32 && bArr.length + 1 <= 63) {
            java.util.ArrayList arrayList = new java.util.ArrayList(32);
            legacyTransaction$add(arrayList, STREAM_START);
            if (!(bArr.length == 0)) {
                legacyTransaction$add(arrayList, 116);
                legacyTransaction$write(arrayList, fpAddrByte(i, false), bArr);
            }
            if (i2 > 0) {
                legacyTransaction$add(arrayList, 116);
                legacyTransaction$write(arrayList, fpAddrByte(i, true), new byte[0]);
                if (i2 > 1) {
                    legacyTransaction$add(arrayList, i2 + com.shilapi.xcertplay.transport.Ch341I2cTransport.WRITE_MAX);
                }
                legacyTransaction$add(arrayList, 192);
            }
            legacyTransaction$add(arrayList, 117);
            legacyTransaction$add(arrayList, 0);
            if (arrayList.size() > 32) {
                arrayList = null;
            }
            if (arrayList != null) {
                return kotlin.collections.CollectionsKt.toByteArray(arrayList);
            }
        }
        return null;
    }

    private static final void legacyTransaction$add(java.util.ArrayList<java.lang.Byte> arrayList, int i) {
        arrayList.add(java.lang.Byte.valueOf((byte) i));
    }

    private static final void legacyTransaction$write(java.util.ArrayList<java.lang.Byte> arrayList, byte b, byte[] bArr) {
        legacyTransaction$add(arrayList, 128);
        legacyTransaction$add(arrayList, b & 255);
        for (byte b2 : bArr) {
            legacyTransaction$add(arrayList, 128);
            legacyTransaction$add(arrayList, b2 & 255);
        }
    }

    private final void fpInspectReq(int i, int i2, int i3) throws com.shilapi.xcertplay.transport.I2cTransportException.InvalidRequest {
        if (i < 0 || i >= 128) {
            throw new com.shilapi.xcertplay.transport.I2cTransportException.InvalidRequest("I2C address must be a 7-bit value");
        }
        if (i3 < 0) {
            throw new com.shilapi.xcertplay.transport.I2cTransportException.InvalidRequest("Read length must not be negative");
        }
        if (i2 == 0 && i3 == 0) {
            throw new com.shilapi.xcertplay.transport.I2cTransportException.InvalidRequest("I2C transaction must read or write data");
        }
        if (i2 > 65535 || i3 > 65535) {
            throw new com.shilapi.xcertplay.transport.I2cTransportException.InvalidRequest("CH341 transactions support at most 65535 bytes per read or write");
        }
    }

    /* JADX INFO: compiled from: Ch341I2cStreamEncoder.kt */
    @kotlin.Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\rJ\u0016\u0010\u000e\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\rJ\u000e\u0010\u000f\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u0011J\u0006\u0010\u0012\u001a\u00020\rJ\u0010\u0010\u0013\u001a\u00020\n2\u0006\u0010\u0014\u001a\u00020\rH\u0002J\b\u0010\u0015\u001a\u00020\nH\u0002R\u001e\u0010\u0004\u001a\u0012\u0012\u0004\u0012\u00020\u00060\u0005j\b\u0012\u0004\u0012\u00020\u0006`\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010\b\u001a\u0012\u0012\u0004\u0012\u00020\u00060\u0005j\b\u0012\u0004\u0012\u00020\u0006`\u0007X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lcom/shilapi/xcertplay/transport/Ch341I2cStreamEncoder$SegmentedStream;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", "result", "Ljava/util/ArrayList;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "Lkotlin/collections/ArrayList;", "segment", "startAndWrite", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "address", "data", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "write", "read", "length", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "finish", "command", "bytes", "finishIntermediate", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final class SegmentedStream {
        private final java.util.ArrayList<java.lang.Byte> result = new java.util.ArrayList<>();
        private java.util.ArrayList<java.lang.Byte> segment;

        public SegmentedStream() {
            java.util.ArrayList<java.lang.Byte> arrayList = new java.util.ArrayList<>(32);
            this.segment = arrayList;
            arrayList.add((byte) -86);
        }

        public final void fpLaunchAndEmit(byte b, byte[] bArr) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(bArr, "data");
            if (this.segment.size() + 4 > 32) {
                fpOpFinishIntermediate();
            }
            this.segment.add((byte) 116);
            write(b, bArr);
        }

        public final void write(byte address, byte[] data) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(data, "data");
            if (data.length == 0) {
                command(new byte[]{-127, address});
                return;
            }
            command(new byte[]{-128, address});
            for (byte b : data) {
                command(new byte[]{-128, b});
            }
        }

        public final void read(int length) {
            while (length > 32) {
                command(new byte[]{-32});
                fpOpFinishIntermediate();
                length -= 32;
            }
            if (length > 1) {
                command(new byte[]{(byte) (length + com.shilapi.xcertplay.transport.Ch341I2cTransport.WRITE_MAX)});
            }
            command(new byte[]{-64});
        }

        public final byte[] finish() {
            if (this.segment.size() + 2 > 32) {
                fpOpFinishIntermediate();
            }
            this.segment.add((byte) 117);
            this.segment.add((byte) 0);
            kotlin.collections.CollectionsKt.addAll(this.result, this.segment);
            return kotlin.collections.CollectionsKt.toByteArray(this.result);
        }

        private final void command(byte[] bytes) {
            if (this.segment.size() + bytes.length + 1 > 32) {
                fpOpFinishIntermediate();
            }
            kotlin.collections.CollectionsKt.addAll(this.segment, kotlin.collections.ArraysKt.toList(bytes));
        }

        private final void fpOpFinishIntermediate() {
            this.segment.add((byte) 0);
            while (this.segment.size() < 32) {
                this.segment.add((byte) 0);
            }
            kotlin.collections.CollectionsKt.addAll(this.result, this.segment);
            this.segment = kotlin.collections.CollectionsKt.arrayListOf(new java.lang.Byte[]{(byte) -86});
        }
    }
}
