package com.shilapi.xcertplay.iap2.wire;

/* JADX INFO: compiled from: Iap2CsmFramer.kt */
@kotlin.Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010!\n\u0002\b\u0003\u0018\u0000 \u00102\u00020\u0001:\u0002\u000f\u0010B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\t\u001a\u00020\nJ\u0016\u0010\u000b\u001a\u00020\f2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\b0\u000eH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/shilapi/xcertplay/iap2/wire/Iap2CsmFramer;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", "receive", "Lcom/shilapi/xcertplay/iap2/wire/Iap2CsmFramer$ReceiveBuffer;", "offer", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "Lcom/shilapi/xcertplay/iap2/wire/Iap2Frame;", "chunk", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "drain", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "frames", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "ReceiveBuffer", "Companion", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class Iap2CsmFramer {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final com.shilapi.xcertplay.iap2.wire.Iap2CsmFramer.Companion INSTANCE = new com.shilapi.xcertplay.iap2.wire.Iap2CsmFramer.Companion(null);
    public static final int HEADER_BYTES = 6;
    public static final int MAX_BODY_BYTES = 65529;
    public static final int MAX_FRAME_BYTES = 65535;
    public static final int MAX_LINK_CHUNK_BYTES = 65525;
    public static final int MAX_PARAM_BYTES = 65535;
    public static final int MIN_FRAME_BYTES = 6;
    public static final int START = 16448;
    private static final byte START_HIGH = 64;
    private static final byte START_LOW = 64;
    private final com.shilapi.xcertplay.iap2.wire.Iap2CsmFramer.ReceiveBuffer receive = new com.shilapi.xcertplay.iap2.wire.Iap2CsmFramer.ReceiveBuffer(65535);

    public final java.util.List<com.shilapi.xcertplay.iap2.wire.Iap2Frame> offer(byte[] chunk) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(chunk, "chunk");
        if (chunk.length == 0) {
            return kotlin.collections.CollectionsKt.emptyList();
        }
        java.util.ArrayList arrayList = new java.util.ArrayList();
        int i = 0;
        while (i < chunk.length) {
            drain(arrayList);
            int iMin = java.lang.Math.min(chunk.length - i, this.receive.remainingCapacity());
            if (iMin <= 0) {
                throw new java.lang.IllegalStateException("CSM receive buffer could not make progress".toString());
            }
            this.receive.append(chunk, i, iMin);
            i += iMin;
        }
        java.util.ArrayList arrayList2 = arrayList;
        drain(arrayList2);
        return arrayList2;
    }

    private final void drain(java.util.List<com.shilapi.xcertplay.iap2.wire.Iap2Frame> frames) {
        while (true) {
            if (this.receive.getSize() >= 2 && !this.receive.hasStart()) {
                this.receive.discard(1);
            } else {
                if (this.receive.getSize() < 6) {
                    return;
                }
                int iU16 = this.receive.u16(2);
                if (iU16 < 6) {
                    this.receive.discard(1);
                } else {
                    if (this.receive.getSize() < iU16) {
                        return;
                    }
                    int iU17 = this.receive.u16(4);
                    byte[] bArrCopyOfRange = this.receive.copyOfRange(6, iU16);
                    this.receive.discard(iU16);
                    frames.add(new com.shilapi.xcertplay.iap2.wire.Iap2Frame(iU17, bArrCopyOfRange));
                }
            }
        }
    }

    /* JADX INFO: compiled from: Iap2CsmFramer.kt */
    @kotlin.Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010\r\u001a\u00020\u0003J\u001e\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u00032\u0006\u0010\u0012\u001a\u00020\u0003J\u000e\u0010\u0013\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0003J\u0006\u0010\u0014\u001a\u00020\u0015J\u000e\u0010\u0016\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\u0003J\u0016\u0010\u0017\u001a\u00020\u00072\u0006\u0010\u0018\u001a\u00020\u00032\u0006\u0010\u0019\u001a\u00020\u0003J\b\u0010\u001a\u001a\u00020\u000fH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010\n\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u000b\u0010\f¨\u0006\u001b"}, d2 = {"Lcom/shilapi/xcertplay/iap2/wire/Iap2CsmFramer$ReceiveBuffer;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "maximumSize", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "(I)V", "bytes", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "head", "tail", "size", "getSize", "()I", "remainingCapacity", "append", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "source", "offset", "count", "discard", "hasStart", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "u16", "copyOfRange", "from", "to", "compact", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final class ReceiveBuffer {
        private final byte[] bytes;
        private int head;
        private final int maximumSize;
        private int tail;

        public ReceiveBuffer(int i) {
            this.maximumSize = i;
            this.bytes = new byte[i];
        }

        public final int getSize() {
            return this.tail - this.head;
        }

        public final int remainingCapacity() {
            compact();
            return this.maximumSize - this.tail;
        }

        public final void append(byte[] source, int offset, int count) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(source, "source");
            if (count < 0 || count > remainingCapacity()) {
                throw new java.lang.IllegalArgumentException("Failed requirement.".toString());
            }
            kotlin.collections.ArraysKt.copyInto(source, this.bytes, this.tail, offset, offset + count);
            this.tail += count;
        }

        public final void discard(int count) {
            if (count < 0 || count > getSize()) {
                throw new java.lang.IllegalArgumentException("Failed requirement.".toString());
            }
            int i = this.head + count;
            this.head = i;
            if (i == this.tail) {
                this.head = 0;
                this.tail = 0;
            }
        }

        public final boolean hasStart() {
            byte[] bArr = this.bytes;
            int i = this.head;
            return bArr[i] == 64 && bArr[i + 1] == 64;
        }

        public final int u16(int offset) {
            byte[] bArr = this.bytes;
            int i = this.head;
            return (bArr[i + offset + 1] & 255) | ((bArr[i + offset] & 255) << 8);
        }

        public final byte[] copyOfRange(int from, int to) {
            byte[] bArr = this.bytes;
            int i = this.head;
            return kotlin.collections.ArraysKt.copyOfRange(bArr, from + i, i + to);
        }

        private final void compact() {
            int i = this.head;
            if (i == 0) {
                return;
            }
            int i2 = this.tail;
            if (i < i2) {
                byte[] bArr = this.bytes;
                kotlin.collections.ArraysKt.copyInto(bArr, bArr, 0, i, i2);
            }
            this.tail -= this.head;
            this.head = 0;
        }
    }

    /* JADX INFO: compiled from: Iap2CsmFramer.kt */
    @kotlin.Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u0005\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0005\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\u0010J\u0016\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u0014\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\u0010J\u001c\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00100\u00162\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u0005J\u001c\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00100\u00162\u0006\u0010\u001a\u001a\u00020\u00102\u0006\u0010\u0019\u001a\u00020\u0005J\u0010\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u0017\u001a\u00020\u0010H\u0002J\u0018\u0010\u001d\u001a\u00020\u00052\u0006\u0010\u001e\u001a\u00020\u00102\u0006\u0010\u001f\u001a\u00020\u0005H\u0002J \u0010 \u001a\u00020\u001c2\u0006\u0010\u001e\u001a\u00020\u00102\u0006\u0010\u001f\u001a\u00020\u00052\u0006\u0010!\u001a\u00020\u0005H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\rX\u0082T¢\u0006\u0002\n\u0000¨\u0006\""}, d2 = {"Lcom/shilapi/xcertplay/iap2/wire/Iap2CsmFramer$Companion;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", "START", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "HEADER_BYTES", "MIN_FRAME_BYTES", "MAX_FRAME_BYTES", "MAX_BODY_BYTES", "MAX_PARAM_BYTES", "MAX_LINK_CHUNK_BYTES", "START_HIGH", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "START_LOW", "encodeFrame", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "messageId", "payload", "encodeParam", "parameterId", "splitForLink", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "frame", "Lcom/shilapi/xcertplay/iap2/wire/Iap2Frame;", "linkChunkSize", "completeFrame", "requireCompleteFrame", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "readU16", "bytes", "offset", "writeU16", "value", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final byte[] fpPackSlice(int i, byte[] bArr) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(bArr, "payload");
            if (i < 0 || i >= 65536) {
                throw new java.lang.IllegalArgumentException("CSM message id must fit in u16".toString());
            }
            if (bArr.length > 65529) {
                throw new java.lang.IllegalArgumentException("CSM payload exceeds 65529 bytes".toString());
            }
            int length = bArr.length + 6;
            byte[] bArr2 = new byte[length];
            writeU16(bArr2, 0, com.shilapi.xcertplay.iap2.wire.Iap2CsmFramer.START);
            writeU16(bArr2, 2, length);
            writeU16(bArr2, 4, i);
            kotlin.collections.ArraysKt.copyInto$default(bArr, bArr2, 6, 0, 0, 12, (java.lang.Object) null);
            return bArr2;
        }

        public final byte[] fpPackParam(int i, byte[] bArr) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(bArr, "payload");
            if (i < 0 || i >= 65536) {
                throw new java.lang.IllegalArgumentException("CSM parameter id must fit in u16".toString());
            }
            if (bArr.length > 65531) {
                throw new java.lang.IllegalArgumentException("CSM parameter payload exceeds 65531 bytes".toString());
            }
            int length = bArr.length + 4;
            byte[] bArr2 = new byte[length];
            writeU16(bArr2, 0, length);
            writeU16(bArr2, 2, i);
            kotlin.collections.ArraysKt.copyInto$default(bArr, bArr2, 4, 0, 0, 12, (java.lang.Object) null);
            return bArr2;
        }

        public final java.util.List<byte[]> fpOpSplitForLink(com.shilapi.xcertplay.iap2.wire.Iap2Frame iap2Frame, int i) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(iap2Frame, "frame");
            return fpOpSplitForLinkCore(iap2Frame.fpEncodedSlice(), i);
        }

        public final java.util.List<byte[]> fpOpSplitForLinkCore(byte[] bArr, int i) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(bArr, "completeFrame");
            if (1 > i || i >= 65526) {
                throw new java.lang.IllegalArgumentException("iAP2 link chunk size must be in 1..65525".toString());
            }
            fpRequireCompleteSlice(bArr);
            int length = ((bArr.length + i) - 1) / i;
            java.util.ArrayList arrayList = new java.util.ArrayList(length);
            for (int i2 = 0; i2 < length; i2++) {
                int i3 = i2 * i;
                arrayList.add(kotlin.collections.ArraysKt.copyOfRange(bArr, i3, java.lang.Math.min(i3 + i, bArr.length)));
            }
            return arrayList;
        }

        private final void fpRequireCompleteSlice(byte[] bArr) {
            int length = bArr.length;
            if (6 > length || length >= 65536) {
                throw new java.lang.IllegalArgumentException("CSM frame size must be 6..65535".toString());
            }
            if (fpScanU16(bArr, 0) != 16448) {
                throw new java.lang.IllegalArgumentException("CSM frame must start with 0x4040".toString());
            }
            if (fpScanU16(bArr, 2) != bArr.length) {
                throw new java.lang.IllegalArgumentException("CSM frame length must equal its complete size".toString());
            }
        }

        private final int fpScanU16(byte[] bArr, int i) {
            return (bArr[i + 1] & 255) | ((bArr[i] & 255) << 8);
        }

        private final void writeU16(byte[] bytes, int offset, int value) {
            bytes[offset] = (byte) (value >>> 8);
            bytes[offset + 1] = (byte) value;
        }
    }
}
