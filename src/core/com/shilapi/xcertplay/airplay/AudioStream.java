package com.shilapi.xcertplay.airplay;

/* JADX INFO: compiled from: AudioStream.kt */
@kotlin.Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\u0018\u0000 *2\u00020\u0001:\u0002)*B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\u0014\b\u0002\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007¢\u0006\u0004\b\n\u0010\u000bJ$\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u001b2\u0006\u0010\u001c\u001a\u00020\u001d2\b\b\u0002\u0010\u001e\u001a\u00020\u001fJ\b\u0010 \u001a\u00020\tH\u0016J\u0018\u0010!\u001a\u00020\t2\u0006\u0010\"\u001a\u00020\u00132\u0006\u0010\u001c\u001a\u00020\u001dH\u0002J\u0010\u0010#\u001a\u00020\t2\u0006\u0010\"\u001a\u00020\u0013H\u0002J\u0010\u0010$\u001a\u00020\u00132\u0006\u0010\u001e\u001a\u00020\u001fH\u0002J\u0018\u0010%\u001a\u00020\u00052\u0006\u0010&\u001a\u00020\u00032\u0006\u0010'\u001a\u00020\u0005H\u0002J\f\u0010(\u001a\u00020\b*\u00020\u0003H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0019X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006+"}, d2 = {"Lcom/shilapi/xcertplay/airplay/AudioStream;", "Ljava/io/Closeable;", "key", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "streamType", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "onDiagnostic", "Lkotlin/Function1;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "([BILkotlin/jvm/functions/Function1;)V", "closed", "Ljava/util/concurrent/atomic/AtomicBoolean;", "receivedPackets", "Ljava/util/concurrent/atomic/AtomicInteger;", "decryptedPackets", "authenticationFailures", "dataSocket", "Ljava/net/DatagramSocket;", "controlSocket", "dataThread", "Ljava/lang/Thread;", "controlThread", "started", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "listen", "Lkotlin/Pair;", "listener", "Lcom/shilapi/xcertplay/airplay/AudioStream$Listener;", "networkStack", "Lcom/shilapi/xcertplay/airplay/AirPlayNetworkStack;", "close", "runData", "socket", "runControl", "bindAnyPort", "readU32Be", "source", "offset", "toHexString", "Listener", "Companion", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class AudioStream implements java.io.Closeable {

    @java.lang.Deprecated
    public static final int AUDIO_RECEIVE_BUFFER_BYTES = 524288;

    @java.lang.Deprecated
    public static final int DATAGRAM_BYTES = 4096;

    @java.lang.Deprecated
    public static final int FIRST_PACKET_LOG_COUNT = 3;

    @java.lang.Deprecated
    public static final int MAX_CONTROL_BIND_ATTEMPTS = 16;

    @java.lang.Deprecated
    public static final int NONCE_LEN = 8;

    @java.lang.Deprecated
    public static final int PACKET_LOG_INTERVAL = 100;

    @java.lang.Deprecated
    public static final int RTP_HEADER_LEN = 12;

    @java.lang.Deprecated
    public static final java.lang.String TAG = "xcertplay-usb";

    @java.lang.Deprecated
    public static final int TAG_LEN = 16;

    @java.lang.Deprecated
    public static final int TAIL_LEN = 24;
    private final java.util.concurrent.atomic.AtomicInteger authenticationFailures;
    private final java.util.concurrent.atomic.AtomicBoolean closed;
    private java.net.DatagramSocket controlSocket;
    private java.lang.Thread controlThread;
    private java.net.DatagramSocket dataSocket;
    private java.lang.Thread dataThread;
    private final java.util.concurrent.atomic.AtomicInteger decryptedPackets;
    private final byte[] key;
    private final kotlin.jvm.functions.Function1<java.lang.String, kotlin.Unit> onDiagnostic;
    private final java.util.concurrent.atomic.AtomicInteger receivedPackets;
    private boolean started;
    private final int streamType;
    private static final com.shilapi.xcertplay.airplay.AudioStream.Companion Companion = new com.shilapi.xcertplay.airplay.AudioStream.Companion(null);
    private static final byte[] EMPTY_WIRE = new byte[0];

    /* JADX WARN: Multi-variable type inference failed */
    public AudioStream(byte[] bArr, int i, kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> function1) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(bArr, "key");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(function1, "onDiagnostic");
        this.key = bArr;
        this.streamType = i;
        this.onDiagnostic = function1;
        this.closed = new java.util.concurrent.atomic.AtomicBoolean(false);
        this.receivedPackets = new java.util.concurrent.atomic.AtomicInteger();
        this.decryptedPackets = new java.util.concurrent.atomic.AtomicInteger();
        this.authenticationFailures = new java.util.concurrent.atomic.AtomicInteger();
    }

    public /* synthetic */ AudioStream(byte[] bArr, int i, kotlin.jvm.functions.Function1 function1, int i2, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this(bArr, (i2 & 2) != 0 ? -1 : i, (i2 & 4) != 0 ? new kotlin.jvm.functions.Function1() { // from class: com.shilapi.xcertplay.airplay.AudioStream$$ExternalSyntheticLambda3
            public final java.lang.Object invoke(java.lang.Object obj) {
                return com.shilapi.xcertplay.airplay.AudioStream._init_$lambda$0((java.lang.String) obj);
            }
        } : function1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.Unit _init_$lambda$0(java.lang.String str) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, com.shilapi.xcertplay.AppLocale.ITALIAN);
        return kotlin.Unit.INSTANCE;
    }

    /* JADX INFO: compiled from: AudioStream.kt */
    @kotlin.Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\u0018\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0005H\u0016J\b\u0010\n\u001a\u00020\u000bH\u0016J3\u0010\f\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\b2\b\u0010\t\u001a\u0004\u0018\u00010\u00052\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0002\u0010\u0010¨\u0006\u0011À\u0006\u0003"}, d2 = {"Lcom/shilapi/xcertplay/airplay/AudioStream$Listener;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "onStarted", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "firstSample", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "onRtp", "rtp", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "sample", "needsWireOnSuccess", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "onPacket", "wire", com.shilapi.xcertplay.MapEmbedService.KEY_ERROR, com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "([B[BLjava/lang/Integer;Ljava/lang/Throwable;)V", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface Listener {
        default boolean needsWireOnSuccess() {
            return true;
        }

        default void onPacket(byte[] wire, byte[] rtp, java.lang.Integer sample, java.lang.Throwable error) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(wire, "wire");
        }

        default void onRtp(byte[] rtp, int sample) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(rtp, "rtp");
        }

        default void onStarted(int firstSample) {
        }

        /* JADX INFO: compiled from: AudioStream.kt */
        @kotlin.Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        public static final class DefaultImpls {
            @java.lang.Deprecated
            public static void onStarted(com.shilapi.xcertplay.airplay.AudioStream.Listener listener, int i) {
                com.shilapi.xcertplay.airplay.AudioStream.Listener.super.onStarted(i);
            }

            @java.lang.Deprecated
            public static void fpOpOnRtp(com.shilapi.xcertplay.airplay.AudioStream.Listener listener, byte[] bArr, int i) {
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(bArr, "rtp");
                com.shilapi.xcertplay.airplay.AudioStream.Listener.super.onRtp(bArr, i);
            }

            @java.lang.Deprecated
            public static boolean fpOpNeedsWireOnSuccess(com.shilapi.xcertplay.airplay.AudioStream.Listener listener) {
                return com.shilapi.xcertplay.airplay.AudioStream.Listener.super.needsWireOnSuccess();
            }

            @java.lang.Deprecated
            public static void fpOpOnPacket(com.shilapi.xcertplay.airplay.AudioStream.Listener listener, byte[] bArr, byte[] bArr2, java.lang.Integer num, java.lang.Throwable th) {
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(bArr, "wire");
                com.shilapi.xcertplay.airplay.AudioStream.Listener.super.onPacket(bArr, bArr2, num, th);
            }
        }
    }

    public static /* synthetic */ kotlin.Pair listen$default(com.shilapi.xcertplay.airplay.AudioStream audioStream, com.shilapi.xcertplay.airplay.AudioStream.Listener listener, com.shilapi.xcertplay.airplay.AirPlayNetworkStack airPlayNetworkStack, int i, java.lang.Object obj) {
        if ((i & 2) != 0) {
            airPlayNetworkStack = com.shilapi.xcertplay.airplay.AirPlayNetworkStack.INSTANCE.fpFetchSys();
        }
        return audioStream.listen(listener, airPlayNetworkStack);
    }

    /* JADX WARN: Bottom block not found for handler: all -> 0x01ca */
    /* JADX WARN: Code duplicated, block: B:57:0x01a1 A[Catch: all -> 0x01aa, TryCatch #7 {all -> 0x01aa, blocks: (B:55:0x019a, B:57:0x01a1, B:58:0x01a6), top: B:87:0x019a, outer: #6 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final kotlin.Pair<java.lang.Integer, java.lang.Integer> listen(final com.shilapi.xcertplay.airplay.AudioStream.Listener r12, com.shilapi.xcertplay.airplay.AirPlayNetworkStack r13) {
        /*
            Method dump skipped, instruction units count: 500
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.shilapi.xcertplay.airplay.AudioStream.listen(com.shilapi.xcertplay.airplay.AudioStream$Listener, com.shilapi.xcertplay.airplay.AirPlayNetworkStack):kotlin.Pair");
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        if (this.closed.compareAndSet(false, true)) {
            java.net.DatagramSocket datagramSocket = this.dataSocket;
            if (datagramSocket != null) {
                datagramSocket.close();
            }
            java.net.DatagramSocket datagramSocket2 = this.controlSocket;
            if (datagramSocket2 != null) {
                datagramSocket2.close();
            }
            java.lang.Thread thread = this.dataThread;
            if (thread != null) {
                thread.interrupt();
            }
            java.lang.Thread thread2 = this.controlThread;
            if (thread2 != null) {
                thread2.interrupt();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v1 */
    /* JADX WARN: Type inference failed for: r10v10 */
    /* JADX WARN: Type inference failed for: r10v14 */
    /* JADX WARN: Type inference failed for: r10v2, types: [boolean] */
    /* JADX WARN: Type inference failed for: r10v21 */
    /* JADX WARN: Type inference failed for: r10v24 */
    /* JADX WARN: Type inference failed for: r10v27 */
    /* JADX WARN: Type inference failed for: r10v28 */
    /* JADX WARN: Type inference failed for: r10v29 */
    /* JADX WARN: Type inference failed for: r10v30 */
    /* JADX WARN: Type inference failed for: r10v31 */
    /* JADX WARN: Type inference failed for: r10v4 */
    /* JADX WARN: Type inference failed for: r10v5 */
    /* JADX WARN: Type inference failed for: r10v6 */
    /* JADX WARN: Type inference failed for: r10v7 */
    /* JADX WARN: Type inference failed for: r10v8 */
    /* JADX WARN: Type inference failed for: r10v9 */
    /* JADX WARN: Type inference failed for: r3v16 */
    /* JADX WARN: Type inference failed for: r3v17 */
    /* JADX WARN: Type inference failed for: r3v3, types: [com.shilapi.xcertplay.airplay.StreamReceiveStats] */
    /* JADX WARN: Type inference failed for: r3v5 */
    public final void fpRunPayload(java.net.DatagramSocket datagramSocket, com.shilapi.xcertplay.airplay.AudioStream.Listener listener) throws java.lang.Throwable {
        ?? r10;
        ?? r3;
        com.shilapi.xcertplay.airplay.StreamReceiveStats streamReceiveStats;
        ?? r11;
        com.shilapi.xcertplay.airplay.AudioStream.Listener listener2;
        com.shilapi.xcertplay.airplay.StreamReceiveStats streamReceiveStats2;
        java.net.DatagramPacket datagramPacket;
        int i;
        com.shilapi.xcertplay.airplay.StreamReceiveStats streamReceiveStats3;
        com.shilapi.xcertplay.airplay.StreamReceiveStats streamReceiveStats4;
        java.lang.String str;
        java.lang.String str2;
        int i2;
        int i3;
        byte[] bArrCopyOf;
        boolean z;
        com.shilapi.xcertplay.airplay.AudioStream.Listener listener3 = listener;
        try {
            kotlin.Result.Companion companion = kotlin.Result.Companion;
            com.shilapi.xcertplay.airplay.AudioStream audioStream = this;
            android.os.Process.setThreadPriority(-16);
            kotlin.Result.constructor-impl(kotlin.Unit.INSTANCE);
        } catch (java.lang.Throwable th) {
            kotlin.Result.Companion companion2 = kotlin.Result.Companion;
            kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th));
        }
        com.shilapi.xcertplay.airplay.StreamReceiveStats streamReceiveStats5 = new com.shilapi.xcertplay.airplay.StreamReceiveStats("audio type=" + this.streamType, this.onDiagnostic, null, 4, null);
        int i4 = DATAGRAM_BYTES;
        byte[] bArr = new byte[DATAGRAM_BYTES];
        java.net.DatagramPacket datagramPacket2 = new java.net.DatagramPacket(bArr, DATAGRAM_BYTES);
        int i5 = 12;
        byte[] bArr2 = new byte[12];
        com.shilapi.xcertplay.airplay.StreamReceiveStats streamReceiveStats6 = streamReceiveStats5;
        while (!this.closed.get()) {
            try {
                datagramPacket2.setData(bArr, 0, i4);
                try {
                    try {
                        streamReceiveStats6.reading();
                        datagramSocket.receive(datagramPacket2);
                        int length = datagramPacket2.getLength();
                        r11 = 3;
                        streamReceiveStats6.received(length, length >= i5 ? java.lang.Integer.valueOf(((bArr[2] & 255) << 8) | (bArr[3] & 255)) : null, length >= i5 ? java.lang.Integer.valueOf(fpScanU32Be(bArr, 4)) : null);
                        int iIncrementAndGet = this.receivedPackets.incrementAndGet();
                        i = i5;
                        if (length < 36) {
                            byte[] bArrCopyOf2 = java.util.Arrays.copyOf(bArr, length);
                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(bArrCopyOf2, "copyOf(...)");
                            if (iIncrementAndGet == 1) {
                                int i6 = this.streamType;
                                int length2 = bArrCopyOf2.length;
                                java.lang.StringBuilder sb = new java.lang.StringBuilder();
                                sb.append("audio stream type=");
                                sb.append(i6);
                                sb.append(" short packet bytes=");
                                sb.append(length2);
                                com.shilapi.xcertplay.DiagnosticLog.w("xcertplay-usb", sb.toString());
                                r11 = sb;
                            }
                            listener3.onPacket(bArrCopyOf2, null, null, new java.io.IOException("audio packet shorter than RTP header plus tail"));
                            streamReceiveStats6.fpOpProcessed();
                            i5 = i;
                        } else {
                            byte[] bArr3 = null;
                            try {
                                kotlin.collections.ArraysKt.copyInto(bArr, bArr2, 4, length - 8, length);
                                int iFpScanU32Be = fpScanU32Be(bArr, 4);
                                try {
                                    streamReceiveStats = streamReceiveStats6;
                                    datagramPacket = datagramPacket2;
                                    str2 = "xcertplay-usb";
                                    i3 = length;
                                    str = "copyOf(...)";
                                    try {
                                        try {
                                            byte[] bArrFpChachaEnter = com.shilapi.xcertplay.airplay.AirPlayCrypto.INSTANCE.fpChachaEnter(this.key, bArr2, bArr, 12, length - 20, bArr, 4, 8);
                                            byte[] bArr4 = new byte[bArrFpChachaEnter.length + 12];
                                            i = i;
                                            kotlin.collections.ArraysKt.copyInto(bArr, bArr4, 0, 0, i);
                                            kotlin.collections.ArraysKt.copyInto$default(bArrFpChachaEnter, bArr4, 12, 0, 0, 12, (java.lang.Object) null);
                                            int iIncrementAndGet2 = this.decryptedPackets.incrementAndGet();
                                            if (iIncrementAndGet2 <= 3) {
                                                try {
                                                    int i7 = this.streamType;
                                                    int length3 = bArrFpChachaEnter.length;
                                                    byte[] bArrCopyOf3 = java.util.Arrays.copyOf(bArrFpChachaEnter, java.lang.Math.min(bArrFpChachaEnter.length, 16));
                                                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(bArrCopyOf3, str);
                                                    com.shilapi.xcertplay.DiagnosticLog.i(str2, "audio stream type=" + i7 + " packet=" + iIncrementAndGet2 + " sample=" + iFpScanU32Be + " wireBytes=" + i3 + " payloadBytes=" + length3 + " payloadHead=" + toHexString(bArrCopyOf3));
                                                } catch (java.lang.Throwable th2) {
                                                    th = th2;
                                                    streamReceiveStats3 = streamReceiveStats;
                                                    r10 = 1;
                                                    r3 = streamReceiveStats3;
                                                    r3.flush(r10);
                                                    throw th;
                                                }
                                            } else if (iIncrementAndGet2 % 100 == 0) {
                                                com.shilapi.xcertplay.DiagnosticLog.i(str2, "audio stream type=" + this.streamType + " decrypted=" + iIncrementAndGet2 + " authFailures=" + this.authenticationFailures.get());
                                            }
                                            if (listener.needsWireOnSuccess()) {
                                                bArrCopyOf = java.util.Arrays.copyOf(bArr, i3);
                                                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(bArrCopyOf, str);
                                            } else {
                                                bArrCopyOf = EMPTY_WIRE;
                                            }
                                            listener2 = listener;
                                            listener2.onPacket(bArrCopyOf, bArr4, java.lang.Integer.valueOf(iFpScanU32Be), null);
                                            if (this.started) {
                                                z = true;
                                            } else {
                                                r11 = 1;
                                                r11 = 1;
                                                z = true;
                                                try {
                                                    this.started = true;
                                                    listener2.onStarted(iFpScanU32Be);
                                                } catch (java.lang.Throwable th3) {
                                                    th = th3;
                                                }
                                            }
                                            listener2.onRtp(bArr4, iFpScanU32Be);
                                            streamReceiveStats.fpOpProcessed();
                                            r11 = z;
                                            streamReceiveStats = streamReceiveStats;
                                        } catch (java.lang.Exception e) {
                                            e = e;
                                            listener2 = listener;
                                            i2 = 1;
                                            bArr3 = null;
                                            streamReceiveStats4 = streamReceiveStats;
                                            byte[] bArrCopyOf4 = java.util.Arrays.copyOf(bArr, i3);
                                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(bArrCopyOf4, str);
                                            if (this.authenticationFailures.incrementAndGet() == i2) {
                                                com.shilapi.xcertplay.DiagnosticLog.w(str2, "audio stream type=" + this.streamType + " first decrypt failure wire=" + toHexString(bArrCopyOf4), e);
                                            }
                                            listener2.onPacket(bArrCopyOf4, bArr3, java.lang.Integer.valueOf(iFpScanU32Be), e);
                                            streamReceiveStats4.fpOpProcessed();
                                            r11 = i2;
                                            streamReceiveStats = streamReceiveStats4;
                                        }
                                    } catch (java.lang.Throwable th4) {
                                        th = th4;
                                        r11 = 1;
                                        r3 = streamReceiveStats;
                                        r10 = r11;
                                        r3.flush(r10);
                                        throw th;
                                    }
                                } catch (java.lang.Exception e2) {
                                    e = e2;
                                    listener2 = listener3;
                                    streamReceiveStats4 = streamReceiveStats6;
                                    str = "copyOf(...)";
                                    str2 = "xcertplay-usb";
                                    datagramPacket = datagramPacket2;
                                    i2 = 1;
                                    i3 = length;
                                }
                                streamReceiveStats = streamReceiveStats2;
                                listener3 = listener2;
                                i5 = i;
                                datagramPacket2 = datagramPacket;
                                streamReceiveStats6 = streamReceiveStats;
                            } catch (java.lang.Throwable th5) {
                                th = th5;
                                streamReceiveStats3 = streamReceiveStats6;
                            }
                        }
                    } catch (java.lang.Throwable th6) {
                        th = th6;
                        r10 = 1;
                        r3 = streamReceiveStats6;
                        r3.flush(r10);
                        throw th;
                    }
                } catch (java.lang.Exception unused) {
                    listener2 = listener3;
                    streamReceiveStats2 = streamReceiveStats6;
                    r11 = 1;
                    datagramPacket = datagramPacket2;
                    i = i5;
                    if (!this.closed.get()) {
                        if (datagramSocket.isClosed()) {
                            streamReceiveStats = streamReceiveStats2;
                        }
                    }
                    streamReceiveStats2.flush(true);
                    return;
                }
                i4 = DATAGRAM_BYTES;
                streamReceiveStats6 = streamReceiveStats6;
            } catch (java.lang.Throwable th7) {
                th = th7;
            }
        }
        streamReceiveStats6.flush(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void fpOpRunControl(java.net.DatagramSocket datagramSocket) {
        byte[] bArr = new byte[DATAGRAM_BYTES];
        java.net.DatagramPacket datagramPacket = new java.net.DatagramPacket(bArr, DATAGRAM_BYTES);
        while (!this.closed.get()) {
            datagramPacket.setData(bArr, 0, DATAGRAM_BYTES);
            try {
                datagramSocket.receive(datagramPacket);
            } catch (java.lang.Exception unused) {
                if (this.closed.get() || datagramSocket.isClosed()) {
                    return;
                }
            }
        }
    }

    private final java.net.DatagramSocket fpWireAnyEp(com.shilapi.xcertplay.airplay.AirPlayNetworkStack airPlayNetworkStack) {
        return airPlayNetworkStack.openDatagramSocket(java.net.InetAddress.getByName("::"), 0);
    }

    private final int fpScanU32Be(byte[] bArr, int i) {
        return (bArr[i + 3] & 255) | ((bArr[i] & 255) << 24) | ((bArr[i + 1] & 255) << 16) | ((bArr[i + 2] & 255) << 8);
    }

    private final java.lang.String toHexString(byte[] bArr) {
        return kotlin.collections.ArraysKt.joinToString$default(bArr, com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, (java.lang.CharSequence) null, (java.lang.CharSequence) null, 0, (java.lang.CharSequence) null, new kotlin.jvm.functions.Function1() { // from class: com.shilapi.xcertplay.airplay.AudioStream$$ExternalSyntheticLambda0
            public final java.lang.Object invoke(java.lang.Object obj) {
                return com.shilapi.xcertplay.airplay.AudioStream.toHexString$lambda$13(((java.lang.Byte) obj).byteValue());
            }
        }, 30, (java.lang.Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final java.lang.CharSequence toHexString$lambda$13(byte b) {
        java.lang.String str = java.lang.String.format("%02x", java.util.Arrays.copyOf(new java.lang.Object[]{java.lang.Integer.valueOf(b & 255)}, 1));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    /* JADX INFO: compiled from: AudioStream.kt */
    @kotlin.Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0012\n\u0002\b\u0005\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/shilapi/xcertplay/airplay/AudioStream$Companion;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", "TAG", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "DATAGRAM_BYTES", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "AUDIO_RECEIVE_BUFFER_BYTES", "RTP_HEADER_LEN", "TAG_LEN", "NONCE_LEN", "EMPTY_WIRE", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "TAIL_LEN", "FIRST_PACKET_LOG_COUNT", "PACKET_LOG_INTERVAL", "MAX_CONTROL_BIND_ATTEMPTS", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}
