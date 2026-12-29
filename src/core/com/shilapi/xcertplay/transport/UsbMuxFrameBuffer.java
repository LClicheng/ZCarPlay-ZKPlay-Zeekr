package com.shilapi.xcertplay.transport;

/* JADX INFO: compiled from: UsbMuxFrameBuffer.kt */
@kotlin.Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0000\u0018\u0000  2\u00020\u0001:\u0001 B\u001d\u0012\u0014\b\u0002\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u000e\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\tJ\b\u0010\u0014\u001a\u0004\u0018\u00010\u000bJ\u0010\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u000bH\u0002J \u0010\u0018\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\t2\u0006\u0010\u001a\u001a\u00020\r2\u0006\u0010\u001b\u001a\u00020\rH\u0002J\u0010\u0010\u001c\u001a\u00020\u00052\u0006\u0010\u001d\u001a\u00020\u0004H\u0002J\u0018\u0010\u001e\u001a\u00020\r2\u0006\u0010\u0019\u001a\u00020\t2\u0006\u0010\u001a\u001a\u00020\rH\u0002J\u0018\u0010\u001f\u001a\u00020\r2\u0006\u0010\u0019\u001a\u00020\t2\u0006\u0010\u001a\u001a\u00020\rH\u0002R\u001a\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010\u000f\u001a\u00020\r8F¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011¨\u0006!"}, d2 = {"Lcom/shilapi/xcertplay/transport/UsbMuxFrameBuffer;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "diagnostic", "Lkotlin/Function1;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "(Lkotlin/jvm/functions/Function1;)V", "bytes", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "optionalReplyPadding", "Lcom/shilapi/xcertplay/transport/UsbMuxFrame;", "paddingReports", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "lastUsbReadBytes", "bufferedBytes", "getBufferedBytes", "()I", "append", "transfer", "takeFrame", "canHaveOptionalReplyPadding", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "frame", "isCapturedDiagnosticPayload", "source", "offset", "length", "report", "line", "readU16", "readU32", "Companion", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class UsbMuxFrameBuffer {

    @java.lang.Deprecated
    public static final int DIAGNOSTIC_TEXT_SUBTYPE = 4;

    @java.lang.Deprecated
    public static final int HEADER_BYTES = 16;

    @java.lang.Deprecated
    public static final int MAX_DIAGNOSTIC_PAYLOAD_BYTES = 1024;

    @java.lang.Deprecated
    public static final int MAX_FRAME_BYTES = 65536;

    @java.lang.Deprecated
    public static final int MAX_PADDING_REPORTS = 4;

    @java.lang.Deprecated
    public static final int PADDING_BYTES = 4;

    @java.lang.Deprecated
    public static final int PROTOCOL_DIAGNOSTIC = 1;

    @java.lang.Deprecated
    public static final int PROTOCOL_TCP = 6;

    @java.lang.Deprecated
    public static final int PROTOCOL_VERSION = 0;

    @java.lang.Deprecated
    public static final int TCP_HEADER_BYTES = 20;

    @java.lang.Deprecated
    public static final int VERSION_BYTES = 20;

    @java.lang.Deprecated
    public static final int VERSION_REPLY_WORD = 2;
    private byte[] bytes;
    private final kotlin.jvm.functions.Function1<java.lang.String, kotlin.Unit> diagnostic;
    private int lastUsbReadBytes;
    private com.shilapi.xcertplay.transport.UsbMuxFrame optionalReplyPadding;
    private int paddingReports;
    private static final com.shilapi.xcertplay.transport.UsbMuxFrameBuffer.Companion Companion = new com.shilapi.xcertplay.transport.UsbMuxFrameBuffer.Companion(null);
    private static final int CAPTURED_REPLY_MAGIC = -87098674;

    /* JADX WARN: Illegal instructions before constructor call */
    public UsbMuxFrameBuffer() {
        kotlin.jvm.functions.Function1 function1 = null;
        this(function1, 1, function1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public UsbMuxFrameBuffer(kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> function1) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(function1, "diagnostic");
        this.diagnostic = function1;
        this.bytes = new byte[0];
    }

    public /* synthetic */ UsbMuxFrameBuffer(kotlin.jvm.functions.Function1 function1, int i, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? new kotlin.jvm.functions.Function1() { // from class: com.shilapi.xcertplay.transport.UsbMuxFrameBuffer$$ExternalSyntheticLambda0
            public final java.lang.Object invoke(java.lang.Object obj) {
                return com.shilapi.xcertplay.transport.UsbMuxFrameBuffer._init_$lambda$0((java.lang.String) obj);
            }
        } : function1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.Unit _init_$lambda$0(java.lang.String str) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, com.shilapi.xcertplay.AppLocale.ITALIAN);
        return kotlin.Unit.INSTANCE;
    }

    public final int fpFetchBufferedBytes() {
        return this.bytes.length;
    }

    public final void append(byte[] transfer) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(transfer, "transfer");
        this.lastUsbReadBytes = transfer.length;
        this.bytes = kotlin.collections.ArraysKt.plus(this.bytes, transfer);
    }

    /* JADX WARN: Code duplicated, block: B:58:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:59:0x00bd  */
    public final com.shilapi.xcertplay.transport.UsbMuxFrame fpTakeSlice() throws com.shilapi.xcertplay.transport.IphoneUsbException.Protocol {
        boolean zFpVerifyCapturedDiagPayload;
        byte[] bArr = this.bytes;
        if (bArr.length < 16) {
            return null;
        }
        int u32 = readU32(bArr, 4);
        if (16 > u32 || u32 >= 65537) {
            com.shilapi.xcertplay.transport.UsbMuxFrame usbMuxFrame = this.optionalReplyPadding;
            if (usbMuxFrame != null && readU32(this.bytes, 0) != 6 && this.bytes.length < 20) {
                return null;
            }
            int u33 = readU32(this.bytes, 4);
            int u34 = readU32(this.bytes, 8);
            boolean z = (usbMuxFrame == null || readU32(this.bytes, 0) == 6 || readU32(this.bytes, 12) != CAPTURED_REPLY_MAGIC) ? false : true;
            if (z && u33 == 6 && 36 <= u34 && u34 < 65537) {
                byte[] bArr2 = this.bytes;
                if (bArr2.length < 40) {
                    return null;
                }
                int i = ((bArr2[32] >>> 4) & 15) * 4;
                if (20 > i || i > u34 - 16 || fpScanU16(bArr2, 20) == 0 || fpScanU16(this.bytes, 22) == 0) {
                    zFpVerifyCapturedDiagPayload = false;
                } else {
                    zFpVerifyCapturedDiagPayload = true;
                }
            } else if (z && u33 == 1 && 18 <= u34 && u34 < 1041) {
                byte[] bArr3 = this.bytes;
                if (bArr3.length < u34 + 4) {
                    return null;
                }
                zFpVerifyCapturedDiagPayload = fpVerifyCapturedDiagPayload(bArr3, 20, u34 - 16);
            } else if (usbMuxFrame != null && readU32(this.bytes, 0) != 6 && u33 == 0 && u34 == 20 && readU32(this.bytes, 12) == 2) {
                zFpVerifyCapturedDiagPayload = true;
            } else {
                zFpVerifyCapturedDiagPayload = false;
            }
            if (usbMuxFrame != null && zFpVerifyCapturedDiagPayload) {
                byte[] bArr4 = this.bytes;
                this.bytes = kotlin.collections.ArraysKt.copyOfRange(bArr4, 4, bArr4.length);
                this.optionalReplyPadding = null;
                int i2 = this.paddingReports;
                this.paddingReports = i2 + 1;
                if (i2 < 4) {
                    report("USBMUX optional reply padding skipped bytes=4 previousProtocol=" + usbMuxFrame.getProtocol() + " previousLength=" + usbMuxFrame.getLength() + " nextProtocol=" + u33 + " nextLength=" + u34 + " lastUsbReadBytes=" + this.lastUsbReadBytes + " bufferedBytes=" + this.bytes.length);
                }
                byte[] bArr5 = this.bytes;
                if (bArr5.length < 16) {
                    return null;
                }
                u32 = readU32(bArr5, 4);
            } else {
                report("USBMUX framing rejected declaredLength=" + u32 + " bufferedBytes=" + this.bytes.length + " lastUsbReadBytes=" + this.lastUsbReadBytes + " optionalReplyPadding=" + (usbMuxFrame != null));
                throw new com.shilapi.xcertplay.transport.IphoneUsbException.Protocol("Invalid USBMUX frame length " + u32);
            }
        }
        int i3 = u32;
        if (this.bytes.length < i3) {
            return null;
        }
        int u35 = readU32(this.bytes, 0);
        int u36 = readU32(this.bytes, 8);
        byte[] bArr6 = this.bytes;
        com.shilapi.xcertplay.transport.UsbMuxFrame usbMuxFrame2 = new com.shilapi.xcertplay.transport.UsbMuxFrame(u35, i3, u36, ((bArr6[12] & 255) << 8) | (bArr6[13] & 255), kotlin.collections.ArraysKt.copyOfRange(bArr6, 16, i3));
        byte[] bArr7 = this.bytes;
        this.bytes = kotlin.collections.ArraysKt.copyOfRange(bArr7, i3, bArr7.length);
        this.optionalReplyPadding = fpOpCanHaveOptionalReplyPadding(usbMuxFrame2) ? usbMuxFrame2 : null;
        return usbMuxFrame2;
    }

    private final boolean fpOpCanHaveOptionalReplyPadding(com.shilapi.xcertplay.transport.UsbMuxFrame usbMuxFrame) {
        int i;
        if (usbMuxFrame.getProtocol() == 0 && usbMuxFrame.getLength() == 20 && usbMuxFrame.fpFetchWord8() == 2) {
            return true;
        }
        if (usbMuxFrame.getProtocol() == 1 && usbMuxFrame.fpFetchWord8() == CAPTURED_REPLY_MAGIC) {
            return fpVerifyCapturedDiagPayload(usbMuxFrame.getPayload(), 0, usbMuxFrame.getPayload().length);
        }
        return usbMuxFrame.getProtocol() == 6 && usbMuxFrame.fpFetchWord8() == CAPTURED_REPLY_MAGIC && usbMuxFrame.getPayload().length >= 20 && 20 <= (i = ((usbMuxFrame.getPayload()[12] >>> 4) & 15) * 4) && i <= usbMuxFrame.getPayload().length && fpScanU16(usbMuxFrame.getPayload(), 0) != 0 && fpScanU16(usbMuxFrame.getPayload(), 2) != 0;
    }

    private final boolean fpVerifyCapturedDiagPayload(byte[] bArr, int i, int i2) {
        if (2 > i2 || i2 >= 1025 || bArr[i] != 4) {
            return false;
        }
        java.lang.Iterable iterableUntil = kotlin.ranges.RangesKt.until(i + 1, i + i2);
        if ((iterableUntil instanceof java.util.Collection) && ((java.util.Collection) iterableUntil).isEmpty()) {
            return true;
        }
        kotlin.collections.IntIterator it = iterableUntil.iterator();
        while (it.hasNext()) {
            byte b = bArr[it.nextInt()];
            if (32 > b || b >= 127) {
                return false;
            }
        }
        return true;
    }

    private final void report(java.lang.String line) {
        try {
            kotlin.Result.Companion companion = kotlin.Result.Companion;
            com.shilapi.xcertplay.transport.UsbMuxFrameBuffer usbMuxFrameBuffer = this;
            this.diagnostic.invoke(line);
            kotlin.Result.constructor-impl(kotlin.Unit.INSTANCE);
        } catch (java.lang.Throwable th) {
            kotlin.Result.Companion companion2 = kotlin.Result.Companion;
            kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th));
        }
    }

    private final int fpScanU16(byte[] bArr, int i) {
        return (bArr[i + 1] & 255) | ((bArr[i] & 255) << 8);
    }

    private final int readU32(byte[] source, int offset) {
        return (source[offset + 3] & 255) | ((source[offset] & 255) << 24) | ((source[offset + 1] & 255) << 16) | ((source[offset + 2] & 255) << 8);
    }

    /* JADX INFO: compiled from: UsbMuxFrameBuffer.kt */
    @kotlin.Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u000f\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u0014\u0010\u0011\u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/shilapi/xcertplay/transport/UsbMuxFrameBuffer$Companion;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", "HEADER_BYTES", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "TCP_HEADER_BYTES", "MAX_FRAME_BYTES", "VERSION_BYTES", "VERSION_REPLY_WORD", "PADDING_BYTES", "MAX_PADDING_REPORTS", "PROTOCOL_VERSION", "PROTOCOL_DIAGNOSTIC", "PROTOCOL_TCP", "DIAGNOSTIC_TEXT_SUBTYPE", "MAX_DIAGNOSTIC_PAYLOAD_BYTES", "CAPTURED_REPLY_MAGIC", "getCAPTURED_REPLY_MAGIC", "()I", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final int fpFetchMagic() {
            return com.shilapi.xcertplay.transport.UsbMuxFrameBuffer.CAPTURED_REPLY_MAGIC;
        }
    }
}
