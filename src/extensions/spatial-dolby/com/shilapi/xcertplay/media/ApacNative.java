package com.shilapi.xcertplay.media;

import kotlin.Metadata;
import kotlin.jvm.JvmStatic;

/* JADX INFO: compiled from: ApacNative.kt */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\u0015\n\u0002\b\f\n\u0002\u0010\u0002\n\u0002\b\u0002\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\t\u0010\u0006\u001a\u00020\u0005H\u0087 J!\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\nH\u0087 J3\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\b2\b\u0010\u0010\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\nH\u0087 JM\u0010\u0014\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\b2\b\u0010\u0010\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\u00052\b\u0010\u0015\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0016\u001a\u00020\u00052\u0006\u0010\u0017\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\nH\u0087 J\u0011\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u000f\u001a\u00020\bH\u0087 J\u0011\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u000f\u001a\u00020\bH\u0087 R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u001b"}, d2 = {"Lcom/shilapi/xcertplay/media/ApacNative;", "", "<init>", "()V", "EXPECTED_API_VERSION", "", "nativeApiVersion", "nativeCreate", "", "cookie", "", "infoOut", "", "labelsOut", "nativeDecodeS16Le", "handle", "packet", "offset", "length", "pcmOut", "nativeDecodeS16LeMapped", "channelPerm", "trimStartFrames", "trimEndFrames", "nativeReset", "", "nativeDestroy", "ext-spatial-dolby"}, k = ApacNative.EXPECTED_API_VERSION, mv = {2, 2, 0}, xi = 48)
public final class ApacNative {
    public static final int EXPECTED_API_VERSION = 1;
    public static final ApacNative INSTANCE = new ApacNative();

    @JvmStatic
    public static final native int nativeApiVersion();

    @JvmStatic
    public static final native long nativeCreate(byte[] cookie, int[] infoOut, byte[] labelsOut);

    @JvmStatic
    public static final native int nativeDecodeS16Le(long handle, byte[] packet, int offset, int length, byte[] pcmOut);

    @JvmStatic
    public static final native int nativeDecodeS16LeMapped(long handle, byte[] packet, int offset, int length, int[] channelPerm, int trimStartFrames, int trimEndFrames, byte[] pcmOut);

    @JvmStatic
    public static final native void nativeDestroy(long handle);

    @JvmStatic
    public static final native void nativeReset(long handle);

    private ApacNative() {
    }
}
