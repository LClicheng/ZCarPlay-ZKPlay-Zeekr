package com.shilapi.xcertplay.media;

public final class DolbyJocMetadata {
    private static final int AUDIO_SAMPLES_PER_AUDIO_BLOCK = 256;
    private static final int[] SAMPLE_RATE_BY_FSCOD = {48000, 44100, 32000};
    private static final int[] SAMPLE_RATE_BY_FSCOD2 = {24000, 22050, 16000};
    private static final int[] BLOCKS_PER_SYNCFRAME_BY_NUMBLKSCOD = {1, 2, 3, 6};

    public static Boolean inspect(byte[] bArr) {
        byte b;
        int bits;
        int i;
        try {
            boolean z = true;
            Bits bits2 = new Bits(bArr, Math.min(((((bArr[2] & 7) << 8) | (bArr[3] & 255)) + 1) * 2, bArr.length));
            bits2.skipBits(16);
            int bits3 = bits2.readBits(2);
            if (bits3 == 0) {
                b = 0;
            } else if (bits3 != 1) {
                b = bits3 != 2 ? (byte) -1 : (byte) 2;
            } else {
                b = 1;
            }
            bits2.skipBits(3);
            bits2.readBits(11);
            int bits4 = bits2.readBits(2);
            if (bits4 == 3) {
                int i2 = SAMPLE_RATE_BY_FSCOD2[bits2.readBits(2)];
                bits = 3;
                i = 6;
            } else {
                bits = bits2.readBits(2);
                i = BLOCKS_PER_SYNCFRAME_BY_NUMBLKSCOD[bits];
                int i3 = SAMPLE_RATE_BY_FSCOD[bits4];
            }
            int bits5 = bits2.readBits(3);
            boolean bit = bits2.readBit();
            bits2.skipBits(10);
            if (bits2.readBit()) {
                bits2.skipBits(8);
            }
            if (bits5 == 0) {
                bits2.skipBits(5);
                if (bits2.readBit()) {
                    bits2.skipBits(8);
                }
            }
            if (b == 1 && bits2.readBit()) {
                bits2.skipBits(16);
            }
            if (bits2.readBit()) {
                if (bits5 > 2) {
                    bits2.skipBits(2);
                }
                if ((bits5 & 1) != 0 && bits5 > 2) {
                    bits2.skipBits(6);
                }
                if ((bits5 & 4) != 0) {
                    bits2.skipBits(6);
                }
                if (bit && bits2.readBit()) {
                    bits2.skipBits(5);
                }
                if (b == 0) {
                    if (bits2.readBit()) {
                        bits2.skipBits(6);
                    }
                    if (bits5 == 0 && bits2.readBit()) {
                        bits2.skipBits(6);
                    }
                    if (bits2.readBit()) {
                        bits2.skipBits(6);
                    }
                    int bits6 = bits2.readBits(2);
                    if (bits6 == 1) {
                        bits2.skipBits(5);
                    } else if (bits6 == 2) {
                        bits2.skipBits(12);
                    } else if (bits6 == 3) {
                        int bits7 = bits2.readBits(5);
                        if (bits2.readBit()) {
                            bits2.skipBits(5);
                            if (bits2.readBit()) {
                                bits2.skipBits(4);
                            }
                            if (bits2.readBit()) {
                                bits2.skipBits(4);
                            }
                            if (bits2.readBit()) {
                                bits2.skipBits(4);
                            }
                            if (bits2.readBit()) {
                                bits2.skipBits(4);
                            }
                            if (bits2.readBit()) {
                                bits2.skipBits(4);
                            }
                            if (bits2.readBit()) {
                                bits2.skipBits(4);
                            }
                            if (bits2.readBit()) {
                                bits2.skipBits(4);
                            }
                            if (bits2.readBit()) {
                                if (bits2.readBit()) {
                                    bits2.skipBits(4);
                                }
                                if (bits2.readBit()) {
                                    bits2.skipBits(4);
                                }
                            }
                        }
                        if (bits2.readBit()) {
                            bits2.skipBits(5);
                            if (bits2.readBit()) {
                                bits2.skipBits(7);
                                if (bits2.readBit()) {
                                    bits2.skipBits(8);
                                }
                            }
                        }
                        bits2.skipBits((bits7 + 2) * 8);
                        bits2.byteAlign();
                    }
                    if (bits5 < 2) {
                        if (bits2.readBit()) {
                            bits2.skipBits(14);
                        }
                        if (bits5 == 0 && bits2.readBit()) {
                            bits2.skipBits(14);
                        }
                    }
                    if (bits2.readBit()) {
                        if (bits == 0) {
                            bits2.skipBits(5);
                        } else {
                            for (int i4 = 0; i4 < i; i4++) {
                                if (bits2.readBit()) {
                                    bits2.skipBits(5);
                                }
                            }
                        }
                    }
                }
            }
            if (bits2.readBit()) {
                bits2.skipBits(5);
                if (bits5 == 2) {
                    bits2.skipBits(4);
                }
                if (bits5 >= 6) {
                    bits2.skipBits(2);
                }
                if (bits2.readBit()) {
                    bits2.skipBits(8);
                }
                if (bits5 == 0 && bits2.readBit()) {
                    bits2.skipBits(8);
                }
                if (bits4 < 3) {
                    bits2.skipBit();
                }
            }
            if (b == 0 && bits != 3) {
                bits2.skipBit();
            }
            if (b == 2 && (bits == 3 || bits2.readBit())) {
                bits2.skipBits(6);
            }
            if (!bits2.readBit()) {
                return false;
            }
            if (bits2.readBits(6) != 1 || bits2.readBits(8) != 1) {
                z = false;
            }
            return Boolean.valueOf(z);
        } catch (RuntimeException unused) {
            return null;
        }
    }

    private static final class Bits {
        private int at;
        private final byte[] data;
        private final int limit;

        Bits(byte[] bArr, int i) {
            this.data = bArr;
            this.limit = i * 8;
        }

        int readBits(int i) {
            if (i < 0 || i > 32 || i > this.limit - this.at) {
                throw new IllegalArgumentException();
            }
            int i2 = 0;
            int i3 = 0;
            while (i2 < i) {
                byte[] bArr = this.data;
                int i4 = this.at;
                i3 = (i3 << 1) | ((bArr[i4 / 8] >> (7 - (i4 % 8))) & 1);
                i2++;
                this.at = i4 + 1;
            }
            return i3;
        }

        boolean readBit() {
            return readBits(1) != 0;
        }

        void skipBit() {
            skipBits(1);
        }

        void skipBits(int i) {
            if (i >= 0) {
                int i2 = this.limit;
                int i3 = this.at;
                if (i <= i2 - i3) {
                    this.at = i3 + i;
                    return;
                }
            }
            throw new IllegalArgumentException();
        }

        void byteAlign() {
            skipBits((8 - (this.at % 8)) % 8);
        }
    }
}
