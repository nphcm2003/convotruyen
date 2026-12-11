package com.google.android.gms.internal.measurement;

import com.hz.core.NewEscortPoint;
import com.hz.ui.UIHandler;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@18.0.2 */
/* JADX INFO: loaded from: classes2.dex */
final class zzkm extends zzkj {
    zzkm() {
    }

    private static int zze(byte[] bArr, int i, long j, int i2) {
        if (i2 == 0) {
            return zzkn.zzj(i);
        }
        if (i2 == 1) {
            return zzkn.zzk(i, zzkh.zzp(bArr, j));
        }
        if (i2 == 2) {
            return zzkn.zzl(i, zzkh.zzp(bArr, j), zzkh.zzp(bArr, j + 1));
        }
        throw new AssertionError();
    }

    @Override // com.google.android.gms.internal.measurement.zzkj
    final int zzb(int i, byte[] bArr, int i2, int i3) {
        int i4;
        int length = bArr.length;
        int i5 = 2;
        if ((i2 | i3 | (length - i3)) < 0) {
            throw new ArrayIndexOutOfBoundsException(String.format("Array length=%d, index=%d, limit=%d", Integer.valueOf(length), Integer.valueOf(i2), Integer.valueOf(i3)));
        }
        long j = i2;
        int i6 = (int) (((long) i3) - j);
        if (i6 >= 16) {
            long j2 = j;
            i4 = 0;
            while (true) {
                if (i4 >= i6) {
                    i4 = i6;
                    break;
                }
                long j3 = j2 + 1;
                if (zzkh.zzp(bArr, j2) < 0) {
                    break;
                }
                i4++;
                j2 = j3;
            }
        } else {
            i4 = 0;
        }
        int i7 = i6 - i4;
        long j4 = j + ((long) i4);
        while (true) {
            byte bZzp = 0;
            while (i7 > 0) {
                long j5 = j4 + 1;
                bZzp = zzkh.zzp(bArr, j4);
                if (bZzp < 0) {
                    j4 = j5;
                    break;
                }
                i7--;
                j4 = j5;
            }
            if (i7 == 0) {
                return 0;
            }
            int i8 = i7 - 1;
            if (bZzp < -32) {
                if (i8 == 0) {
                    return bZzp;
                }
                i7 -= 2;
                if (bZzp >= -62) {
                    long j6 = j4 + 1;
                    if (zzkh.zzp(bArr, j4) <= -65) {
                        j4 = j6;
                        i5 = 2;
                    }
                }
                return -1;
            }
            if (bZzp >= -16) {
                if (i8 < 3) {
                    return zze(bArr, bZzp, j4, i8);
                }
                i7 -= 4;
                long j7 = j4 + 1;
                byte bZzp2 = zzkh.zzp(bArr, j4);
                if (bZzp2 <= -65 && (((bZzp << 28) + (bZzp2 + 112)) >> 30) == 0) {
                    long j8 = j4 + 2;
                    if (zzkh.zzp(bArr, j7) <= -65) {
                        j4 += 3;
                        if (zzkh.zzp(bArr, j8) <= -65) {
                            i5 = 2;
                        }
                    }
                }
                return -1;
            }
            if (i8 < i5) {
                return zze(bArr, bZzp, j4, i8);
            }
            i7 -= 3;
            long j9 = j4 + 1;
            byte bZzp3 = zzkh.zzp(bArr, j4);
            if (bZzp3 <= -65 && ((bZzp != -32 || bZzp3 >= -96) && (bZzp != -19 || bZzp3 < -96))) {
                j4 += 2;
                if (zzkh.zzp(bArr, j9) <= -65) {
                    i5 = 2;
                }
            }
            return -1;
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzkj
    final String zzc(byte[] bArr, int i, int i2) throws zzic {
        int length = bArr.length;
        if ((i | i2 | ((length - i) - i2)) < 0) {
            throw new ArrayIndexOutOfBoundsException(String.format("buffer length=%d, index=%d, size=%d", Integer.valueOf(length), Integer.valueOf(i), Integer.valueOf(i2)));
        }
        int i3 = i + i2;
        char[] cArr = new char[i2];
        int i4 = 0;
        while (i < i3) {
            byte bZzp = zzkh.zzp(bArr, i);
            if (!zzki.zza(bZzp)) {
                break;
            }
            i++;
            cArr[i4] = (char) bZzp;
            i4++;
        }
        while (i < i3) {
            int i5 = i + 1;
            byte bZzp2 = zzkh.zzp(bArr, i);
            if (zzki.zza(bZzp2)) {
                cArr[i4] = (char) bZzp2;
                i4++;
                i = i5;
                while (i < i3) {
                    byte bZzp3 = zzkh.zzp(bArr, i);
                    if (!zzki.zza(bZzp3)) {
                        break;
                    }
                    i++;
                    cArr[i4] = (char) bZzp3;
                    i4++;
                }
            } else if (zzki.zzb(bZzp2)) {
                if (i5 >= i3) {
                    throw zzic.zzf();
                }
                i += 2;
                zzki.zzc(bZzp2, zzkh.zzp(bArr, i5), cArr, i4);
                i4++;
            } else if (zzki.zzd(bZzp2)) {
                if (i5 >= i3 - 1) {
                    throw zzic.zzf();
                }
                int i6 = i + 2;
                i += 3;
                zzki.zze(bZzp2, zzkh.zzp(bArr, i5), zzkh.zzp(bArr, i6), cArr, i4);
                i4++;
            } else {
                if (i5 >= i3 - 2) {
                    throw zzic.zzf();
                }
                int i7 = i + 2;
                int i8 = i + 3;
                i += 4;
                zzki.zzf(bZzp2, zzkh.zzp(bArr, i5), zzkh.zzp(bArr, i7), zzkh.zzp(bArr, i8), cArr, i4);
                i4 += 2;
            }
        }
        return new String(cArr, 0, i4);
    }

    @Override // com.google.android.gms.internal.measurement.zzkj
    final int zzd(CharSequence charSequence, byte[] bArr, int i, int i2) {
        long j;
        String str;
        String str2;
        int i3;
        char cCharAt;
        long j2 = i;
        long j3 = ((long) i2) + j2;
        int length = charSequence.length();
        String str3 = " at index ";
        String str4 = "Failed writing ";
        if (length > i2 || bArr.length - i2 < i) {
            char cCharAt2 = charSequence.charAt(length - 1);
            StringBuilder sb = new StringBuilder(37);
            sb.append("Failed writing ");
            sb.append(cCharAt2);
            sb.append(" at index ");
            sb.append(i + i2);
            throw new ArrayIndexOutOfBoundsException(sb.toString());
        }
        int i4 = 0;
        while (true) {
            j = 1;
            if (i4 >= length || (cCharAt = charSequence.charAt(i4)) >= 128) {
                break;
            }
            zzkh.zzq(bArr, j2, (byte) cCharAt);
            i4++;
            j2 = 1 + j2;
        }
        if (i4 == length) {
            return (int) j2;
        }
        while (i4 < length) {
            char cCharAt3 = charSequence.charAt(i4);
            if (cCharAt3 < 128 && j2 < j3) {
                zzkh.zzq(bArr, j2, (byte) cCharAt3);
                str2 = str4;
                j2 += j;
                str = str3;
            } else if (cCharAt3 >= 2048 || j2 > j3 - 2) {
                str = str3;
                str2 = str4;
                if ((cCharAt3 >= 55296 && cCharAt3 <= 57343) || j2 > j3 - 3) {
                    if (j2 > (-4) + j3) {
                        if (cCharAt3 >= 55296 && cCharAt3 <= 57343 && ((i3 = i4 + 1) == length || !Character.isSurrogatePair(cCharAt3, charSequence.charAt(i3)))) {
                            throw new zzkl(i4, length);
                        }
                        StringBuilder sb2 = new StringBuilder(46);
                        sb2.append(str2);
                        sb2.append(cCharAt3);
                        sb2.append(str);
                        sb2.append(j2);
                        throw new ArrayIndexOutOfBoundsException(sb2.toString());
                    }
                    int i5 = i4 + 1;
                    if (i5 != length) {
                        char cCharAt4 = charSequence.charAt(i5);
                        if (Character.isSurrogatePair(cCharAt3, cCharAt4)) {
                            int codePoint = Character.toCodePoint(cCharAt3, cCharAt4);
                            zzkh.zzq(bArr, j2, (byte) ((codePoint >>> 18) | 240));
                            zzkh.zzq(bArr, j2 + 1, (byte) (((codePoint >>> 12) & 63) | 128));
                            long j4 = 3 + j2;
                            zzkh.zzq(bArr, j2 + 2, (byte) (((codePoint >>> 6) & 63) | 128));
                            j2 += 4;
                            zzkh.zzq(bArr, j4, (byte) ((codePoint & 63) | 128));
                            i4 = i5;
                        } else {
                            i4 = i5;
                        }
                    }
                    throw new zzkl(i4 - 1, length);
                }
                zzkh.zzq(bArr, j2, (byte) ((cCharAt3 >>> '\f') | NewEscortPoint.STANDARD_HEIGHT));
                long j5 = j2 + 2;
                zzkh.zzq(bArr, j2 + 1, (byte) (((cCharAt3 >>> 6) & 63) | 128));
                j2 += 3;
                zzkh.zzq(bArr, j5, (byte) ((cCharAt3 & '?') | 128));
            } else {
                str = str3;
                str2 = str4;
                long j6 = j2 + j;
                zzkh.zzq(bArr, j2, (byte) ((cCharAt3 >>> 6) | UIHandler.EVENT_ALL_INTEGRAL));
                j2 += 2;
                zzkh.zzq(bArr, j6, (byte) ((cCharAt3 & '?') | 128));
            }
            i4++;
            str3 = str;
            str4 = str2;
            j = 1;
        }
        return (int) j2;
    }
}
