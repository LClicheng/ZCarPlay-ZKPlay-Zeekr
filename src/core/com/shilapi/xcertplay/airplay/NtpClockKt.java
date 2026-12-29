package com.shilapi.xcertplay.airplay;

/* JADX INFO: compiled from: NtpClock.kt */
@kotlin.Metadata(d1 = {"\u0000&\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u001a\u0010\u0010\u0006\u001a\u00020\u00012\u0006\u0010\u0007\u001a\u00020\u0001H\u0002\u001a\b\u0010\b\u001a\u00020\u0003H\u0002\u001a\u0010\u0010\t\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u0001H\u0002\u001a\u0010\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u0003H\u0002\u001a\u0018\u0010\u000e\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u0010H\u0002\u001a \u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\u0010H\u0002\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u0016\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003X\u0082\u0004¢\u0006\u0002\n\u0000\"\u0016\u0010\u0005\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"NTP_EPOCH_OFFSET", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "TWO32", "Ljava/math/BigInteger;", "kotlin.jvm.PlatformType", "NANOS_PER_SECOND", "wallClockNtpOffsetNs", "monoNs", "ntp64Now", "ntpFromNanos", "ns", "ntpBytes", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "value", "readNtp", "offset", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "writeU16Be", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "target", "shared"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class NtpClockKt {
    private static final long NTP_EPOCH_OFFSET = 2208988800L;
    private static final java.math.BigInteger TWO32 = java.math.BigInteger.ONE.shiftLeft(32);
    private static final java.math.BigInteger NANOS_PER_SECOND = java.math.BigInteger.valueOf(1000000000);

    /* JADX INFO: Access modifiers changed from: private */
    public static final long fpOpWallClockNtpOffsetNs(long j) {
        return fpOpNtp64Now().and(java.math.BigInteger.ONE.shiftLeft(64).subtract(java.math.BigInteger.ONE)).multiply(NANOS_PER_SECOND).shiftRight(32).subtract(java.math.BigInteger.valueOf(j)).longValue();
    }

    private static final java.math.BigInteger fpOpNtp64Now() {
        double dCurrentTimeMillis = (java.lang.System.currentTimeMillis() / 1000.0d) + NTP_EPOCH_OFFSET;
        long jFloor = (long) java.lang.Math.floor(dCurrentTimeMillis);
        java.math.BigInteger bigIntegerOr = java.math.BigInteger.valueOf(jFloor).shiftLeft(32).or(java.math.BigInteger.valueOf((long) java.lang.Math.floor((dCurrentTimeMillis - jFloor) * TWO32.doubleValue())));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(bigIntegerOr, "or(...)");
        return bigIntegerOr;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final java.math.BigInteger fpOpNtpFromNanos(long j) {
        java.math.BigInteger bigIntegerOr = java.math.BigInteger.valueOf(java.lang.Math.floorDiv(j, 1000000000L)).shiftLeft(32).or(java.math.BigInteger.valueOf(java.lang.Math.floorMod(j, 1000000000L)).shiftLeft(32).divide(NANOS_PER_SECOND));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(bigIntegerOr, "or(...)");
        return bigIntegerOr;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final byte[] fpOpNtpBytes(java.math.BigInteger bigInteger) {
        byte[] byteArray = bigInteger.and(java.math.BigInteger.ONE.shiftLeft(64).subtract(java.math.BigInteger.ONE)).toByteArray();
        byte[] bArr = new byte[8];
        if (byteArray.length > 8) {
            kotlin.jvm.internal.Intrinsics.checkNotNull(byteArray);
            byteArray = kotlin.collections.ArraysKt.copyOfRange(byteArray, byteArray.length - 8, byteArray.length);
        }
        byte[] bArr2 = byteArray;
        kotlin.jvm.internal.Intrinsics.checkNotNull(bArr2);
        kotlin.collections.ArraysKt.copyInto$default(bArr2, bArr, 8 - bArr2.length, 0, 0, 12, (java.lang.Object) null);
        return bArr;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final java.math.BigInteger fpScanNtp(byte[] bArr, int i) {
        return new java.math.BigInteger(1, kotlin.collections.ArraysKt.copyOfRange(bArr, i, i + 8));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void fpEmitU16Be(byte[] bArr, int i, int i2) {
        bArr[i] = (byte) ((i2 >>> 8) & 255);
        bArr[i + 1] = (byte) (i2 & 255);
    }
}
