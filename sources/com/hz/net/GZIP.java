package com.hz.net;

import com.hz.core.Define;
import com.hz.main.GameText;
import com.hz.main.GameView;
import java.io.IOException;

/* JADX INFO: loaded from: classes2.dex */
public class GZIP {
    private static final byte BTYPE_DYNAMIC = 2;
    private static final byte BTYPE_FIXED = 1;
    private static final byte BTYPE_NONE = 0;
    private static final byte BTYPE_RESERVED = 3;
    private static final short EOB_CODE = 256;
    private static final byte FCOMMENT_MASK = 16;
    private static final byte FEXTRA_MASK = 4;
    private static final byte FHCRC_MASK = 2;
    private static final byte FNAME_MASK = 8;
    private static final byte FTEXT_MASK = 1;
    private static final byte MAX_BITS = 16;
    private static final byte MAX_CODE_DISTANCES = 31;
    private static final byte MAX_CODE_LENGTHS = 18;
    private static final short MAX_CODE_LITERALS = 287;
    private static int gzipBit;
    private static int gzipByte;
    private static int gzipIndex;
    private static final byte[] LENGTH_EXTRA_BITS = {0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 2, 2, 2, 2, 3, 3, 3, 3, 4, 4, 4, 4, 5, 5, 5, 5, 0, 99, 99};
    private static final short[] LENGTH_VALUES = {3, 4, 5, 6, 7, 8, 9, 10, 11, 13, 15, 17, 19, 23, 27, 31, 35, 43, 51, 59, 67, 83, 99, Define.POWER_GUARD_MAGIC_ATTACK, 131, Define.POWER_PET_GRARD_AGI_ATTACK, Define.POWER_FAN_PERCENT, 227, 258, 0, 0};
    private static final byte[] DISTANCE_EXTRA_BITS = {0, 0, 0, 0, 1, 1, 2, 2, 3, 3, 4, 4, 5, 5, 6, 6, 7, 7, 8, 8, 9, 9, 10, 10, 11, 11, 12, 12, 13, 13};
    private static final short[] DISTANCE_VALUES = {1, 2, 3, 4, 5, 7, 9, 13, 17, 25, 33, 49, 65, 97, 129, Define.POWER_HAMMER_PERCENT, 257, 385, 513, 769, GameView.IMG_TALENT_LEVEL_NUMBER, 1537, 2049, 3073, 4097, 6145, 8193, 12289, 16385, 24577};
    private static final byte[] DYNAMIC_LENGTH_ORDER = {16, 17, 18, 0, 8, 7, 9, 6, 10, 5, 11, 4, 12, 3, 13, 2, 14, 1, 15};

    public static byte[] inflate(byte[] bArr) throws IOException {
        int i;
        int i2;
        int[] iArrCreateHuffmanTree;
        int[] iArrCreateHuffmanTree2;
        int i3;
        int i4;
        int i5 = 0;
        gzipBit = 0;
        gzipByte = 0;
        gzipIndex = 0;
        int i6 = 16;
        if (readBits(bArr, 16) != 35615 || readBits(bArr, 8) != 8) {
            throw new IOException("Invalid GZIP format");
        }
        int bits = readBits(bArr, 8);
        int i7 = gzipIndex + 6;
        gzipIndex = i7;
        if ((bits & 4) != 0) {
            gzipIndex = i7 + readBits(bArr, 16);
        }
        if ((bits & 8) != 0) {
            do {
                i4 = gzipIndex;
                gzipIndex = i4 + 1;
            } while (bArr[i4] != 0);
        }
        if ((bits & 16) != 0) {
            do {
                i3 = gzipIndex;
                gzipIndex = i3 + 1;
            } while (bArr[i3] != 0);
        }
        if ((bits & 2) != 0) {
            gzipIndex += 2;
        }
        int i8 = gzipIndex;
        gzipIndex = bArr.length - 4;
        byte[] bArr2 = new byte[readBits(bArr, 16) | (readBits(bArr, 16) << 16)];
        gzipIndex = i8;
        int i9 = 0;
        while (true) {
            int bits2 = readBits(bArr, 1);
            int bits3 = readBits(bArr, 2);
            if (bits3 != 0) {
                if (bits3 == 2) {
                    int bits4 = readBits(bArr, 5);
                    int i10 = bits4 + 257;
                    int bits5 = readBits(bArr, 5);
                    int i11 = bits5 + 1;
                    int bits6 = readBits(bArr, 4) + 4;
                    byte[] bArr3 = new byte[19];
                    while (i5 < bits6) {
                        bArr3[DYNAMIC_LENGTH_ORDER[i5]] = (byte) readBits(bArr, 3);
                        i5++;
                    }
                    int[] iArrCreateHuffmanTree3 = createHuffmanTree(bArr3, 18);
                    iArrCreateHuffmanTree = createHuffmanTree(decodeCodeLengths(bArr, iArrCreateHuffmanTree3, i10), bits4 + 256);
                    iArrCreateHuffmanTree2 = createHuffmanTree(decodeCodeLengths(bArr, iArrCreateHuffmanTree3, i11), bits5);
                } else {
                    byte[] bArr4 = new byte[288];
                    int i12 = 0;
                    while (true) {
                        if (i12 >= 144) {
                            break;
                        }
                        bArr4[i12] = 8;
                        i12++;
                    }
                    for (i = GameText.TI_VICE_GENERAL; i < 256; i++) {
                        bArr4[i] = 9;
                    }
                    int i13 = 256;
                    while (true) {
                        if (i13 >= 280) {
                            break;
                        }
                        bArr4[i13] = 7;
                        i13++;
                    }
                    for (i2 = 280; i2 < 288; i2++) {
                        bArr4[i2] = 8;
                    }
                    iArrCreateHuffmanTree = createHuffmanTree(bArr4, 287);
                    byte[] bArr5 = new byte[32];
                    for (int i14 = 0; i14 < 32; i14++) {
                        bArr5[i14] = 5;
                    }
                    iArrCreateHuffmanTree2 = createHuffmanTree(bArr5, 31);
                }
                while (true) {
                    int code = readCode(bArr, iArrCreateHuffmanTree);
                    if (code == 256) {
                        break;
                    }
                    if (code > 256) {
                        int i15 = code - 257;
                        short s = LENGTH_VALUES[i15];
                        byte b = LENGTH_EXTRA_BITS[i15];
                        int bits7 = s;
                        if (b > 0) {
                            bits7 = s + readBits(bArr, b);
                        }
                        int code2 = readCode(bArr, iArrCreateHuffmanTree2);
                        short s2 = DISTANCE_VALUES[code2];
                        byte b2 = DISTANCE_EXTRA_BITS[code2];
                        int bits8 = s2;
                        if (b2 > 0) {
                            bits8 = s2 + readBits(bArr, b2);
                        }
                        int i16 = i9 - bits8;
                        int i17 = bits7;
                        for (int i18 = bits8; i18 < i17; i18 <<= 1) {
                            System.arraycopy(bArr2, i16, bArr2, i9, i18);
                            i9 += i18;
                            i17 -= i18;
                        }
                        System.arraycopy(bArr2, i16, bArr2, i9, i17);
                        i9 += i17;
                    } else {
                        bArr2[i9] = (byte) code;
                        i9++;
                    }
                }
            } else {
                gzipBit = i5;
                int bits9 = readBits(bArr, i6);
                readBits(bArr, i6);
                System.arraycopy(bArr, gzipIndex, bArr2, i9, bits9);
                gzipIndex += bits9;
                i9 += bits9;
            }
            if (bits2 != 0) {
                return bArr2;
            }
            i5 = 0;
            i6 = 16;
        }
    }

    private static int readBits(byte[] bArr, int i) {
        int i2;
        int i3 = gzipBit;
        if (i3 == 0) {
            int i4 = gzipIndex;
            gzipIndex = i4 + 1;
            i2 = bArr[i4] & 255;
            gzipByte = i2;
        } else {
            i2 = gzipByte >> i3;
        }
        for (int i5 = 8 - i3; i5 < i; i5 += 8) {
            int i6 = gzipIndex;
            gzipIndex = i6 + 1;
            int i7 = bArr[i6] & 255;
            gzipByte = i7;
            i2 |= i7 << i5;
        }
        gzipBit = (gzipBit + i) & 7;
        return i2 & ((1 << i) - 1);
    }

    private static int readCode(byte[] bArr, int[] iArr) {
        int i = iArr[0];
        while (i >= 0) {
            int i2 = gzipBit;
            if (i2 == 0) {
                int i3 = gzipIndex;
                gzipIndex = i3 + 1;
                gzipByte = bArr[i3] & 255;
            }
            i = (gzipByte & (1 << i2)) == 0 ? iArr[i >> 16] : iArr[i & 65535];
            gzipBit = (i2 + 1) & 7;
        }
        return i & 65535;
    }

    private static byte[] decodeCodeLengths(byte[] bArr, int[] iArr, int i) {
        int bits;
        int bits2;
        byte[] bArr2 = new byte[i];
        int i2 = 0;
        int i3 = 0;
        while (i2 < i) {
            int code = readCode(bArr, iArr);
            if (code >= 16) {
                if (code == 16) {
                    bits2 = readBits(bArr, 2) + 3;
                } else {
                    if (code == 17) {
                        bits = readBits(bArr, 3) + 3;
                    } else {
                        bits = readBits(bArr, 7) + 11;
                    }
                    bits2 = bits;
                    i3 = 0;
                }
                while (true) {
                    int i4 = bits2 - 1;
                    if (bits2 > 0) {
                        bArr2[i2] = (byte) i3;
                        i2++;
                        bits2 = i4;
                    }
                }
            } else {
                bArr2[i2] = (byte) code;
                i2++;
                i3 = code;
            }
        }
        return bArr2;
    }

    private static int[] createHuffmanTree(byte[] bArr, int i) {
        int i2;
        int[] iArr = new int[17];
        for (byte b : bArr) {
            iArr[b] = iArr[b] + 1;
        }
        iArr[0] = 0;
        int[] iArr2 = new int[17];
        int i3 = 0;
        for (int i4 = 1; i4 <= 16; i4++) {
            i3 = (i3 + iArr[i4 - 1]) << 1;
            iArr2[i4] = i3;
        }
        int[] iArr3 = new int[(i << 1) + 16];
        int i5 = 1;
        for (int i6 = 0; i6 <= i; i6++) {
            byte b2 = bArr[i6];
            if (b2 != 0) {
                int i7 = iArr2[b2];
                iArr2[b2] = i7 + 1;
                int i8 = 0;
                for (int i9 = b2 - 1; i9 >= 0; i9--) {
                    if (((1 << i9) & i7) == 0) {
                        int i10 = iArr3[i8];
                        i2 = i10 >> 16;
                        if (i2 == 0) {
                            iArr3[i8] = i10 | (i5 << 16);
                            i2 = i5;
                            i5++;
                        }
                    } else {
                        int i11 = iArr3[i8];
                        i2 = 65535 & i11;
                        if (i2 == 0) {
                            iArr3[i8] = i11 | i5;
                            i8 = i5;
                            i5++;
                        }
                    }
                    i8 = i2;
                }
                iArr3[i8] = Integer.MIN_VALUE | i6;
            }
        }
        return iArr3;
    }
}
