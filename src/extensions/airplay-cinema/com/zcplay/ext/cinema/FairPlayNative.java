package com.zcplay.ext.cinema;

import java.io.File;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.CharsKt;

/* JADX INFO: compiled from: FairPlayNative.kt */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0012\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\u0011\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\t\u0010\u001a\u001a\u00020\u0005H\u0087 J\u0013\u0010\u001b\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u001c\u001a\u00020\u0015H\u0087 J\u0013\u0010\u001d\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u001e\u001a\u00020\u0015H\u0087 J\u001b\u0010\u001f\u001a\u0004\u0018\u00010\u00152\u0006\u0010 \u001a\u00020\u00152\u0006\u0010!\u001a\u00020\u0015H\u0087 J&\u0010\"\u001a\u00020\t2\b\u0010#\u001a\u0004\u0018\u00010$2\u0014\b\u0002\u0010%\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020'0&J\u0010\u0010(\u001a\u0004\u0018\u00010\u00152\u0006\u0010)\u001a\u00020\u0015J\u0010\u0010*\u001a\u0004\u0018\u00010\u00152\u0006\u0010)\u001a\u00020\u0015J\u0018\u0010+\u001a\u0004\u0018\u00010\u00152\u0006\u0010 \u001a\u00020\u00152\u0006\u0010!\u001a\u00020\u0015J\u0010\u00100\u001a\u00020\u00152\u0006\u00101\u001a\u00020\u0010H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\b\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\b\b\u0010\nR\u0014\u0010\u000b\u001a\u00020\f8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000eR\u0014\u0010\u000f\u001a\u00020\u00108@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012R0\u0010\u0013\u001a\u0018\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u0015\u0012\u0006\u0012\u0004\u0018\u00010\u0015\u0018\u00010\u0014X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\u000e\u0010,\u001a\u00020\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010-\u001a\b\u0012\u0004\u0012\u00020\u00150.X\u0082\u0004¢\u0006\u0004\n\u0002\u0010/¨\u00062"}, d2 = {"Lcom/zcplay/ext/cinema/FairPlayNative;", "", "<init>", "()V", "EXPECTED_API_VERSION", "", "linker", "Lcom/zcplay/ext/cinema/CinemaMirrorLinker;", "isLoaded", "", "()Z", "mirrorState", "Lcom/zcplay/ext/cinema/MirrorLibraryState;", "getMirrorState$ext_airplay_cinema", "()Lcom/zcplay/ext/cinema/MirrorLibraryState;", "loadDetail", "", "getLoadDetail$ext_airplay_cinema", "()Ljava/lang/String;", "testDecryptOverride", "Lkotlin/Function2;", "", "getTestDecryptOverride$ext_airplay_cinema", "()Lkotlin/jvm/functions/Function2;", "setTestDecryptOverride$ext_airplay_cinema", "(Lkotlin/jvm/functions/Function2;)V", "nativeApiVersion", "nativeSetup", "req16", "nativeHandshake", "req164", "nativeDecryptKey", "keymsg164", "ekey72", "ensureLoaded", "nativeLibDir", "Ljava/io/File;", "onLog", "Lkotlin/Function1;", "", "handleSetup", "req", "handleHandshake", "decryptAesKey", "STAGE2_HEADER", "STAGE1_REPLIES", "", "[[B", "hexToBytes", "hex", AirPlayCinemaExtensionPlugin.MODULE_ID}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class FairPlayNative {
    public static final int EXPECTED_API_VERSION = 1;
    public static final FairPlayNative INSTANCE;
    private static final byte[][] STAGE1_REPLIES;
    private static final byte[] STAGE2_HEADER;
    private static final CinemaMirrorLinker linker;
    private static volatile Function2<? super byte[], ? super byte[], byte[]> testDecryptOverride;

    @JvmStatic
    public static final native int nativeApiVersion();

    @JvmStatic
    public static final native byte[] nativeDecryptKey(byte[] keymsg164, byte[] ekey72);

    @JvmStatic
    public static final native byte[] nativeHandshake(byte[] req164);

    @JvmStatic
    public static final native byte[] nativeSetup(byte[] req16);

    private FairPlayNative() {
    }

    static {
        FairPlayNative fairPlayNative = new FairPlayNative();
        INSTANCE = fairPlayNative;
        linker = new CinemaMirrorLinker(new Function1() { // from class: com.zcplay.ext.cinema.FairPlayNative$$ExternalSyntheticLambda0
            public final Object invoke(Object obj) {
                return FairPlayNative.linker$lambda$0((String) obj);
            }
        }, new Function1() { // from class: com.zcplay.ext.cinema.FairPlayNative$$ExternalSyntheticLambda1
            public final Object invoke(Object obj) {
                return FairPlayNative.linker$lambda$1((String) obj);
            }
        }, new Function0() { // from class: com.zcplay.ext.cinema.FairPlayNative$$ExternalSyntheticLambda2
            public final Object invoke() {
                return Integer.valueOf(FairPlayNative.nativeApiVersion());
            }
        });
        STAGE2_HEADER = new byte[]{70, 80, 76, 89, 3, 1, 4, 0, 0, 0, 0, 20};
        STAGE1_REPLIES = new byte[][]{fairPlayNative.fpOpHexToBytes("46504c59030102000000008202000f9f3f9e0a2521dbdf312ab2bfb29e8d232b6376a8c818701d22ae93d82737feaf9db4fdf41c2dba9d1f49caaabf6591ac1f7bc6f7e0663d21afe01565953eab81f418ceed095adb7c3d0e254909a79831d49c3982973434facb42c63a1cd911a6fe941a8a6d4a743b46c3a7649e44c78955e49d8155009549c4e2f7a3f6d5ba"), fairPlayNative.fpOpHexToBytes("46504c5903010200000000820201cf32a25714b2524f8aa0ad7af164e37bcf4424e200047efc0ad67afcd95ded1c2730bb591b962ed63a9c4ded88ba8fc78de64d91ccfd5c7b56da88e31f5cceafc7431995a01665a54e1939d25b94db64b9e45d8d063e1e6af07e9656162b0efa404275ea5a44d9591c7256b9fbe6513898b80227721988571650942ad946688a"), fairPlayNative.fpOpHexToBytes("46504c5903010200000000820202c169a352eeed35b18cdd9c58d64f16c1519a89eb5317bd0d4336cd68f638ff9d016a5b52b7fa9216b2b65482c78444118121a2c7fed83db7119e9182aad7d18c7063e2a457555910af9e0efc76347d164043807f581ee4fbe42ca9dedc1b5eb2a3aa3d2ecd59e7eee70b3629f22afd161d877353ddb99adc8e07006e56f850ce"), fairPlayNative.fpOpHexToBytes("46504c59030102000000008202039001e1727e0f57f9f5880db104a6257a23f5cfff1abbe1e93045251afb97eb9fc0011ebe0f3a81df5b691d76acb2f7a5c708e3d328f56bb39dbde5f29c8a17f481487e3ae863c678325422e6f78e166d18aa7fd636258bce28726f661f738893ce44311e4be6c0535193e5ef72e8686233729c227d820c999445d89246c8c359")};
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit linker$lambda$0(String str) {
        Intrinsics.checkNotNullParameter(str, "it");
        System.load(str);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit linker$lambda$1(String str) {
        Intrinsics.checkNotNullParameter(str, "it");
        System.loadLibrary(str);
        return Unit.INSTANCE;
    }

    public final boolean isLoaded() {
        return linker.getState() == MirrorLibraryState.READY;
    }

    public final MirrorLibraryState getMirrorState$ext_airplay_cinema() {
        return linker.getState();
    }

    public final String getLoadDetail$ext_airplay_cinema() {
        return linker.getDetail();
    }

    public final Function2<byte[], byte[], byte[]> getTestDecryptOverride$ext_airplay_cinema() {
        return testDecryptOverride;
    }

    public final void setTestDecryptOverride$ext_airplay_cinema(Function2<? super byte[], ? super byte[], byte[]> function2) {
        testDecryptOverride = function2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ boolean ensureLoaded$default(FairPlayNative fairPlayNative, File file, Function1 function1, int i, Object obj) {
        if ((i & 2) != 0) {
            function1 = new Function1() { // from class: com.zcplay.ext.cinema.FairPlayNative$$ExternalSyntheticLambda3
                public final Object invoke(Object obj2) {
                    return FairPlayNative.ensureLoaded$lambda$3((String) obj2);
                }
            };
        }
        return fairPlayNative.ensureLoaded(file, function1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ensureLoaded$lambda$3(String str) {
        Intrinsics.checkNotNullParameter(str, "it");
        return Unit.INSTANCE;
    }

    public final boolean ensureLoaded(File nativeLibDir, Function1<? super String, Unit> onLog) {
        Intrinsics.checkNotNullParameter(onLog, "onLog");
        return linker.ensureLoaded(nativeLibDir, onLog);
    }

    public final byte[] handleSetup(byte[] req) {
        int i;
        Intrinsics.checkNotNullParameter(req, "req");
        if (req.length != 16) {
            return null;
        }
        if (isLoaded()) {
            return nativeSetup(req);
        }
        if ((req[4] & 255) != 3 || (i = req[14] & 255) < 0 || i >= 4) {
            return null;
        }
        byte[] bArr = STAGE1_REPLIES[i];
        byte[] bArrCopyOf = Arrays.copyOf(bArr, bArr.length);
        Intrinsics.checkNotNullExpressionValue(bArrCopyOf, "copyOf(...)");
        return bArrCopyOf;
    }

    public final byte[] fpProcessHandshake(byte[] bArr) {
        int i;
        Intrinsics.checkNotNullParameter(bArr, "req");
        if (bArr.length != 164) {
            return null;
        }
        if (isLoaded()) {
            return nativeHandshake(bArr);
        }
        if ((bArr[4] & 255) != 3 || (i = bArr[12] & 255) < 0 || i >= 4) {
            return null;
        }
        byte[] bArr2 = new byte[32];
        System.arraycopy(STAGE2_HEADER, 0, bArr2, 0, 12);
        System.arraycopy(bArr, 144, bArr2, 12, 20);
        return bArr2;
    }

    public final byte[] fpDecipherAesTok(byte[] bArr, byte[] bArr2) {
        Intrinsics.checkNotNullParameter(bArr, "keymsg164");
        Intrinsics.checkNotNullParameter(bArr2, "ekey72");
        if (bArr.length != 164 || bArr2.length != 72) {
            return null;
        }
        Function2<? super byte[], ? super byte[], byte[]> function2 = testDecryptOverride;
        if (function2 != null) {
            return (byte[]) function2.invoke(bArr, bArr2);
        }
        if (isLoaded()) {
            return nativeDecryptKey(bArr, bArr2);
        }
        return null;
    }

    private final byte[] fpOpHexToBytes(String str) {
        int length = str.length() / 2;
        byte[] bArr = new byte[length];
        for (int i = 0; i < length; i++) {
            int i2 = i * 2;
            String strSubstring = str.substring(i2, i2 + 2);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            bArr[i] = (byte) Integer.parseInt(strSubstring, CharsKt.checkRadix(16));
        }
        return bArr;
    }
}
