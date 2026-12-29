package com.zcplay.ext.cinema;

import java.lang.reflect.Method;

/* JADX INFO: compiled from: D8$$SyntheticClass */
public final /* synthetic */ class CinemaTheme$$ExternalSyntheticBackport0 {
    public static /* synthetic */ int m(Method method) {
        return method.getParameterTypes().length;
    }

    public static /* synthetic */ long m(long j, long j2) {
        if (j2 < 0) {
            return (j ^ Long.MIN_VALUE) < (j2 ^ Long.MIN_VALUE) ? 0L : 1L;
        }
        if (j >= 0) {
            return j / j2;
        }
        long j3 = ((j >>> 1) / j2) << 1;
        return j3 + ((long) (((j - (j3 * j2)) ^ Long.MIN_VALUE) < (j2 ^ Long.MIN_VALUE) ? 0 : 1));
    }

    public static /* synthetic */ String m(long j, int i) {
        if (j == 0) {
            return "0";
        }
        if (j > 0) {
            return Long.toString(j, i);
        }
        if (i < 2 || i > 36) {
            i = 10;
        }
        int i2 = 64;
        char[] cArr = new char[64];
        int i3 = i - 1;
        if ((i & i3) == 0) {
            int iNumberOfTrailingZeros = Integer.numberOfTrailingZeros(i);
            do {
                i2--;
                cArr[i2] = Character.forDigit(((int) j) & i3, i);
                j >>>= iNumberOfTrailingZeros;
            } while (j != 0);
        } else {
            long jM = (i & 1) == 0 ? (j >>> 1) / ((long) (i >>> 1)) : m(j, i);
            long j2 = i;
            cArr[63] = Character.forDigit((int) (j - (jM * j2)), i);
            i2 = 63;
            while (jM > 0) {
                i2--;
                cArr[i2] = Character.forDigit((int) (jM % j2), i);
                jM /= j2;
            }
        }
        return new String(cArr, i2, 64 - i2);
    }
}
