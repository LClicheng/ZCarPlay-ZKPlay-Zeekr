package com.zcplay.ext.cinema;

import java.io.BufferedInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.net.ServerSocket;
import java.net.Socket;
import java.net.SocketException;
import java.net.SocketTimeoutException;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: AirPlayMirrorReceiver.kt */
@Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0012\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u0000 02\u00020\u0001:\u00010B§\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005\u0012`\u0010\b\u001a\\\u0012\u0013\u0012\u00110\n¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\r\u0012\u0013\u0012\u00110\u000e¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\u000f\u0012\u0013\u0012\u00110\u0010¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\u0011\u0012\u0013\u0012\u00110\u0012¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\u0013\u0012\u0004\u0012\u00020\u00070\t\u0012\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00070\u0015\u0012\u0012\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00070\u0005¢\u0006\u0004\b\u0018\u0010\u0019J\u0006\u0010&\u001a\u00020\u000eJ\u0010\u0010'\u001a\u00020\u00072\u0006\u0010(\u001a\u00020\u001dH\u0002J\u0018\u0010)\u001a\u00020\u00072\u0006\u0010*\u001a\u00020+2\u0006\u0010,\u001a\u00020\nH\u0002J \u0010-\u001a\u00020\u00122\u0006\u0010*\u001a\u00020+2\u0006\u0010.\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\u000eH\u0002J\u0006\u0010/\u001a\u00020\u0007R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005X\u0082\u0004¢\u0006\u0002\n\u0000Rh\u0010\b\u001a\\\u0012\u0013\u0012\u00110\n¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\r\u0012\u0013\u0012\u00110\u000e¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\u000f\u0012\u0013\u0012\u00110\u0010¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\u0011\u0012\u0013\u0012\u00110\u0012¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\u0013\u0012\u0004\u0012\u00020\u00070\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00070\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00070\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u001bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u001c\u001a\u0004\u0018\u00010\u001dX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001e\u001a\u0004\u0018\u00010\u001fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010 \u001a\u0004\u0018\u00010!X\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010#\u001a\u00020\u000e2\u0006\u0010\"\u001a\u00020\u000e@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b$\u0010%¨\u00061"}, d2 = {"Lcom/zcplay/ext/cinema/AirPlayMirrorReceiver;", "", "decryptor", "Lcom/zcplay/ext/cinema/MirrorStreamDecryptor;", "onVideoConfig", "Lkotlin/Function1;", "Lcom/zcplay/ext/cinema/MirrorVideoConfig;", "", "onVideoFrame", "Lkotlin/Function4;", "", "Lkotlin/ParameterName;", "name", "annexB", "", "length", "", "ptsUs", "", "isKeyFrame", "onStreamClosed", "Lkotlin/Function0;", "onLog", "", "<init>", "(Lcom/zcplay/ext/cinema/MirrorStreamDecryptor;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function4;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;)V", "running", "Ljava/util/concurrent/atomic/AtomicBoolean;", "serverSocket", "Ljava/net/ServerSocket;", "clientSocket", "Ljava/net/Socket;", "thread", "Ljava/lang/Thread;", "value", "localPort", "getLocalPort", "()I", "start", "acceptAndReadLoop", "ss", "readStream", "input", "Ljava/io/InputStream;", "header", "readFullyOrTimeout", "dst", "stop", "Companion", AirPlayCinemaExtensionPlugin.MODULE_ID}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class AirPlayMirrorReceiver {
    private static final int HEADER_SIZE = 128;
    private static final int MAX_PAYLOAD_BYTES = 16777216;
    private volatile Socket clientSocket;
    private final MirrorStreamDecryptor decryptor;
    private volatile int localPort;
    private final Function1<String, Unit> onLog;
    private final Function0<Unit> onStreamClosed;
    private final Function1<MirrorVideoConfig, Unit> onVideoConfig;
    private final Function4<byte[], Integer, Long, Boolean, Unit> onVideoFrame;
    private final AtomicBoolean running;
    private ServerSocket serverSocket;
    private Thread thread;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final byte[] NAL_START_CODE = {0, 0, 0, 1};
    private static final byte[] HVC1_TAG = {104, 118, 99, 49};

    /* JADX WARN: Multi-variable type inference failed */
    public AirPlayMirrorReceiver(MirrorStreamDecryptor mirrorStreamDecryptor, Function1<? super MirrorVideoConfig, Unit> function1, Function4<? super byte[], ? super Integer, ? super Long, ? super Boolean, Unit> function4, Function0<Unit> function0, Function1<? super String, Unit> function2) {
        Intrinsics.checkNotNullParameter(mirrorStreamDecryptor, "decryptor");
        Intrinsics.checkNotNullParameter(function1, "onVideoConfig");
        Intrinsics.checkNotNullParameter(function4, "onVideoFrame");
        Intrinsics.checkNotNullParameter(function0, "onStreamClosed");
        Intrinsics.checkNotNullParameter(function2, "onLog");
        this.decryptor = mirrorStreamDecryptor;
        this.onVideoConfig = function1;
        this.onVideoFrame = function4;
        this.onStreamClosed = function0;
        this.onLog = function2;
        this.running = new AtomicBoolean(false);
    }

    /* JADX INFO: compiled from: AirPlayMirrorReceiver.kt */
    @Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0007\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\f\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\n\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u0005J\u0016\u0010\r\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u0005J\u0016\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u0005J\u0016\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u000b\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u0005J\u0016\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u000b\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u0005J\u0018\u0010\u0013\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0015\u001a\u00020\b2\u0006\u0010\u0016\u001a\u00020\bJ\u0012\u0010\u0017\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0016\u001a\u00020\bH\u0002J\u0012\u0010\u0018\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0016\u001a\u00020\bH\u0002J0\u0010\u0019\u001a\u00020\u00052\u0006\u0010\u001a\u001a\u00020\b2\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001e\u001a\u00020\u001c2\u0006\u0010\u001f\u001a\u00020\u001cH\u0002J-\u0010 \u001a\u0004\u0018\u00010!2\u0006\u0010\u001a\u001a\u00020\b2\u0006\u0010\"\u001a\u00020\u00052\u0006\u0010#\u001a\u00020\u00052\u0006\u0010$\u001a\u00020!¢\u0006\u0002\u0010%R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006&"}, d2 = {"Lcom/zcplay/ext/cinema/AirPlayMirrorReceiver$Companion;", "", "<init>", "()V", "HEADER_SIZE", "", "MAX_PAYLOAD_BYTES", "NAL_START_CODE", "", "HVC1_TAG", "readLeInt", "buf", "off", "readBeInt", "readBeShort", "readLeLong", "", "readLeFloat", "", "parseConfigPacket", "Lcom/zcplay/ext/cinema/MirrorVideoConfig;", "header128", "payload", "extractAvccAnnexB", "extractHvccAnnexB", "findFourCc", "data", "c0", "", "c1", "c2", "c3", "convertAvccToAnnexBInPlace", "", "offset", "length", "isH265", "([BIIZ)Ljava/lang/Boolean;", AirPlayCinemaExtensionPlugin.MODULE_ID}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final int fpScanLeInt(byte[] bArr, int i) {
            Intrinsics.checkNotNullParameter(bArr, "buf");
            return ((bArr[i + 3] & 255) << 24) | (bArr[i] & 255) | ((bArr[i + 1] & 255) << 8) | ((bArr[i + 2] & 255) << 16);
        }

        public final int fpScanBeInt(byte[] bArr, int i) {
            Intrinsics.checkNotNullParameter(bArr, "buf");
            return (bArr[i + 3] & 255) | ((bArr[i] & 255) << 24) | ((bArr[i + 1] & 255) << 16) | ((bArr[i + 2] & 255) << 8);
        }

        public final int fpScanBeShort(byte[] bArr, int i) {
            Intrinsics.checkNotNullParameter(bArr, "buf");
            return (bArr[i + 1] & 255) | ((bArr[i] & 255) << 8);
        }

        public final long fpScanLeLong(byte[] bArr, int i) {
            Intrinsics.checkNotNullParameter(bArr, "buf");
            long j = 0;
            for (int i2 = 7; -1 < i2; i2--) {
                j = (j << 8) | (((long) bArr[i + i2]) & 255);
            }
            return j;
        }

        public final float fpScanLeFloat(byte[] bArr, int i) {
            Intrinsics.checkNotNullParameter(bArr, "buf");
            return Float.intBitsToFloat(fpScanLeInt(bArr, i));
        }

        /* JADX WARN: Code duplicated, block: B:20:0x004c A[PHI: r3
          0x004c: PHI (r3v49 java.lang.Integer) = (r3v9 java.lang.Integer), (r3v15 java.lang.Integer), (r3v21 java.lang.Integer) binds: [B:19:0x004a, B:27:0x006a, B:34:0x0085] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code duplicated, block: B:43:0x00a7 A[PHI: r3
          0x00a7: PHI (r3v48 java.lang.Integer) = (r3v29 java.lang.Integer), (r3v35 java.lang.Integer) binds: [B:42:0x00a5, B:50:0x00c5] A[DONT_GENERATE, DONT_INLINE]] */
        public final MirrorVideoConfig fpDecodeSpecPacket(byte[] bArr, byte[] bArr2) {
            int iIntValue;
            int iIntValue2;
            Intrinsics.checkNotNullParameter(bArr, "header128");
            Intrinsics.checkNotNullParameter(bArr2, "payload");
            if (bArr.length >= AirPlayMirrorReceiver.HEADER_SIZE && bArr2.length >= 11) {
                int i = bArr[6] & 255;
                boolean z = i == 86 || i == 94;
                Integer numValueOf = Integer.valueOf((int) fpScanLeFloat(bArr, 56));
                int iIntValue3 = numValueOf.intValue();
                if (64 > iIntValue3 || iIntValue3 >= 7681) {
                    numValueOf = null;
                }
                if (numValueOf != null) {
                    iIntValue = numValueOf.intValue();
                } else {
                    numValueOf = Integer.valueOf((int) fpScanLeFloat(bArr, 40));
                    int iIntValue4 = numValueOf.intValue();
                    if (64 > iIntValue4 || iIntValue4 >= 7681) {
                        numValueOf = null;
                    }
                    if (numValueOf != null) {
                        iIntValue = numValueOf.intValue();
                    } else {
                        numValueOf = Integer.valueOf((int) fpScanLeFloat(bArr, 16));
                        int iIntValue5 = numValueOf.intValue();
                        if (64 > iIntValue5 || iIntValue5 >= 7681) {
                            numValueOf = null;
                        }
                        if (numValueOf != null) {
                            iIntValue = numValueOf.intValue();
                        } else {
                            iIntValue = 1920;
                        }
                    }
                }
                int i2 = iIntValue;
                Integer numValueOf2 = Integer.valueOf((int) fpScanLeFloat(bArr, 60));
                int iIntValue6 = numValueOf2.intValue();
                if (64 > iIntValue6 || iIntValue6 >= 4321) {
                    numValueOf2 = null;
                }
                if (numValueOf2 != null) {
                    iIntValue2 = numValueOf2.intValue();
                } else {
                    numValueOf2 = Integer.valueOf((int) fpScanLeFloat(bArr, 44));
                    int iIntValue7 = numValueOf2.intValue();
                    if (64 > iIntValue7 || iIntValue7 >= 4321) {
                        numValueOf2 = null;
                    }
                    if (numValueOf2 != null) {
                        iIntValue2 = numValueOf2.intValue();
                    } else {
                        Integer numValueOf3 = Integer.valueOf((int) fpScanLeFloat(bArr, 20));
                        int iIntValue8 = numValueOf3.intValue();
                        if (64 > iIntValue8 || iIntValue8 >= 4321) {
                            numValueOf3 = null;
                        }
                        iIntValue2 = numValueOf3 != null ? numValueOf3.intValue() : 1080;
                    }
                }
                int i3 = iIntValue2;
                boolean z2 = bArr2.length > 36 && ((bArr2[4] == AirPlayMirrorReceiver.HVC1_TAG[0] && bArr2[5] == AirPlayMirrorReceiver.HVC1_TAG[1] && bArr2[6] == AirPlayMirrorReceiver.HVC1_TAG[2] && bArr2[7] == AirPlayMirrorReceiver.HVC1_TAG[3]) || fpLookupFourCc(bArr2, 'h', 'v', 'c', 'C') >= 0);
                byte[] bArrFpPeelHvccAnnexB = z2 ? fpPeelHvccAnnexB(bArr2) : fpPeelAvccAnnexB(bArr2);
                if (bArrFpPeelHvccAnnexB != null && bArrFpPeelHvccAnnexB.length != 0) {
                    return new MirrorVideoConfig(z2, i2, i3, bArrFpPeelHvccAnnexB, z);
                }
            }
            return null;
        }

        private final byte[] fpPeelAvccAnnexB(byte[] bArr) {
            int iFpScanBeShort;
            int i;
            int iFpScanBeShort2;
            int i2;
            if (bArr.length < 11) {
                return null;
            }
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(AirPlayMirrorReceiver.HEADER_SIZE);
            int iCoerceAtLeast = RangesKt.coerceAtLeast(bArr[5] & 31, 1);
            int i3 = 0;
            int i4 = 6;
            int i5 = 0;
            boolean z = false;
            while (i5 < iCoerceAtLeast) {
                int i6 = i4 + 2;
                if (i6 > bArr.length || (iFpScanBeShort2 = fpScanBeShort(bArr, i4)) <= 0 || (i2 = i6 + iFpScanBeShort2) > bArr.length) {
                    return null;
                }
                byteArrayOutputStream.write(AirPlayMirrorReceiver.NAL_START_CODE);
                byteArrayOutputStream.write(bArr, i6, iFpScanBeShort2);
                i5++;
                z = true;
                i4 = i2;
            }
            if (i4 >= bArr.length) {
                if (z) {
                    return byteArrayOutputStream.toByteArray();
                }
                return null;
            }
            int i7 = i4 + 1;
            int i8 = bArr[i4] & 255;
            while (i3 < i8) {
                int i9 = i7 + 2;
                if (i9 > bArr.length || (iFpScanBeShort = fpScanBeShort(bArr, i7)) <= 0 || (i = i9 + iFpScanBeShort) > bArr.length) {
                    return null;
                }
                byteArrayOutputStream.write(AirPlayMirrorReceiver.NAL_START_CODE);
                byteArrayOutputStream.write(bArr, i9, iFpScanBeShort);
                i3++;
                i7 = i;
            }
            if (byteArrayOutputStream.size() > 0) {
                return byteArrayOutputStream.toByteArray();
            }
            return null;
        }

        private final byte[] fpPeelHvccAnnexB(byte[] bArr) {
            byte[] bArr2;
            int iFpScanBeShort;
            int i;
            int i2;
            byte[] bArr3;
            int iFpLookupFourCc = fpLookupFourCc(bArr, 'h', 'v', 'c', 'C');
            byte[] bArr4 = null;
            if (iFpLookupFourCc < 0 || (i2 = iFpLookupFourCc + 26) >= bArr.length) {
                bArr2 = null;
            } else {
                int i3 = bArr[i2] & 255;
                int i4 = iFpLookupFourCc + 27;
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(256);
                int i5 = 0;
                while (true) {
                    if (i5 < i3) {
                        int i6 = i4 + 3;
                        if (i6 <= bArr.length) {
                            int i7 = bArr[i4] & 63;
                            int iFpScanBeShort2 = fpScanBeShort(bArr, i4 + 1);
                            boolean z = i7 == 32 || i7 == 33 || i7 == 34;
                            int i8 = 0;
                            while (true) {
                                if (i8 < iFpScanBeShort2) {
                                    int i9 = i6 + 2;
                                    if (i9 > bArr.length) {
                                        return byteArrayOutputStream.size() > 0 ? byteArrayOutputStream.toByteArray() : bArr4;
                                    }
                                    int iFpScanBeShort3 = fpScanBeShort(bArr, i6);
                                    if (iFpScanBeShort3 > 0) {
                                        i6 = i9 + iFpScanBeShort3;
                                        bArr3 = bArr4;
                                        if (i6 <= bArr.length) {
                                            if (z) {
                                                byteArrayOutputStream.write(AirPlayMirrorReceiver.NAL_START_CODE);
                                                byteArrayOutputStream.write(bArr, i9, iFpScanBeShort3);
                                            }
                                            i8++;
                                            bArr4 = bArr3;
                                        }
                                    } else {
                                        bArr3 = bArr4;
                                    }
                                    return byteArrayOutputStream.size() > 0 ? byteArrayOutputStream.toByteArray() : bArr3;
                                }
                                i5++;
                                i4 = i6;
                            }
                        }
                    }
                    bArr2 = bArr4;
                    if (byteArrayOutputStream.size() > 0) {
                        return byteArrayOutputStream.toByteArray();
                    }
                }
            }
            if (122 > bArr.length) {
                return bArr2;
            }
            ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream(256);
            int[] iArr = {32, 33, 34};
            int i10 = 117;
            for (int i11 = 0; i11 < 3; i11++) {
                int i12 = iArr[i11];
                if (i10 + 5 > bArr.length) {
                    return bArr2;
                }
                int i13 = bArr[i10] & 63;
                int iFpScanBeShort4 = fpScanBeShort(bArr, i10 + 1);
                if (i13 != i12 || iFpScanBeShort4 <= 0) {
                    return bArr2;
                }
                i10 += 3;
                int i14 = 0;
                while (i14 < iFpScanBeShort4) {
                    int i15 = i10 + 2;
                    if (i15 > bArr.length || (iFpScanBeShort = fpScanBeShort(bArr, i10)) <= 0 || (i = i15 + iFpScanBeShort) > bArr.length) {
                        return bArr2;
                    }
                    byteArrayOutputStream2.write(AirPlayMirrorReceiver.NAL_START_CODE);
                    byteArrayOutputStream2.write(bArr, i15, iFpScanBeShort);
                    i14++;
                    i10 = i;
                }
            }
            return byteArrayOutputStream2.size() > 0 ? byteArrayOutputStream2.toByteArray() : bArr2;
        }

        private final int fpLookupFourCc(byte[] bArr, char c, char c2, char c3, char c4) {
            byte b = (byte) c;
            byte b2 = (byte) c2;
            byte b3 = (byte) c3;
            byte b4 = (byte) c4;
            int length = bArr.length - 4;
            for (int i = 0; i <= length; i++) {
                if (bArr[i] == b && bArr[i + 1] == b2 && bArr[i + 2] == b3 && bArr[i + 3] == b4) {
                    return i;
                }
            }
            return -1;
        }

        /* JADX WARN: Code duplicated, block: B:24:0x004d  */
        public final Boolean fpAdaptAvccToAnnexBInPlace(byte[] bArr, int i, int i2, boolean z) {
            int i3;
            int iFpScanBeInt;
            Intrinsics.checkNotNullParameter(bArr, "data");
            int i4 = 0;
            boolean z2 = false;
            while (i4 < i2) {
                int i5 = i4 + 4;
                if (i5 > i2 || (iFpScanBeInt = fpScanBeInt(bArr, (i3 = i + i4))) <= 0 || iFpScanBeInt > (i2 - i4) - 4) {
                    return null;
                }
                bArr[i3] = 0;
                bArr[i3 + 1] = 0;
                bArr[i3 + 2] = 0;
                bArr[i3 + 3] = 1;
                byte b = bArr[i + i5];
                int i6 = b & 255;
                if ((b & 128) != 0) {
                    return null;
                }
                if (z) {
                    int i7 = (i6 >>> 1) & 63;
                    if (16 <= i7 && i7 < 22) {
                        z2 = true;
                    }
                } else if ((b & 31) == 5) {
                    z2 = true;
                }
                i4 = i5 + iFpScanBeInt;
            }
            if (i4 == i2) {
                return Boolean.valueOf(z2);
            }
            return null;
        }
    }

    public final int getLocalPort() {
        return this.localPort;
    }

    public final int start() throws SocketException {
        if (!this.running.compareAndSet(false, true)) {
            return this.localPort;
        }
        final ServerSocket serverSocket = new ServerSocket(0);
        serverSocket.setReuseAddress(true);
        serverSocket.setSoTimeout(1000);
        this.serverSocket = serverSocket;
        this.localPort = serverSocket.getLocalPort();
        Thread thread = new Thread(new Runnable() { // from class: com.zcplay.ext.cinema.AirPlayMirrorReceiver$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() throws IOException {
                this.f$0.fpAcceptAndScanLoop(serverSocket);
            }
        }, "ZkCinema-Mirror-" + this.localPort);
        thread.setDaemon(true);
        thread.setPriority(RangesKt.coerceAtLeast(4, 1));
        thread.start();
        this.thread = thread;
        return this.localPort;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void fpAcceptAndScanLoop(ServerSocket serverSocket) throws IOException {
        Unit unit;
        boolean andSet;
        Unit unit2;
        Unit unit3;
        Unit unit4;
        try {
            try {
                while (true) {
                    try {
                        if (!this.running.get() || serverSocket.isClosed()) {
                            break;
                        }
                        try {
                            Socket socketAccept = serverSocket.accept();
                            this.clientSocket = socketAccept;
                            Socket socket = socketAccept;
                            try {
                                if (this.running.get()) {
                                    socketAccept.setTcpNoDelay(true);
                                    socketAccept.setKeepAlive(true);
                                    socketAccept.setSoTimeout(5000);
                                    BufferedInputStream bufferedInputStream = new BufferedInputStream(socketAccept.getInputStream(), 65536);
                                    byte[] bArr = new byte[HEADER_SIZE];
                                    try {
                                        new DataInputStream(bufferedInputStream).readFully(bArr);
                                        int iFpScanLeInt = INSTANCE.fpScanLeInt(bArr, 0);
                                        if (iFpScanLeInt >= 0 && iFpScanLeInt < 16777217) {
                                            this.onLog.invoke("Mirror TCP first header from " + socketAccept.getInetAddress().getHostAddress());
                                            fpScanStream(bufferedInputStream, bArr);
                                            CloseableKt.closeFinally(socket, (Throwable) null);
                                            Result.Companion companion = Result.Companion;
                                            Socket socket2 = this.clientSocket;
                                            if (socket2 != null) {
                                                socket2.close();
                                                unit4 = Unit.INSTANCE;
                                            } else {
                                                unit4 = null;
                                            }
                                            Result.constructor-impl(unit4);
                                            Result.Companion companion2 = Result.Companion;
                                            serverSocket.close();
                                            Result.constructor-impl(Unit.INSTANCE);
                                            this.clientSocket = null;
                                            if (!this.running.getAndSet(false)) {
                                                return;
                                            }
                                        }
                                    } catch (IOException unused) {
                                        if (this.running.get()) {
                                            this.onLog.invoke("Mirror probe ended before first header; still listening");
                                        }
                                    }
                                    Unit unit5 = Unit.INSTANCE;
                                    CloseableKt.closeFinally(socket, (Throwable) null);
                                    this.clientSocket = null;
                                } else {
                                    CloseableKt.closeFinally(socket, (Throwable) null);
                                    Result.Companion companion3 = Result.Companion;
                                    Socket socket3 = this.clientSocket;
                                    if (socket3 != null) {
                                        socket3.close();
                                        unit3 = Unit.INSTANCE;
                                    } else {
                                        unit3 = null;
                                    }
                                    Result.constructor-impl(unit3);
                                    Result.Companion companion4 = Result.Companion;
                                    serverSocket.close();
                                    Result.constructor-impl(Unit.INSTANCE);
                                    this.clientSocket = null;
                                    if (!this.running.getAndSet(false)) {
                                        return;
                                    }
                                }
                            } catch (Throwable th) {
                                try {
                                    throw th;
                                } catch (Throwable th2) {
                                    CloseableKt.closeFinally(socket, th);
                                    throw th2;
                                }
                            }
                        } catch (SocketTimeoutException unused2) {
                        }
                    } catch (Throwable th3) {
                        try {
                            if (this.running.get()) {
                                this.onLog.invoke("Mirror TCP stopped: " + th3.getClass().getSimpleName() + ": " + th3.getMessage());
                            }
                            if (!andSet) {
                                return;
                            }
                        } finally {
                            try {
                                Result.Companion companion5 = Result.Companion;
                                Socket socket4 = this.clientSocket;
                                if (socket4 != null) {
                                    socket4.close();
                                    unit = Unit.INSTANCE;
                                } else {
                                    unit = null;
                                }
                                Result.constructor-impl(unit);
                            } catch (Throwable th4) {
                                Result.Companion companion6 = Result.Companion;
                                Result.constructor-impl(ResultKt.createFailure(th4));
                            }
                            try {
                                Result.Companion companion7 = Result.Companion;
                                serverSocket.close();
                                Result.constructor-impl(Unit.INSTANCE);
                            } catch (Throwable th5) {
                                Result.Companion companion8 = Result.Companion;
                                Result.constructor-impl(ResultKt.createFailure(th5));
                            }
                            this.clientSocket = null;
                            if (this.running.getAndSet(false)) {
                                this.onStreamClosed.invoke();
                            }
                        }
                    }
                }
                Result.Companion companion9 = Result.Companion;
                AirPlayMirrorReceiver airPlayMirrorReceiver = this;
                Socket socket5 = this.clientSocket;
                if (socket5 != null) {
                    socket5.close();
                    unit2 = Unit.INSTANCE;
                } else {
                    unit2 = null;
                }
                Result.constructor-impl(unit2);
            } catch (Throwable th6) {
                Result.Companion companion10 = Result.Companion;
                Result.constructor-impl(ResultKt.createFailure(th6));
            }
            Result.Companion companion11 = Result.Companion;
            AirPlayMirrorReceiver airPlayMirrorReceiver2 = this;
            serverSocket.close();
            Result.constructor-impl(Unit.INSTANCE);
        } catch (Throwable th7) {
            Result.Companion companion12 = Result.Companion;
            Result.constructor-impl(ResultKt.createFailure(th7));
        }
        this.clientSocket = null;
        if (!this.running.getAndSet(false)) {
        }
    }

    private final void fpScanStream(InputStream inputStream, byte[] bArr) {
        long jNanoTime;
        int i;
        byte[] bArr2 = new byte[131072];
        byte[] bArr3 = new byte[131072];
        boolean z = true;
        int i2 = 0;
        long j = -1;
        int i3 = 1;
        boolean zFpVerifyH265 = false;
        byte[] bArrFpFetchCsdAnnexB = null;
        while (this.running.get()) {
            if (i3 == 0 && !fpScanFullyOrDeadline(inputStream, bArr, HEADER_SIZE)) {
                return;
            }
            Companion companion = INSTANCE;
            int iFpScanLeInt = companion.fpScanLeInt(bArr, i2);
            if (iFpScanLeInt < 0 || iFpScanLeInt > 16777216) {
                this.onLog.invoke("Mirror invalid payloadSize=" + iFpScanLeInt + ", closing stream");
                return;
            }
            if (iFpScanLeInt > bArr2.length) {
                bArr2 = new byte[iFpScanLeInt];
            }
            bArr2 = bArr2;
            if (iFpScanLeInt > 0 && !fpScanFullyOrDeadline(inputStream, bArr2, iFpScanLeInt)) {
                return;
            }
            int i4 = bArr[4] & 255;
            long jFpScanLeLong = companion.fpScanLeLong(bArr, 8);
            if (jFpScanLeLong != 0) {
                long j2 = (((jFpScanLeLong >>> 32) & 4294967295L) * 1000000) + (((jFpScanLeLong & 4294967295L) * 1000000) >>> 32);
                long j3 = j < 0 ? j2 : j;
                jNanoTime = RangesKt.coerceAtLeast(j2 - j3, 0L);
                j = j3;
            } else {
                jNanoTime = System.nanoTime() / 1000;
            }
            if (i4 == 0) {
                if (iFpScanLeInt != 0) {
                    int length = bArrFpFetchCsdAnnexB != null ? bArrFpFetchCsdAnnexB.length : 0;
                    int i5 = length + iFpScanLeInt;
                    if (i5 > bArr3.length) {
                        bArr3 = new byte[i5 + 4096];
                    }
                    i = 0;
                    if (bArrFpFetchCsdAnnexB != null) {
                        System.arraycopy(bArrFpFetchCsdAnnexB, 0, bArr3, 0, length);
                        bArrFpFetchCsdAnnexB = null;
                    }
                    int i6 = length;
                    this.decryptor.decrypt(bArr2, 0, iFpScanLeInt, bArr3, i6);
                    Boolean boolFpAdaptAvccToAnnexBInPlace = companion.fpAdaptAvccToAnnexBInPlace(bArr3, i6, iFpScanLeInt, zFpVerifyH265);
                    if (boolFpAdaptAvccToAnnexBInPlace != null) {
                        this.onVideoFrame.invoke(bArr3, Integer.valueOf(i5), Long.valueOf(jNanoTime), boolFpAdaptAvccToAnnexBInPlace);
                    }
                }
                i2 = i;
                i3 = i2;
                z = true;
            } else if (i4 == z) {
                byte[] bArrCopyOf = Arrays.copyOf(bArr2, iFpScanLeInt);
                Intrinsics.checkNotNullExpressionValue(bArrCopyOf, "copyOf(...)");
                MirrorVideoConfig mirrorVideoConfigFpDecodeSpecPacket = companion.fpDecodeSpecPacket(bArr, bArrCopyOf);
                if (mirrorVideoConfigFpDecodeSpecPacket != null) {
                    zFpVerifyH265 = mirrorVideoConfigFpDecodeSpecPacket.fpVerifyH265();
                    bArrFpFetchCsdAnnexB = mirrorVideoConfigFpDecodeSpecPacket.fpFetchCsdAnnexB();
                    this.onVideoConfig.invoke(mirrorVideoConfigFpDecodeSpecPacket);
                    i2 = 0;
                    i3 = 0;
                }
            }
            i = 0;
            i2 = i;
            i3 = i2;
            z = true;
        }
    }

    private final boolean fpScanFullyOrDeadline(InputStream inputStream, byte[] bArr, int i) throws IOException {
        int i2 = 0;
        while (i2 < i && this.running.get()) {
            try {
                int i3 = inputStream.read(bArr, i2, i - i2);
                if (i3 < 0) {
                    throw new EOFException("Mirror stream EOF");
                }
                i2 += i3;
            } catch (SocketTimeoutException unused) {
            }
        }
        return i2 == i;
    }

    public final void stop() {
        Unit unit;
        Unit unit2;
        this.running.set(false);
        try {
            Result.Companion companion = Result.Companion;
            AirPlayMirrorReceiver airPlayMirrorReceiver = this;
            Socket socket = this.clientSocket;
            if (socket != null) {
                socket.close();
                unit2 = Unit.INSTANCE;
            } else {
                unit2 = null;
            }
            Result.constructor-impl(unit2);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            Result.constructor-impl(ResultKt.createFailure(th));
        }
        try {
            Result.Companion companion3 = Result.Companion;
            AirPlayMirrorReceiver airPlayMirrorReceiver2 = this;
            ServerSocket serverSocket = this.serverSocket;
            if (serverSocket != null) {
                serverSocket.close();
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            Result.constructor-impl(unit);
        } catch (Throwable th2) {
            Result.Companion companion4 = Result.Companion;
            Result.constructor-impl(ResultKt.createFailure(th2));
        }
        this.clientSocket = null;
        this.serverSocket = null;
        Thread thread = this.thread;
        if (thread != null) {
            thread.interrupt();
        }
        this.thread = null;
        this.localPort = 0;
    }
}
