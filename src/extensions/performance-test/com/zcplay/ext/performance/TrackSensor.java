package com.zcplay.ext.performance;

import android.os.IBinder;
import android.os.Parcel;
import java.io.ByteArrayOutputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;

/* JADX INFO: compiled from: Sampling.kt */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\t¢\u0006\u0002\u0010\u001bJ\u000e\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\tJ\u0017\u0010\u001f\u001a\u0004\u0018\u00010 2\b\u0010!\u001a\u0004\u0018\u00010\u001d¢\u0006\u0002\u0010\"J\u0017\u0010#\u001a\u0004\u0018\u00010\t2\b\u0010!\u001a\u0004\u0018\u00010\u001d¢\u0006\u0002\u0010$J\u001d\u0010%\u001a\u0004\u0018\u00010 2\u0006\u0010&\u001a\u00020'2\u0006\u0010(\u001a\u00020\t¢\u0006\u0002\u0010)J\u001d\u0010*\u001a\u0004\u0018\u00010\t2\u0006\u0010&\u001a\u00020'2\u0006\u0010(\u001a\u00020\t¢\u0006\u0002\u0010+J\"\u0010,\u001a\u0004\u0018\u00010\u001d2\u0006\u0010&\u001a\u00020'2\u0006\u0010-\u001a\u00020\u00052\u0006\u0010(\u001a\u00020\tH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0017X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006."}, d2 = {"Lcom/zcplay/ext/performance/TrackSensor;", "", "<init>", "()V", "PACKAGE", "", "SERVICE_CLASS", "DESCRIPTOR", "TRANSACTION_CALL", "", "CODE_OK", "SPEED", "BRAKE", "THROTTLE", "LON_ACCEL", "LAT_ACCEL", "BATTERY_TEMP", "GEAR", "GEAR_NEUTRAL", "GEAR_DRIVE", "GEAR_PARK", "GEAR_REVERSE", "GEAR_FORWARD", "Lkotlin/ranges/IntRange;", "decodeGear", "Lcom/zcplay/ext/performance/GearState;", "eventCode", "(Ljava/lang/Integer;)Lcom/zcplay/ext/performance/GearState;", "sensorParameter", "", "id", "decodeFloat", "", "payload", "([B)Ljava/lang/Float;", "decodeVarint", "([B)Ljava/lang/Integer;", "read", "binder", "Landroid/os/IBinder;", "sensorId", "(Landroid/os/IBinder;I)Ljava/lang/Float;", "readEvent", "(Landroid/os/IBinder;I)Ljava/lang/Integer;", "callSensor", "method", "ext-performance"}, k = 1, mv = {SoundProfile.V8, SoundProfile.V8, SoundProfile.FLAT6}, xi = 48)
public final class TrackSensor {
    public static final int BATTERY_TEMP = 1059328;
    public static final int BRAKE = 1053440;
    private static final int CODE_OK = 200;
    private static final String DESCRIPTOR = "com.zeekr.sdk.base.internal.IZeekrSupportService";
    public static final int GEAR = 2097664;
    public static final int GEAR_DRIVE = 2097696;
    public static final int GEAR_NEUTRAL = 2097680;
    public static final int GEAR_PARK = 2097712;
    public static final int GEAR_REVERSE = 2097728;
    public static final int LAT_ACCEL = 1060352;
    public static final int LON_ACCEL = 1060096;
    public static final String PACKAGE = "com.zeekr.carservice";
    public static final String SERVICE_CLASS = "com.zeekr.sdk.service.ZeekrVehicleService";
    public static final int SPEED = 1048832;
    public static final int THROTTLE = 1053696;
    private static final int TRANSACTION_CALL = 1;
    public static final TrackSensor INSTANCE = new TrackSensor();
    private static final IntRange GEAR_FORWARD = new IntRange(2097665, 2097674);

    private TrackSensor() {
    }

    public final GearState fpUnpackShift(Integer num) {
        if (num != null && num.intValue() == 2097712) {
            return GearState.PARK;
        }
        if (num != null && num.intValue() == 2097728) {
            return GearState.REVERSE;
        }
        if (num != null && num.intValue() == 2097680) {
            return GearState.NEUTRAL;
        }
        if (num == null || num.intValue() != 2097696) {
            IntRange intRange = GEAR_FORWARD;
            if (num == null || !intRange.contains(num.intValue())) {
                return GearState.UNKNOWN;
            }
        }
        return GearState.DRIVE;
    }

    public final byte[] fpOpSensorParameter(int i) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(6);
        byteArrayOutputStream.write(8);
        while (true) {
            int i2 = i & 127;
            i >>>= 7;
            if (i != 0) {
                byteArrayOutputStream.write(i2 | 128);
            } else {
                byteArrayOutputStream.write(i2);
                byte[] byteArray = byteArrayOutputStream.toByteArray();
                Intrinsics.checkNotNullExpressionValue(byteArray, "toByteArray(...)");
                return byteArray;
            }
        }
    }

    public final Float decodeFloat(byte[] payload) {
        if (payload != null && payload.length == 5 && payload[0] == 13) {
            Float fValueOf = Float.valueOf(ByteBuffer.wrap(payload, 1, 4).order(ByteOrder.LITTLE_ENDIAN).getFloat());
            if (Math.abs(fValueOf.floatValue()) <= Float.MAX_VALUE) {
                return fValueOf;
            }
        }
        return null;
    }

    public final Integer fpUnpackVarint(byte[] bArr) {
        if (bArr != null && bArr.length >= 2) {
            int i = 0;
            if (bArr[0] == 8) {
                int length = bArr.length;
                long j = 0;
                for (int i2 = 1; i2 < length; i2++) {
                    byte b = bArr[i2];
                    j |= ((long) (b & 127)) << i;
                    if ((b & 128) == 0) {
                        if (i2 != ArraysKt.getLastIndex(bArr) || 0 > j || j >= 2147483648L) {
                            return null;
                        }
                        return Integer.valueOf((int) j);
                    }
                    i += 7;
                    if (i >= 35) {
                        return null;
                    }
                }
            }
        }
        return null;
    }

    public final Float read(IBinder binder, int sensorId) {
        Intrinsics.checkNotNullParameter(binder, "binder");
        return decodeFloat(fpOpCallSensor(binder, "getSensorLatestValue", sensorId));
    }

    public final Integer readEvent(IBinder binder, int sensorId) {
        Intrinsics.checkNotNullParameter(binder, "binder");
        return fpUnpackVarint(fpOpCallSensor(binder, "getSensorEvent", sensorId));
    }

    private final byte[] fpOpCallSensor(IBinder iBinder, String str, int i) {
        Parcel parcelObtain = Parcel.obtain();
        Intrinsics.checkNotNullExpressionValue(parcelObtain, "obtain(...)");
        Parcel parcelObtain2 = Parcel.obtain();
        Intrinsics.checkNotNullExpressionValue(parcelObtain2, "obtain(...)");
        byte[] bArr = null;
        try {
            parcelObtain.writeInterfaceToken(DESCRIPTOR);
            parcelObtain.writeInt(1);
            parcelObtain.writeString("vehicle");
            parcelObtain.writeString("sensor");
            parcelObtain.writeString(str);
            parcelObtain.writeByteArray(fpOpSensorParameter(i));
            parcelObtain.writeByteArray(null);
            if (iBinder.transact(1, parcelObtain, parcelObtain2, 0)) {
                parcelObtain2.readException();
                if (parcelObtain2.readInt() != 0) {
                    int i2 = parcelObtain2.readInt();
                    parcelObtain2.readString();
                    parcelObtain2.createByteArray();
                    if (parcelObtain2.readString() != null) {
                        parcelObtain2.readInt();
                        parcelObtain2.readString();
                        byte[] bArrCreateByteArray = parcelObtain2.createByteArray();
                        if (i2 == CODE_OK) {
                            bArr = bArrCreateByteArray;
                        }
                    }
                }
            }
            parcelObtain2.recycle();
            parcelObtain.recycle();
            return bArr;
        } catch (Throwable unused) {
            parcelObtain2.recycle();
            parcelObtain.recycle();
            return null;
        }
    }
}
