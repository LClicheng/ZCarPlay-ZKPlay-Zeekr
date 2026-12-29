package com.shilapi.xcertplay.compat;

/* JADX INFO: compiled from: Base64Compat.kt */
@kotlin.Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\b\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\nJ\u001e\u0010\u000b\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u0005J\u000e\u0010\u000f\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u0005J\u000e\u0010\u0011\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\nJ-\u0010\u000f\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0013\u001a\u00020\u00142\u0012\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r0\u0016H\u0082\bJ\u0010\u0010\u0017\u001a\u00020\r2\u0006\u0010\u0018\u001a\u00020\rH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0019"}, d2 = {"Lcom/shilapi/xcertplay/compat/Base64Compat;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", "ALPHABET", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "DECODE", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "encode", "bytes", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "encodeLines", "lineLength", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "separator", "decode", "encoded", "decodeMime", "length", "ignoreOtherCharacters", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "charAt", "Lkotlin/Function1;", "decodeValue", "code", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class Base64Compat {
    private static final java.lang.String ALPHABET = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789+/";
    private static final int[] DECODE;
    public static final com.shilapi.xcertplay.compat.Base64Compat INSTANCE = new com.shilapi.xcertplay.compat.Base64Compat();

    private Base64Compat() {
    }

    static {
        int[] iArr = new int[128];
        int i = 0;
        for (int i2 = 0; i2 < 128; i2++) {
            iArr[i2] = -1;
        }
        int i3 = 0;
        while (i < str.length()) {
            iArr[str.charAt(i)] = i3;
            i++;
            i3++;
        }
        DECODE = iArr;
    }

    public final java.lang.String encode(byte[] bytes) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(bytes, "bytes");
        java.lang.StringBuilder sb = new java.lang.StringBuilder(((bytes.length + 2) / 3) * 4);
        int i = 0;
        while (true) {
            int i2 = i + 3;
            if (i2 > bytes.length) {
                break;
            }
            int i3 = (bytes[i + 2] & 255) | ((bytes[i] & 255) << 16) | ((bytes[i + 1] & 255) << 8);
            sb.append(ALPHABET.charAt((i3 >>> 18) & 63));
            sb.append(ALPHABET.charAt((i3 >>> 12) & 63));
            sb.append(ALPHABET.charAt((i3 >>> 6) & 63));
            sb.append(ALPHABET.charAt(i3 & 63));
            i = i2;
        }
        int length = bytes.length - i;
        if (length == 1) {
            int i4 = (bytes[i] & 255) << 16;
            sb.append(ALPHABET.charAt((i4 >>> 18) & 63));
            sb.append(ALPHABET.charAt((i4 >>> 12) & 63));
            sb.append("==");
        } else if (length == 2) {
            int i5 = ((bytes[i + 1] & 255) << 8) | ((bytes[i] & 255) << 16);
            sb.append(ALPHABET.charAt((i5 >>> 18) & 63));
            sb.append(ALPHABET.charAt((i5 >>> 12) & 63));
            sb.append(ALPHABET.charAt((i5 >>> 6) & 63));
            sb.append('=');
        }
        java.lang.String string = sb.toString();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public final java.lang.String fpPackLines(byte[] bArr, int i, java.lang.String str) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(bArr, "bytes");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "separator");
        if (i <= 0 || i % 4 != 0) {
            throw new java.lang.IllegalArgumentException("Line length must be a positive multiple of 4".toString());
        }
        return kotlin.collections.CollectionsKt.joinToString$default(kotlin.text.StringsKt.chunked(encode(bArr), i), str, (java.lang.CharSequence) null, (java.lang.CharSequence) null, 0, (java.lang.CharSequence) null, (kotlin.jvm.functions.Function1) null, 62, (java.lang.Object) null);
    }

    public final byte[] decode(java.lang.String encoded) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(encoded, "encoded");
        int length = encoded.length();
        int i = ((length / 4) * 3) + 2;
        byte[] bArr = new byte[i];
        boolean z = false;
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        int i5 = 0;
        while (i2 < length) {
            int i6 = i2 + 1;
            char cCharAt = encoded.charAt(i2);
            if (cCharAt == '=') {
                if (i3 == 3) {
                    z = true;
                } else if (i3 == 2 && i6 < length) {
                    int i7 = i2 + 2;
                    if (encoded.charAt(i6) == '=') {
                        i6 = i7;
                        z = true;
                    } else {
                        i6 = i7;
                    }
                }
                if (!z) {
                    throw new java.lang.IllegalArgumentException("Input byte array has wrong 4-byte ending unit".toString());
                }
                if (i6 >= length) {
                    break;
                }
                encoded.charAt(i6);
                throw new java.lang.IllegalArgumentException(("Input byte array has incorrect ending byte at " + i6).toString());
            }
            int iDecodeValue = decodeValue(cCharAt);
            if (iDecodeValue < 0) {
                throw new java.lang.IllegalArgumentException("Illegal base64 character " + java.lang.Integer.toHexString(cCharAt));
            }
            i4 = (i4 << 6) | iDecodeValue;
            i3++;
            if (i3 == 4) {
                bArr[i5] = (byte) (i4 >> 16);
                int i8 = i5 + 2;
                bArr[i5 + 1] = (byte) (i4 >> 8);
                i5 += 3;
                bArr[i8] = (byte) i4;
                i3 = 0;
                i4 = 0;
            }
            i2 = i6;
        }
        if (i3 == 1) {
            throw new java.lang.IllegalArgumentException("Last unit does not have enough valid bits");
        }
        if (i3 == 2) {
            bArr[i5] = (byte) (i4 >> 4);
            i5++;
        } else if (i3 == 3) {
            int i9 = i5 + 1;
            bArr[i5] = (byte) (i4 >> 10);
            i5 += 2;
            bArr[i9] = (byte) (i4 >> 2);
        }
        if (i5 == i) {
            return bArr;
        }
        byte[] bArrCopyOf = java.util.Arrays.copyOf(bArr, i5);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(bArrCopyOf, "copyOf(...)");
        kotlin.collections.ArraysKt.fill$default(bArr, (byte) 0, 0, 0, 6, (java.lang.Object) null);
        return bArrCopyOf;
    }

    public final byte[] fpUnpackMime(byte[] bArr) {
        boolean z;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(bArr, "encoded");
        int length = bArr.length;
        int i = ((length / 4) * 3) + 2;
        byte[] bArr2 = new byte[i];
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        int i5 = 0;
        while (i2 < length) {
            i2++;
            int i6 = bArr[i2] & 255;
            if (i6 == 61) {
                if (i3 == 3) {
                    z = true;
                } else {
                    if (i3 == 2 && i2 < length) {
                        int i7 = i2 + 2;
                        if ((bArr[i2] & 255) == 61) {
                            i2 = i7;
                            z = true;
                        } else {
                            i2 = i7;
                        }
                    }
                    z = false;
                }
                if (!z) {
                    throw new java.lang.IllegalArgumentException("Input byte array has wrong 4-byte ending unit".toString());
                }
                while (i2 < length) {
                    int i8 = i2 + 1;
                    if (decodeValue(bArr[i2] & 255) >= 0) {
                        throw new java.lang.IllegalArgumentException(("Input byte array has incorrect ending byte at " + i2).toString());
                    }
                    i2 = i8;
                }
                break;
            }
            int iDecodeValue = decodeValue(i6);
            if (iDecodeValue >= 0) {
                i4 = (i4 << 6) | iDecodeValue;
                i3++;
                if (i3 == 4) {
                    bArr2[i5] = (byte) (i4 >> 16);
                    int i9 = i5 + 2;
                    bArr2[i5 + 1] = (byte) (i4 >> 8);
                    i5 += 3;
                    bArr2[i9] = (byte) i4;
                    i3 = 0;
                    i4 = 0;
                }
            }
        }
        if (i3 == 1) {
            throw new java.lang.IllegalArgumentException("Last unit does not have enough valid bits");
        }
        if (i3 == 2) {
            bArr2[i5] = (byte) (i4 >> 4);
            i5++;
        } else if (i3 == 3) {
            int i10 = i5 + 1;
            bArr2[i5] = (byte) (i4 >> 10);
            i5 += 2;
            bArr2[i10] = (byte) (i4 >> 2);
        }
        if (i5 == i) {
            return bArr2;
        }
        byte[] bArrCopyOf = java.util.Arrays.copyOf(bArr2, i5);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(bArrCopyOf, "copyOf(...)");
        kotlin.collections.ArraysKt.fill$default(bArr2, (byte) 0, 0, 0, 6, (java.lang.Object) null);
        return bArrCopyOf;
    }

    private final byte[] decode(int length, boolean ignoreOtherCharacters, kotlin.jvm.functions.Function1<? super java.lang.Integer, java.lang.Integer> charAt) {
        boolean z;
        int i = ((length / 4) * 3) + 2;
        byte[] bArr = new byte[i];
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        int i5 = 0;
        while (i2 < length) {
            i2++;
            int iIntValue = ((java.lang.Number) charAt.invoke(java.lang.Integer.valueOf(i2))).intValue();
            if (iIntValue == 61) {
                if (i3 == 3) {
                    z = true;
                } else {
                    if (i3 == 2 && i2 < length) {
                        int i6 = i2 + 2;
                        if (((java.lang.Number) charAt.invoke(java.lang.Integer.valueOf(i2))).intValue() == 61) {
                            i2 = i6;
                            z = true;
                        } else {
                            i2 = i6;
                        }
                    }
                    z = false;
                }
                if (!z) {
                    throw new java.lang.IllegalArgumentException("Input byte array has wrong 4-byte ending unit".toString());
                }
                while (i2 < length) {
                    int i7 = i2 + 1;
                    int iIntValue2 = ((java.lang.Number) charAt.invoke(java.lang.Integer.valueOf(i2))).intValue();
                    if (!ignoreOtherCharacters || decodeValue(iIntValue2) >= 0) {
                        throw new java.lang.IllegalArgumentException(("Input byte array has incorrect ending byte at " + i2).toString());
                    }
                    i2 = i7;
                }
                break;
            }
            int iDecodeValue = decodeValue(iIntValue);
            if (iDecodeValue >= 0) {
                i4 = (i4 << 6) | iDecodeValue;
                i3++;
                if (i3 == 4) {
                    bArr[i5] = (byte) (i4 >> 16);
                    int i8 = i5 + 2;
                    bArr[i5 + 1] = (byte) (i4 >> 8);
                    i5 += 3;
                    bArr[i8] = (byte) i4;
                    i3 = 0;
                    i4 = 0;
                }
            } else if (!ignoreOtherCharacters) {
                throw new java.lang.IllegalArgumentException("Illegal base64 character " + java.lang.Integer.toHexString(iIntValue));
            }
        }
        if (i3 == 1) {
            throw new java.lang.IllegalArgumentException("Last unit does not have enough valid bits");
        }
        if (i3 == 2) {
            bArr[i5] = (byte) (i4 >> 4);
            i5++;
        } else if (i3 == 3) {
            int i9 = i5 + 1;
            bArr[i5] = (byte) (i4 >> 10);
            i5 += 2;
            bArr[i9] = (byte) (i4 >> 2);
        }
        if (i5 == i) {
            return bArr;
        }
        byte[] bArrCopyOf = java.util.Arrays.copyOf(bArr, i5);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(bArrCopyOf, "copyOf(...)");
        kotlin.collections.ArraysKt.fill$default(bArr, (byte) 0, 0, 0, 6, (java.lang.Object) null);
        return bArrCopyOf;
    }

    private final int decodeValue(int code) {
        if (code < 0 || code >= 128) {
            return -1;
        }
        return DECODE[code];
    }
}
