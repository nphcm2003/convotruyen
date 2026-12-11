package com.google.android.gms.internal.play_billing;

import java.io.IOException;
import java.lang.reflect.Field;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.RandomAccess;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: com.android.billingclient:billing@@9.1.0 */
/* JADX INFO: loaded from: classes2.dex */
final class zzhu<T> implements zzib<T> {
    private static final int[] zza = new int[0];
    private static final Unsafe zzb = zzix.zzg();
    private final int[] zzc;
    private final Object[] zzd;
    private final int zze;
    private final int zzf;
    private final zzhr zzg;
    private final boolean zzh;
    private final int[] zzi;
    private final int zzj;
    private final int zzk;
    private final zziq zzl;
    private final zzgd zzm;

    private zzhu(int[] iArr, Object[] objArr, int i, int i2, zzhr zzhrVar, boolean z, int[] iArr2, int i3, int i4, zzhw zzhwVar, zzhe zzheVar, zziq zziqVar, zzgd zzgdVar, zzhn zzhnVar) {
        this.zzc = iArr;
        this.zzd = objArr;
        this.zze = i;
        this.zzf = i2;
        boolean z2 = false;
        if (zzgdVar != null && (zzhrVar instanceof zzgm)) {
            z2 = true;
        }
        this.zzh = z2;
        this.zzi = iArr2;
        this.zzj = i3;
        this.zzk = i4;
        this.zzl = zziqVar;
        this.zzm = zzgdVar;
        this.zzg = zzhrVar;
    }

    private final void zzA(Object obj, Object obj2, int i) {
        if (zzH(obj2, i)) {
            int iZzq = zzq(i) & 1048575;
            Unsafe unsafe = zzb;
            long j = iZzq;
            Object object = unsafe.getObject(obj2, j);
            if (object == null) {
                throw new IllegalStateException("Source subfield " + this.zzc[i] + " is present but null: " + obj2.toString());
            }
            zzib zzibVarZzt = zzt(i);
            if (!zzH(obj, i)) {
                if (zzK(object)) {
                    Object objZze = zzibVarZzt.zze();
                    zzibVarZzt.zzg(objZze, object);
                    unsafe.putObject(obj, j, objZze);
                } else {
                    unsafe.putObject(obj, j, object);
                }
                zzC(obj, i);
                return;
            }
            Object object2 = unsafe.getObject(obj, j);
            if (!zzK(object2)) {
                Object objZze2 = zzibVarZzt.zze();
                zzibVarZzt.zzg(objZze2, object2);
                unsafe.putObject(obj, j, objZze2);
                object2 = objZze2;
            }
            zzibVarZzt.zzg(object2, object);
        }
    }

    private final void zzB(Object obj, Object obj2, int i) {
        int[] iArr = this.zzc;
        int i2 = iArr[i];
        if (zzM(obj2, i2, i)) {
            int iZzq = zzq(i) & 1048575;
            Unsafe unsafe = zzb;
            long j = iZzq;
            Object object = unsafe.getObject(obj2, j);
            if (object == null) {
                throw new IllegalStateException("Source subfield " + iArr[i] + " is present but null: " + obj2.toString());
            }
            zzib zzibVarZzt = zzt(i);
            if (!zzM(obj, i2, i)) {
                if (zzK(object)) {
                    Object objZze = zzibVarZzt.zze();
                    zzibVarZzt.zzg(objZze, object);
                    unsafe.putObject(obj, j, objZze);
                } else {
                    unsafe.putObject(obj, j, object);
                }
                zzD(obj, i2, i);
                return;
            }
            Object object2 = unsafe.getObject(obj, j);
            if (!zzK(object2)) {
                Object objZze2 = zzibVarZzt.zze();
                zzibVarZzt.zzg(objZze2, object2);
                unsafe.putObject(obj, j, objZze2);
                object2 = objZze2;
            }
            zzibVarZzt.zzg(object2, object);
        }
    }

    private final void zzC(Object obj, int i) {
        int iZzn = zzn(i);
        long j = 1048575 & iZzn;
        if (j == 1048575) {
            return;
        }
        zzix.zzn(obj, j, (1 << (iZzn >>> 20)) | zzix.zzc(obj, j));
    }

    private final void zzD(Object obj, int i, int i2) {
        zzix.zzn(obj, zzn(i2) & 1048575, i);
    }

    private final void zzE(Object obj, int i, Object obj2) {
        zzb.putObject(obj, zzq(i) & 1048575, obj2);
        zzC(obj, i);
    }

    private final void zzF(Object obj, int i, int i2, Object obj2) {
        zzb.putObject(obj, zzq(i2) & 1048575, obj2);
        zzD(obj, i, i2);
    }

    private final boolean zzG(Object obj, Object obj2, int i) {
        return zzH(obj, i) == zzH(obj2, i);
    }

    private final boolean zzH(Object obj, int i) {
        int iZzn = zzn(i);
        long j = iZzn & 1048575;
        if (j != 1048575) {
            return (zzix.zzc(obj, j) & (1 << (iZzn >>> 20))) != 0;
        }
        int iZzq = zzq(i);
        long j2 = iZzq & 1048575;
        switch (zzp(iZzq)) {
            case 0:
                return Double.doubleToRawLongBits(zzix.zza(obj, j2)) != 0;
            case 1:
                return Float.floatToRawIntBits(zzix.zzb(obj, j2)) != 0;
            case 2:
                return zzix.zzd(obj, j2) != 0;
            case 3:
                return zzix.zzd(obj, j2) != 0;
            case 4:
                return zzix.zzc(obj, j2) != 0;
            case 5:
                return zzix.zzd(obj, j2) != 0;
            case 6:
                return zzix.zzc(obj, j2) != 0;
            case 7:
                return zzix.zzt(obj, j2);
            case 8:
                Object objZzf = zzix.zzf(obj, j2);
                if (objZzf instanceof String) {
                    return !((String) objZzf).isEmpty();
                }
                if (objZzf instanceof zzfp) {
                    return !zzfp.zza.equals(objZzf);
                }
                return zzN();
            case 9:
                return zzix.zzf(obj, j2) != null;
            case 10:
                return !zzfp.zza.equals(zzix.zzf(obj, j2));
            case 11:
                return zzix.zzc(obj, j2) != 0;
            case 12:
                return zzix.zzc(obj, j2) != 0;
            case 13:
                return zzix.zzc(obj, j2) != 0;
            case 14:
                return zzix.zzd(obj, j2) != 0;
            case 15:
                return zzix.zzc(obj, j2) != 0;
            case 16:
                return zzix.zzd(obj, j2) != 0;
            case 17:
                return zzix.zzf(obj, j2) != null;
            default:
                return zzN();
        }
    }

    private final boolean zzI(Object obj, int i, int i2, int i3, int i4) {
        if (i2 == 1048575) {
            return zzH(obj, i);
        }
        return (i3 & i4) != 0;
    }

    private static boolean zzJ(Object obj, int i, zzib zzibVar) {
        return zzibVar.zzk(zzix.zzf(obj, i & 1048575));
    }

    private static boolean zzK(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj instanceof zzgp) {
            return ((zzgp) obj).zzF();
        }
        return true;
    }

    private final boolean zzL(Object obj, Object obj2, int i) {
        long jZzn = zzn(i) & 1048575;
        return zzix.zzc(obj, jZzn) == zzix.zzc(obj2, jZzn);
    }

    private final boolean zzM(Object obj, int i, int i2) {
        return zzix.zzc(obj, (long) (zzn(i2) & 1048575)) == i;
    }

    private boolean zzN() {
        throw new IllegalArgumentException();
    }

    private static final int zzO(byte[] bArr, int i, int i2, zzjg zzjgVar, Class cls, zzfd zzfdVar) throws IOException {
        int i3;
        zzjg zzjgVar2 = zzjg.DOUBLE;
        switch (zzjgVar) {
            case DOUBLE:
                i3 = i + 8;
                zzfdVar.zzc = Double.valueOf(Double.longBitsToDouble(zzfe.zzp(bArr, i)));
                break;
            case FLOAT:
                i3 = i + 4;
                zzfdVar.zzc = Float.valueOf(Float.intBitsToFloat(zzfe.zzb(bArr, i)));
                break;
            case INT64:
            case UINT64:
                int iZzl = zzfe.zzl(bArr, i, zzfdVar);
                zzfdVar.zzc = Long.valueOf(zzfdVar.zzb);
                return iZzl;
            case INT32:
            case UINT32:
            case ENUM:
                int iZzi = zzfe.zzi(bArr, i, zzfdVar);
                zzfdVar.zzc = Integer.valueOf(zzfdVar.zza);
                return iZzi;
            case FIXED64:
            case SFIXED64:
                i3 = i + 8;
                zzfdVar.zzc = Long.valueOf(zzfe.zzp(bArr, i));
                break;
            case FIXED32:
            case SFIXED32:
                i3 = i + 4;
                zzfdVar.zzc = Integer.valueOf(zzfe.zzb(bArr, i));
                break;
            case BOOL:
                int iZzl2 = zzfe.zzl(bArr, i, zzfdVar);
                zzfdVar.zzc = Boolean.valueOf(zzfdVar.zzb != 0);
                return iZzl2;
            case STRING:
                return zzfe.zzg(bArr, i, zzfdVar);
            case GROUP:
            default:
                throw new RuntimeException("unsupported field type.");
            case MESSAGE:
                return zzfe.zzd(zzhy.zza().zzb(cls), bArr, i, i2, zzfdVar);
            case BYTES:
                return zzfe.zza(bArr, i, zzfdVar);
            case SINT32:
                int iZzi2 = zzfe.zzi(bArr, i, zzfdVar);
                zzfdVar.zzc = Integer.valueOf(zzft.zzb(zzfdVar.zza));
                return iZzi2;
            case SINT64:
                int iZzl3 = zzfe.zzl(bArr, i, zzfdVar);
                zzfdVar.zzc = Long.valueOf(zzft.zzc(zzfdVar.zzb));
                return iZzl3;
        }
        return i3;
    }

    private static final void zzP(int i, Object obj, zzji zzjiVar) throws IOException {
        if (obj instanceof String) {
            zzjiVar.zzH(i, (String) obj);
        } else {
            zzjiVar.zzd(i, (zzfp) obj);
        }
    }

    static zzir zzd(Object obj) {
        zzgp zzgpVar = (zzgp) obj;
        zzir zzirVar = zzgpVar.zzc;
        if (zzirVar != zzir.zzc()) {
            return zzirVar;
        }
        zzir zzirVarZzf = zzir.zzf();
        zzgpVar.zzc = zzirVarZzf;
        return zzirVarZzf;
    }

    /* JADX WARN: Code duplicated, block: B:126:0x0258  */
    /* JADX WARN: Code duplicated, block: B:127:0x025b  */
    /* JADX WARN: Code duplicated, block: B:130:0x0278  */
    /* JADX WARN: Code duplicated, block: B:131:0x027b  */
    /* JADX WARN: Code duplicated, block: B:171:0x033f  */
    /* JADX WARN: Code duplicated, block: B:185:0x0392  */
    static zzhu zzl(Class cls, zzhp zzhpVar, zzhw zzhwVar, zzhe zzheVar, zziq zziqVar, zzgd zzgdVar, zzhn zzhnVar) {
        int i;
        int iCharAt;
        int iCharAt2;
        int i2;
        int[] iArr;
        int i3;
        int i4;
        int i5;
        int i6;
        char cCharAt;
        int i7;
        int i8;
        char cCharAt2;
        int i9;
        char cCharAt3;
        int i10;
        char cCharAt4;
        int i11;
        char cCharAt5;
        int i12;
        char cCharAt6;
        int i13;
        char cCharAt7;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int iObjectFieldOffset;
        int iObjectFieldOffset2;
        int i19;
        Field fieldZzy;
        int i20;
        char cCharAt8;
        int i21;
        int i22;
        int i23;
        int i24;
        int i25;
        Object obj;
        Field fieldZzy2;
        int i26;
        Object obj2;
        Field fieldZzy3;
        int i27;
        char cCharAt9;
        int i28;
        char cCharAt10;
        int i29;
        char cCharAt11;
        int i30;
        char cCharAt12;
        Unsafe unsafe = zzb;
        if (unsafe == null) {
            throw new RuntimeException("Lite gencode is primarily intended for Android use and uses sun.misc.Unsafe which is not available in the current environment. To run in this environment, you may need to switch to standard gencode.");
        }
        if (!(zzhpVar instanceof zzia)) {
            throw null;
        }
        zzia zziaVar = (zzia) zzhpVar;
        String strZzd = zziaVar.zzd();
        int length = strZzd.length();
        int i31 = 0;
        char c = 55296;
        if (strZzd.charAt(0) >= 55296) {
            int i32 = 1;
            while (true) {
                i = i32 + 1;
                if (strZzd.charAt(i32) < 55296) {
                    break;
                }
                i32 = i;
            }
        } else {
            i = 1;
        }
        int i33 = i + 1;
        int iCharAt3 = strZzd.charAt(i);
        if (iCharAt3 >= 55296) {
            int i34 = iCharAt3 & 8191;
            int i35 = 13;
            while (true) {
                i30 = i33 + 1;
                cCharAt12 = strZzd.charAt(i33);
                if (cCharAt12 < 55296) {
                    break;
                }
                i34 |= (cCharAt12 & 8191) << i35;
                i35 += 13;
                i33 = i30;
            }
            iCharAt3 = i34 | (cCharAt12 << i35);
            i33 = i30;
        }
        if (iCharAt3 == 0) {
            iCharAt = 0;
            iCharAt2 = 0;
            i5 = 0;
            i2 = 0;
            i4 = 0;
            iArr = zza;
            i3 = 0;
        } else {
            int i36 = i33 + 1;
            int iCharAt4 = strZzd.charAt(i33);
            if (iCharAt4 >= 55296) {
                int i37 = iCharAt4 & 8191;
                int i38 = 13;
                while (true) {
                    i13 = i36 + 1;
                    cCharAt7 = strZzd.charAt(i36);
                    if (cCharAt7 < 55296) {
                        break;
                    }
                    i37 |= (cCharAt7 & 8191) << i38;
                    i38 += 13;
                    i36 = i13;
                }
                iCharAt4 = i37 | (cCharAt7 << i38);
                i36 = i13;
            }
            int i39 = i36 + 1;
            int iCharAt5 = strZzd.charAt(i36);
            if (iCharAt5 >= 55296) {
                int i40 = iCharAt5 & 8191;
                int i41 = 13;
                while (true) {
                    i12 = i39 + 1;
                    cCharAt6 = strZzd.charAt(i39);
                    if (cCharAt6 < 55296) {
                        break;
                    }
                    i40 |= (cCharAt6 & 8191) << i41;
                    i41 += 13;
                    i39 = i12;
                }
                iCharAt5 = i40 | (cCharAt6 << i41);
                i39 = i12;
            }
            int i42 = i39 + 1;
            int iCharAt6 = strZzd.charAt(i39);
            if (iCharAt6 >= 55296) {
                int i43 = iCharAt6 & 8191;
                int i44 = 13;
                while (true) {
                    i11 = i42 + 1;
                    cCharAt5 = strZzd.charAt(i42);
                    if (cCharAt5 < 55296) {
                        break;
                    }
                    i43 |= (cCharAt5 & 8191) << i44;
                    i44 += 13;
                    i42 = i11;
                }
                iCharAt6 = i43 | (cCharAt5 << i44);
                i42 = i11;
            }
            int i45 = i42 + 1;
            int iCharAt7 = strZzd.charAt(i42);
            if (iCharAt7 >= 55296) {
                int i46 = iCharAt7 & 8191;
                int i47 = 13;
                while (true) {
                    i10 = i45 + 1;
                    cCharAt4 = strZzd.charAt(i45);
                    if (cCharAt4 < 55296) {
                        break;
                    }
                    i46 |= (cCharAt4 & 8191) << i47;
                    i47 += 13;
                    i45 = i10;
                }
                iCharAt7 = i46 | (cCharAt4 << i47);
                i45 = i10;
            }
            int i48 = i45 + 1;
            iCharAt = strZzd.charAt(i45);
            if (iCharAt >= 55296) {
                int i49 = iCharAt & 8191;
                int i50 = 13;
                while (true) {
                    i9 = i48 + 1;
                    cCharAt3 = strZzd.charAt(i48);
                    if (cCharAt3 < 55296) {
                        break;
                    }
                    i49 |= (cCharAt3 & 8191) << i50;
                    i50 += 13;
                    i48 = i9;
                }
                iCharAt = i49 | (cCharAt3 << i50);
                i48 = i9;
            }
            int i51 = i48 + 1;
            iCharAt2 = strZzd.charAt(i48);
            if (iCharAt2 >= 55296) {
                int i52 = iCharAt2 & 8191;
                int i53 = 13;
                while (true) {
                    i8 = i51 + 1;
                    cCharAt2 = strZzd.charAt(i51);
                    if (cCharAt2 < 55296) {
                        break;
                    }
                    i52 |= (cCharAt2 & 8191) << i53;
                    i53 += 13;
                    i51 = i8;
                }
                iCharAt2 = i52 | (cCharAt2 << i53);
                i51 = i8;
            }
            int i54 = i51 + 1;
            if (strZzd.charAt(i51) >= 55296) {
                while (true) {
                    i7 = i54 + 1;
                    if (strZzd.charAt(i54) < 55296) {
                        break;
                    }
                    i54 = i7;
                }
                i54 = i7;
            }
            int i55 = i54 + 1;
            int iCharAt8 = strZzd.charAt(i54);
            if (iCharAt8 >= 55296) {
                int i56 = iCharAt8 & 8191;
                int i57 = 13;
                while (true) {
                    i6 = i55 + 1;
                    cCharAt = strZzd.charAt(i55);
                    if (cCharAt < 55296) {
                        break;
                    }
                    i56 |= (cCharAt & 8191) << i57;
                    i57 += 13;
                    i55 = i6;
                }
                iCharAt8 = i56 | (cCharAt << i57);
                i55 = i6;
            }
            i2 = iCharAt4 + iCharAt4 + iCharAt5;
            i31 = iCharAt4;
            iArr = new int[iCharAt8 + iCharAt2 + iCharAt4];
            i3 = iCharAt6;
            i33 = i55;
            i4 = iCharAt8;
            i5 = iCharAt7;
        }
        Object[] objArrZze = zziaVar.zze();
        Class<?> cls2 = zziaVar.zza().getClass();
        int i58 = i4 + iCharAt2;
        int i59 = iCharAt + iCharAt;
        int[] iArr2 = new int[iCharAt * 3];
        Object[] objArr = new Object[i59];
        int i60 = i4;
        int i61 = i58;
        int i62 = 0;
        int i63 = 0;
        while (i33 < length) {
            int i64 = i33 + 1;
            int iCharAt9 = strZzd.charAt(i33);
            if (iCharAt9 >= c) {
                int i65 = iCharAt9 & 8191;
                int i66 = i64;
                int i67 = 13;
                while (true) {
                    i29 = i66 + 1;
                    cCharAt11 = strZzd.charAt(i66);
                    if (cCharAt11 < c) {
                        break;
                    }
                    i65 |= (cCharAt11 & 8191) << i67;
                    i67 += 13;
                    i66 = i29;
                }
                iCharAt9 = i65 | (cCharAt11 << i67);
                i14 = i29;
            } else {
                i14 = i64;
            }
            int i68 = i14 + 1;
            int iCharAt10 = strZzd.charAt(i14);
            if (iCharAt10 >= c) {
                int i69 = iCharAt10 & 8191;
                int i70 = i68;
                int i71 = 13;
                while (true) {
                    i28 = i70 + 1;
                    cCharAt10 = strZzd.charAt(i70);
                    if (cCharAt10 < c) {
                        break;
                    }
                    i69 |= (cCharAt10 & 8191) << i71;
                    i71 += 13;
                    i70 = i28;
                }
                iCharAt10 = i69 | (cCharAt10 << i71);
                i15 = i28;
            } else {
                i15 = i68;
            }
            if ((iCharAt10 & 1024) != 0) {
                iArr[i62] = i63;
                i62++;
            }
            int i72 = iCharAt10 & 255;
            int i73 = length;
            int i74 = iCharAt10 & 2048;
            int i75 = i62;
            if (i72 >= 51) {
                int i76 = i15 + 1;
                int iCharAt11 = strZzd.charAt(i15);
                if (iCharAt11 >= 55296) {
                    int i77 = iCharAt11 & 8191;
                    int i78 = i76;
                    int i79 = 13;
                    while (true) {
                        i27 = i78 + 1;
                        cCharAt9 = strZzd.charAt(i78);
                        i16 = i5;
                        if (cCharAt9 < 55296) {
                            break;
                        }
                        i77 |= (cCharAt9 & 8191) << i79;
                        i79 += 13;
                        i78 = i27;
                        i5 = i16;
                    }
                    iCharAt11 = i77 | (cCharAt9 << i79);
                    i23 = i27;
                } else {
                    i16 = i5;
                    i23 = i76;
                }
                int i80 = i72 - 51;
                int i81 = i23;
                if (i80 == 9 || i80 == 17) {
                    i24 = i2 + 1;
                    int i82 = i63 / 3;
                    objArr[i82 + i82 + 1] = objArrZze[i2];
                } else {
                    if (i80 == 12) {
                        if (zziaVar.zzc() == 1 || i74 != 0) {
                            i24 = i2 + 1;
                            int i83 = i63 / 3;
                            objArr[i83 + i83 + 1] = objArrZze[i2];
                        } else {
                            i74 = 0;
                        }
                    }
                    i25 = iCharAt11 + iCharAt11;
                    obj = objArrZze[i25];
                    if (obj instanceof Field) {
                        fieldZzy2 = (Field) obj;
                    } else {
                        fieldZzy2 = zzy(cls2, (String) obj);
                        objArrZze[i25] = fieldZzy2;
                        iArr[i61] = i63;
                        i61++;
                    }
                    int iObjectFieldOffset3 = (int) unsafe.objectFieldOffset(fieldZzy2);
                    i26 = i25 + 1;
                    obj2 = objArrZze[i26];
                    int i84 = i74;
                    if (obj2 instanceof Field) {
                        fieldZzy3 = (Field) obj2;
                    } else {
                        fieldZzy3 = zzy(cls2, (String) obj2);
                        objArrZze[i26] = fieldZzy3;
                    }
                    iObjectFieldOffset = iObjectFieldOffset3;
                    i74 = i84;
                    zziaVar = zziaVar;
                    i19 = 0;
                    int i85 = i2;
                    iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldZzy3);
                    i15 = i81;
                    i17 = i3;
                    i18 = i85;
                }
                i2 = i24;
                i25 = iCharAt11 + iCharAt11;
                obj = objArrZze[i25];
                if (obj instanceof Field) {
                    fieldZzy2 = (Field) obj;
                } else {
                    fieldZzy2 = zzy(cls2, (String) obj);
                    objArrZze[i25] = fieldZzy2;
                    iArr[i61] = i63;
                    i61++;
                }
                int iObjectFieldOffset4 = (int) unsafe.objectFieldOffset(fieldZzy2);
                i26 = i25 + 1;
                obj2 = objArrZze[i26];
                int i86 = i74;
                if (obj2 instanceof Field) {
                    fieldZzy3 = (Field) obj2;
                } else {
                    fieldZzy3 = zzy(cls2, (String) obj2);
                    objArrZze[i26] = fieldZzy3;
                }
                iObjectFieldOffset = iObjectFieldOffset4;
                i74 = i86;
                zziaVar = zziaVar;
                i19 = 0;
                int i87 = i2;
                iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldZzy3);
                i15 = i81;
                i17 = i3;
                i18 = i87;
            } else {
                i16 = i5;
                int i88 = i2 + 1;
                Field fieldZzy4 = zzy(cls2, (String) objArrZze[i2]);
                i17 = i3;
                if (i72 == 9 || i72 == 17) {
                    int i89 = i63 / 3;
                    objArr[i89 + i89 + 1] = fieldZzy4.getType();
                } else {
                    if (i72 != 27) {
                        if (i72 == 49) {
                            i22 = i2 + 2;
                            i21 = 1;
                        } else if (i72 == 12 || i72 == 30 || i72 == 44) {
                            zziaVar = zziaVar;
                            if (zziaVar.zzc() == 1 || i74 != 0) {
                                i22 = i2 + 2;
                                int i90 = i63 / 3;
                                objArr[i90 + i90 + 1] = objArrZze[i88];
                                i18 = i22;
                            } else {
                                i18 = i88;
                                i74 = 0;
                            }
                        } else if (i72 == 50) {
                            i18 = i2 + 2;
                            i60++;
                            iArr[i60] = i63;
                            int i91 = i63 / 3;
                            int i92 = i91 + i91;
                            objArr[i92] = objArrZze[i88];
                            if (i74 != 0) {
                                objArr[i92 + 1] = objArrZze[i18];
                                i18 = i2 + 3;
                            } else {
                                i74 = 0;
                            }
                            zziaVar = zziaVar;
                        }
                        iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldZzy4);
                        iObjectFieldOffset2 = 1048575;
                        if ((iCharAt10 & 4096) != 0 || i72 > 17) {
                            i19 = 0;
                        } else {
                            int i93 = i15 + 1;
                            int iCharAt12 = strZzd.charAt(i15);
                            if (iCharAt12 >= 55296) {
                                int i94 = iCharAt12 & 8191;
                                int i95 = 13;
                                while (true) {
                                    i20 = i93 + 1;
                                    cCharAt8 = strZzd.charAt(i93);
                                    if (cCharAt8 < 55296) {
                                        break;
                                    }
                                    i94 |= (cCharAt8 & 8191) << i95;
                                    i95 += 13;
                                    i93 = i20;
                                }
                                iCharAt12 = i94 | (cCharAt8 << i95);
                                i93 = i20;
                            }
                            int i96 = i31 + i31 + (iCharAt12 / 32);
                            Object obj3 = objArrZze[i96];
                            if (obj3 instanceof Field) {
                                fieldZzy = (Field) obj3;
                            } else {
                                fieldZzy = zzy(cls2, (String) obj3);
                                objArrZze[i96] = fieldZzy;
                            }
                            iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldZzy);
                            i19 = iCharAt12 % 32;
                            i15 = i93;
                            i74 = i74;
                        }
                    } else {
                        i21 = 1;
                        i22 = i2 + 2;
                    }
                    int i97 = i63 / 3;
                    objArr[i97 + i97 + i21] = objArrZze[i88];
                    i18 = i22;
                    iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldZzy4);
                    iObjectFieldOffset2 = 1048575;
                    if ((iCharAt10 & 4096) != 0) {
                        i19 = 0;
                    } else {
                        i19 = 0;
                    }
                }
                i18 = i88;
                iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldZzy4);
                iObjectFieldOffset2 = 1048575;
                if ((iCharAt10 & 4096) != 0) {
                    i19 = 0;
                } else {
                    i19 = 0;
                }
            }
            int i98 = i63 + 1;
            iArr2[i63] = iCharAt9;
            int i99 = i63 + 2;
            iArr2[i98] = (i74 != 0 ? Integer.MIN_VALUE : 0) | ((iCharAt10 & 256) != 0 ? 268435456 : 0) | ((iCharAt10 & 512) != 0 ? 536870912 : 0) | (i72 << 20) | iObjectFieldOffset;
            i63 += 3;
            iArr2[i99] = (i19 << 20) | iObjectFieldOffset2;
            i33 = i15;
            i2 = i18;
            length = i73;
            i62 = i75;
            i3 = i17;
            zziaVar = zziaVar;
            strZzd = strZzd;
            i5 = i16;
            c = 55296;
        }
        return new zzhu(iArr2, objArr, i3, i5, zziaVar.zza(), false, iArr, i4, i58, zzhwVar, zzheVar, zziqVar, zzgdVar, zzhnVar);
    }

    private static int zzm(Object obj, long j) {
        return ((Integer) zzix.zzf(obj, j)).intValue();
    }

    private final int zzn(int i) {
        return this.zzc[i + 2];
    }

    private final int zzo(int i, int i2) {
        int[] iArr = this.zzc;
        int length = (iArr.length / 3) - 1;
        while (i2 <= length) {
            int i3 = (length + i2) >>> 1;
            int i4 = i3 * 3;
            int i5 = iArr[i4];
            if (i == i5) {
                return i4;
            }
            if (i < i5) {
                length = i3 - 1;
            } else {
                i2 = i3 + 1;
            }
        }
        return -1;
    }

    private static int zzp(int i) {
        return (i >>> 20) & 255;
    }

    private final int zzq(int i) {
        return this.zzc[i + 1];
    }

    private static long zzr(Object obj, long j) {
        return ((Long) zzix.zzf(obj, j)).longValue();
    }

    private final zzgs zzs(int i) {
        int i2 = i / 3;
        return (zzgs) this.zzd[i2 + i2 + 1];
    }

    private final zzib zzt(int i) {
        Object[] objArr = this.zzd;
        int i2 = i / 3;
        int i3 = i2 + i2;
        zzib zzibVar = (zzib) objArr[i3];
        if (zzibVar != null) {
            return zzibVar;
        }
        zzib zzibVarZzb = zzhy.zza().zzb((Class) objArr[i3 + 1]);
        objArr[i3] = zzibVarZzb;
        return zzibVarZzb;
    }

    private final Object zzu(Object obj, int i, Object obj2, zziq zziqVar, Object obj3) {
        zzgs zzgsVarZzs;
        int i2 = this.zzc[i];
        Object objZzf = zzix.zzf(obj, zzq(i) & 1048575);
        if (objZzf == null || (zzgsVarZzs = zzs(i)) == null) {
            return obj2;
        }
        zzhk zzhkVarZzc = ((zzhl) zzv(i)).zzc();
        Iterator it = ((zzhm) objZzf).entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            if (!zzgsVarZzs.zza(((Integer) entry.getValue()).intValue())) {
                if (obj2 == null) {
                    obj2 = zzis.zza(obj3);
                }
                int iZzb = zzhl.zzb(zzhkVarZzc, entry.getKey(), entry.getValue());
                zzfp zzfpVar = zzfp.zza;
                byte[] bArr = new byte[iZzb];
                zzfu zzfuVar = new zzfu(bArr, 0, iZzb);
                try {
                    zzhl.zze(zzfuVar, zzhkVarZzc, entry.getKey(), entry.getValue());
                    ((zzir) obj2).zzj((i2 << 3) | 2, zzfl.zza(zzfuVar, bArr));
                    it.remove();
                } catch (IOException e) {
                    throw new RuntimeException(e);
                }
            }
        }
        return obj2;
    }

    private final Object zzv(int i) {
        int i2 = i / 3;
        return this.zzd[i2 + i2];
    }

    private final Object zzw(Object obj, int i) {
        zzib zzibVarZzt = zzt(i);
        int iZzq = zzq(i) & 1048575;
        if (!zzH(obj, i)) {
            return zzibVarZzt.zze();
        }
        Object object = zzb.getObject(obj, iZzq);
        if (zzK(object)) {
            return object;
        }
        Object objZze = zzibVarZzt.zze();
        if (object != null) {
            zzibVarZzt.zzg(objZze, object);
        }
        return objZze;
    }

    private final Object zzx(Object obj, int i, int i2) {
        zzib zzibVarZzt = zzt(i2);
        if (!zzM(obj, i, i2)) {
            return zzibVarZzt.zze();
        }
        Object object = zzb.getObject(obj, zzq(i2) & 1048575);
        if (zzK(object)) {
            return object;
        }
        Object objZze = zzibVarZzt.zze();
        if (object != null) {
            zzibVarZzt.zzg(objZze, object);
        }
        return objZze;
    }

    private static Field zzy(Class cls, String str) {
        try {
            return cls.getDeclaredField(str);
        } catch (NoSuchFieldException e) {
            Field[] declaredFields = cls.getDeclaredFields();
            for (Field field : declaredFields) {
                if (str.equals(field.getName())) {
                    return field;
                }
            }
            throw new RuntimeException("Field " + str + " for " + cls.getName() + " not found. Known fields are " + Arrays.toString(declaredFields), e);
        }
    }

    private static void zzz(Object obj) {
        if (!zzK(obj)) {
            throw new IllegalArgumentException("Mutating immutable message: ".concat(String.valueOf(String.valueOf(obj))));
        }
    }

    /* JADX WARN: Code duplicated, block: B:137:0x03a6  */
    /* JADX WARN: Code duplicated, block: B:203:0x0565  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v115, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v118, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v120, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v137 */
    /* JADX WARN: Type inference failed for: r0v185, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v253, types: [int] */
    /* JADX WARN: Type inference failed for: r0v261 */
    /* JADX WARN: Type inference failed for: r0v263 */
    /* JADX WARN: Type inference failed for: r0v264 */
    /* JADX WARN: Type inference failed for: r0v265 */
    /* JADX WARN: Type inference failed for: r0v266 */
    /* JADX WARN: Type inference failed for: r0v267 */
    /* JADX WARN: Type inference failed for: r0v268 */
    /* JADX WARN: Type inference failed for: r0v269 */
    /* JADX WARN: Type inference failed for: r0v270 */
    /* JADX WARN: Type inference failed for: r0v271 */
    /* JADX WARN: Type inference failed for: r0v272 */
    /* JADX WARN: Type inference failed for: r0v273 */
    /* JADX WARN: Type inference failed for: r0v274 */
    /* JADX WARN: Type inference failed for: r0v275 */
    /* JADX WARN: Type inference failed for: r0v276 */
    /* JADX WARN: Type inference failed for: r0v277 */
    /* JADX WARN: Type inference failed for: r0v278 */
    /* JADX WARN: Type inference failed for: r12v4, types: [int] */
    /* JADX WARN: Type inference failed for: r12v5, types: [int] */
    /* JADX WARN: Type inference failed for: r12v6, types: [int] */
    /* JADX WARN: Type inference failed for: r12v7, types: [int] */
    /* JADX WARN: Type inference failed for: r12v9, types: [int] */
    /* JADX WARN: Type inference failed for: r16v0 */
    /* JADX WARN: Type inference failed for: r16v1 */
    /* JADX WARN: Type inference failed for: r16v2 */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v120, types: [int] */
    /* JADX WARN: Type inference failed for: r1v123, types: [int] */
    /* JADX WARN: Type inference failed for: r1v162 */
    /* JADX WARN: Type inference failed for: r1v165 */
    /* JADX WARN: Type inference failed for: r1v166 */
    /* JADX WARN: Type inference failed for: r1v168 */
    /* JADX WARN: Type inference failed for: r1v169 */
    /* JADX WARN: Type inference failed for: r1v170 */
    /* JADX WARN: Type inference failed for: r1v80, types: [int] */
    /* JADX WARN: Type inference failed for: r1v82 */
    /* JADX WARN: Type inference failed for: r2v100 */
    /* JADX WARN: Type inference failed for: r2v101 */
    /* JADX WARN: Type inference failed for: r2v102 */
    /* JADX WARN: Type inference failed for: r2v103 */
    /* JADX WARN: Type inference failed for: r2v35, types: [int] */
    /* JADX WARN: Type inference failed for: r2v43, types: [int] */
    /* JADX WARN: Type inference failed for: r2v45, types: [int] */
    /* JADX WARN: Type inference failed for: r2v51 */
    /* JADX WARN: Type inference failed for: r2v52, types: [int] */
    /* JADX WARN: Type inference failed for: r2v80 */
    /* JADX WARN: Type inference failed for: r2v81, types: [int] */
    /* JADX WARN: Type inference failed for: r2v83 */
    /* JADX WARN: Type inference failed for: r2v84, types: [int] */
    /* JADX WARN: Type inference failed for: r2v98 */
    /* JADX WARN: Type inference failed for: r2v99 */
    /* JADX WARN: Type inference failed for: r3v27 */
    /* JADX WARN: Type inference failed for: r3v28, types: [int] */
    /* JADX WARN: Type inference failed for: r3v30 */
    /* JADX WARN: Type inference failed for: r3v31, types: [int] */
    /* JADX WARN: Type inference failed for: r3v36 */
    /* JADX WARN: Type inference failed for: r3v38, types: [int] */
    /* JADX WARN: Type inference failed for: r3v39 */
    /* JADX WARN: Type inference failed for: r3v45, types: [int] */
    /* JADX WARN: Type inference failed for: r3v55 */
    /* JADX WARN: Type inference failed for: r3v56 */
    /* JADX WARN: Type inference failed for: r3v57 */
    /* JADX WARN: Type inference failed for: r3v58 */
    /* JADX WARN: Type inference failed for: r3v59 */
    /* JADX WARN: Type inference failed for: r3v60 */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v12 */
    /* JADX WARN: Type inference failed for: r4v13 */
    /* JADX WARN: Type inference failed for: r4v14 */
    /* JADX WARN: Type inference failed for: r4v15 */
    /* JADX WARN: Type inference failed for: r4v16 */
    /* JADX WARN: Type inference failed for: r4v17 */
    /* JADX WARN: Type inference failed for: r4v18 */
    /* JADX WARN: Type inference failed for: r4v19 */
    /* JADX WARN: Type inference failed for: r4v20 */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v33 */
    /* JADX WARN: Type inference failed for: r4v34, types: [int] */
    /* JADX WARN: Type inference failed for: r4v38 */
    /* JADX WARN: Type inference failed for: r4v39 */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v41, types: [int] */
    /* JADX WARN: Type inference failed for: r4v42 */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r4v63 */
    /* JADX WARN: Type inference failed for: r4v64 */
    /* JADX WARN: Type inference failed for: r4v7 */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r4v9 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v22 */
    /* JADX WARN: Type inference failed for: r5v3, types: [int] */
    @Override // com.google.android.gms.internal.play_billing.zzib
    public final int zza(Object obj) {
        int i;
        ?? r16;
        ?? r5;
        int iZzy;
        int iZzy2;
        int iZzy3;
        int iZzz;
        int iZzy4;
        int iZzy5;
        int iZzb;
        int iZzy6;
        ?? Zzh;
        int size;
        int iZzy7;
        int iZzb2;
        int iZzy8;
        int iZzb3;
        int iZzy9;
        ?? Zzy;
        ?? Zzy2;
        ?? Zza;
        int iZzf;
        int iZzy10;
        int iZzy11;
        ?? r4;
        Unsafe unsafe = zzb;
        boolean z = false;
        int i2 = 1048575;
        ?? r1 = 0;
        int i3 = 0;
        int i4 = 0;
        int i5 = 1048575;
        while (true) {
            int[] iArr = this.zzc;
            if (i3 >= iArr.length) {
                int iZza = i4 + ((zzgp) obj).zzc.zza();
                if (!this.zzh) {
                    return iZza;
                }
                zzii zziiVar = ((zzgm) obj).zzb.zza;
                int iZzc = zziiVar.zzc();
                int iZzc2 = 0;
                for (int i6 = 0; i6 < iZzc; i6++) {
                    Map.Entry entryZzg = zziiVar.zzg(i6);
                    iZzc2 += zzgh.zzc(((zzie) entryZzg).zza(), entryZzg.getValue());
                }
                for (Map.Entry entry : zziiVar.zzd()) {
                    iZzc2 += zzgh.zzc((zzgg) entry.getKey(), entry.getValue());
                }
                return iZza + iZzc2;
            }
            int iZzq = zzq(i3);
            int iZzp = zzp(iZzq);
            int i7 = iArr[i3];
            int i8 = iArr[i3 + 2];
            int i9 = i8 & i2;
            ?? r2 = r1;
            if (iZzp <= 17) {
                if (i9 != i5) {
                    r2 = i9 == i2 ? z : unsafe.getInt(obj, i9);
                    i5 = i9;
                }
                i = i5;
                r16 = r2;
                r5 = 1 << (i8 >>> 20);
            } else {
                i = i5;
                r16 = r1 == true ? 1 : 0;
                r5 = z;
            }
            int i10 = iZzq & i2;
            if (iZzp >= zzgi.DOUBLE_LIST_PACKED.zza()) {
                zzgi.SINT64_LIST_PACKED.zza();
            }
            long j = i10;
            switch (iZzp) {
                case 0:
                    if (zzI(obj, i3, i, r16 == true ? 1 : 0, r5)) {
                        iZzy = zzfx.zzy(i7 << 3);
                        Zza = iZzy + 8;
                        i4 += Zza;
                    }
                    break;
                case 1:
                    if (zzI(obj, i3, i, r16 == true ? 1 : 0, r5)) {
                        iZzy2 = zzfx.zzy(i7 << 3);
                        Zza = iZzy2 + 4;
                        i4 += Zza;
                    }
                    break;
                case 2:
                    if (zzI(obj, i3, i, r16 == true ? 1 : 0, r5)) {
                        long j2 = unsafe.getLong(obj, j);
                        iZzy3 = zzfx.zzy(i7 << 3);
                        iZzz = zzfx.zzz(j2);
                        Zza = iZzy3 + iZzz;
                        i4 += Zza;
                    }
                    break;
                case 3:
                    if (zzI(obj, i3, i, r16 == true ? 1 : 0, r5)) {
                        long j3 = unsafe.getLong(obj, j);
                        iZzy3 = zzfx.zzy(i7 << 3);
                        iZzz = zzfx.zzz(j3);
                        Zza = iZzy3 + iZzz;
                        i4 += Zza;
                    }
                    break;
                case 4:
                    if (zzI(obj, i3, i, r16 == true ? 1 : 0, r5)) {
                        long j4 = unsafe.getInt(obj, j);
                        iZzy3 = zzfx.zzy(i7 << 3);
                        iZzz = zzfx.zzz(j4);
                        Zza = iZzy3 + iZzz;
                        i4 += Zza;
                    }
                    break;
                case 5:
                    if (zzI(obj, i3, i, r16 == true ? 1 : 0, r5)) {
                        iZzy = zzfx.zzy(i7 << 3);
                        Zza = iZzy + 8;
                        i4 += Zza;
                    }
                    break;
                case 6:
                    if (zzI(obj, i3, i, r16 == true ? 1 : 0, r5)) {
                        iZzy2 = zzfx.zzy(i7 << 3);
                        Zza = iZzy2 + 4;
                        i4 += Zza;
                    }
                    break;
                case 7:
                    if (zzI(obj, i3, i, r16 == true ? 1 : 0, r5)) {
                        iZzy4 = zzfx.zzy(i7 << 3);
                        Zza = iZzy4 + 1;
                        i4 += Zza;
                    }
                    break;
                case 8:
                    if (zzI(obj, i3, i, r16 == true ? 1 : 0, r5)) {
                        int i11 = i7 << 3;
                        Object object = unsafe.getObject(obj, j);
                        if (object instanceof zzfp) {
                            iZzy5 = zzfx.zzy(i11);
                            iZzb = ((zzfp) object).zzd();
                            iZzy6 = zzfx.zzy(iZzb);
                        } else {
                            iZzy5 = zzfx.zzy(i11);
                            int i12 = zzjc.zza;
                            iZzb = zziz.zzb((String) object);
                            iZzy6 = zzfx.zzy(iZzb);
                        }
                        Zza = iZzy5 + iZzy6 + iZzb;
                        i4 += Zza;
                    }
                    break;
                case 9:
                    if (zzI(obj, i3, i, r16 == true ? 1 : 0, r5)) {
                        Object object2 = unsafe.getObject(obj, j);
                        zzib zzibVarZzt = zzt(i3);
                        int i13 = zzic.zza;
                        iZzy5 = zzfx.zzy(i7 << 3);
                        iZzb = ((zzfa) object2).zzi(zzibVarZzt);
                        iZzy6 = zzfx.zzy(iZzb);
                        Zza = iZzy5 + iZzy6 + iZzb;
                        i4 += Zza;
                    }
                    break;
                case 10:
                    if (zzI(obj, i3, i, r16 == true ? 1 : 0, r5)) {
                        zzfp zzfpVar = (zzfp) unsafe.getObject(obj, j);
                        iZzy5 = zzfx.zzy(i7 << 3);
                        iZzb = zzfpVar.zzd();
                        iZzy6 = zzfx.zzy(iZzb);
                        Zza = iZzy5 + iZzy6 + iZzb;
                        i4 += Zza;
                    }
                    break;
                case 11:
                    if (zzI(obj, i3, i, r16 == true ? 1 : 0, r5)) {
                        int i14 = unsafe.getInt(obj, j);
                        iZzy3 = zzfx.zzy(i7 << 3);
                        iZzz = zzfx.zzy(i14);
                        Zza = iZzy3 + iZzz;
                        i4 += Zza;
                    }
                    break;
                case 12:
                    if (zzI(obj, i3, i, r16 == true ? 1 : 0, r5)) {
                        long j5 = unsafe.getInt(obj, j);
                        iZzy3 = zzfx.zzy(i7 << 3);
                        iZzz = zzfx.zzz(j5);
                        Zza = iZzy3 + iZzz;
                        i4 += Zza;
                    }
                    break;
                case 13:
                    if (zzI(obj, i3, i, r16 == true ? 1 : 0, r5)) {
                        iZzy2 = zzfx.zzy(i7 << 3);
                        Zza = iZzy2 + 4;
                        i4 += Zza;
                    }
                    break;
                case 14:
                    if (zzI(obj, i3, i, r16 == true ? 1 : 0, r5)) {
                        iZzy = zzfx.zzy(i7 << 3);
                        Zza = iZzy + 8;
                        i4 += Zza;
                    }
                    break;
                case 15:
                    if (zzI(obj, i3, i, r16 == true ? 1 : 0, r5)) {
                        int i15 = unsafe.getInt(obj, j);
                        iZzy3 = zzfx.zzy(i7 << 3);
                        iZzz = zzfx.zzy((i15 >> 31) ^ (i15 + i15));
                        Zza = iZzy3 + iZzz;
                        i4 += Zza;
                    }
                    break;
                case 16:
                    if (zzI(obj, i3, i, r16 == true ? 1 : 0, r5)) {
                        long j6 = unsafe.getLong(obj, j);
                        iZzy3 = zzfx.zzy(i7 << 3);
                        iZzz = zzfx.zzz((j6 >> 63) ^ (j6 + j6));
                        Zza = iZzy3 + iZzz;
                        i4 += Zza;
                    }
                    break;
                case 17:
                    if (zzI(obj, i3, i, r16 == true ? 1 : 0, r5)) {
                        Zza = zzic.zza(i7, (zzhr) unsafe.getObject(obj, j), zzt(i3));
                        i4 += Zza;
                    }
                    break;
                case 18:
                    Zza = zzic.zze(i7, (List) unsafe.getObject(obj, j), z);
                    i4 += Zza;
                    break;
                case 19:
                    Zza = zzic.zzc(i7, (List) unsafe.getObject(obj, j), z);
                    i4 += Zza;
                    break;
                case 20:
                    List list = (List) unsafe.getObject(obj, j);
                    int i16 = zzic.zza;
                    if (list.size() == 0) {
                        Zzh = z;
                    } else {
                        Zzh = zzic.zzh(list) + (list.size() * zzfx.zzy(i7 << 3));
                    }
                    i4 += Zzh;
                    break;
                case 21:
                    List list2 = (List) unsafe.getObject(obj, j);
                    int i17 = zzic.zza;
                    size = list2.size();
                    if (size == 0) {
                        Zza = z;
                    } else {
                        iZzy3 = zzic.zzl(list2);
                        iZzy7 = zzfx.zzy(i7 << 3);
                        iZzz = size * iZzy7;
                        Zza = iZzy3 + iZzz;
                    }
                    i4 += Zza;
                    break;
                case 22:
                    List list3 = (List) unsafe.getObject(obj, j);
                    int i18 = zzic.zza;
                    size = list3.size();
                    if (size == 0) {
                        Zza = z;
                    } else {
                        iZzy3 = zzic.zzg(list3);
                        iZzy7 = zzfx.zzy(i7 << 3);
                        iZzz = size * iZzy7;
                        Zza = iZzy3 + iZzz;
                    }
                    i4 += Zza;
                    break;
                case 23:
                    Zza = zzic.zze(i7, (List) unsafe.getObject(obj, j), z);
                    i4 += Zza;
                    break;
                case 24:
                    Zza = zzic.zzc(i7, (List) unsafe.getObject(obj, j), z);
                    i4 += Zza;
                    break;
                case 25:
                    List list4 = (List) unsafe.getObject(obj, j);
                    int i19 = zzic.zza;
                    int size2 = list4.size();
                    if (size2 == 0) {
                        Zza = z;
                    } else {
                        Zza = size2 * (zzfx.zzy(i7 << 3) + 1);
                    }
                    i4 += Zza;
                    break;
                case 26:
                    ?? r0 = (List) unsafe.getObject(obj, j);
                    int i20 = zzic.zza;
                    int size3 = r0.size();
                    if (size3 == 0) {
                        Zzh = z;
                    } else {
                        int iZzy12 = zzfx.zzy(i7 << 3) * size3;
                        if (r0 instanceof zzhd) {
                            zzhd zzhdVar = (zzhd) r0;
                            Zzh = iZzy12;
                            for (?? r3 = z; r3 < size3; r3++) {
                                Object objZza = zzhdVar.zza();
                                if (objZza instanceof zzfp) {
                                    iZzb3 = ((zzfp) objZza).zzd();
                                    iZzy9 = zzfx.zzy(iZzb3);
                                } else {
                                    int i21 = zzjc.zza;
                                    iZzb3 = zziz.zzb((String) objZza);
                                    iZzy9 = zzfx.zzy(iZzb3);
                                }
                                Zzh += iZzy9 + iZzb3;
                            }
                        } else {
                            Zzh = iZzy12;
                            for (?? r6 = z; r6 < size3; r6++) {
                                Object obj2 = r0.get(r6);
                                if (obj2 instanceof zzfp) {
                                    iZzb2 = ((zzfp) obj2).zzd();
                                    iZzy8 = zzfx.zzy(iZzb2);
                                } else {
                                    int i22 = zzjc.zza;
                                    iZzb2 = zziz.zzb((String) obj2);
                                    iZzy8 = zzfx.zzy(iZzb2);
                                }
                                Zzh += iZzy8 + iZzb2;
                            }
                        }
                    }
                    i4 += Zzh;
                    break;
                case 27:
                    ?? r7 = (List) unsafe.getObject(obj, j);
                    zzib zzibVarZzt2 = zzt(i3);
                    int i23 = zzic.zza;
                    int size4 = r7.size();
                    if (size4 == 0) {
                        Zzy = z;
                    } else {
                        Zzy = zzfx.zzy(i7 << 3) * size4;
                        for (?? r8 = z; r8 < size4; r8++) {
                            int iZzi = ((zzfa) r7.get(r8)).zzi(zzibVarZzt2);
                            Zzy = (Zzy == true ? 1 : 0) + zzfx.zzy(iZzi) + iZzi;
                        }
                    }
                    i4 += Zzy;
                    break;
                case 28:
                    ?? r9 = (List) unsafe.getObject(obj, j);
                    int i24 = zzic.zza;
                    int size5 = r9.size();
                    if (size5 == 0) {
                        Zzy2 = z;
                    } else {
                        Zzy2 = size5 * zzfx.zzy(i7 << 3);
                        for (?? r10 = z; r10 < r9.size(); r10++) {
                            int iZzd = ((zzfp) r9.get(r10)).zzd();
                            Zzy2 += zzfx.zzy(iZzd) + iZzd;
                        }
                    }
                    i4 += Zzy2;
                    break;
                case 29:
                    List list5 = (List) unsafe.getObject(obj, j);
                    int i25 = zzic.zza;
                    size = list5.size();
                    if (size == 0) {
                        Zza = z;
                    } else {
                        iZzy3 = zzic.zzk(list5);
                        iZzy7 = zzfx.zzy(i7 << 3);
                        iZzz = size * iZzy7;
                        Zza = iZzy3 + iZzz;
                    }
                    i4 += Zza;
                    break;
                case 30:
                    List list6 = (List) unsafe.getObject(obj, j);
                    int i26 = zzic.zza;
                    size = list6.size();
                    if (size == 0) {
                        Zza = z;
                    } else {
                        iZzy3 = zzic.zzb(list6);
                        iZzy7 = zzfx.zzy(i7 << 3);
                        iZzz = size * iZzy7;
                        Zza = iZzy3 + iZzz;
                    }
                    i4 += Zza;
                    break;
                case 31:
                    Zza = zzic.zzc(i7, (List) unsafe.getObject(obj, j), z);
                    i4 += Zza;
                    break;
                case 32:
                    Zza = zzic.zze(i7, (List) unsafe.getObject(obj, j), z);
                    i4 += Zza;
                    break;
                case 33:
                    List list7 = (List) unsafe.getObject(obj, j);
                    int i27 = zzic.zza;
                    size = list7.size();
                    if (size == 0) {
                        Zza = z;
                    } else {
                        iZzy3 = zzic.zzi(list7);
                        iZzy7 = zzfx.zzy(i7 << 3);
                        iZzz = size * iZzy7;
                        Zza = iZzy3 + iZzz;
                    }
                    i4 += Zza;
                    break;
                case 34:
                    List list8 = (List) unsafe.getObject(obj, j);
                    int i28 = zzic.zza;
                    size = list8.size();
                    if (size == 0) {
                        Zza = z;
                    } else {
                        iZzy3 = zzic.zzj(list8);
                        iZzy7 = zzfx.zzy(i7 << 3);
                        iZzz = size * iZzy7;
                        Zza = iZzy3 + iZzz;
                    }
                    i4 += Zza;
                    break;
                case 35:
                    iZzf = zzic.zzf((List) unsafe.getObject(obj, j));
                    if (iZzf > 0) {
                        iZzy10 = zzfx.zzy(i7 << 3);
                        iZzy11 = zzfx.zzy(iZzf);
                        Zzy2 = iZzy10 + iZzy11 + iZzf;
                        i4 += Zzy2;
                    }
                    break;
                case 36:
                    iZzf = zzic.zzd((List) unsafe.getObject(obj, j));
                    if (iZzf > 0) {
                        iZzy10 = zzfx.zzy(i7 << 3);
                        iZzy11 = zzfx.zzy(iZzf);
                        Zzy2 = iZzy10 + iZzy11 + iZzf;
                        i4 += Zzy2;
                    }
                    break;
                case 37:
                    iZzf = zzic.zzh((List) unsafe.getObject(obj, j));
                    if (iZzf > 0) {
                        iZzy10 = zzfx.zzy(i7 << 3);
                        iZzy11 = zzfx.zzy(iZzf);
                        Zzy2 = iZzy10 + iZzy11 + iZzf;
                        i4 += Zzy2;
                    }
                    break;
                case 38:
                    iZzf = zzic.zzl((List) unsafe.getObject(obj, j));
                    if (iZzf > 0) {
                        iZzy10 = zzfx.zzy(i7 << 3);
                        iZzy11 = zzfx.zzy(iZzf);
                        Zzy2 = iZzy10 + iZzy11 + iZzf;
                        i4 += Zzy2;
                    }
                    break;
                case 39:
                    iZzf = zzic.zzg((List) unsafe.getObject(obj, j));
                    if (iZzf > 0) {
                        iZzy10 = zzfx.zzy(i7 << 3);
                        iZzy11 = zzfx.zzy(iZzf);
                        Zzy2 = iZzy10 + iZzy11 + iZzf;
                        i4 += Zzy2;
                    }
                    break;
                case 40:
                    iZzf = zzic.zzf((List) unsafe.getObject(obj, j));
                    if (iZzf > 0) {
                        iZzy10 = zzfx.zzy(i7 << 3);
                        iZzy11 = zzfx.zzy(iZzf);
                        Zzy2 = iZzy10 + iZzy11 + iZzf;
                        i4 += Zzy2;
                    }
                    break;
                case 41:
                    iZzf = zzic.zzd((List) unsafe.getObject(obj, j));
                    if (iZzf > 0) {
                        iZzy10 = zzfx.zzy(i7 << 3);
                        iZzy11 = zzfx.zzy(iZzf);
                        Zzy2 = iZzy10 + iZzy11 + iZzf;
                        i4 += Zzy2;
                    }
                    break;
                case 42:
                    List list9 = (List) unsafe.getObject(obj, j);
                    int i29 = zzic.zza;
                    iZzf = list9.size();
                    if (iZzf > 0) {
                        iZzy10 = zzfx.zzy(i7 << 3);
                        iZzy11 = zzfx.zzy(iZzf);
                        Zzy2 = iZzy10 + iZzy11 + iZzf;
                        i4 += Zzy2;
                    }
                    break;
                case 43:
                    iZzf = zzic.zzk((List) unsafe.getObject(obj, j));
                    if (iZzf > 0) {
                        iZzy10 = zzfx.zzy(i7 << 3);
                        iZzy11 = zzfx.zzy(iZzf);
                        Zzy2 = iZzy10 + iZzy11 + iZzf;
                        i4 += Zzy2;
                    }
                    break;
                case 44:
                    iZzf = zzic.zzb((List) unsafe.getObject(obj, j));
                    if (iZzf > 0) {
                        iZzy10 = zzfx.zzy(i7 << 3);
                        iZzy11 = zzfx.zzy(iZzf);
                        Zzy2 = iZzy10 + iZzy11 + iZzf;
                        i4 += Zzy2;
                    }
                    break;
                case 45:
                    iZzf = zzic.zzd((List) unsafe.getObject(obj, j));
                    if (iZzf > 0) {
                        iZzy10 = zzfx.zzy(i7 << 3);
                        iZzy11 = zzfx.zzy(iZzf);
                        Zzy2 = iZzy10 + iZzy11 + iZzf;
                        i4 += Zzy2;
                    }
                    break;
                case 46:
                    iZzf = zzic.zzf((List) unsafe.getObject(obj, j));
                    if (iZzf > 0) {
                        iZzy10 = zzfx.zzy(i7 << 3);
                        iZzy11 = zzfx.zzy(iZzf);
                        Zzy2 = iZzy10 + iZzy11 + iZzf;
                        i4 += Zzy2;
                    }
                    break;
                case 47:
                    iZzf = zzic.zzi((List) unsafe.getObject(obj, j));
                    if (iZzf > 0) {
                        iZzy10 = zzfx.zzy(i7 << 3);
                        iZzy11 = zzfx.zzy(iZzf);
                        Zzy2 = iZzy10 + iZzy11 + iZzf;
                        i4 += Zzy2;
                    }
                    break;
                case 48:
                    iZzf = zzic.zzj((List) unsafe.getObject(obj, j));
                    if (iZzf > 0) {
                        iZzy10 = zzfx.zzy(i7 << 3);
                        iZzy11 = zzfx.zzy(iZzf);
                        Zzy2 = iZzy10 + iZzy11 + iZzf;
                        i4 += Zzy2;
                    }
                    break;
                case 49:
                    ?? r11 = (List) unsafe.getObject(obj, j);
                    zzib zzibVarZzt3 = zzt(i3);
                    int i30 = zzic.zza;
                    int size6 = r11.size();
                    if (size6 == 0) {
                        r4 = z;
                    } else {
                        boolean z2 = z;
                        r4 = z2;
                        ?? r12 = z2;
                        while (r12 < size6) {
                            int iZza2 = zzic.zza(i7, (zzhr) r11.get(r12), zzibVarZzt3);
                            r12++;
                            r4 = (r4 == true ? 1 : 0) + iZza2;
                        }
                    }
                    i4 += r4;
                    break;
                case 50:
                    zzhm zzhmVar = (zzhm) unsafe.getObject(obj, j);
                    zzhl zzhlVar = (zzhl) zzv(i3);
                    if (zzhmVar.isEmpty()) {
                        Zzh = z;
                    } else {
                        Zzh = z;
                        for (Map.Entry entry2 : zzhmVar.entrySet()) {
                            Zzh += zzhlVar.zza(i7, entry2.getKey(), entry2.getValue());
                        }
                    }
                    i4 += Zzh;
                    break;
                case 51:
                    if (zzM(obj, i7, i3)) {
                        iZzy = zzfx.zzy(i7 << 3);
                        Zza = iZzy + 8;
                        i4 += Zza;
                    }
                    break;
                case 52:
                    if (zzM(obj, i7, i3)) {
                        iZzy2 = zzfx.zzy(i7 << 3);
                        Zza = iZzy2 + 4;
                        i4 += Zza;
                    }
                    break;
                case 53:
                    if (zzM(obj, i7, i3)) {
                        long jZzr = zzr(obj, j);
                        iZzy3 = zzfx.zzy(i7 << 3);
                        iZzz = zzfx.zzz(jZzr);
                        Zza = iZzy3 + iZzz;
                        i4 += Zza;
                    }
                    break;
                case 54:
                    if (zzM(obj, i7, i3)) {
                        long jZzr2 = zzr(obj, j);
                        iZzy3 = zzfx.zzy(i7 << 3);
                        iZzz = zzfx.zzz(jZzr2);
                        Zza = iZzy3 + iZzz;
                        i4 += Zza;
                    }
                    break;
                case 55:
                    if (zzM(obj, i7, i3)) {
                        long jZzm = zzm(obj, j);
                        iZzy3 = zzfx.zzy(i7 << 3);
                        iZzz = zzfx.zzz(jZzm);
                        Zza = iZzy3 + iZzz;
                        i4 += Zza;
                    }
                    break;
                case 56:
                    if (zzM(obj, i7, i3)) {
                        iZzy = zzfx.zzy(i7 << 3);
                        Zza = iZzy + 8;
                        i4 += Zza;
                    }
                    break;
                case 57:
                    if (zzM(obj, i7, i3)) {
                        iZzy2 = zzfx.zzy(i7 << 3);
                        Zza = iZzy2 + 4;
                        i4 += Zza;
                    }
                    break;
                case 58:
                    if (zzM(obj, i7, i3)) {
                        iZzy4 = zzfx.zzy(i7 << 3);
                        Zza = iZzy4 + 1;
                        i4 += Zza;
                    }
                    break;
                case 59:
                    if (zzM(obj, i7, i3)) {
                        int i31 = i7 << 3;
                        Object object3 = unsafe.getObject(obj, j);
                        if (object3 instanceof zzfp) {
                            iZzy5 = zzfx.zzy(i31);
                            iZzb = ((zzfp) object3).zzd();
                            iZzy6 = zzfx.zzy(iZzb);
                        } else {
                            iZzy5 = zzfx.zzy(i31);
                            int i32 = zzjc.zza;
                            iZzb = zziz.zzb((String) object3);
                            iZzy6 = zzfx.zzy(iZzb);
                        }
                        Zza = iZzy5 + iZzy6 + iZzb;
                        i4 += Zza;
                    }
                    break;
                case 60:
                    if (zzM(obj, i7, i3)) {
                        Object object4 = unsafe.getObject(obj, j);
                        zzib zzibVarZzt4 = zzt(i3);
                        int i33 = zzic.zza;
                        iZzy5 = zzfx.zzy(i7 << 3);
                        iZzb = ((zzfa) object4).zzi(zzibVarZzt4);
                        iZzy6 = zzfx.zzy(iZzb);
                        Zza = iZzy5 + iZzy6 + iZzb;
                        i4 += Zza;
                    }
                    break;
                case 61:
                    if (zzM(obj, i7, i3)) {
                        zzfp zzfpVar2 = (zzfp) unsafe.getObject(obj, j);
                        iZzy5 = zzfx.zzy(i7 << 3);
                        iZzb = zzfpVar2.zzd();
                        iZzy6 = zzfx.zzy(iZzb);
                        Zza = iZzy5 + iZzy6 + iZzb;
                        i4 += Zza;
                    }
                    break;
                case 62:
                    if (zzM(obj, i7, i3)) {
                        int iZzm = zzm(obj, j);
                        iZzy3 = zzfx.zzy(i7 << 3);
                        iZzz = zzfx.zzy(iZzm);
                        Zza = iZzy3 + iZzz;
                        i4 += Zza;
                    }
                    break;
                case 63:
                    if (zzM(obj, i7, i3)) {
                        long jZzm2 = zzm(obj, j);
                        iZzy3 = zzfx.zzy(i7 << 3);
                        iZzz = zzfx.zzz(jZzm2);
                        Zza = iZzy3 + iZzz;
                        i4 += Zza;
                    }
                    break;
                case 64:
                    if (zzM(obj, i7, i3)) {
                        iZzy2 = zzfx.zzy(i7 << 3);
                        Zza = iZzy2 + 4;
                        i4 += Zza;
                    }
                    break;
                case 65:
                    if (zzM(obj, i7, i3)) {
                        iZzy = zzfx.zzy(i7 << 3);
                        Zza = iZzy + 8;
                        i4 += Zza;
                    }
                    break;
                case 66:
                    if (zzM(obj, i7, i3)) {
                        int iZzm2 = zzm(obj, j);
                        iZzy3 = zzfx.zzy(i7 << 3);
                        iZzz = zzfx.zzy((iZzm2 >> 31) ^ (iZzm2 + iZzm2));
                        Zza = iZzy3 + iZzz;
                        i4 += Zza;
                    }
                    break;
                case 67:
                    if (zzM(obj, i7, i3)) {
                        long jZzr3 = zzr(obj, j);
                        iZzy3 = zzfx.zzy(i7 << 3);
                        iZzz = zzfx.zzz((jZzr3 >> 63) ^ (jZzr3 + jZzr3));
                        Zza = iZzy3 + iZzz;
                        i4 += Zza;
                    }
                    break;
                case 68:
                    if (zzM(obj, i7, i3)) {
                        Zza = zzic.zza(i7, (zzhr) unsafe.getObject(obj, j), zzt(i3));
                        i4 += Zza;
                    }
                    break;
            }
            i3 += 3;
            i5 = i;
            r1 = r16;
            z = false;
            i2 = 1048575;
        }
    }

    @Override // com.google.android.gms.internal.play_billing.zzib
    public final int zzb(Object obj) {
        int i;
        long jDoubleToLongBits;
        int iFloatToIntBits;
        int i2;
        int iHashCode = 0;
        for (int i3 = 0; i3 < this.zzc.length; i3 += 3) {
            int iZzq = zzq(i3);
            int iZzp = zzp(iZzq);
            if (iZzp <= 50 || iZzp >= 69) {
                long j = iZzq & 1048575;
                int iHashCode2 = 37;
                switch (iZzp) {
                    case 0:
                        i = iHashCode * 53;
                        jDoubleToLongBits = Double.doubleToLongBits(zzix.zza(obj, j));
                        byte[] bArr = zzgv.zza;
                        iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                        iHashCode = i + iFloatToIntBits;
                        break;
                    case 1:
                        i = iHashCode * 53;
                        iFloatToIntBits = Float.floatToIntBits(zzix.zzb(obj, j));
                        iHashCode = i + iFloatToIntBits;
                        break;
                    case 2:
                        i = iHashCode * 53;
                        jDoubleToLongBits = zzix.zzd(obj, j);
                        byte[] bArr2 = zzgv.zza;
                        iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                        iHashCode = i + iFloatToIntBits;
                        break;
                    case 3:
                        i = iHashCode * 53;
                        jDoubleToLongBits = zzix.zzd(obj, j);
                        byte[] bArr3 = zzgv.zza;
                        iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                        iHashCode = i + iFloatToIntBits;
                        break;
                    case 4:
                        i = iHashCode * 53;
                        iFloatToIntBits = zzix.zzc(obj, j);
                        iHashCode = i + iFloatToIntBits;
                        break;
                    case 5:
                        i = iHashCode * 53;
                        jDoubleToLongBits = zzix.zzd(obj, j);
                        byte[] bArr4 = zzgv.zza;
                        iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                        iHashCode = i + iFloatToIntBits;
                        break;
                    case 6:
                        i = iHashCode * 53;
                        iFloatToIntBits = zzix.zzc(obj, j);
                        iHashCode = i + iFloatToIntBits;
                        break;
                    case 7:
                        i = iHashCode * 53;
                        iFloatToIntBits = zzgv.zza(zzix.zzt(obj, j));
                        iHashCode = i + iFloatToIntBits;
                        break;
                    case 8:
                        i = iHashCode * 53;
                        iFloatToIntBits = ((String) zzix.zzf(obj, j)).hashCode();
                        iHashCode = i + iFloatToIntBits;
                        break;
                    case 9:
                        i2 = iHashCode * 53;
                        Object objZzf = zzix.zzf(obj, j);
                        if (objZzf != null) {
                            iHashCode2 = objZzf.hashCode();
                        }
                        iHashCode = i2 + iHashCode2;
                        break;
                    case 10:
                        i = iHashCode * 53;
                        iFloatToIntBits = zzix.zzf(obj, j).hashCode();
                        iHashCode = i + iFloatToIntBits;
                        break;
                    case 11:
                        i = iHashCode * 53;
                        iFloatToIntBits = zzix.zzc(obj, j);
                        iHashCode = i + iFloatToIntBits;
                        break;
                    case 12:
                        i = iHashCode * 53;
                        iFloatToIntBits = zzix.zzc(obj, j);
                        iHashCode = i + iFloatToIntBits;
                        break;
                    case 13:
                        i = iHashCode * 53;
                        iFloatToIntBits = zzix.zzc(obj, j);
                        iHashCode = i + iFloatToIntBits;
                        break;
                    case 14:
                        i = iHashCode * 53;
                        jDoubleToLongBits = zzix.zzd(obj, j);
                        byte[] bArr5 = zzgv.zza;
                        iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                        iHashCode = i + iFloatToIntBits;
                        break;
                    case 15:
                        i = iHashCode * 53;
                        iFloatToIntBits = zzix.zzc(obj, j);
                        iHashCode = i + iFloatToIntBits;
                        break;
                    case 16:
                        i = iHashCode * 53;
                        jDoubleToLongBits = zzix.zzd(obj, j);
                        byte[] bArr6 = zzgv.zza;
                        iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                        iHashCode = i + iFloatToIntBits;
                        break;
                    case 17:
                        i2 = iHashCode * 53;
                        Object objZzf2 = zzix.zzf(obj, j);
                        if (objZzf2 != null) {
                            iHashCode2 = objZzf2.hashCode();
                        }
                        iHashCode = i2 + iHashCode2;
                        break;
                    case 18:
                    case 19:
                    case 20:
                    case 21:
                    case 22:
                    case 23:
                    case 24:
                    case 25:
                    case 26:
                    case 27:
                    case 28:
                    case 29:
                    case 30:
                    case 31:
                    case 32:
                    case 33:
                    case 34:
                    case 35:
                    case 36:
                    case 37:
                    case 38:
                    case 39:
                    case 40:
                    case 41:
                    case 42:
                    case 43:
                    case 44:
                    case 45:
                    case 46:
                    case 47:
                    case 48:
                    case 49:
                        i = iHashCode * 53;
                        iFloatToIntBits = zzix.zzf(obj, j).hashCode();
                        iHashCode = i + iFloatToIntBits;
                        break;
                    case 50:
                        i = iHashCode * 53;
                        iFloatToIntBits = zzix.zzf(obj, j).hashCode();
                        iHashCode = i + iFloatToIntBits;
                        break;
                }
            }
        }
        int i4 = this.zzk;
        while (true) {
            int[] iArr = this.zzi;
            if (i4 >= iArr.length) {
                int iHashCode3 = (iHashCode * 53) + ((zzgp) obj).zzc.hashCode();
                return this.zzh ? (iHashCode3 * 53) + ((zzgm) obj).zzb.zza.hashCode() : iHashCode3;
            }
            int i5 = iArr[i4];
            if (!zzM(obj, 0, i5)) {
                iHashCode = (iHashCode * 53) + zzix.zzf(obj, zzq(i5) & 1048575).hashCode();
            }
            i4++;
        }
    }

    /* JADX WARN: Code duplicated, block: B:606:0x0ef2 A[PHI: r4 r5 r6 r7 r8 r11 r18 r20
  0x0ef2: PHI (r4v121 int) = 
  (r4v96 int)
  (r4v97 int)
  (r4v98 int)
  (r4v99 int)
  (r4v100 int)
  (r4v101 int)
  (r4v102 int)
  (r4v103 int)
  (r4v104 int)
  (r4v113 int)
  (r36v10 int)
 binds: [B:604:0x0edb, B:601:0x0eb6, B:598:0x0e95, B:595:0x0e74, B:592:0x0e53, B:589:0x0e31, B:582:0x0e06, B:568:0x0dc7, B:566:0x0daf, B:562:0x0d76, B:532:0x0c6b] A[DONT_GENERATE, DONT_INLINE]
  0x0ef2: PHI (r5v107 com.google.android.gms.internal.play_billing.zzfd) = 
  (r5v92 com.google.android.gms.internal.play_billing.zzfd)
  (r5v93 com.google.android.gms.internal.play_billing.zzfd)
  (r5v94 com.google.android.gms.internal.play_billing.zzfd)
  (r5v95 com.google.android.gms.internal.play_billing.zzfd)
  (r5v96 com.google.android.gms.internal.play_billing.zzfd)
  (r5v97 com.google.android.gms.internal.play_billing.zzfd)
  (r5v98 com.google.android.gms.internal.play_billing.zzfd)
  (r5v99 com.google.android.gms.internal.play_billing.zzfd)
  (r5v100 com.google.android.gms.internal.play_billing.zzfd)
  (r5v103 com.google.android.gms.internal.play_billing.zzfd)
  (r5v108 com.google.android.gms.internal.play_billing.zzfd)
 binds: [B:604:0x0edb, B:601:0x0eb6, B:598:0x0e95, B:595:0x0e74, B:592:0x0e53, B:589:0x0e31, B:582:0x0e06, B:568:0x0dc7, B:566:0x0daf, B:562:0x0d76, B:532:0x0c6b] A[DONT_GENERATE, DONT_INLINE]
  0x0ef2: PHI (r6v88 int) = 
  (r6v73 int)
  (r6v74 int)
  (r6v75 int)
  (r6v76 int)
  (r6v77 int)
  (r6v78 int)
  (r6v79 int)
  (r6v80 int)
  (r6v81 int)
  (r6v83 int)
  (r35v9 int)
 binds: [B:604:0x0edb, B:601:0x0eb6, B:598:0x0e95, B:595:0x0e74, B:592:0x0e53, B:589:0x0e31, B:582:0x0e06, B:568:0x0dc7, B:566:0x0daf, B:562:0x0d76, B:532:0x0c6b] A[DONT_GENERATE, DONT_INLINE]
  0x0ef2: PHI (r7v74 java.lang.Object) = 
  (r7v53 java.lang.Object)
  (r7v54 java.lang.Object)
  (r7v55 java.lang.Object)
  (r7v56 java.lang.Object)
  (r7v57 java.lang.Object)
  (r7v58 java.lang.Object)
  (r7v59 java.lang.Object)
  (r7v60 java.lang.Object)
  (r7v61 java.lang.Object)
  (r7v68 java.lang.Object)
  (r39v0 java.lang.Object A[IMMUTABLE_TYPE, METHOD_ARGUMENT])
 binds: [B:604:0x0edb, B:601:0x0eb6, B:598:0x0e95, B:595:0x0e74, B:592:0x0e53, B:589:0x0e31, B:582:0x0e06, B:568:0x0dc7, B:566:0x0daf, B:562:0x0d76, B:532:0x0c6b] A[DONT_GENERATE, DONT_INLINE]
  0x0ef2: PHI (r8v127 sun.misc.Unsafe) = 
  (r8v103 sun.misc.Unsafe)
  (r8v104 sun.misc.Unsafe)
  (r8v105 sun.misc.Unsafe)
  (r8v106 sun.misc.Unsafe)
  (r8v107 sun.misc.Unsafe)
  (r8v108 sun.misc.Unsafe)
  (r8v109 sun.misc.Unsafe)
  (r8v110 sun.misc.Unsafe)
  (r8v112 sun.misc.Unsafe)
  (r8v120 sun.misc.Unsafe)
  (r5v91 sun.misc.Unsafe)
 binds: [B:604:0x0edb, B:601:0x0eb6, B:598:0x0e95, B:595:0x0e74, B:592:0x0e53, B:589:0x0e31, B:582:0x0e06, B:568:0x0dc7, B:566:0x0daf, B:562:0x0d76, B:532:0x0c6b] A[DONT_GENERATE, DONT_INLINE]
  0x0ef2: PHI (r11v34 int) = 
  (r11v16 int)
  (r11v16 int)
  (r11v16 int)
  (r11v16 int)
  (r11v16 int)
  (r11v16 int)
  (r11v16 int)
  (r11v16 int)
  (r11v16 int)
  (r11v24 int)
  (r11v16 int)
 binds: [B:604:0x0edb, B:601:0x0eb6, B:598:0x0e95, B:595:0x0e74, B:592:0x0e53, B:589:0x0e31, B:582:0x0e06, B:568:0x0dc7, B:566:0x0daf, B:562:0x0d76, B:532:0x0c6b] A[DONT_GENERATE, DONT_INLINE]
  0x0ef2: PHI (r18v53 int) = 
  (r18v34 int)
  (r18v35 int)
  (r18v36 int)
  (r18v37 int)
  (r18v38 int)
  (r18v39 int)
  (r18v40 int)
  (r18v41 int)
  (r18v42 int)
  (r6v70 int)
  (r6v70 int)
 binds: [B:604:0x0edb, B:601:0x0eb6, B:598:0x0e95, B:595:0x0e74, B:592:0x0e53, B:589:0x0e31, B:582:0x0e06, B:568:0x0dc7, B:566:0x0daf, B:562:0x0d76, B:532:0x0c6b] A[DONT_GENERATE, DONT_INLINE]
  0x0ef2: PHI (r20v50 java.lang.String) = 
  (r20v31 java.lang.String)
  (r20v32 java.lang.String)
  (r20v33 java.lang.String)
  (r20v34 java.lang.String)
  (r20v35 java.lang.String)
  (r20v36 java.lang.String)
  (r20v37 java.lang.String)
  (r20v38 java.lang.String)
  (r20v39 java.lang.String)
  (r20v43 java.lang.String)
  (r7v52 java.lang.String)
 binds: [B:604:0x0edb, B:601:0x0eb6, B:598:0x0e95, B:595:0x0e74, B:592:0x0e53, B:589:0x0e31, B:582:0x0e06, B:568:0x0dc7, B:566:0x0daf, B:562:0x0d76, B:532:0x0c6b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:622:0x0f4b  */
    /* JADX WARN: Code duplicated, block: B:697:0x0ac9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:703:0x0ef5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:742:0x0ade A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:747:0x0f07 A[SYNTHETIC] */
    final int zzc(Object obj, byte[] bArr, int i, int i2, int i3, zzfd zzfdVar) throws IOException {
        zzhu<T> zzhuVar;
        String str;
        Unsafe unsafe;
        int i4;
        int i5;
        int i6;
        int i7;
        int iZzj;
        int i8;
        int iZzo;
        int i9;
        int i10;
        int i11;
        zzfd zzfdVar2;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        char c;
        int i17;
        int iZzl;
        int i18;
        int i19;
        int i20;
        int i21;
        int i22;
        int i23;
        int i24;
        int i25;
        zzfd zzfdVar3;
        Unsafe unsafe2;
        int i26;
        int i27;
        int i28;
        int i29;
        String str2;
        zzhu<T> zzhuVar2;
        int i30;
        zzfd zzfdVar4;
        int i31;
        zzhu<T> zzhuVar3;
        String str3;
        Object obj2;
        int i32;
        Unsafe unsafe3;
        int iZzk;
        int i33;
        int i34;
        int i35;
        int iZzi;
        zzfd zzfdVar5;
        Unsafe unsafe4;
        String str4;
        int i36;
        Object obj3;
        boolean z;
        boolean z2;
        zzfd zzfdVar6;
        String str5;
        int i37;
        int iZza;
        this = this;
        obj = obj;
        i2 = i2;
        i3 = i3;
        zzfd zzfdVar7 = zzfdVar;
        zzz(obj);
        Unsafe unsafe5 = zzb;
        int iZzh = i;
        int i38 = -1;
        int i39 = 0;
        int i40 = 0;
        int i41 = 0;
        int i42 = 1048575;
        while (true) {
            if (iZzh < i2) {
                int i43 = iZzh + 1;
                int i44 = bArr[iZzh];
                if (i44 < 0) {
                    iZzj = zzfe.zzj(i44, bArr, i43, zzfdVar7);
                    i7 = zzfdVar7.zza;
                } else {
                    i7 = i44;
                    iZzj = i43;
                }
                int i45 = i7 >>> 3;
                if (i45 > i38) {
                    iZzo = (i45 < this.zze || i45 > this.zzf) ? -1 : this.zzo(i45, i39 / 3);
                    i8 = 0;
                } else if (i45 < this.zze || i45 > this.zzf) {
                    i8 = 0;
                    iZzo = -1;
                } else {
                    i8 = 0;
                    iZzo = this.zzo(i45, 0);
                }
                if (iZzo != -1) {
                    int i46 = i7 & 7;
                    int[] iArr = this.zzc;
                    int i47 = i7;
                    int i48 = iArr[iZzo + 1];
                    str = "Failed to parse the message.";
                    int iZzp = zzp(i48);
                    long j = i48 & 1048575;
                    int i49 = i45;
                    if (iZzp <= 17) {
                        int i50 = iArr[iZzo + 2];
                        int i51 = 1 << (i50 >>> 20);
                        int i52 = i50 & 1048575;
                        if (i52 != i42) {
                            if (i42 != 1048575) {
                                unsafe5.putInt(obj, i42, i41);
                            }
                            i41 = i52 == 1048575 ? 0 : unsafe5.getInt(obj, i52);
                            i42 = i52;
                        } else {
                            i42 = i42;
                        }
                        switch (iZzp) {
                            case 0:
                                i15 = iZzj;
                                i16 = iZzo;
                                c = 65535;
                                if (i46 == 1) {
                                    iZzh = i15 + 8;
                                    i41 |= i51;
                                    zzix.zzl(obj, j, Double.longBitsToDouble(zzfe.zzp(bArr, i15)));
                                    i39 = i16;
                                    i40 = i47;
                                    i38 = i49;
                                } else {
                                    zzfdVar7 = zzfdVar7;
                                    i18 = i47 == true ? 1 : 0;
                                    i49 = i49;
                                    i41 = i41;
                                    i19 = i16;
                                    i20 = i15;
                                    zzfdVar2 = zzfdVar7;
                                    i11 = i49;
                                    i10 = i41;
                                    i12 = i20;
                                    i3 = i3;
                                    unsafe = unsafe5;
                                    int i53 = i18;
                                    i9 = i19;
                                    i13 = i53 == true ? 1 : 0;
                                }
                                break;
                            case 1:
                                i15 = iZzj;
                                i16 = iZzo;
                                c = 65535;
                                if (i46 == 5) {
                                    iZzh = i15 + 4;
                                    i41 |= i51;
                                    zzix.zzm(obj, j, Float.intBitsToFloat(zzfe.zzb(bArr, i15)));
                                    i39 = i16;
                                    i40 = i47;
                                    i38 = i49;
                                } else {
                                    zzfdVar7 = zzfdVar7;
                                    i18 = i47 == true ? 1 : 0;
                                    i49 = i49;
                                    i41 = i41;
                                    i19 = i16;
                                    i20 = i15;
                                    zzfdVar2 = zzfdVar7;
                                    i11 = i49;
                                    i10 = i41;
                                    i12 = i20;
                                    i3 = i3;
                                    unsafe = unsafe5;
                                    int i54 = i18;
                                    i9 = i19;
                                    i13 = i54 == true ? 1 : 0;
                                }
                                break;
                            case 2:
                            case 3:
                                i15 = iZzj;
                                i16 = iZzo;
                                c = 65535;
                                if (i46 == 0) {
                                    i17 = i51 | i41;
                                    iZzl = zzfe.zzl(bArr, i15, zzfdVar7);
                                    unsafe5.putLong(obj, j, zzfdVar7.zzb);
                                    i39 = i16;
                                    i41 = i17;
                                    iZzh = iZzl;
                                    i40 = i47;
                                    i38 = i49;
                                } else {
                                    zzfdVar7 = zzfdVar7;
                                    i18 = i47 == true ? 1 : 0;
                                    i49 = i49;
                                    i41 = i41;
                                    i19 = i16;
                                    i20 = i15;
                                    zzfdVar2 = zzfdVar7;
                                    i11 = i49;
                                    i10 = i41;
                                    i12 = i20;
                                    i3 = i3;
                                    unsafe = unsafe5;
                                    int i55 = i18;
                                    i9 = i19;
                                    i13 = i55 == true ? 1 : 0;
                                }
                                break;
                            case 4:
                            case 11:
                                i15 = iZzj;
                                i16 = iZzo;
                                c = 65535;
                                if (i46 == 0) {
                                    i41 |= i51;
                                    iZzh = zzfe.zzi(bArr, i15, zzfdVar7);
                                    unsafe5.putInt(obj, j, zzfdVar7.zza);
                                    i39 = i16;
                                    i40 = i47;
                                    i38 = i49;
                                } else {
                                    zzfdVar7 = zzfdVar7;
                                    i18 = i47 == true ? 1 : 0;
                                    i49 = i49;
                                    i41 = i41;
                                    i19 = i16;
                                    i20 = i15;
                                    zzfdVar2 = zzfdVar7;
                                    i11 = i49;
                                    i10 = i41;
                                    i12 = i20;
                                    i3 = i3;
                                    unsafe = unsafe5;
                                    int i56 = i18;
                                    i9 = i19;
                                    i13 = i56 == true ? 1 : 0;
                                }
                                break;
                            case 5:
                            case 14:
                                int i57 = iZzj;
                                if (i46 == 1) {
                                    iZzl = i57 + 8;
                                    i17 = i51 | i41;
                                    long jZzp = zzfe.zzp(bArr, i57);
                                    i47 = i47 == true ? 1 : 0;
                                    i16 = iZzo;
                                    unsafe5.putLong(obj, j, jZzp);
                                    i39 = i16;
                                    i41 = i17;
                                    iZzh = iZzl;
                                    i40 = i47;
                                    i38 = i49;
                                } else {
                                    i20 = i57;
                                    i18 = i47 == true ? 1 : 0;
                                    i19 = iZzo;
                                    zzfdVar2 = zzfdVar7;
                                    i11 = i49;
                                    i10 = i41;
                                    i12 = i20;
                                    i3 = i3;
                                    unsafe = unsafe5;
                                    int i58 = i18;
                                    i9 = i19;
                                    i13 = i58 == true ? 1 : 0;
                                }
                                break;
                            case 6:
                            case 13:
                                i21 = iZzj;
                                i22 = i47 == true ? 1 : 0;
                                if (i46 == 5) {
                                    iZzh = i21 + 4;
                                    i41 |= i51;
                                    unsafe5.putInt(obj, j, zzfe.zzb(bArr, i21));
                                    i2 = i2;
                                    i3 = i3;
                                    i39 = iZzo;
                                    i40 = i22;
                                    i42 = i42;
                                    i38 = i49;
                                } else {
                                    i18 = i22;
                                    i20 = i21;
                                    i19 = iZzo;
                                    zzfdVar2 = zzfdVar7;
                                    i11 = i49;
                                    i10 = i41;
                                    i12 = i20;
                                    i3 = i3;
                                    unsafe = unsafe5;
                                    int i59 = i18;
                                    i9 = i19;
                                    i13 = i59 == true ? 1 : 0;
                                }
                                break;
                            case 7:
                                i21 = iZzj;
                                i22 = i47 == true ? 1 : 0;
                                if (i46 == 0) {
                                    i41 |= i51;
                                    iZzh = zzfe.zzl(bArr, i21, zzfdVar7);
                                    zzix.zzk(obj, j, zzfdVar7.zzb != 0);
                                    i2 = i2;
                                    i3 = i3;
                                    i39 = iZzo;
                                    i40 = i22;
                                    i42 = i42;
                                    i38 = i49;
                                } else {
                                    i18 = i22;
                                    i20 = i21;
                                    i19 = iZzo;
                                    zzfdVar2 = zzfdVar7;
                                    i11 = i49;
                                    i10 = i41;
                                    i12 = i20;
                                    i3 = i3;
                                    unsafe = unsafe5;
                                    int i510 = i18;
                                    i9 = i19;
                                    i13 = i510 == true ? 1 : 0;
                                }
                                break;
                            case 8:
                                i21 = iZzj;
                                i22 = i47 == true ? 1 : 0;
                                if (i46 == 2) {
                                    if ((i48 & 536870912) != 0) {
                                        i41 |= i51;
                                        iZzh = zzfe.zzg(bArr, i21, zzfdVar7);
                                    } else {
                                        iZzh = zzfe.zzi(bArr, i21, zzfdVar7);
                                        int i60 = zzfdVar7.zza;
                                        if (i60 < 0) {
                                            throw new zzhb("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                                        }
                                        int i61 = i41 | i51;
                                        if (i60 == 0) {
                                            zzfdVar7.zzc = "";
                                        } else {
                                            zzfdVar7.zzc = new String(bArr, iZzh, i60, StandardCharsets.UTF_8);
                                            iZzh += i60;
                                        }
                                        i41 = i61;
                                    }
                                    unsafe5.putObject(obj, j, zzfdVar7.zzc);
                                    i2 = i2;
                                    i3 = i3;
                                    i39 = iZzo;
                                    i40 = i22;
                                    i42 = i42;
                                    i38 = i49;
                                } else {
                                    i18 = i22;
                                    i20 = i21;
                                    i19 = iZzo;
                                    zzfdVar2 = zzfdVar7;
                                    i11 = i49;
                                    i10 = i41;
                                    i12 = i20;
                                    i3 = i3;
                                    unsafe = unsafe5;
                                    int i511 = i18;
                                    i9 = i19;
                                    i13 = i511 == true ? 1 : 0;
                                }
                                break;
                            case 9:
                                i23 = iZzo;
                                i24 = i47 == true ? 1 : 0;
                                this = this;
                                if (i46 == 2) {
                                    Object objZzw = this.zzw(obj, i23);
                                    iZzh = zzfe.zzn(objZzw, this.zzt(i23), bArr, iZzj, i2, zzfdVar);
                                    this.zzE(obj, i23, objZzw);
                                    i2 = i2;
                                    i40 = i24 == true ? 1 : 0;
                                    i41 = i51 | i41;
                                    i39 = i23;
                                    i42 = i42;
                                    i38 = i49;
                                    i3 = i3;
                                } else {
                                    i18 = i24;
                                    i49 = i49;
                                    i20 = iZzj;
                                    i41 = i41;
                                    zzfdVar7 = zzfdVar7;
                                    i19 = i23;
                                    zzfdVar2 = zzfdVar7;
                                    i11 = i49;
                                    i10 = i41;
                                    i12 = i20;
                                    i3 = i3;
                                    unsafe = unsafe5;
                                    int i512 = i18;
                                    i9 = i19;
                                    i13 = i512 == true ? 1 : 0;
                                }
                                break;
                            case 10:
                                i23 = iZzo;
                                i24 = i47 == true ? 1 : 0;
                                this = this;
                                if (i46 == 2) {
                                    i41 |= i51;
                                    iZzh = zzfe.zza(bArr, iZzj, zzfdVar7);
                                    unsafe5.putObject(obj, j, zzfdVar7.zzc);
                                    i2 = i2;
                                    i3 = i3;
                                    i40 = i24;
                                    i42 = i42;
                                    i39 = i23;
                                    i38 = i49;
                                } else {
                                    i18 = i24;
                                    i49 = i49;
                                    i20 = iZzj;
                                    i41 = i41;
                                    zzfdVar7 = zzfdVar7;
                                    i19 = i23;
                                    zzfdVar2 = zzfdVar7;
                                    i11 = i49;
                                    i10 = i41;
                                    i12 = i20;
                                    i3 = i3;
                                    unsafe = unsafe5;
                                    int i513 = i18;
                                    i9 = i19;
                                    i13 = i513 == true ? 1 : 0;
                                }
                                break;
                            case 12:
                                int i62 = iZzo;
                                i24 = i47 == true ? 1 : 0;
                                if (i46 == 0) {
                                    iZzh = zzfe.zzi(bArr, iZzj, zzfdVar7);
                                    int i63 = zzfdVar7.zza;
                                    this = this;
                                    zzgs zzgsVarZzs = this.zzs(i62);
                                    if ((i48 & Integer.MIN_VALUE) == 0 || zzgsVarZzs == null || zzgsVarZzs.zza(i63)) {
                                        i23 = i62;
                                        i41 |= i51;
                                        unsafe5.putInt(obj, j, i63);
                                    } else {
                                        i23 = i62;
                                        zzd(obj).zzj(i24 == true ? 1 : 0, Long.valueOf(i63));
                                    }
                                    i2 = i2;
                                    i3 = i3;
                                    i40 = i24;
                                    i42 = i42;
                                    i39 = i23;
                                    i38 = i49;
                                } else {
                                    i18 = i24 == true ? 1 : 0;
                                    i49 = i49;
                                    i20 = iZzj;
                                    i41 = i41;
                                    zzfdVar7 = zzfdVar7;
                                    i19 = i62;
                                    zzfdVar2 = zzfdVar7;
                                    i11 = i49;
                                    i10 = i41;
                                    i12 = i20;
                                    i3 = i3;
                                    unsafe = unsafe5;
                                    int i514 = i18;
                                    i9 = i19;
                                    i13 = i514 == true ? 1 : 0;
                                }
                                break;
                            case 15:
                                i25 = iZzo;
                                if (i46 == 0) {
                                    i41 |= i51;
                                    iZzh = zzfe.zzi(bArr, iZzj, zzfdVar7);
                                    unsafe5.putInt(obj, j, zzft.zzb(zzfdVar7.zza));
                                    i40 = i47 == true ? 1 : 0;
                                    i39 = i25;
                                    i42 = i42;
                                    i38 = i49;
                                    i2 = i2;
                                } else {
                                    i41 = i41;
                                    i18 = i47 == true ? 1 : 0;
                                    i19 = i25;
                                    i49 = i49;
                                    i20 = iZzj;
                                    zzfdVar7 = zzfdVar7;
                                    zzfdVar2 = zzfdVar7;
                                    i11 = i49;
                                    i10 = i41;
                                    i12 = i20;
                                    i3 = i3;
                                    unsafe = unsafe5;
                                    int i515 = i18;
                                    i9 = i19;
                                    i13 = i515 == true ? 1 : 0;
                                }
                                break;
                            case 16:
                                if (i46 == 0) {
                                    int iZzl2 = zzfe.zzl(bArr, iZzj, zzfdVar7);
                                    i25 = iZzo;
                                    unsafe5.putLong(obj, j, zzft.zzc(zzfdVar7.zzb));
                                    i41 |= i51;
                                    iZzh = iZzl2;
                                    i40 = i47 == true ? 1 : 0;
                                    i39 = i25;
                                    i42 = i42;
                                    i38 = i49;
                                    i2 = i2;
                                } else {
                                    i20 = iZzj;
                                    i18 = i47 == true ? 1 : 0;
                                    i19 = iZzo;
                                    zzfdVar2 = zzfdVar7;
                                    i11 = i49;
                                    i10 = i41;
                                    i12 = i20;
                                    i3 = i3;
                                    unsafe = unsafe5;
                                    int i516 = i18;
                                    i9 = i19;
                                    i13 = i516 == true ? 1 : 0;
                                }
                                break;
                            default:
                                i15 = iZzj;
                                i16 = iZzo;
                                c = 65535;
                                this = this;
                                if (i46 == 3) {
                                    Object objZzw2 = this.zzw(obj, i16);
                                    int iZzm = zzfe.zzm(objZzw2, this.zzt(i16), bArr, i15, i2, (i49 << 3) | 4, zzfdVar);
                                    this.zzE(obj, i16, objZzw2);
                                    i3 = i3;
                                    zzfdVar7 = zzfdVar;
                                    unsafe5 = unsafe5;
                                    i38 = i49;
                                    i39 = i16;
                                    i2 = i2;
                                    iZzh = iZzm;
                                    i42 = i42;
                                    i40 = i47 == true ? 1 : 0;
                                    i41 |= i51;
                                } else {
                                    zzfdVar7 = zzfdVar7;
                                    i18 = i47 == true ? 1 : 0;
                                    i49 = i49;
                                    i41 = i41;
                                    i19 = i16;
                                    i20 = i15;
                                    zzfdVar2 = zzfdVar7;
                                    i11 = i49;
                                    i10 = i41;
                                    i12 = i20;
                                    i3 = i3;
                                    unsafe = unsafe5;
                                    int i517 = i18;
                                    i9 = i19;
                                    i13 = i517 == true ? 1 : 0;
                                }
                                break;
                        }
                    } else {
                        int i64 = iZzj;
                        i42 = i42;
                        zzfd zzfdVar8 = zzfdVar7;
                        int i65 = i47 == true ? 1 : 0;
                        int i66 = i2;
                        Unsafe unsafe6 = unsafe5;
                        i10 = i41;
                        int i67 = iZzo;
                        if (iZzp != 27) {
                            i27 = i64;
                            int i68 = i49;
                            int i69 = i67;
                            if (iZzp <= 49) {
                                long j2 = i48;
                                zzgu zzguVarZzd = (zzgu) unsafe6.getObject(obj, j);
                                if (!zzguVarZzd.zzc()) {
                                    int size = zzguVarZzd.size();
                                    zzguVarZzd = zzguVarZzd.zzd(size + size);
                                    unsafe6.putObject(obj, j, zzguVarZzd);
                                }
                                zzgu zzguVar = zzguVarZzd;
                                switch (iZzp) {
                                    case 18:
                                    case 35:
                                        zzfdVar8 = zzfdVar8;
                                        i68 = i68;
                                        unsafe6 = unsafe6;
                                        i29 = i65 == true ? 1 : 0;
                                        str2 = str;
                                        i66 = i66;
                                        zzhuVar2 = this;
                                        i30 = i69;
                                        if (i46 != 2) {
                                            if (i46 == 1) {
                                                iZzh = i27 + 8;
                                                int i70 = zzfe.zza;
                                                zzfz zzfzVar = (zzfz) zzguVar;
                                                zzfzVar.zzf(Double.longBitsToDouble(zzfe.zzp(bArr, i27)));
                                                while (iZzh < i66) {
                                                    int iZzi2 = zzfe.zzi(bArr, iZzh, zzfdVar8);
                                                    if (i29 == zzfdVar8.zza) {
                                                        zzfzVar.zzf(Double.longBitsToDouble(zzfe.zzp(bArr, iZzi2)));
                                                        iZzh = iZzi2 + 8;
                                                    }
                                                }
                                            }
                                            str = str2;
                                            zzhuVar3 = zzhuVar2;
                                            iZzh = i27;
                                            if (iZzh != i27) {
                                                i3 = i3;
                                                i39 = i30;
                                                i40 = i29;
                                                i38 = i68;
                                                this = zzhuVar3;
                                                i42 = i42;
                                                i41 = i10;
                                                unsafe5 = unsafe6;
                                                obj = obj;
                                                zzfd zzfdVar9 = zzfdVar8;
                                                i2 = i66;
                                                zzfdVar7 = zzfdVar9;
                                            } else {
                                                i12 = iZzh;
                                                i9 = i30;
                                                i13 = i29;
                                                i11 = i68;
                                                zzfdVar2 = zzfdVar8;
                                                unsafe = unsafe6;
                                                obj = obj;
                                            }
                                        } else {
                                            int i71 = zzfe.zza;
                                            zzfz zzfzVar2 = (zzfz) zzguVar;
                                            iZzh = zzfe.zzi(bArr, i27, zzfdVar8);
                                            int i72 = zzfdVar8.zza;
                                            if (i72 < 0) {
                                                throw new zzhb("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                                            }
                                            if (i72 > bArr.length - iZzh) {
                                                throw new zzhb("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                            }
                                            int i73 = iZzh + i72;
                                            zzfzVar2.zzg(zzfzVar2.size() + (i72 >> 3));
                                            while (iZzh < i73) {
                                                zzfzVar2.zzf(Double.longBitsToDouble(zzfe.zzp(bArr, iZzh)));
                                                iZzh += 8;
                                            }
                                            if (iZzh != i73) {
                                                throw new zzhb("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                            }
                                        }
                                        str = str2;
                                        zzhuVar3 = zzhuVar2;
                                        if (iZzh != i27) {
                                            i3 = i3;
                                            i39 = i30;
                                            i40 = i29;
                                            i38 = i68;
                                            this = zzhuVar3;
                                            i42 = i42;
                                            i41 = i10;
                                            unsafe5 = unsafe6;
                                            obj = obj;
                                            zzfd zzfdVar10 = zzfdVar8;
                                            i2 = i66;
                                            zzfdVar7 = zzfdVar10;
                                        } else {
                                            i12 = iZzh;
                                            i9 = i30;
                                            i13 = i29;
                                            i11 = i68;
                                            zzfdVar2 = zzfdVar8;
                                            unsafe = unsafe6;
                                            obj = obj;
                                        }
                                        break;
                                    case 19:
                                    case 36:
                                        zzfdVar8 = zzfdVar8;
                                        i68 = i68;
                                        unsafe6 = unsafe6;
                                        i29 = i65 == true ? 1 : 0;
                                        str2 = str;
                                        i66 = i66;
                                        zzhuVar2 = this;
                                        i30 = i69;
                                        if (i46 != 2) {
                                            if (i46 == 5) {
                                                iZzh = i27 + 4;
                                                int i74 = zzfe.zza;
                                                zzgj zzgjVar = (zzgj) zzguVar;
                                                zzgjVar.zzf(Float.intBitsToFloat(zzfe.zzb(bArr, i27)));
                                                while (iZzh < i66) {
                                                    int iZzi3 = zzfe.zzi(bArr, iZzh, zzfdVar8);
                                                    if (i29 == zzfdVar8.zza) {
                                                        zzgjVar.zzf(Float.intBitsToFloat(zzfe.zzb(bArr, iZzi3)));
                                                        iZzh = iZzi3 + 4;
                                                    }
                                                }
                                            }
                                            str = str2;
                                            zzhuVar3 = zzhuVar2;
                                            iZzh = i27;
                                            if (iZzh != i27) {
                                                i3 = i3;
                                                i39 = i30;
                                                i40 = i29;
                                                i38 = i68;
                                                this = zzhuVar3;
                                                i42 = i42;
                                                i41 = i10;
                                                unsafe5 = unsafe6;
                                                obj = obj;
                                                zzfd zzfdVar11 = zzfdVar8;
                                                i2 = i66;
                                                zzfdVar7 = zzfdVar11;
                                            } else {
                                                i12 = iZzh;
                                                i9 = i30;
                                                i13 = i29;
                                                i11 = i68;
                                                zzfdVar2 = zzfdVar8;
                                                unsafe = unsafe6;
                                                obj = obj;
                                            }
                                        } else {
                                            int i75 = zzfe.zza;
                                            zzgj zzgjVar2 = (zzgj) zzguVar;
                                            iZzh = zzfe.zzi(bArr, i27, zzfdVar8);
                                            int i76 = zzfdVar8.zza;
                                            if (i76 < 0) {
                                                throw new zzhb("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                                            }
                                            if (i76 > bArr.length - iZzh) {
                                                throw new zzhb("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                            }
                                            int i77 = iZzh + i76;
                                            zzgjVar2.zzg(zzgjVar2.size() + (i76 >> 2));
                                            while (iZzh < i77) {
                                                zzgjVar2.zzf(Float.intBitsToFloat(zzfe.zzb(bArr, iZzh)));
                                                iZzh += 4;
                                            }
                                            if (iZzh != i77) {
                                                throw new zzhb("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                            }
                                        }
                                        str = str2;
                                        zzhuVar3 = zzhuVar2;
                                        if (iZzh != i27) {
                                            i3 = i3;
                                            i39 = i30;
                                            i40 = i29;
                                            i38 = i68;
                                            this = zzhuVar3;
                                            i42 = i42;
                                            i41 = i10;
                                            unsafe5 = unsafe6;
                                            obj = obj;
                                            zzfd zzfdVar12 = zzfdVar8;
                                            i2 = i66;
                                            zzfdVar7 = zzfdVar12;
                                        } else {
                                            i12 = iZzh;
                                            i9 = i30;
                                            i13 = i29;
                                            i11 = i68;
                                            zzfdVar2 = zzfdVar8;
                                            unsafe = unsafe6;
                                            obj = obj;
                                        }
                                        break;
                                    case 20:
                                    case 21:
                                    case 37:
                                    case 38:
                                        zzfdVar8 = zzfdVar8;
                                        i68 = i68;
                                        unsafe6 = unsafe6;
                                        i29 = i65 == true ? 1 : 0;
                                        str2 = str;
                                        i66 = i66;
                                        zzhuVar2 = this;
                                        i30 = i69;
                                        if (i46 != 2) {
                                            if (i46 == 0) {
                                                int i78 = zzfe.zza;
                                                zzhj zzhjVar = (zzhj) zzguVar;
                                                iZzh = zzfe.zzl(bArr, i27, zzfdVar8);
                                                zzhjVar.zzf(zzfdVar8.zzb);
                                                while (iZzh < i66) {
                                                    int iZzi4 = zzfe.zzi(bArr, iZzh, zzfdVar8);
                                                    if (i29 == zzfdVar8.zza) {
                                                        iZzh = zzfe.zzl(bArr, iZzi4, zzfdVar8);
                                                        zzhjVar.zzf(zzfdVar8.zzb);
                                                    }
                                                }
                                            }
                                            str = str2;
                                            zzhuVar3 = zzhuVar2;
                                            iZzh = i27;
                                            if (iZzh != i27) {
                                                i3 = i3;
                                                i39 = i30;
                                                i40 = i29;
                                                i38 = i68;
                                                this = zzhuVar3;
                                                i42 = i42;
                                                i41 = i10;
                                                unsafe5 = unsafe6;
                                                obj = obj;
                                                zzfd zzfdVar13 = zzfdVar8;
                                                i2 = i66;
                                                zzfdVar7 = zzfdVar13;
                                            } else {
                                                i12 = iZzh;
                                                i9 = i30;
                                                i13 = i29;
                                                i11 = i68;
                                                zzfdVar2 = zzfdVar8;
                                                unsafe = unsafe6;
                                                obj = obj;
                                            }
                                        } else {
                                            int i79 = zzfe.zza;
                                            zzhj zzhjVar2 = (zzhj) zzguVar;
                                            iZzh = zzfe.zzi(bArr, i27, zzfdVar8);
                                            int i80 = zzfdVar8.zza;
                                            if (i80 < 0) {
                                                throw new zzhb("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                                            }
                                            if (i80 > bArr.length - iZzh) {
                                                throw new zzhb("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                            }
                                            int i81 = i80 + iZzh;
                                            while (iZzh < i81) {
                                                iZzh = zzfe.zzl(bArr, iZzh, zzfdVar8);
                                                zzhjVar2.zzf(zzfdVar8.zzb);
                                            }
                                            if (iZzh != i81) {
                                                throw new zzhb("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                            }
                                        }
                                        str = str2;
                                        zzhuVar3 = zzhuVar2;
                                        if (iZzh != i27) {
                                            i3 = i3;
                                            i39 = i30;
                                            i40 = i29;
                                            i38 = i68;
                                            this = zzhuVar3;
                                            i42 = i42;
                                            i41 = i10;
                                            unsafe5 = unsafe6;
                                            obj = obj;
                                            zzfd zzfdVar14 = zzfdVar8;
                                            i2 = i66;
                                            zzfdVar7 = zzfdVar14;
                                        } else {
                                            i12 = iZzh;
                                            i9 = i30;
                                            i13 = i29;
                                            i11 = i68;
                                            zzfdVar2 = zzfdVar8;
                                            unsafe = unsafe6;
                                            obj = obj;
                                        }
                                        break;
                                    case 22:
                                    case 29:
                                    case 39:
                                    case 43:
                                        zzfdVar4 = zzfdVar8;
                                        unsafe6 = unsafe6;
                                        i29 = i65 == true ? 1 : 0;
                                        i66 = i66;
                                        zzhuVar2 = this;
                                        i30 = i69;
                                        i31 = i68;
                                        if (i46 == 2) {
                                            iZzh = zzfe.zzf(bArr, i27, zzguVar, zzfdVar4);
                                            zzfdVar8 = zzfdVar4;
                                            zzhuVar3 = zzhuVar2;
                                            i68 = i31;
                                        } else if (i46 == 0) {
                                            i68 = i31;
                                            zzfdVar8 = zzfdVar4;
                                            iZzh = zzfe.zzk(i29 == true ? 1 : 0, bArr, i27, i2, zzguVar, zzfdVar);
                                            zzhuVar3 = zzhuVar2;
                                        } else {
                                            zzfdVar8 = zzfdVar4;
                                            i68 = i31;
                                            zzhuVar3 = zzhuVar2;
                                            iZzh = i27;
                                        }
                                        if (iZzh != i27) {
                                            i3 = i3;
                                            i39 = i30;
                                            i40 = i29;
                                            i38 = i68;
                                            this = zzhuVar3;
                                            i42 = i42;
                                            i41 = i10;
                                            unsafe5 = unsafe6;
                                            obj = obj;
                                            zzfd zzfdVar15 = zzfdVar8;
                                            i2 = i66;
                                            zzfdVar7 = zzfdVar15;
                                        } else {
                                            i12 = iZzh;
                                            i9 = i30;
                                            i13 = i29;
                                            i11 = i68;
                                            zzfdVar2 = zzfdVar8;
                                            unsafe = unsafe6;
                                            obj = obj;
                                        }
                                        break;
                                    case 23:
                                    case 32:
                                    case 40:
                                    case 46:
                                        zzfdVar4 = zzfdVar8;
                                        unsafe6 = unsafe6;
                                        i29 = i65 == true ? 1 : 0;
                                        String str6 = str;
                                        i66 = i66;
                                        zzhuVar2 = this;
                                        i30 = i69;
                                        i31 = i68;
                                        if (i46 != 2) {
                                            str = str6;
                                            if (i46 == 1) {
                                                iZzh = i27 + 8;
                                                int i82 = zzfe.zza;
                                                zzhj zzhjVar3 = (zzhj) zzguVar;
                                                zzhjVar3.zzf(zzfe.zzp(bArr, i27));
                                                while (iZzh < i66) {
                                                    int iZzi5 = zzfe.zzi(bArr, iZzh, zzfdVar4);
                                                    if (i29 == zzfdVar4.zza) {
                                                        zzhjVar3.zzf(zzfe.zzp(bArr, iZzi5));
                                                        iZzh = iZzi5 + 8;
                                                    }
                                                }
                                            }
                                            zzfdVar8 = zzfdVar4;
                                            zzhuVar3 = zzhuVar2;
                                            i68 = i31;
                                            iZzh = i27;
                                            if (iZzh != i27) {
                                                i3 = i3;
                                                i39 = i30;
                                                i40 = i29;
                                                i38 = i68;
                                                this = zzhuVar3;
                                                i42 = i42;
                                                i41 = i10;
                                                unsafe5 = unsafe6;
                                                obj = obj;
                                                zzfd zzfdVar16 = zzfdVar8;
                                                i2 = i66;
                                                zzfdVar7 = zzfdVar16;
                                            } else {
                                                i12 = iZzh;
                                                i9 = i30;
                                                i13 = i29;
                                                i11 = i68;
                                                zzfdVar2 = zzfdVar8;
                                                unsafe = unsafe6;
                                                obj = obj;
                                            }
                                        } else {
                                            int i83 = zzfe.zza;
                                            zzhj zzhjVar4 = (zzhj) zzguVar;
                                            iZzh = zzfe.zzi(bArr, i27, zzfdVar4);
                                            int i84 = zzfdVar4.zza;
                                            if (i84 < 0) {
                                                throw new zzhb("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                                            }
                                            if (i84 > bArr.length - iZzh) {
                                                throw new zzhb("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                            }
                                            int i85 = iZzh + i84;
                                            zzhjVar4.zzg(zzhjVar4.size() + (i84 >> 3));
                                            while (iZzh < i85) {
                                                zzhjVar4.zzf(zzfe.zzp(bArr, iZzh));
                                                iZzh += 8;
                                                str6 = str6;
                                            }
                                            str = str6;
                                            if (iZzh != i85) {
                                                throw new zzhb("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                            }
                                        }
                                        zzfdVar8 = zzfdVar4;
                                        zzhuVar3 = zzhuVar2;
                                        i68 = i31;
                                        if (iZzh != i27) {
                                            i3 = i3;
                                            i39 = i30;
                                            i40 = i29;
                                            i38 = i68;
                                            this = zzhuVar3;
                                            i42 = i42;
                                            i41 = i10;
                                            unsafe5 = unsafe6;
                                            obj = obj;
                                            zzfd zzfdVar17 = zzfdVar8;
                                            i2 = i66;
                                            zzfdVar7 = zzfdVar17;
                                        } else {
                                            i12 = iZzh;
                                            i9 = i30;
                                            i13 = i29;
                                            i11 = i68;
                                            zzfdVar2 = zzfdVar8;
                                            unsafe = unsafe6;
                                            obj = obj;
                                        }
                                        break;
                                    case 24:
                                    case 31:
                                    case 41:
                                    case 45:
                                        zzfdVar4 = zzfdVar8;
                                        unsafe6 = unsafe6;
                                        i29 = i65 == true ? 1 : 0;
                                        str3 = str;
                                        i66 = i66;
                                        zzhuVar2 = this;
                                        i30 = i69;
                                        i31 = i68;
                                        if (i46 != 2) {
                                            if (i46 == 5) {
                                                iZzh = i27 + 4;
                                                int i86 = zzfe.zza;
                                                zzgq zzgqVar = (zzgq) zzguVar;
                                                zzgqVar.zzh(zzfe.zzb(bArr, i27));
                                                while (iZzh < i66) {
                                                    int iZzi6 = zzfe.zzi(bArr, iZzh, zzfdVar4);
                                                    if (i29 == zzfdVar4.zza) {
                                                        zzgqVar.zzh(zzfe.zzb(bArr, iZzi6));
                                                        iZzh = iZzi6 + 4;
                                                    }
                                                }
                                            }
                                            str = str3;
                                            zzfdVar8 = zzfdVar4;
                                            zzhuVar3 = zzhuVar2;
                                            i68 = i31;
                                            iZzh = i27;
                                            if (iZzh != i27) {
                                                i3 = i3;
                                                i39 = i30;
                                                i40 = i29;
                                                i38 = i68;
                                                this = zzhuVar3;
                                                i42 = i42;
                                                i41 = i10;
                                                unsafe5 = unsafe6;
                                                obj = obj;
                                                zzfd zzfdVar18 = zzfdVar8;
                                                i2 = i66;
                                                zzfdVar7 = zzfdVar18;
                                            } else {
                                                i12 = iZzh;
                                                i9 = i30;
                                                i13 = i29;
                                                i11 = i68;
                                                zzfdVar2 = zzfdVar8;
                                                unsafe = unsafe6;
                                                obj = obj;
                                            }
                                        } else {
                                            int i87 = zzfe.zza;
                                            zzgq zzgqVar2 = (zzgq) zzguVar;
                                            iZzh = zzfe.zzi(bArr, i27, zzfdVar4);
                                            int i88 = zzfdVar4.zza;
                                            if (i88 < 0) {
                                                throw new zzhb("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                                            }
                                            if (i88 > bArr.length - iZzh) {
                                                throw new zzhb("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                            }
                                            int i89 = iZzh + i88;
                                            zzgqVar2.zzi(zzgqVar2.size() + (i88 >> 2));
                                            while (iZzh < i89) {
                                                zzgqVar2.zzh(zzfe.zzb(bArr, iZzh));
                                                iZzh += 4;
                                            }
                                            if (iZzh != i89) {
                                                throw new zzhb("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                            }
                                        }
                                        str = str3;
                                        zzfdVar8 = zzfdVar4;
                                        zzhuVar3 = zzhuVar2;
                                        i68 = i31;
                                        if (iZzh != i27) {
                                            i3 = i3;
                                            i39 = i30;
                                            i40 = i29;
                                            i38 = i68;
                                            this = zzhuVar3;
                                            i42 = i42;
                                            i41 = i10;
                                            unsafe5 = unsafe6;
                                            obj = obj;
                                            zzfd zzfdVar19 = zzfdVar8;
                                            i2 = i66;
                                            zzfdVar7 = zzfdVar19;
                                        } else {
                                            i12 = iZzh;
                                            i9 = i30;
                                            i13 = i29;
                                            i11 = i68;
                                            zzfdVar2 = zzfdVar8;
                                            unsafe = unsafe6;
                                            obj = obj;
                                        }
                                        break;
                                    case 25:
                                    case 42:
                                        zzfdVar4 = zzfdVar8;
                                        unsafe6 = unsafe6;
                                        i29 = i65 == true ? 1 : 0;
                                        str3 = str;
                                        i66 = i66;
                                        zzhuVar2 = this;
                                        i30 = i69;
                                        i31 = i68;
                                        if (i46 != 2) {
                                            if (i46 == 0) {
                                                int i90 = zzfe.zza;
                                                zzff zzffVar = (zzff) zzguVar;
                                                iZzh = zzfe.zzl(bArr, i27, zzfdVar4);
                                                zzffVar.zze(zzfdVar4.zzb != 0);
                                                while (iZzh < i66) {
                                                    int iZzi7 = zzfe.zzi(bArr, iZzh, zzfdVar4);
                                                    if (i29 == zzfdVar4.zza) {
                                                        iZzh = zzfe.zzl(bArr, iZzi7, zzfdVar4);
                                                        zzffVar.zze(zzfdVar4.zzb != 0);
                                                    }
                                                }
                                            }
                                            str = str3;
                                            zzfdVar8 = zzfdVar4;
                                            zzhuVar3 = zzhuVar2;
                                            i68 = i31;
                                            iZzh = i27;
                                            if (iZzh != i27) {
                                                i3 = i3;
                                                i39 = i30;
                                                i40 = i29;
                                                i38 = i68;
                                                this = zzhuVar3;
                                                i42 = i42;
                                                i41 = i10;
                                                unsafe5 = unsafe6;
                                                obj = obj;
                                                zzfd zzfdVar110 = zzfdVar8;
                                                i2 = i66;
                                                zzfdVar7 = zzfdVar110;
                                            } else {
                                                i12 = iZzh;
                                                i9 = i30;
                                                i13 = i29;
                                                i11 = i68;
                                                zzfdVar2 = zzfdVar8;
                                                unsafe = unsafe6;
                                                obj = obj;
                                            }
                                        } else {
                                            int i91 = zzfe.zza;
                                            zzff zzffVar2 = (zzff) zzguVar;
                                            iZzh = zzfe.zzi(bArr, i27, zzfdVar4);
                                            int i92 = zzfdVar4.zza;
                                            if (i92 < 0) {
                                                throw new zzhb("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                                            }
                                            if (i92 > bArr.length - iZzh) {
                                                throw new zzhb("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                            }
                                            int i93 = i92 + iZzh;
                                            while (iZzh < i93) {
                                                int iZzl3 = zzfe.zzl(bArr, iZzh, zzfdVar4);
                                                zzffVar2.zze(zzfdVar4.zzb != 0);
                                                iZzh = iZzl3;
                                            }
                                            if (iZzh != i93) {
                                                throw new zzhb("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                            }
                                        }
                                        str = str3;
                                        zzfdVar8 = zzfdVar4;
                                        zzhuVar3 = zzhuVar2;
                                        i68 = i31;
                                        if (iZzh != i27) {
                                            i3 = i3;
                                            i39 = i30;
                                            i40 = i29;
                                            i38 = i68;
                                            this = zzhuVar3;
                                            i42 = i42;
                                            i41 = i10;
                                            unsafe5 = unsafe6;
                                            obj = obj;
                                            zzfd zzfdVar111 = zzfdVar8;
                                            i2 = i66;
                                            zzfdVar7 = zzfdVar111;
                                        } else {
                                            i12 = iZzh;
                                            i9 = i30;
                                            i13 = i29;
                                            i11 = i68;
                                            zzfdVar2 = zzfdVar8;
                                            unsafe = unsafe6;
                                            obj = obj;
                                        }
                                        break;
                                    case 26:
                                        zzfdVar4 = zzfdVar8;
                                        i31 = i68;
                                        unsafe6 = unsafe6;
                                        i29 = i65 == true ? 1 : 0;
                                        str3 = str;
                                        i66 = i66;
                                        zzhuVar2 = this;
                                        i30 = i69;
                                        if (i46 != 2) {
                                            i68 = i31;
                                            str = str3;
                                            zzfdVar8 = zzfdVar4;
                                            zzhuVar3 = zzhuVar2;
                                            iZzh = i27;
                                            if (iZzh != i27) {
                                                i3 = i3;
                                                i39 = i30;
                                                i40 = i29;
                                                i38 = i68;
                                                this = zzhuVar3;
                                                i42 = i42;
                                                i41 = i10;
                                                unsafe5 = unsafe6;
                                                obj = obj;
                                                zzfd zzfdVar112 = zzfdVar8;
                                                i2 = i66;
                                                zzfdVar7 = zzfdVar112;
                                            } else {
                                                i12 = iZzh;
                                                i9 = i30;
                                                i13 = i29;
                                                i11 = i68;
                                                zzfdVar2 = zzfdVar8;
                                                unsafe = unsafe6;
                                                obj = obj;
                                            }
                                        } else if ((j2 & 536870912) != 0) {
                                            int iZzi8 = zzfe.zzi(bArr, i27, zzfdVar4);
                                            int i94 = zzfdVar4.zza;
                                            if (i94 < 0) {
                                                throw new zzhb("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                                            }
                                            if (i94 == 0) {
                                                zzguVar.add("");
                                            } else {
                                                int i95 = iZzi8 + i94;
                                                if (!zzjc.zzb(bArr, iZzi8, i95)) {
                                                    throw new zzhb("Protocol message had invalid UTF-8.");
                                                }
                                                zzguVar.add(new String(bArr, iZzi8, i94, StandardCharsets.UTF_8));
                                                iZzi8 = i95;
                                            }
                                            while (iZzi8 < i66) {
                                                int iZzi9 = zzfe.zzi(bArr, iZzi8, zzfdVar4);
                                                if (i29 != zzfdVar4.zza) {
                                                    iZzh = iZzi8;
                                                    str = str3;
                                                    zzfdVar8 = zzfdVar4;
                                                    zzhuVar3 = zzhuVar2;
                                                    i68 = i31;
                                                    if (iZzh != i27) {
                                                        i3 = i3;
                                                        i39 = i30;
                                                        i40 = i29;
                                                        i38 = i68;
                                                        this = zzhuVar3;
                                                        i42 = i42;
                                                        i41 = i10;
                                                        unsafe5 = unsafe6;
                                                        obj = obj;
                                                        zzfd zzfdVar113 = zzfdVar8;
                                                        i2 = i66;
                                                        zzfdVar7 = zzfdVar113;
                                                    } else {
                                                        i12 = iZzh;
                                                        i9 = i30;
                                                        i13 = i29;
                                                        i11 = i68;
                                                        zzfdVar2 = zzfdVar8;
                                                        unsafe = unsafe6;
                                                        obj = obj;
                                                    }
                                                    break;
                                                } else {
                                                    iZzi8 = zzfe.zzi(bArr, iZzi9, zzfdVar4);
                                                    int i96 = zzfdVar4.zza;
                                                    if (i96 < 0) {
                                                        throw new zzhb("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                                                    }
                                                    if (i96 == 0) {
                                                        zzguVar.add("");
                                                    } else {
                                                        int i97 = iZzi8 + i96;
                                                        if (!zzjc.zzb(bArr, iZzi8, i97)) {
                                                            throw new zzhb("Protocol message had invalid UTF-8.");
                                                        }
                                                        zzguVar.add(new String(bArr, iZzi8, i96, StandardCharsets.UTF_8));
                                                        iZzi8 = i97;
                                                    }
                                                }
                                            }
                                            iZzh = iZzi8;
                                            str = str3;
                                            zzfdVar8 = zzfdVar4;
                                            zzhuVar3 = zzhuVar2;
                                            i68 = i31;
                                            if (iZzh != i27) {
                                                i3 = i3;
                                                i39 = i30;
                                                i40 = i29;
                                                i38 = i68;
                                                this = zzhuVar3;
                                                i42 = i42;
                                                i41 = i10;
                                                unsafe5 = unsafe6;
                                                obj = obj;
                                                zzfd zzfdVar114 = zzfdVar8;
                                                i2 = i66;
                                                zzfdVar7 = zzfdVar114;
                                            } else {
                                                i12 = iZzh;
                                                i9 = i30;
                                                i13 = i29;
                                                i11 = i68;
                                                zzfdVar2 = zzfdVar8;
                                                unsafe = unsafe6;
                                                obj = obj;
                                            }
                                        } else {
                                            int iZzi10 = zzfe.zzi(bArr, i27, zzfdVar4);
                                            int i98 = zzfdVar4.zza;
                                            if (i98 < 0) {
                                                throw new zzhb("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                                            }
                                            if (i98 == 0) {
                                                obj2 = "";
                                                zzguVar.add(obj2);
                                            } else {
                                                obj2 = "";
                                                zzguVar.add(new String(bArr, iZzi10, i98, StandardCharsets.UTF_8));
                                                iZzi10 += i98;
                                            }
                                            while (iZzi10 < i66) {
                                                int iZzi11 = zzfe.zzi(bArr, iZzi10, zzfdVar4);
                                                if (i29 != zzfdVar4.zza) {
                                                    i68 = i31;
                                                    iZzh = iZzi10;
                                                    str = str3;
                                                    zzfdVar8 = zzfdVar4;
                                                    zzhuVar3 = zzhuVar2;
                                                    if (iZzh != i27) {
                                                        i3 = i3;
                                                        i39 = i30;
                                                        i40 = i29;
                                                        i38 = i68;
                                                        this = zzhuVar3;
                                                        i42 = i42;
                                                        i41 = i10;
                                                        unsafe5 = unsafe6;
                                                        obj = obj;
                                                        zzfd zzfdVar115 = zzfdVar8;
                                                        i2 = i66;
                                                        zzfdVar7 = zzfdVar115;
                                                    } else {
                                                        i12 = iZzh;
                                                        i9 = i30;
                                                        i13 = i29;
                                                        i11 = i68;
                                                        zzfdVar2 = zzfdVar8;
                                                        unsafe = unsafe6;
                                                        obj = obj;
                                                    }
                                                    break;
                                                } else {
                                                    iZzi10 = zzfe.zzi(bArr, iZzi11, zzfdVar4);
                                                    int i99 = zzfdVar4.zza;
                                                    if (i99 < 0) {
                                                        throw new zzhb("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                                                    }
                                                    if (i99 == 0) {
                                                        zzguVar.add(obj2);
                                                    } else {
                                                        zzguVar.add(new String(bArr, iZzi10, i99, StandardCharsets.UTF_8));
                                                        iZzi10 += i99;
                                                    }
                                                }
                                            }
                                            i68 = i31;
                                            iZzh = iZzi10;
                                            str = str3;
                                            zzfdVar8 = zzfdVar4;
                                            zzhuVar3 = zzhuVar2;
                                            if (iZzh != i27) {
                                                i3 = i3;
                                                i39 = i30;
                                                i40 = i29;
                                                i38 = i68;
                                                this = zzhuVar3;
                                                i42 = i42;
                                                i41 = i10;
                                                unsafe5 = unsafe6;
                                                obj = obj;
                                                zzfd zzfdVar116 = zzfdVar8;
                                                i2 = i66;
                                                zzfdVar7 = zzfdVar116;
                                            } else {
                                                i12 = iZzh;
                                                i9 = i30;
                                                i13 = i29;
                                                i11 = i68;
                                                zzfdVar2 = zzfdVar8;
                                                unsafe = unsafe6;
                                                obj = obj;
                                            }
                                        }
                                        break;
                                    case 27:
                                        zzfdVar8 = zzfdVar8;
                                        i32 = i65 == true ? 1 : 0;
                                        i30 = i69;
                                        unsafe3 = unsafe6;
                                        i66 = i66;
                                        if (i46 == 2) {
                                            zzib zzibVarZzt = zzt(i30);
                                            unsafe6 = unsafe3;
                                            i29 = i32 == true ? 1 : 0;
                                            int iZze = zzfe.zze(zzibVarZzt, i32 == true ? 1 : 0, bArr, i27, i2, zzguVar, zzfdVar);
                                            i66 = i66;
                                            zzfdVar8 = zzfdVar8;
                                            zzhuVar3 = this;
                                            i68 = i68;
                                            iZzh = iZze;
                                        } else {
                                            i29 = i32;
                                            unsafe6 = unsafe3;
                                            zzfdVar8 = zzfdVar8;
                                            i68 = i68;
                                            zzhuVar3 = this;
                                            iZzh = i27;
                                        }
                                        if (iZzh != i27) {
                                            i3 = i3;
                                            i39 = i30;
                                            i40 = i29;
                                            i38 = i68;
                                            this = zzhuVar3;
                                            i42 = i42;
                                            i41 = i10;
                                            unsafe5 = unsafe6;
                                            obj = obj;
                                            zzfd zzfdVar117 = zzfdVar8;
                                            i2 = i66;
                                            zzfdVar7 = zzfdVar117;
                                        } else {
                                            i12 = iZzh;
                                            i9 = i30;
                                            i13 = i29;
                                            i11 = i68;
                                            zzfdVar2 = zzfdVar8;
                                            unsafe = unsafe6;
                                            obj = obj;
                                        }
                                        break;
                                    case 28:
                                        zzfdVar8 = zzfdVar8;
                                        i32 = i65 == true ? 1 : 0;
                                        i30 = i69;
                                        unsafe3 = unsafe6;
                                        i66 = i66;
                                        if (i46 == 2) {
                                            iZzh = zzfe.zzi(bArr, i27, zzfdVar8);
                                            int i100 = zzfdVar8.zza;
                                            if (i100 < 0) {
                                                throw new zzhb("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                                            }
                                            if (i100 > bArr.length - iZzh) {
                                                throw new zzhb("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                            }
                                            if (i100 == 0) {
                                                zzguVar.add(zzfp.zza);
                                            } else {
                                                zzguVar.add(zzfp.zzk(bArr, iZzh, i100));
                                                iZzh += i100;
                                            }
                                            while (iZzh < i66) {
                                                int iZzi12 = zzfe.zzi(bArr, iZzh, zzfdVar8);
                                                if (i32 != zzfdVar8.zza) {
                                                    i29 = i32 == true ? 1 : 0;
                                                    unsafe6 = unsafe3;
                                                    zzfdVar8 = zzfdVar8;
                                                    i68 = i68;
                                                    zzhuVar3 = this;
                                                    if (iZzh != i27) {
                                                        i3 = i3;
                                                        i39 = i30;
                                                        i40 = i29;
                                                        i38 = i68;
                                                        this = zzhuVar3;
                                                        i42 = i42;
                                                        i41 = i10;
                                                        unsafe5 = unsafe6;
                                                        obj = obj;
                                                        zzfd zzfdVar118 = zzfdVar8;
                                                        i2 = i66;
                                                        zzfdVar7 = zzfdVar118;
                                                    } else {
                                                        i12 = iZzh;
                                                        i9 = i30;
                                                        i13 = i29;
                                                        i11 = i68;
                                                        zzfdVar2 = zzfdVar8;
                                                        unsafe = unsafe6;
                                                        obj = obj;
                                                    }
                                                    break;
                                                } else {
                                                    iZzh = zzfe.zzi(bArr, iZzi12, zzfdVar8);
                                                    int i101 = zzfdVar8.zza;
                                                    if (i101 < 0) {
                                                        throw new zzhb("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                                                    }
                                                    if (i101 > bArr.length - iZzh) {
                                                        throw new zzhb("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                                    }
                                                    if (i101 == 0) {
                                                        zzguVar.add(zzfp.zza);
                                                    } else {
                                                        zzguVar.add(zzfp.zzk(bArr, iZzh, i101));
                                                        iZzh += i101;
                                                    }
                                                }
                                            }
                                            i29 = i32 == true ? 1 : 0;
                                            unsafe6 = unsafe3;
                                            zzfdVar8 = zzfdVar8;
                                            i68 = i68;
                                            zzhuVar3 = this;
                                            if (iZzh != i27) {
                                                i3 = i3;
                                                i39 = i30;
                                                i40 = i29;
                                                i38 = i68;
                                                this = zzhuVar3;
                                                i42 = i42;
                                                i41 = i10;
                                                unsafe5 = unsafe6;
                                                obj = obj;
                                                zzfd zzfdVar119 = zzfdVar8;
                                                i2 = i66;
                                                zzfdVar7 = zzfdVar119;
                                            } else {
                                                i12 = iZzh;
                                                i9 = i30;
                                                i13 = i29;
                                                i11 = i68;
                                                zzfdVar2 = zzfdVar8;
                                                unsafe = unsafe6;
                                                obj = obj;
                                            }
                                        }
                                        i29 = i32;
                                        unsafe6 = unsafe3;
                                        zzfdVar8 = zzfdVar8;
                                        i68 = i68;
                                        zzhuVar3 = this;
                                        iZzh = i27;
                                        if (iZzh != i27) {
                                            i3 = i3;
                                            i39 = i30;
                                            i40 = i29;
                                            i38 = i68;
                                            this = zzhuVar3;
                                            i42 = i42;
                                            i41 = i10;
                                            unsafe5 = unsafe6;
                                            obj = obj;
                                            zzfd zzfdVar1110 = zzfdVar8;
                                            i2 = i66;
                                            zzfdVar7 = zzfdVar1110;
                                        } else {
                                            i12 = iZzh;
                                            i9 = i30;
                                            i13 = i29;
                                            i11 = i68;
                                            zzfdVar2 = zzfdVar8;
                                            unsafe = unsafe6;
                                            obj = obj;
                                        }
                                        break;
                                    case 30:
                                    case 44:
                                        if (i46 == 2) {
                                            iZzk = zzfe.zzf(bArr, i27, zzguVar, zzfdVar8);
                                        } else if (i46 != 0) {
                                            i68 = i68;
                                            unsafe6 = unsafe6;
                                            i29 = i65 == true ? 1 : 0;
                                            i30 = i69;
                                            zzhuVar3 = this;
                                            zzfdVar8 = zzfdVar8;
                                            i66 = i66;
                                            iZzh = i27;
                                            if (iZzh != i27) {
                                                i3 = i3;
                                                i39 = i30;
                                                i40 = i29;
                                                i38 = i68;
                                                this = zzhuVar3;
                                                i42 = i42;
                                                i41 = i10;
                                                unsafe5 = unsafe6;
                                                obj = obj;
                                                zzfd zzfdVar1111 = zzfdVar8;
                                                i2 = i66;
                                                zzfdVar7 = zzfdVar1111;
                                            } else {
                                                i12 = iZzh;
                                                i9 = i30;
                                                i13 = i29;
                                                i11 = i68;
                                                zzfdVar2 = zzfdVar8;
                                                unsafe = unsafe6;
                                                obj = obj;
                                            }
                                        } else {
                                            iZzk = zzfe.zzk(i65 == true ? 1 : 0, bArr, i27, i2, zzguVar, zzfdVar);
                                        }
                                        zzgs zzgsVarZzs2 = this.zzs(i69);
                                        zziq zziqVar = this.zzl;
                                        int i102 = zzic.zza;
                                        if (zzgsVarZzs2 == null) {
                                            i33 = iZzk;
                                            i34 = i69;
                                        } else if (zzguVar instanceof RandomAccess) {
                                            int size2 = zzguVar.size();
                                            i33 = iZzk;
                                            Object objZzn = null;
                                            int i103 = 0;
                                            int i104 = 0;
                                            while (i103 < size2) {
                                                int i105 = i69;
                                                Integer num = (Integer) zzguVar.get(i103);
                                                int iIntValue = num.intValue();
                                                if (zzgsVarZzs2.zza(iIntValue)) {
                                                    if (i103 != i104) {
                                                        zzguVar.set(i104, num);
                                                    }
                                                    i104++;
                                                } else {
                                                    objZzn = zzic.zzn(obj, i68, iIntValue, objZzn, zziqVar);
                                                }
                                                i103++;
                                                i69 = i105;
                                            }
                                            i34 = i69;
                                            if (i104 != size2) {
                                                zzguVar.subList(i104, size2).clear();
                                            }
                                        } else {
                                            i33 = iZzk;
                                            i34 = i69;
                                            Iterator it = zzguVar.iterator();
                                            Object objZzn2 = null;
                                            while (it.hasNext()) {
                                                int iIntValue2 = ((Integer) it.next()).intValue();
                                                if (!zzgsVarZzs2.zza(iIntValue2)) {
                                                    objZzn2 = zzic.zzn(obj, i68, iIntValue2, objZzn2, zziqVar);
                                                    it.remove();
                                                }
                                            }
                                        }
                                        iZzh = i33;
                                        i29 = i65 == true ? 1 : 0;
                                        unsafe6 = unsafe6;
                                        i30 = i34;
                                        zzfdVar8 = zzfdVar8;
                                        i68 = i68;
                                        zzhuVar3 = this;
                                        if (iZzh != i27) {
                                            i3 = i3;
                                            i39 = i30;
                                            i40 = i29;
                                            i38 = i68;
                                            this = zzhuVar3;
                                            i42 = i42;
                                            i41 = i10;
                                            unsafe5 = unsafe6;
                                            obj = obj;
                                            zzfd zzfdVar1112 = zzfdVar8;
                                            i2 = i66;
                                            zzfdVar7 = zzfdVar1112;
                                        } else {
                                            i12 = iZzh;
                                            i9 = i30;
                                            i13 = i29;
                                            i11 = i68;
                                            zzfdVar2 = zzfdVar8;
                                            unsafe = unsafe6;
                                            obj = obj;
                                        }
                                        break;
                                    case 33:
                                    case 47:
                                        i35 = i65 == true ? 1 : 0;
                                        if (i46 == 2) {
                                            int i106 = zzfe.zza;
                                            zzgq zzgqVar3 = (zzgq) zzguVar;
                                            int iZzi13 = zzfe.zzi(bArr, i27, zzfdVar8);
                                            int i107 = zzfdVar8.zza;
                                            if (i107 < 0) {
                                                throw new zzhb("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                                            }
                                            if (i107 > bArr.length - iZzi13) {
                                                throw new zzhb("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                            }
                                            int i108 = i107 + iZzi13;
                                            while (iZzi13 < i108) {
                                                iZzi13 = zzfe.zzi(bArr, iZzi13, zzfdVar8);
                                                zzgqVar3.zzh(zzft.zzb(zzfdVar8.zza));
                                            }
                                            if (iZzi13 != i108) {
                                                throw new zzhb("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                            }
                                            i29 = i35 == true ? 1 : 0;
                                            iZzh = iZzi13;
                                        } else if (i46 != 0) {
                                            i29 = i35 == true ? 1 : 0;
                                            i66 = i66;
                                            zzhuVar3 = this;
                                            i30 = i69;
                                            iZzh = i27;
                                            if (iZzh != i27) {
                                                i3 = i3;
                                                i39 = i30;
                                                i40 = i29;
                                                i38 = i68;
                                                this = zzhuVar3;
                                                i42 = i42;
                                                i41 = i10;
                                                unsafe5 = unsafe6;
                                                obj = obj;
                                                zzfd zzfdVar1113 = zzfdVar8;
                                                i2 = i66;
                                                zzfdVar7 = zzfdVar1113;
                                            } else {
                                                i12 = iZzh;
                                                i9 = i30;
                                                i13 = i29;
                                                i11 = i68;
                                                zzfdVar2 = zzfdVar8;
                                                unsafe = unsafe6;
                                                obj = obj;
                                            }
                                        } else {
                                            int i109 = zzfe.zza;
                                            zzgq zzgqVar4 = (zzgq) zzguVar;
                                            iZzi = zzfe.zzi(bArr, i27, zzfdVar8);
                                            zzgqVar4.zzh(zzft.zzb(zzfdVar8.zza));
                                            while (iZzi < i66) {
                                                int iZzi14 = zzfe.zzi(bArr, iZzi, zzfdVar8);
                                                if (i35 == zzfdVar8.zza) {
                                                    iZzi = zzfe.zzi(bArr, iZzi14, zzfdVar8);
                                                    zzgqVar4.zzh(zzft.zzb(zzfdVar8.zza));
                                                } else {
                                                    i29 = i35;
                                                    iZzh = iZzi;
                                                }
                                            }
                                            i29 = i35;
                                            iZzh = iZzi;
                                        }
                                        i66 = i66;
                                        zzhuVar3 = this;
                                        i30 = i69;
                                        if (iZzh != i27) {
                                            i3 = i3;
                                            i39 = i30;
                                            i40 = i29;
                                            i38 = i68;
                                            this = zzhuVar3;
                                            i42 = i42;
                                            i41 = i10;
                                            unsafe5 = unsafe6;
                                            obj = obj;
                                            zzfd zzfdVar1114 = zzfdVar8;
                                            i2 = i66;
                                            zzfdVar7 = zzfdVar1114;
                                        } else {
                                            i12 = iZzh;
                                            i9 = i30;
                                            i13 = i29;
                                            i11 = i68;
                                            zzfdVar2 = zzfdVar8;
                                            unsafe = unsafe6;
                                            obj = obj;
                                        }
                                        break;
                                    case 34:
                                    case 48:
                                        if (i46 == 2) {
                                            int i110 = zzfe.zza;
                                            zzhj zzhjVar5 = (zzhj) zzguVar;
                                            int iZzi15 = zzfe.zzi(bArr, i27, zzfdVar8);
                                            int i111 = zzfdVar8.zza;
                                            if (i111 < 0) {
                                                throw new zzhb("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                                            }
                                            if (i111 > bArr.length - iZzi15) {
                                                throw new zzhb("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                            }
                                            int i112 = i111 + iZzi15;
                                            while (iZzi15 < i112) {
                                                int iZzl4 = zzfe.zzl(bArr, iZzi15, zzfdVar8);
                                                zzhjVar5.zzf(zzft.zzc(zzfdVar8.zzb));
                                                iZzi15 = iZzl4;
                                            }
                                            if (iZzi15 != i112) {
                                                throw new zzhb("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                            }
                                            iZzh = iZzi15;
                                            i29 = i65 == true ? 1 : 0;
                                        } else if (i46 != 0) {
                                            i29 = i65 == true ? 1 : 0;
                                            i66 = i66;
                                            zzhuVar3 = this;
                                            i30 = i69;
                                            iZzh = i27;
                                            if (iZzh != i27) {
                                                i3 = i3;
                                                i39 = i30;
                                                i40 = i29;
                                                i38 = i68;
                                                this = zzhuVar3;
                                                i42 = i42;
                                                i41 = i10;
                                                unsafe5 = unsafe6;
                                                obj = obj;
                                                zzfd zzfdVar1115 = zzfdVar8;
                                                i2 = i66;
                                                zzfdVar7 = zzfdVar1115;
                                            } else {
                                                i12 = iZzh;
                                                i9 = i30;
                                                i13 = i29;
                                                i11 = i68;
                                                zzfdVar2 = zzfdVar8;
                                                unsafe = unsafe6;
                                                obj = obj;
                                            }
                                        } else {
                                            int i113 = zzfe.zza;
                                            zzhj zzhjVar6 = (zzhj) zzguVar;
                                            iZzi = zzfe.zzl(bArr, i27, zzfdVar8);
                                            zzhjVar6.zzf(zzft.zzc(zzfdVar8.zzb));
                                            while (true) {
                                                if (iZzi < i66) {
                                                    int iZzi16 = zzfe.zzi(bArr, iZzi, zzfdVar8);
                                                    i35 = i65;
                                                    if (i35 == zzfdVar8.zza) {
                                                        iZzi = zzfe.zzl(bArr, iZzi16, zzfdVar8);
                                                        zzhjVar6.zzf(zzft.zzc(zzfdVar8.zzb));
                                                        i65 = i35 == true ? 1 : 0;
                                                    }
                                                } else {
                                                    i35 = i65;
                                                }
                                            }
                                            i29 = i35;
                                            iZzh = iZzi;
                                        }
                                        i66 = i66;
                                        zzhuVar3 = this;
                                        i30 = i69;
                                        if (iZzh != i27) {
                                            i3 = i3;
                                            i39 = i30;
                                            i40 = i29;
                                            i38 = i68;
                                            this = zzhuVar3;
                                            i42 = i42;
                                            i41 = i10;
                                            unsafe5 = unsafe6;
                                            obj = obj;
                                            zzfd zzfdVar1116 = zzfdVar8;
                                            i2 = i66;
                                            zzfdVar7 = zzfdVar1116;
                                        } else {
                                            i12 = iZzh;
                                            i9 = i30;
                                            i13 = i29;
                                            i11 = i68;
                                            zzfdVar2 = zzfdVar8;
                                            unsafe = unsafe6;
                                            obj = obj;
                                        }
                                        break;
                                    default:
                                        zzfdVar8 = zzfdVar8;
                                        i68 = i68;
                                        unsafe6 = unsafe6;
                                        i29 = i65 == true ? 1 : 0;
                                        str2 = str;
                                        i66 = i66;
                                        zzhuVar2 = this;
                                        i30 = i69;
                                        if (i46 == 3) {
                                            int i114 = ((i29 == true ? 1 : 0) & (-8)) | 4;
                                            zzib zzibVarZzt2 = zzhuVar2.zzt(i30);
                                            str = str2;
                                            zzhuVar3 = zzhuVar2;
                                            iZzh = zzfe.zzc(zzibVarZzt2, bArr, i27, i2, i114, zzfdVar);
                                            zzguVar.add(zzfdVar8.zzc);
                                            while (iZzh < i66) {
                                                int iZzi17 = zzfe.zzi(bArr, iZzh, zzfdVar8);
                                                if (i29 == zzfdVar8.zza) {
                                                    iZzh = zzfe.zzc(zzibVarZzt2, bArr, iZzi17, i2, i114, zzfdVar);
                                                    zzguVar.add(zzfdVar8.zzc);
                                                }
                                            }
                                        } else {
                                            str = str2;
                                            zzhuVar3 = zzhuVar2;
                                            iZzh = i27;
                                        }
                                        if (iZzh != i27) {
                                            i3 = i3;
                                            i39 = i30;
                                            i40 = i29;
                                            i38 = i68;
                                            this = zzhuVar3;
                                            i42 = i42;
                                            i41 = i10;
                                            unsafe5 = unsafe6;
                                            obj = obj;
                                            zzfd zzfdVar1117 = zzfdVar8;
                                            i2 = i66;
                                            zzfdVar7 = zzfdVar1117;
                                        } else {
                                            i12 = iZzh;
                                            i9 = i30;
                                            i13 = i29;
                                            i11 = i68;
                                            zzfdVar2 = zzfdVar8;
                                            unsafe = unsafe6;
                                            obj = obj;
                                        }
                                        break;
                                }
                            } else {
                                unsafe2 = unsafe6;
                                zzfd zzfdVar20 = zzfdVar8;
                                zzhu<T> zzhuVar4 = this;
                                i9 = i69;
                                int i115 = i68;
                                if (iZzp != 50) {
                                    i13 = i65 == true ? 1 : 0;
                                    str = str;
                                    i11 = i115;
                                    unsafe = unsafe2;
                                    long j3 = iArr[i9 + 2] & 1048575;
                                    switch (iZzp) {
                                        case 51:
                                            unsafe = unsafe;
                                            i9 = i9;
                                            str = str;
                                            i11 = i11;
                                            i13 = i13 == true ? 1 : 0;
                                            obj = obj;
                                            zzfdVar2 = zzfdVar;
                                            if (i46 == 1) {
                                                iZzh = i27 + 8;
                                                unsafe.putObject(obj, j, Double.valueOf(Double.longBitsToDouble(zzfe.zzp(bArr, i27))));
                                                unsafe.putInt(obj, j3, i11);
                                            } else {
                                                iZzh = i27;
                                            }
                                            if (iZzh != i27) {
                                                i2 = i2;
                                                i3 = i3;
                                                i40 = i13 == true ? 1 : 0;
                                                zzfdVar7 = zzfdVar2;
                                                i38 = i11;
                                                unsafe5 = unsafe;
                                                i42 = i42;
                                                i39 = i9;
                                                i41 = i10;
                                                this = this;
                                            } else {
                                                i3 = i3;
                                                i12 = iZzh;
                                            }
                                            break;
                                        case 52:
                                            unsafe = unsafe;
                                            i9 = i9;
                                            str = str;
                                            i11 = i11;
                                            i13 = i13 == true ? 1 : 0;
                                            obj = obj;
                                            zzfdVar2 = zzfdVar;
                                            if (i46 == 5) {
                                                iZzh = i27 + 4;
                                                unsafe.putObject(obj, j, Float.valueOf(Float.intBitsToFloat(zzfe.zzb(bArr, i27))));
                                                unsafe.putInt(obj, j3, i11);
                                            } else {
                                                iZzh = i27;
                                            }
                                            if (iZzh != i27) {
                                                i2 = i2;
                                                i3 = i3;
                                                i40 = i13 == true ? 1 : 0;
                                                zzfdVar7 = zzfdVar2;
                                                i38 = i11;
                                                unsafe5 = unsafe;
                                                i42 = i42;
                                                i39 = i9;
                                                i41 = i10;
                                                this = this;
                                            } else {
                                                i3 = i3;
                                                i12 = iZzh;
                                            }
                                            break;
                                        case 53:
                                        case 54:
                                            unsafe = unsafe;
                                            i9 = i9;
                                            str = str;
                                            i11 = i11;
                                            i13 = i13 == true ? 1 : 0;
                                            obj = obj;
                                            zzfdVar2 = zzfdVar;
                                            if (i46 == 0) {
                                                iZzh = zzfe.zzl(bArr, i27, zzfdVar2);
                                                unsafe.putObject(obj, j, Long.valueOf(zzfdVar2.zzb));
                                                unsafe.putInt(obj, j3, i11);
                                            } else {
                                                iZzh = i27;
                                            }
                                            if (iZzh != i27) {
                                                i2 = i2;
                                                i3 = i3;
                                                i40 = i13 == true ? 1 : 0;
                                                zzfdVar7 = zzfdVar2;
                                                i38 = i11;
                                                unsafe5 = unsafe;
                                                i42 = i42;
                                                i39 = i9;
                                                i41 = i10;
                                                this = this;
                                            } else {
                                                i3 = i3;
                                                i12 = iZzh;
                                            }
                                            break;
                                        case 55:
                                        case 62:
                                            unsafe = unsafe;
                                            i9 = i9;
                                            str = str;
                                            i11 = i11;
                                            i13 = i13 == true ? 1 : 0;
                                            obj = obj;
                                            zzfdVar2 = zzfdVar;
                                            if (i46 == 0) {
                                                iZzh = zzfe.zzi(bArr, i27, zzfdVar2);
                                                unsafe.putObject(obj, j, Integer.valueOf(zzfdVar2.zza));
                                                unsafe.putInt(obj, j3, i11);
                                            } else {
                                                iZzh = i27;
                                            }
                                            if (iZzh != i27) {
                                                i2 = i2;
                                                i3 = i3;
                                                i40 = i13 == true ? 1 : 0;
                                                zzfdVar7 = zzfdVar2;
                                                i38 = i11;
                                                unsafe5 = unsafe;
                                                i42 = i42;
                                                i39 = i9;
                                                i41 = i10;
                                                this = this;
                                            } else {
                                                i3 = i3;
                                                i12 = iZzh;
                                            }
                                            break;
                                        case 56:
                                        case 65:
                                            unsafe = unsafe;
                                            i9 = i9;
                                            str = str;
                                            i11 = i11;
                                            i13 = i13 == true ? 1 : 0;
                                            obj = obj;
                                            zzfdVar2 = zzfdVar;
                                            if (i46 == 1) {
                                                iZzh = i27 + 8;
                                                unsafe.putObject(obj, j, Long.valueOf(zzfe.zzp(bArr, i27)));
                                                unsafe.putInt(obj, j3, i11);
                                            } else {
                                                iZzh = i27;
                                            }
                                            if (iZzh != i27) {
                                                i2 = i2;
                                                i3 = i3;
                                                i40 = i13 == true ? 1 : 0;
                                                zzfdVar7 = zzfdVar2;
                                                i38 = i11;
                                                unsafe5 = unsafe;
                                                i42 = i42;
                                                i39 = i9;
                                                i41 = i10;
                                                this = this;
                                            } else {
                                                i3 = i3;
                                                i12 = iZzh;
                                            }
                                            break;
                                        case 57:
                                        case 64:
                                            unsafe = unsafe;
                                            i9 = i9;
                                            str = str;
                                            i11 = i11;
                                            i13 = i13 == true ? 1 : 0;
                                            obj = obj;
                                            zzfdVar2 = zzfdVar;
                                            if (i46 == 5) {
                                                iZzh = i27 + 4;
                                                unsafe.putObject(obj, j, Integer.valueOf(zzfe.zzb(bArr, i27)));
                                                unsafe.putInt(obj, j3, i11);
                                            } else {
                                                iZzh = i27;
                                            }
                                            if (iZzh != i27) {
                                                i2 = i2;
                                                i3 = i3;
                                                i40 = i13 == true ? 1 : 0;
                                                zzfdVar7 = zzfdVar2;
                                                i38 = i11;
                                                unsafe5 = unsafe;
                                                i42 = i42;
                                                i39 = i9;
                                                i41 = i10;
                                                this = this;
                                            } else {
                                                i3 = i3;
                                                i12 = iZzh;
                                            }
                                            break;
                                        case 58:
                                            unsafe = unsafe;
                                            i9 = i9;
                                            str = str;
                                            i11 = i11;
                                            i13 = i13 == true ? 1 : 0;
                                            obj = obj;
                                            zzfdVar2 = zzfdVar;
                                            if (i46 == 0) {
                                                iZzh = zzfe.zzl(bArr, i27, zzfdVar2);
                                                unsafe.putObject(obj, j, Boolean.valueOf(zzfdVar2.zzb != 0));
                                                unsafe.putInt(obj, j3, i11);
                                            } else {
                                                iZzh = i27;
                                            }
                                            if (iZzh != i27) {
                                                i2 = i2;
                                                i3 = i3;
                                                i40 = i13 == true ? 1 : 0;
                                                zzfdVar7 = zzfdVar2;
                                                i38 = i11;
                                                unsafe5 = unsafe;
                                                i42 = i42;
                                                i39 = i9;
                                                i41 = i10;
                                                this = this;
                                            } else {
                                                i3 = i3;
                                                i12 = iZzh;
                                            }
                                            break;
                                        case 59:
                                            unsafe = unsafe;
                                            i9 = i9;
                                            str = str;
                                            i11 = i11;
                                            i13 = i13 == true ? 1 : 0;
                                            obj = obj;
                                            zzfdVar2 = zzfdVar;
                                            if (i46 == 2) {
                                                int iZzi18 = zzfe.zzi(bArr, i27, zzfdVar2);
                                                int i116 = zzfdVar2.zza;
                                                if (i116 == 0) {
                                                    unsafe.putObject(obj, j, "");
                                                } else {
                                                    int i117 = i48 & 536870912;
                                                    int i118 = iZzi18 + i116;
                                                    if (i117 != 0 && !zzjc.zzb(bArr, iZzi18, i118)) {
                                                        throw new zzhb("Protocol message had invalid UTF-8.");
                                                    }
                                                    unsafe.putObject(obj, j, new String(bArr, iZzi18, i116, StandardCharsets.UTF_8));
                                                    iZzi18 = i118;
                                                }
                                                unsafe.putInt(obj, j3, i11);
                                                iZzh = iZzi18;
                                            } else {
                                                iZzh = i27;
                                            }
                                            if (iZzh != i27) {
                                                i2 = i2;
                                                i3 = i3;
                                                i40 = i13 == true ? 1 : 0;
                                                zzfdVar7 = zzfdVar2;
                                                i38 = i11;
                                                unsafe5 = unsafe;
                                                i42 = i42;
                                                i39 = i9;
                                                i41 = i10;
                                                this = this;
                                            } else {
                                                i3 = i3;
                                                i12 = iZzh;
                                            }
                                            break;
                                        case 60:
                                            i13 = i13 == true ? 1 : 0;
                                            obj = obj;
                                            if (i46 == 2) {
                                                Object objZzx = zzx(obj, i11, i9);
                                                str = str;
                                                unsafe = unsafe;
                                                iZzh = zzfe.zzn(objZzx, zzt(i9), bArr, i27, i2, zzfdVar);
                                                zzF(obj, i11, i9, objZzx);
                                                i9 = i9;
                                                i11 = i11;
                                                zzfdVar2 = zzfdVar;
                                                i13 = i13 == true ? 1 : 0;
                                            } else {
                                                str = str;
                                                unsafe = unsafe;
                                                zzfdVar2 = zzfdVar;
                                                i9 = i9;
                                                i11 = i11;
                                                iZzh = i27;
                                            }
                                            if (iZzh != i27) {
                                                i2 = i2;
                                                i3 = i3;
                                                i40 = i13 == true ? 1 : 0;
                                                zzfdVar7 = zzfdVar2;
                                                i38 = i11;
                                                unsafe5 = unsafe;
                                                i42 = i42;
                                                i39 = i9;
                                                i41 = i10;
                                                this = this;
                                            } else {
                                                i3 = i3;
                                                i12 = iZzh;
                                            }
                                            break;
                                        case 61:
                                            zzfdVar6 = zzfdVar;
                                            str5 = str;
                                            i37 = i11;
                                            i13 = i13 == true ? 1 : 0;
                                            obj = obj;
                                            if (i46 == 2) {
                                                iZza = zzfe.zza(bArr, i27, zzfdVar6);
                                                unsafe.putObject(obj, j, zzfdVar6.zzc);
                                                unsafe.putInt(obj, j3, i37);
                                                iZzh = iZza;
                                                str = str5;
                                                i11 = i37;
                                                unsafe = unsafe;
                                                zzfdVar2 = zzfdVar6;
                                                if (iZzh != i27) {
                                                    i2 = i2;
                                                    i3 = i3;
                                                    i40 = i13 == true ? 1 : 0;
                                                    zzfdVar7 = zzfdVar2;
                                                    i38 = i11;
                                                    unsafe5 = unsafe;
                                                    i42 = i42;
                                                    i39 = i9;
                                                    i41 = i10;
                                                    this = this;
                                                } else {
                                                    i3 = i3;
                                                    i12 = iZzh;
                                                }
                                            }
                                            str = str5;
                                            i11 = i37;
                                            unsafe = unsafe;
                                            zzfdVar2 = zzfdVar6;
                                            iZzh = i27;
                                            if (iZzh != i27) {
                                                i2 = i2;
                                                i3 = i3;
                                                i40 = i13 == true ? 1 : 0;
                                                zzfdVar7 = zzfdVar2;
                                                i38 = i11;
                                                unsafe5 = unsafe;
                                                i42 = i42;
                                                i39 = i9;
                                                i41 = i10;
                                                this = this;
                                            } else {
                                                i3 = i3;
                                                i12 = iZzh;
                                            }
                                            break;
                                        case 63:
                                            zzfdVar6 = zzfdVar;
                                            str5 = str;
                                            i37 = i11;
                                            i13 = i13 == true ? 1 : 0;
                                            obj = obj;
                                            if (i46 == 0) {
                                                int iZzi19 = zzfe.zzi(bArr, i27, zzfdVar6);
                                                int i119 = zzfdVar6.zza;
                                                zzgs zzgsVarZzs3 = zzs(i9);
                                                if (zzgsVarZzs3 == null || zzgsVarZzs3.zza(i119)) {
                                                    unsafe.putObject(obj, j, Integer.valueOf(i119));
                                                    unsafe.putInt(obj, j3, i37);
                                                } else {
                                                    zzd(obj).zzj(i13 == true ? 1 : 0, Long.valueOf(i119));
                                                }
                                                iZzh = iZzi19;
                                                str = str5;
                                                i11 = i37;
                                                unsafe = unsafe;
                                                zzfdVar2 = zzfdVar6;
                                                if (iZzh != i27) {
                                                    i2 = i2;
                                                    i3 = i3;
                                                    i40 = i13 == true ? 1 : 0;
                                                    zzfdVar7 = zzfdVar2;
                                                    i38 = i11;
                                                    unsafe5 = unsafe;
                                                    i42 = i42;
                                                    i39 = i9;
                                                    i41 = i10;
                                                    this = this;
                                                } else {
                                                    i3 = i3;
                                                    i12 = iZzh;
                                                }
                                            }
                                            str = str5;
                                            i11 = i37;
                                            unsafe = unsafe;
                                            zzfdVar2 = zzfdVar6;
                                            iZzh = i27;
                                            if (iZzh != i27) {
                                                i2 = i2;
                                                i3 = i3;
                                                i40 = i13 == true ? 1 : 0;
                                                zzfdVar7 = zzfdVar2;
                                                i38 = i11;
                                                unsafe5 = unsafe;
                                                i42 = i42;
                                                i39 = i9;
                                                i41 = i10;
                                                this = this;
                                            } else {
                                                i3 = i3;
                                                i12 = iZzh;
                                            }
                                            break;
                                        case 66:
                                            zzfdVar6 = zzfdVar;
                                            str5 = str;
                                            i37 = i11;
                                            i13 = i13 == true ? 1 : 0;
                                            obj = obj;
                                            if (i46 == 0) {
                                                i27 = i27;
                                                iZza = zzfe.zzi(bArr, i27, zzfdVar6);
                                                unsafe.putObject(obj, j, Integer.valueOf(zzft.zzb(zzfdVar6.zza)));
                                                unsafe.putInt(obj, j3, i37);
                                                iZzh = iZza;
                                                str = str5;
                                                i11 = i37;
                                                unsafe = unsafe;
                                                zzfdVar2 = zzfdVar6;
                                                if (iZzh != i27) {
                                                    i2 = i2;
                                                    i3 = i3;
                                                    i40 = i13 == true ? 1 : 0;
                                                    zzfdVar7 = zzfdVar2;
                                                    i38 = i11;
                                                    unsafe5 = unsafe;
                                                    i42 = i42;
                                                    i39 = i9;
                                                    i41 = i10;
                                                    this = this;
                                                } else {
                                                    i3 = i3;
                                                    i12 = iZzh;
                                                }
                                            } else {
                                                i27 = i27;
                                                str = str5;
                                                i11 = i37;
                                                unsafe = unsafe;
                                                zzfdVar2 = zzfdVar6;
                                                iZzh = i27;
                                                if (iZzh != i27) {
                                                    i2 = i2;
                                                    i3 = i3;
                                                    i40 = i13 == true ? 1 : 0;
                                                    zzfdVar7 = zzfdVar2;
                                                    i38 = i11;
                                                    unsafe5 = unsafe;
                                                    i42 = i42;
                                                    i39 = i9;
                                                    i41 = i10;
                                                    this = this;
                                                } else {
                                                    i3 = i3;
                                                    i12 = iZzh;
                                                }
                                            }
                                            break;
                                        case 67:
                                            zzfdVar6 = zzfdVar;
                                            i37 = i11;
                                            i13 = i13 == true ? 1 : 0;
                                            obj = obj;
                                            if (i46 == 0) {
                                                int iZzl5 = zzfe.zzl(bArr, i27, zzfdVar6);
                                                unsafe.putObject(obj, j, Long.valueOf(zzft.zzc(zzfdVar6.zzb)));
                                                unsafe.putInt(obj, j3, i37);
                                                iZzh = iZzl5;
                                                str = str;
                                                i27 = i27;
                                                i11 = i37;
                                                unsafe = unsafe;
                                                zzfdVar2 = zzfdVar6;
                                                if (iZzh != i27) {
                                                    i2 = i2;
                                                    i3 = i3;
                                                    i40 = i13 == true ? 1 : 0;
                                                    zzfdVar7 = zzfdVar2;
                                                    i38 = i11;
                                                    unsafe5 = unsafe;
                                                    i42 = i42;
                                                    i39 = i9;
                                                    i41 = i10;
                                                    this = this;
                                                } else {
                                                    i3 = i3;
                                                    i12 = iZzh;
                                                }
                                            } else {
                                                str = str;
                                                i27 = i27;
                                                i11 = i37;
                                                unsafe = unsafe;
                                                zzfdVar2 = zzfdVar6;
                                                iZzh = i27;
                                                if (iZzh != i27) {
                                                    i2 = i2;
                                                    i3 = i3;
                                                    i40 = i13 == true ? 1 : 0;
                                                    zzfdVar7 = zzfdVar2;
                                                    i38 = i11;
                                                    unsafe5 = unsafe;
                                                    i42 = i42;
                                                    i39 = i9;
                                                    i41 = i10;
                                                    this = this;
                                                } else {
                                                    i3 = i3;
                                                    i12 = iZzh;
                                                }
                                            }
                                            break;
                                        case 68:
                                            if (i46 == 3) {
                                                i13 = i13 == true ? 1 : 0;
                                                int i120 = ((i13 == true ? 1 : 0) & (-8)) | 4;
                                                zzfdVar6 = zzfdVar;
                                                i37 = i11;
                                                obj = obj;
                                                Object objZzx2 = zzx(obj, i37, i9);
                                                str = str;
                                                int iZzm2 = zzfe.zzm(objZzx2, zzt(i9), bArr, i27, i2, i120, zzfdVar);
                                                zzF(obj, i37, i9, objZzx2);
                                                iZzh = iZzm2;
                                                i11 = i37;
                                                unsafe = unsafe;
                                                zzfdVar2 = zzfdVar6;
                                                if (iZzh != i27) {
                                                    i2 = i2;
                                                    i3 = i3;
                                                    i40 = i13 == true ? 1 : 0;
                                                    zzfdVar7 = zzfdVar2;
                                                    i38 = i11;
                                                    unsafe5 = unsafe;
                                                    i42 = i42;
                                                    i39 = i9;
                                                    i41 = i10;
                                                    this = this;
                                                } else {
                                                    i3 = i3;
                                                    i12 = iZzh;
                                                }
                                            } else {
                                                zzfdVar2 = zzfdVar;
                                                iZzh = i27;
                                                if (iZzh != i27) {
                                                    i2 = i2;
                                                    i3 = i3;
                                                    i40 = i13 == true ? 1 : 0;
                                                    zzfdVar7 = zzfdVar2;
                                                    i38 = i11;
                                                    unsafe5 = unsafe;
                                                    i42 = i42;
                                                    i39 = i9;
                                                    i41 = i10;
                                                    this = this;
                                                } else {
                                                    i3 = i3;
                                                    i12 = iZzh;
                                                }
                                            }
                                            break;
                                        default:
                                            zzfdVar2 = zzfdVar;
                                            iZzh = i27;
                                            if (iZzh != i27) {
                                                i2 = i2;
                                                i3 = i3;
                                                i40 = i13 == true ? 1 : 0;
                                                zzfdVar7 = zzfdVar2;
                                                i38 = i11;
                                                unsafe5 = unsafe;
                                                i42 = i42;
                                                i39 = i9;
                                                i41 = i10;
                                                this = this;
                                            } else {
                                                i3 = i3;
                                                i12 = iZzh;
                                            }
                                            break;
                                    }
                                } else if (i46 == 2) {
                                    Object objZzv = zzhuVar4.zzv(i9);
                                    boolean z3 = i65 == true ? 1 : 0;
                                    Unsafe unsafe7 = unsafe2;
                                    Object object = unsafe7.getObject(obj, j);
                                    if (!((zzhm) object).zze()) {
                                        zzhm zzhmVarZzb = zzhm.zza().zzb();
                                        zzhn.zza(zzhmVarZzb, object);
                                        unsafe7.putObject(obj, j, zzhmVarZzb);
                                        object = zzhmVarZzb;
                                    }
                                    zzhk zzhkVarZzc = ((zzhl) objZzv).zzc();
                                    zzhm zzhmVar = (zzhm) object;
                                    int iZzi20 = zzfe.zzi(bArr, i27, zzfdVar20);
                                    int i121 = zzfdVar20.zza;
                                    if (i121 < 0 || i121 > i66 - iZzi20) {
                                        throw new zzhb("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                    }
                                    int i122 = iZzi20 + i121;
                                    Object obj4 = zzhkVarZzc.zzb;
                                    Object obj5 = zzhkVarZzc.zzd;
                                    Object obj6 = obj4;
                                    Object obj7 = obj5;
                                    while (iZzi20 < i122) {
                                        Object obj8 = obj7;
                                        int iZzj2 = iZzi20 + 1;
                                        int i123 = bArr[iZzi20];
                                        if (i123 < 0) {
                                            iZzj2 = zzfe.zzj(i123, bArr, iZzj2, zzfdVar20);
                                            i123 = zzfdVar20.zza;
                                        }
                                        Object obj9 = obj6;
                                        int i124 = i123 >>> 3;
                                        boolean z4 = z3;
                                        int i125 = i123 & 7;
                                        if (i124 != 1) {
                                            if (i124 == 2) {
                                                zzjg zzjgVar = zzhkVarZzc.zzc;
                                                if (i125 == zzjgVar.zza()) {
                                                    Class<?> cls = obj5.getClass();
                                                    z = z4 ? 1 : 0;
                                                    iZzi20 = zzO(bArr, iZzj2, i2, zzjgVar, cls, zzfdVar);
                                                    obj7 = zzfdVar.zzc;
                                                    str = str;
                                                    obj6 = obj9;
                                                    zzfdVar20 = zzfdVar;
                                                    obj5 = obj5;
                                                    unsafe7 = unsafe7;
                                                }
                                                z3 = z;
                                            }
                                            zzfdVar5 = zzfdVar;
                                            unsafe4 = unsafe7;
                                            str4 = str;
                                            z2 = z4 ? 1 : 0;
                                            i36 = i115;
                                            obj3 = obj5;
                                        } else {
                                            zzfdVar5 = zzfdVar;
                                            unsafe4 = unsafe7;
                                            str4 = str;
                                            boolean z5 = z4 ? 1 : 0;
                                            i36 = i115;
                                            obj3 = obj5;
                                            zzjg zzjgVar2 = zzhkVarZzc.zza;
                                            z2 = z5;
                                            if (i125 == zzjgVar2.zza()) {
                                                iZzi20 = zzO(bArr, iZzj2, i2, zzjgVar2, null, zzfdVar);
                                                obj6 = zzfdVar5.zzc;
                                                str = str4;
                                                obj7 = obj8;
                                                z = z5;
                                            }
                                            zzfdVar20 = zzfdVar5;
                                            obj5 = obj3;
                                            unsafe7 = unsafe4;
                                            i115 = i36;
                                            z3 = z;
                                        }
                                        iZzi20 = zzfe.zzo(i123, bArr, iZzj2, i66, zzfdVar5);
                                        obj7 = obj8;
                                        str = str4;
                                        obj6 = obj9;
                                        z = z2;
                                        zzfdVar20 = zzfdVar5;
                                        obj5 = obj3;
                                        unsafe7 = unsafe4;
                                        i115 = i36;
                                        z3 = z;
                                    }
                                    Object obj10 = obj7;
                                    boolean z6 = z3;
                                    zzfd zzfdVar21 = zzfdVar20;
                                    Unsafe unsafe8 = unsafe7;
                                    String str7 = str;
                                    int i126 = i115;
                                    Object obj11 = obj6;
                                    if (iZzi20 != i122) {
                                        throw new zzhb(str7);
                                    }
                                    zzhmVar.put(obj11, obj10);
                                    if (i122 != i27) {
                                        obj = obj;
                                        i3 = i3;
                                        i39 = i9;
                                        iZzh = i122;
                                        i2 = i66;
                                        i42 = i42;
                                        i41 = i10;
                                        unsafe5 = unsafe8;
                                        i38 = i126;
                                        i40 = z6 ? 1 : 0;
                                        this = this;
                                        zzfdVar7 = zzfdVar21;
                                    } else {
                                        i9 = i9;
                                        str = str7;
                                        i12 = i122;
                                        zzfdVar2 = zzfdVar21;
                                        unsafe = unsafe8;
                                        i11 = i126;
                                        i13 = z6 ? 1 : 0;
                                        obj = obj;
                                        i3 = i3;
                                    }
                                } else {
                                    zzfdVar3 = zzfdVar20;
                                    i26 = i65 == true ? 1 : 0;
                                    i28 = i115;
                                    i9 = i9;
                                    str = str;
                                    zzfdVar2 = zzfdVar3;
                                    i12 = i27;
                                    unsafe = unsafe2;
                                    i11 = i28;
                                    i13 = i26;
                                    obj = obj;
                                }
                            }
                        } else if (i46 == 2) {
                            zzgu zzguVarZzd2 = (zzgu) unsafe6.getObject(obj, j);
                            if (!zzguVarZzd2.zzc()) {
                                int size3 = zzguVarZzd2.size();
                                zzguVarZzd2 = zzguVarZzd2.zzd(size3 == 0 ? 10 : size3 + size3);
                                unsafe6.putObject(obj, j, zzguVarZzd2);
                            }
                            zzgu zzguVar2 = zzguVarZzd2;
                            i38 = i49;
                            int iZze2 = zzfe.zze(this.zzt(i67), i65 == true ? 1 : 0, bArr, i64, i2, zzguVar2, zzfdVar);
                            i3 = i3;
                            zzfdVar7 = zzfdVar8;
                            unsafe5 = unsafe6;
                            iZzh = iZze2;
                            i39 = i67;
                            i2 = i66;
                            i42 = i42;
                            i40 = i65 == true ? 1 : 0;
                            i41 = i10;
                        } else {
                            zzfdVar3 = zzfdVar8;
                            i9 = i67;
                            unsafe2 = unsafe6;
                            i26 = i65 == true ? 1 : 0;
                            i27 = i64;
                            i28 = i49;
                            i9 = i9;
                            str = str;
                            zzfdVar2 = zzfdVar3;
                            i12 = i27;
                            unsafe = unsafe2;
                            i11 = i28;
                            i13 = i26;
                            obj = obj;
                        }
                    }
                } else {
                    i9 = i8;
                    i10 = i41;
                    i42 = i42;
                    str = "Failed to parse the message.";
                    i11 = i45;
                    unsafe = unsafe5;
                    zzfdVar2 = zzfdVar7;
                    i3 = i3;
                    i12 = iZzj;
                    i13 = i7;
                }
                if (i13 != i3 || i3 == 0) {
                    if (this.zzh) {
                        zzgc zzgcVar = zzfdVar2.zzd;
                        int i127 = zzgc.zzb;
                        int i128 = zzfc.zza;
                        if (zzgcVar != zzgc.zza) {
                            zzhr zzhrVar = this.zzg;
                            int i129 = zzfe.zza;
                            if (zzgcVar.zza(zzhrVar, i11) != null) {
                                throw null;
                            }
                            i14 = i13;
                            iZzh = zzfe.zzh(i13 == true ? 1 : 0, bArr, i12, i2, zzd(obj), zzfdVar);
                        } else {
                            i14 = i13;
                            iZzh = zzfe.zzh(i14 == true ? 1 : 0, bArr, i12, i2, zzd(obj), zzfdVar);
                        }
                    } else {
                        i14 = i13;
                        iZzh = zzfe.zzh(i14 == true ? 1 : 0, bArr, i12, i2, zzd(obj), zzfdVar);
                    }
                    i2 = i2;
                    i38 = i11;
                    unsafe5 = unsafe;
                    i3 = i3;
                    this = this;
                    i40 = i14;
                    i42 = i42;
                    i39 = i9;
                    i41 = i10;
                    zzfdVar7 = zzfdVar;
                } else {
                    i6 = 1048575;
                    zzhuVar = this;
                    i4 = i12;
                    i5 = i13;
                    i42 = i42;
                    i41 = i10;
                }
            } else {
                zzhuVar = this;
                str = "Failed to parse the message.";
                unsafe = unsafe5;
                i3 = i3;
                i4 = iZzh;
                i5 = i40;
                i6 = 1048575;
            }
        }
        if (i42 != i6) {
            unsafe.putInt(obj, i42, i41);
        }
        zzir zzirVar = null;
        for (int i130 = zzhuVar.zzj; i130 < zzhuVar.zzk; i130++) {
            zzirVar = (zzir) zzu(obj, zzhuVar.zzi[i130], zzirVar, zzhuVar.zzl, obj);
        }
        if (zzirVar != null) {
            ((zzgp) obj).zzc = zzirVar;
        }
        if (i3 != 0) {
            String str8 = str;
            if (i4 > i2 || i5 != i3) {
                throw new zzhb(str8);
            }
        } else if (i4 != i2) {
            throw new zzhb(str);
        }
        return i4;
    }

    @Override // com.google.android.gms.internal.play_billing.zzib
    public final Object zze() {
        return ((zzgp) this.zzg).zzs();
    }

    /* JADX WARN: Code duplicated, block: B:26:0x006f  */
    /* JADX WARN: Code duplicated, block: B:28:0x0075  */
    /* JADX WARN: Code duplicated, block: B:41:0x0082 A[SYNTHETIC] */
    @Override // com.google.android.gms.internal.play_billing.zzib
    public final void zzf(Object obj) {
        if (zzK(obj)) {
            if (obj instanceof zzgp) {
                zzgp zzgpVar = (zzgp) obj;
                zzgpVar.zzC(Integer.MAX_VALUE);
                zzgpVar.zza = 0;
                zzgpVar.zzA();
            }
            int[] iArr = this.zzc;
            for (int i = 0; i < iArr.length; i += 3) {
                int iZzq = zzq(i);
                int i2 = 1048575 & iZzq;
                int iZzp = zzp(iZzq);
                long j = i2;
                if (iZzp != 9) {
                    if (iZzp != 60 && iZzp != 68) {
                        switch (iZzp) {
                            case 17:
                                if (zzH(obj, i)) {
                                    zzt(i).zzf(zzb.getObject(obj, j));
                                }
                                break;
                            case 18:
                            case 19:
                            case 20:
                            case 21:
                            case 22:
                            case 23:
                            case 24:
                            case 25:
                            case 26:
                            case 27:
                            case 28:
                            case 29:
                            case 30:
                            case 31:
                            case 32:
                            case 33:
                            case 34:
                            case 35:
                            case 36:
                            case 37:
                            case 38:
                            case 39:
                            case 40:
                            case 41:
                            case 42:
                            case 43:
                            case 44:
                            case 45:
                            case 46:
                            case 47:
                            case 48:
                            case 49:
                                ((zzgu) zzix.zzf(obj, j)).zzb();
                                break;
                            case 50:
                                Unsafe unsafe = zzb;
                                Object object = unsafe.getObject(obj, j);
                                if (object != null) {
                                    ((zzhm) object).zzc();
                                    unsafe.putObject(obj, j, object);
                                }
                                break;
                        }
                    } else if (zzM(obj, iArr[i], i)) {
                        zzt(i).zzf(zzb.getObject(obj, j));
                    }
                } else if (zzH(obj, i)) {
                    zzt(i).zzf(zzb.getObject(obj, j));
                }
            }
            ((zzgp) obj).zzc.zzh();
            if (this.zzh) {
                ((zzgm) obj).zzb.zzg();
            }
        }
    }

    @Override // com.google.android.gms.internal.play_billing.zzib
    public final void zzg(Object obj, Object obj2) {
        zzz(obj);
        obj2.getClass();
        int i = 0;
        while (true) {
            int[] iArr = this.zzc;
            if (i >= iArr.length) {
                zzic.zzp(this.zzl, obj, obj2);
                if (this.zzh) {
                    zzic.zzo(this.zzm, obj, obj2);
                    return;
                }
                return;
            }
            int iZzq = zzq(i);
            int i2 = 1048575 & iZzq;
            int iZzp = zzp(iZzq);
            int i3 = iArr[i];
            long j = i2;
            switch (iZzp) {
                case 0:
                    if (zzH(obj2, i)) {
                        zzix.zzl(obj, j, zzix.zza(obj2, j));
                        zzC(obj, i);
                    }
                    break;
                case 1:
                    if (zzH(obj2, i)) {
                        zzix.zzm(obj, j, zzix.zzb(obj2, j));
                        zzC(obj, i);
                    }
                    break;
                case 2:
                    if (zzH(obj2, i)) {
                        zzix.zzo(obj, j, zzix.zzd(obj2, j));
                        zzC(obj, i);
                    }
                    break;
                case 3:
                    if (zzH(obj2, i)) {
                        zzix.zzo(obj, j, zzix.zzd(obj2, j));
                        zzC(obj, i);
                    }
                    break;
                case 4:
                    if (zzH(obj2, i)) {
                        zzix.zzn(obj, j, zzix.zzc(obj2, j));
                        zzC(obj, i);
                    }
                    break;
                case 5:
                    if (zzH(obj2, i)) {
                        zzix.zzo(obj, j, zzix.zzd(obj2, j));
                        zzC(obj, i);
                    }
                    break;
                case 6:
                    if (zzH(obj2, i)) {
                        zzix.zzn(obj, j, zzix.zzc(obj2, j));
                        zzC(obj, i);
                    }
                    break;
                case 7:
                    if (zzH(obj2, i)) {
                        zzix.zzk(obj, j, zzix.zzt(obj2, j));
                        zzC(obj, i);
                    }
                    break;
                case 8:
                    if (zzH(obj2, i)) {
                        zzix.zzp(obj, j, zzix.zzf(obj2, j));
                        zzC(obj, i);
                    }
                    break;
                case 9:
                    zzA(obj, obj2, i);
                    break;
                case 10:
                    if (zzH(obj2, i)) {
                        zzix.zzp(obj, j, zzix.zzf(obj2, j));
                        zzC(obj, i);
                    }
                    break;
                case 11:
                    if (zzH(obj2, i)) {
                        zzix.zzn(obj, j, zzix.zzc(obj2, j));
                        zzC(obj, i);
                    }
                    break;
                case 12:
                    if (zzH(obj2, i)) {
                        zzix.zzn(obj, j, zzix.zzc(obj2, j));
                        zzC(obj, i);
                    }
                    break;
                case 13:
                    if (zzH(obj2, i)) {
                        zzix.zzn(obj, j, zzix.zzc(obj2, j));
                        zzC(obj, i);
                    }
                    break;
                case 14:
                    if (zzH(obj2, i)) {
                        zzix.zzo(obj, j, zzix.zzd(obj2, j));
                        zzC(obj, i);
                    }
                    break;
                case 15:
                    if (zzH(obj2, i)) {
                        zzix.zzn(obj, j, zzix.zzc(obj2, j));
                        zzC(obj, i);
                    }
                    break;
                case 16:
                    if (zzH(obj2, i)) {
                        zzix.zzo(obj, j, zzix.zzd(obj2, j));
                        zzC(obj, i);
                    }
                    break;
                case 17:
                    zzA(obj, obj2, i);
                    break;
                case 18:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                case 24:
                case 25:
                case 26:
                case 27:
                case 28:
                case 29:
                case 30:
                case 31:
                case 32:
                case 33:
                case 34:
                case 35:
                case 36:
                case 37:
                case 38:
                case 39:
                case 40:
                case 41:
                case 42:
                case 43:
                case 44:
                case 45:
                case 46:
                case 47:
                case 48:
                case 49:
                    zzgu zzguVarZzd = (zzgu) zzix.zzf(obj, j);
                    zzgu zzguVar = (zzgu) zzix.zzf(obj2, j);
                    int size = zzguVarZzd.size();
                    int size2 = zzguVar.size();
                    if (size > 0 && size2 > 0) {
                        if (!zzguVarZzd.zzc()) {
                            zzguVarZzd = zzguVarZzd.zzd(size2 + size);
                        }
                        zzguVarZzd.addAll(zzguVar);
                    }
                    if (size > 0) {
                        zzguVar = zzguVarZzd;
                    }
                    zzix.zzp(obj, j, zzguVar);
                    break;
                case 50:
                    int i4 = zzic.zza;
                    zzix.zzp(obj, j, zzhn.zza(zzix.zzf(obj, j), zzix.zzf(obj2, j)));
                    break;
                case 51:
                case 52:
                case 53:
                case 54:
                case 55:
                case 56:
                case 57:
                case 58:
                case 59:
                    if (zzM(obj2, i3, i)) {
                        zzix.zzp(obj, j, zzix.zzf(obj2, j));
                        zzD(obj, i3, i);
                    }
                    break;
                case 60:
                    zzB(obj, obj2, i);
                    break;
                case 61:
                case 62:
                case 63:
                case 64:
                case 65:
                case 66:
                case 67:
                    if (zzM(obj2, i3, i)) {
                        zzix.zzp(obj, j, zzix.zzf(obj2, j));
                        zzD(obj, i3, i);
                    }
                    break;
                case 68:
                    zzB(obj, obj2, i);
                    break;
            }
            i += 3;
        }
    }

    @Override // com.google.android.gms.internal.play_billing.zzib
    public final void zzh(Object obj, byte[] bArr, int i, int i2, zzfd zzfdVar) throws IOException {
        zzc(obj, bArr, i, i2, 0, zzfdVar);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0023  */
    @Override // com.google.android.gms.internal.play_billing.zzib
    public final void zzi(Object obj, zzji zzjiVar) throws IOException {
        Map.Entry entry;
        int i;
        int i2;
        int i3;
        Map.Entry entry2;
        if (this.zzh) {
            zzgh zzghVar = ((zzgm) obj).zzb;
            if (zzghVar.zza.isEmpty()) {
                entry = null;
            } else {
                entry = (Map.Entry) zzghVar.zzf().next();
            }
        } else {
            entry = null;
        }
        int[] iArr = this.zzc;
        Unsafe unsafe = zzb;
        int i4 = 1048575;
        int i5 = 1048575;
        int i6 = 0;
        int i7 = 0;
        while (i7 < iArr.length) {
            int iZzq = zzq(i7);
            int iZzp = zzp(iZzq);
            int i8 = iArr[i7];
            if (iZzp <= 17) {
                int i9 = iArr[i7 + 2];
                int i10 = i9 & i4;
                if (i10 != i5) {
                    i6 = i10 == i4 ? 0 : unsafe.getInt(obj, i10);
                    i5 = i10;
                }
                i = i5;
                i2 = i6;
                i3 = 1 << (i9 >>> 20);
            } else {
                i = i5;
                i2 = i6;
                i3 = 0;
            }
            if (entry != null) {
                throw null;
            }
            long j = iZzq & i4;
            switch (iZzp) {
                case 0:
                    entry2 = entry;
                    if (zzI(obj, i7, i, i2, i3)) {
                        zzjiVar.zzf(i8, zzix.zza(obj, j));
                        continue;
                    }
                    i7 += 3;
                    i5 = i;
                    entry = entry2;
                    i6 = i2;
                    i4 = 1048575;
                    break;
                case 1:
                    entry2 = entry;
                    if (zzI(obj, i7, i, i2, i3)) {
                        zzjiVar.zzo(i8, zzix.zzb(obj, j));
                    } else {
                        continue;
                    }
                    i7 += 3;
                    i5 = i;
                    entry = entry2;
                    i6 = i2;
                    i4 = 1048575;
                    break;
                case 2:
                    entry2 = entry;
                    if (zzI(obj, i7, i, i2, i3)) {
                        zzjiVar.zzt(i8, unsafe.getLong(obj, j));
                    } else {
                        continue;
                    }
                    i7 += 3;
                    i5 = i;
                    entry = entry2;
                    i6 = i2;
                    i4 = 1048575;
                    break;
                case 3:
                    entry2 = entry;
                    if (zzI(obj, i7, i, i2, i3)) {
                        zzjiVar.zzL(i8, unsafe.getLong(obj, j));
                    } else {
                        continue;
                    }
                    i7 += 3;
                    i5 = i;
                    entry = entry2;
                    i6 = i2;
                    i4 = 1048575;
                    break;
                case 4:
                    entry2 = entry;
                    if (zzI(obj, i7, i, i2, i3)) {
                        zzjiVar.zzr(i8, unsafe.getInt(obj, j));
                    } else {
                        continue;
                    }
                    i7 += 3;
                    i5 = i;
                    entry = entry2;
                    i6 = i2;
                    i4 = 1048575;
                    break;
                case 5:
                    entry2 = entry;
                    if (zzI(obj, i7, i, i2, i3)) {
                        zzjiVar.zzm(i8, unsafe.getLong(obj, j));
                    } else {
                        continue;
                    }
                    i7 += 3;
                    i5 = i;
                    entry = entry2;
                    i6 = i2;
                    i4 = 1048575;
                    break;
                case 6:
                    entry2 = entry;
                    if (zzI(obj, i7, i, i2, i3)) {
                        zzjiVar.zzk(i8, unsafe.getInt(obj, j));
                    } else {
                        continue;
                    }
                    i7 += 3;
                    i5 = i;
                    entry = entry2;
                    i6 = i2;
                    i4 = 1048575;
                    break;
                case 7:
                    entry2 = entry;
                    if (zzI(obj, i7, i, i2, i3)) {
                        zzjiVar.zzb(i8, zzix.zzt(obj, j));
                    } else {
                        continue;
                    }
                    i7 += 3;
                    i5 = i;
                    entry = entry2;
                    i6 = i2;
                    i4 = 1048575;
                    break;
                case 8:
                    entry2 = entry;
                    if (zzI(obj, i7, i, i2, i3)) {
                        zzP(i8, unsafe.getObject(obj, j), zzjiVar);
                    } else {
                        continue;
                    }
                    i7 += 3;
                    i5 = i;
                    entry = entry2;
                    i6 = i2;
                    i4 = 1048575;
                    break;
                case 9:
                    entry2 = entry;
                    if (zzI(obj, i7, i, i2, i3)) {
                        zzjiVar.zzw(i8, unsafe.getObject(obj, j), zzt(i7));
                    } else {
                        continue;
                    }
                    i7 += 3;
                    i5 = i;
                    entry = entry2;
                    i6 = i2;
                    i4 = 1048575;
                    break;
                case 10:
                    entry2 = entry;
                    if (zzI(obj, i7, i, i2, i3)) {
                        zzjiVar.zzd(i8, (zzfp) unsafe.getObject(obj, j));
                    } else {
                        continue;
                    }
                    i7 += 3;
                    i5 = i;
                    entry = entry2;
                    i6 = i2;
                    i4 = 1048575;
                    break;
                case 11:
                    entry2 = entry;
                    if (zzI(obj, i7, i, i2, i3)) {
                        zzjiVar.zzJ(i8, unsafe.getInt(obj, j));
                    } else {
                        continue;
                    }
                    i7 += 3;
                    i5 = i;
                    entry = entry2;
                    i6 = i2;
                    i4 = 1048575;
                    break;
                case 12:
                    entry2 = entry;
                    if (zzI(obj, i7, i, i2, i3)) {
                        zzjiVar.zzi(i8, unsafe.getInt(obj, j));
                    } else {
                        continue;
                    }
                    i7 += 3;
                    i5 = i;
                    entry = entry2;
                    i6 = i2;
                    i4 = 1048575;
                    break;
                case 13:
                    entry2 = entry;
                    if (zzI(obj, i7, i, i2, i3)) {
                        zzjiVar.zzy(i8, unsafe.getInt(obj, j));
                    } else {
                        continue;
                    }
                    i7 += 3;
                    i5 = i;
                    entry = entry2;
                    i6 = i2;
                    i4 = 1048575;
                    break;
                case 14:
                    entry2 = entry;
                    if (zzI(obj, i7, i, i2, i3)) {
                        zzjiVar.zzA(i8, unsafe.getLong(obj, j));
                    } else {
                        continue;
                    }
                    i7 += 3;
                    i5 = i;
                    entry = entry2;
                    i6 = i2;
                    i4 = 1048575;
                    break;
                case 15:
                    entry2 = entry;
                    if (zzI(obj, i7, i, i2, i3)) {
                        zzjiVar.zzC(i8, unsafe.getInt(obj, j));
                    } else {
                        continue;
                    }
                    i7 += 3;
                    i5 = i;
                    entry = entry2;
                    i6 = i2;
                    i4 = 1048575;
                    break;
                case 16:
                    entry2 = entry;
                    if (zzI(obj, i7, i, i2, i3)) {
                        zzjiVar.zzE(i8, unsafe.getLong(obj, j));
                    } else {
                        continue;
                    }
                    i7 += 3;
                    i5 = i;
                    entry = entry2;
                    i6 = i2;
                    i4 = 1048575;
                    break;
                case 17:
                    entry2 = entry;
                    if (zzI(obj, i7, i, i2, i3)) {
                        zzjiVar.zzq(i8, unsafe.getObject(obj, j), zzt(i7));
                    } else {
                        continue;
                    }
                    i7 += 3;
                    i5 = i;
                    entry = entry2;
                    i6 = i2;
                    i4 = 1048575;
                    break;
                case 18:
                    zzic.zzr(iArr[i7], (List) unsafe.getObject(obj, j), zzjiVar, false);
                    break;
                case 19:
                    zzic.zzv(iArr[i7], (List) unsafe.getObject(obj, j), zzjiVar, false);
                    break;
                case 20:
                    zzic.zzx(iArr[i7], (List) unsafe.getObject(obj, j), zzjiVar, false);
                    break;
                case 21:
                    zzic.zzD(iArr[i7], (List) unsafe.getObject(obj, j), zzjiVar, false);
                    break;
                case 22:
                    zzic.zzw(iArr[i7], (List) unsafe.getObject(obj, j), zzjiVar, false);
                    break;
                case 23:
                    zzic.zzu(iArr[i7], (List) unsafe.getObject(obj, j), zzjiVar, false);
                    break;
                case 24:
                    zzic.zzt(iArr[i7], (List) unsafe.getObject(obj, j), zzjiVar, false);
                    break;
                case 25:
                    zzic.zzq(iArr[i7], (List) unsafe.getObject(obj, j), zzjiVar, false);
                    break;
                case 26:
                    int i11 = iArr[i7];
                    List list = (List) unsafe.getObject(obj, j);
                    int i12 = zzic.zza;
                    if (list != null && !list.isEmpty()) {
                        zzjiVar.zzI(i11, list);
                    }
                    break;
                case 27:
                    int i13 = iArr[i7];
                    List list2 = (List) unsafe.getObject(obj, j);
                    zzib zzibVarZzt = zzt(i7);
                    int i14 = zzic.zza;
                    if (list2 != null && !list2.isEmpty()) {
                        for (int i15 = 0; i15 < list2.size(); i15++) {
                            ((zzfy) zzjiVar).zzw(i13, list2.get(i15), zzibVarZzt);
                        }
                    }
                    break;
                case 28:
                    int i16 = iArr[i7];
                    List list3 = (List) unsafe.getObject(obj, j);
                    int i17 = zzic.zza;
                    if (list3 != null && !list3.isEmpty()) {
                        zzjiVar.zze(i16, list3);
                    }
                    break;
                case 29:
                    zzic.zzC(iArr[i7], (List) unsafe.getObject(obj, j), zzjiVar, false);
                    break;
                case 30:
                    zzic.zzs(iArr[i7], (List) unsafe.getObject(obj, j), zzjiVar, false);
                    break;
                case 31:
                    zzic.zzy(iArr[i7], (List) unsafe.getObject(obj, j), zzjiVar, false);
                    break;
                case 32:
                    zzic.zzz(iArr[i7], (List) unsafe.getObject(obj, j), zzjiVar, false);
                    break;
                case 33:
                    zzic.zzA(iArr[i7], (List) unsafe.getObject(obj, j), zzjiVar, false);
                    break;
                case 34:
                    zzic.zzB(iArr[i7], (List) unsafe.getObject(obj, j), zzjiVar, false);
                    break;
                case 35:
                    zzic.zzr(iArr[i7], (List) unsafe.getObject(obj, j), zzjiVar, true);
                    break;
                case 36:
                    zzic.zzv(iArr[i7], (List) unsafe.getObject(obj, j), zzjiVar, true);
                    break;
                case 37:
                    zzic.zzx(iArr[i7], (List) unsafe.getObject(obj, j), zzjiVar, true);
                    break;
                case 38:
                    zzic.zzD(iArr[i7], (List) unsafe.getObject(obj, j), zzjiVar, true);
                    break;
                case 39:
                    zzic.zzw(iArr[i7], (List) unsafe.getObject(obj, j), zzjiVar, true);
                    break;
                case 40:
                    zzic.zzu(iArr[i7], (List) unsafe.getObject(obj, j), zzjiVar, true);
                    break;
                case 41:
                    zzic.zzt(iArr[i7], (List) unsafe.getObject(obj, j), zzjiVar, true);
                    break;
                case 42:
                    zzic.zzq(iArr[i7], (List) unsafe.getObject(obj, j), zzjiVar, true);
                    break;
                case 43:
                    zzic.zzC(iArr[i7], (List) unsafe.getObject(obj, j), zzjiVar, true);
                    break;
                case 44:
                    zzic.zzs(iArr[i7], (List) unsafe.getObject(obj, j), zzjiVar, true);
                    break;
                case 45:
                    zzic.zzy(iArr[i7], (List) unsafe.getObject(obj, j), zzjiVar, true);
                    break;
                case 46:
                    zzic.zzz(iArr[i7], (List) unsafe.getObject(obj, j), zzjiVar, true);
                    break;
                case 47:
                    zzic.zzA(iArr[i7], (List) unsafe.getObject(obj, j), zzjiVar, true);
                    break;
                case 48:
                    zzic.zzB(iArr[i7], (List) unsafe.getObject(obj, j), zzjiVar, true);
                    break;
                case 49:
                    int i18 = iArr[i7];
                    List list4 = (List) unsafe.getObject(obj, j);
                    zzib zzibVarZzt2 = zzt(i7);
                    int i19 = zzic.zza;
                    if (list4 != null && !list4.isEmpty()) {
                        for (int i20 = 0; i20 < list4.size(); i20++) {
                            ((zzfy) zzjiVar).zzq(i18, list4.get(i20), zzibVarZzt2);
                        }
                    }
                    break;
                case 50:
                    Object object = unsafe.getObject(obj, j);
                    if (object != null) {
                        zzjiVar.zzv(i8, ((zzhl) zzv(i7)).zzc(), (zzhm) object);
                    }
                    break;
                case 51:
                    if (zzM(obj, i8, i7)) {
                        zzjiVar.zzf(i8, ((Double) zzix.zzf(obj, j)).doubleValue());
                    }
                    break;
                case 52:
                    if (zzM(obj, i8, i7)) {
                        zzjiVar.zzo(i8, ((Float) zzix.zzf(obj, j)).floatValue());
                    }
                    break;
                case 53:
                    if (zzM(obj, i8, i7)) {
                        zzjiVar.zzt(i8, zzr(obj, j));
                    }
                    break;
                case 54:
                    if (zzM(obj, i8, i7)) {
                        zzjiVar.zzL(i8, zzr(obj, j));
                    }
                    break;
                case 55:
                    if (zzM(obj, i8, i7)) {
                        zzjiVar.zzr(i8, zzm(obj, j));
                    }
                    break;
                case 56:
                    if (zzM(obj, i8, i7)) {
                        zzjiVar.zzm(i8, zzr(obj, j));
                    }
                    break;
                case 57:
                    if (zzM(obj, i8, i7)) {
                        zzjiVar.zzk(i8, zzm(obj, j));
                    }
                    break;
                case 58:
                    if (zzM(obj, i8, i7)) {
                        zzjiVar.zzb(i8, ((Boolean) zzix.zzf(obj, j)).booleanValue());
                    }
                    break;
                case 59:
                    if (zzM(obj, i8, i7)) {
                        zzP(i8, unsafe.getObject(obj, j), zzjiVar);
                    }
                    break;
                case 60:
                    if (zzM(obj, i8, i7)) {
                        zzjiVar.zzw(i8, unsafe.getObject(obj, j), zzt(i7));
                    }
                    break;
                case 61:
                    if (zzM(obj, i8, i7)) {
                        zzjiVar.zzd(i8, (zzfp) unsafe.getObject(obj, j));
                    }
                    break;
                case 62:
                    if (zzM(obj, i8, i7)) {
                        zzjiVar.zzJ(i8, zzm(obj, j));
                    }
                    break;
                case 63:
                    if (zzM(obj, i8, i7)) {
                        zzjiVar.zzi(i8, zzm(obj, j));
                    }
                    break;
                case 64:
                    if (zzM(obj, i8, i7)) {
                        zzjiVar.zzy(i8, zzm(obj, j));
                    }
                    break;
                case 65:
                    if (zzM(obj, i8, i7)) {
                        zzjiVar.zzA(i8, zzr(obj, j));
                    }
                    break;
                case 66:
                    if (zzM(obj, i8, i7)) {
                        zzjiVar.zzC(i8, zzm(obj, j));
                    }
                    break;
                case 67:
                    if (zzM(obj, i8, i7)) {
                        zzjiVar.zzE(i8, zzr(obj, j));
                    }
                    break;
                case 68:
                    if (zzM(obj, i8, i7)) {
                        zzjiVar.zzq(i8, unsafe.getObject(obj, j), zzt(i7));
                    }
                    break;
            }
            entry2 = entry;
            i7 += 3;
            i5 = i;
            entry = entry2;
            i6 = i2;
            i4 = 1048575;
        }
        Map.Entry entry3 = entry;
        if (entry3 != null) {
            throw null;
        }
        ((zzgp) obj).zzc.zzl(zzjiVar);
    }

    @Override // com.google.android.gms.internal.play_billing.zzib
    public final boolean zzj(Object obj, Object obj2) {
        boolean zZzE;
        for (int i = 0; i < this.zzc.length; i += 3) {
            int iZzq = zzq(i);
            int iZzp = zzp(iZzq);
            if (iZzp <= 50 || iZzp >= 69) {
                long j = iZzq & 1048575;
                switch (iZzp) {
                    case 0:
                        if (!zzG(obj, obj2, i) || Double.doubleToLongBits(zzix.zza(obj, j)) != Double.doubleToLongBits(zzix.zza(obj2, j))) {
                            return false;
                        }
                        continue;
                        break;
                    case 1:
                        if (!zzG(obj, obj2, i) || Float.floatToIntBits(zzix.zzb(obj, j)) != Float.floatToIntBits(zzix.zzb(obj2, j))) {
                            return false;
                        }
                        continue;
                        break;
                    case 2:
                        if (!zzG(obj, obj2, i) || zzix.zzd(obj, j) != zzix.zzd(obj2, j)) {
                            return false;
                        }
                        continue;
                        break;
                    case 3:
                        if (!zzG(obj, obj2, i) || zzix.zzd(obj, j) != zzix.zzd(obj2, j)) {
                            return false;
                        }
                        continue;
                        break;
                    case 4:
                        if (!zzG(obj, obj2, i) || zzix.zzc(obj, j) != zzix.zzc(obj2, j)) {
                            return false;
                        }
                        continue;
                        break;
                    case 5:
                        if (!zzG(obj, obj2, i) || zzix.zzd(obj, j) != zzix.zzd(obj2, j)) {
                            return false;
                        }
                        continue;
                        break;
                    case 6:
                        if (!zzG(obj, obj2, i) || zzix.zzc(obj, j) != zzix.zzc(obj2, j)) {
                            return false;
                        }
                        continue;
                        break;
                    case 7:
                        if (!zzG(obj, obj2, i) || zzix.zzt(obj, j) != zzix.zzt(obj2, j)) {
                            return false;
                        }
                        continue;
                        break;
                    case 8:
                        if (!zzG(obj, obj2, i) || !zzic.zzE(zzix.zzf(obj, j), zzix.zzf(obj2, j))) {
                            return false;
                        }
                        continue;
                        break;
                    case 9:
                        if (!zzG(obj, obj2, i) || !zzic.zzE(zzix.zzf(obj, j), zzix.zzf(obj2, j))) {
                            return false;
                        }
                        continue;
                        break;
                    case 10:
                        if (!zzG(obj, obj2, i) || !zzic.zzE(zzix.zzf(obj, j), zzix.zzf(obj2, j))) {
                            return false;
                        }
                        continue;
                        break;
                    case 11:
                        if (!zzG(obj, obj2, i) || zzix.zzc(obj, j) != zzix.zzc(obj2, j)) {
                            return false;
                        }
                        continue;
                        break;
                    case 12:
                        if (!zzG(obj, obj2, i) || zzix.zzc(obj, j) != zzix.zzc(obj2, j)) {
                            return false;
                        }
                        continue;
                        break;
                    case 13:
                        if (!zzG(obj, obj2, i) || zzix.zzc(obj, j) != zzix.zzc(obj2, j)) {
                            return false;
                        }
                        continue;
                        break;
                    case 14:
                        if (!zzG(obj, obj2, i) || zzix.zzd(obj, j) != zzix.zzd(obj2, j)) {
                            return false;
                        }
                        continue;
                        break;
                    case 15:
                        if (!zzG(obj, obj2, i) || zzix.zzc(obj, j) != zzix.zzc(obj2, j)) {
                            return false;
                        }
                        continue;
                        break;
                    case 16:
                        if (!zzG(obj, obj2, i) || zzix.zzd(obj, j) != zzix.zzd(obj2, j)) {
                            return false;
                        }
                        continue;
                        break;
                    case 17:
                        if (!zzG(obj, obj2, i) || !zzic.zzE(zzix.zzf(obj, j), zzix.zzf(obj2, j))) {
                            return false;
                        }
                        continue;
                        break;
                    case 18:
                    case 19:
                    case 20:
                    case 21:
                    case 22:
                    case 23:
                    case 24:
                    case 25:
                    case 26:
                    case 27:
                    case 28:
                    case 29:
                    case 30:
                    case 31:
                    case 32:
                    case 33:
                    case 34:
                    case 35:
                    case 36:
                    case 37:
                    case 38:
                    case 39:
                    case 40:
                    case 41:
                    case 42:
                    case 43:
                    case 44:
                    case 45:
                    case 46:
                    case 47:
                    case 48:
                    case 49:
                        zZzE = zzic.zzE(zzix.zzf(obj, j), zzix.zzf(obj2, j));
                        break;
                    case 50:
                        zZzE = zzic.zzE(zzix.zzf(obj, j), zzix.zzf(obj2, j));
                        break;
                    case 51:
                    case 52:
                    case 53:
                    case 54:
                    case 55:
                    case 56:
                    case 57:
                    case 58:
                    case 59:
                    case 60:
                    case 61:
                    case 62:
                    case 63:
                    case 64:
                    case 65:
                    case 66:
                    case 67:
                    case 68:
                        if (!zzL(obj, obj2, i) || !zzic.zzE(zzix.zzf(obj, j), zzix.zzf(obj2, j))) {
                            return false;
                        }
                        continue;
                        break;
                    default:
                        continue;
                }
                if (!zZzE) {
                    return false;
                }
            }
        }
        int i2 = this.zzk;
        while (true) {
            int[] iArr = this.zzi;
            if (i2 >= iArr.length) {
                if (!((zzgp) obj).zzc.equals(((zzgp) obj2).zzc)) {
                    return false;
                }
                if (this.zzh) {
                    return ((zzgm) obj).zzb.equals(((zzgm) obj2).zzb);
                }
                return true;
            }
            int i3 = iArr[i2];
            if (!zzL(obj, obj2, i3)) {
                return false;
            }
            if (!zzM(obj, 0, i3)) {
                long jZzq = zzq(i3) & 1048575;
                if (!zzic.zzE(zzix.zzf(obj, jZzq), zzix.zzf(obj2, jZzq))) {
                    return false;
                }
            }
            i2++;
        }
    }

    /* JADX WARN: Code duplicated, block: B:49:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:51:0x00da  */
    /* JADX WARN: Code duplicated, block: B:54:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:57:0x00f0 A[LOOP:2: B:52:0x00df->B:57:0x00f0, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:74:0x00ef A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:81:0x010d A[SYNTHETIC] */
    @Override // com.google.android.gms.internal.play_billing.zzib
    public final boolean zzk(Object obj) {
        int i;
        int i2;
        List list;
        zzib zzibVarZzt;
        int i3;
        int i4 = 0;
        int i5 = 0;
        int i6 = 1048575;
        while (i5 < this.zzj) {
            int i7 = this.zzi[i5];
            int iZzq = zzq(i7);
            int[] iArr = this.zzc;
            int i8 = iArr[i7 + 2];
            int i9 = i8 & 1048575;
            int i10 = 1 << (i8 >>> 20);
            if (i9 != i6) {
                if (i9 != 1048575) {
                    i4 = zzb.getInt(obj, i9);
                }
                i2 = i4;
                i = i9;
            } else {
                i = i6;
                i2 = i4;
            }
            if ((268435456 & iZzq) != 0 && !zzI(obj, i7, i, i2, i10)) {
                return false;
            }
            int iZzp = zzp(iZzq);
            if (iZzp == 9 || iZzp == 17) {
                if (zzI(obj, i7, i, i2, i10) && !zzJ(obj, iZzq, zzt(i7))) {
                    return false;
                }
            } else if (iZzp == 27) {
                list = (List) zzix.zzf(obj, iZzq & 1048575);
                if (list.isEmpty()) {
                    continue;
                } else {
                    zzibVarZzt = zzt(i7);
                    for (i3 = 0; i3 < list.size(); i3++) {
                        if (!zzibVarZzt.zzk(list.get(i3))) {
                            return false;
                        }
                    }
                }
            } else if (iZzp == 60 || iZzp == 68) {
                if (zzM(obj, iArr[i7], i7) && !zzJ(obj, iZzq, zzt(i7))) {
                    return false;
                }
            } else if (iZzp == 49) {
                list = (List) zzix.zzf(obj, iZzq & 1048575);
                if (list.isEmpty()) {
                    zzibVarZzt = zzt(i7);
                    while (i3 < list.size()) {
                        if (!zzibVarZzt.zzk(list.get(i3))) {
                            return false;
                        }
                    }
                } else {
                    continue;
                }
            } else if (iZzp != 50) {
                continue;
            } else {
                zzhm zzhmVar = (zzhm) zzix.zzf(obj, iZzq & 1048575);
                if (!zzhmVar.isEmpty() && ((zzhl) zzv(i7)).zzc().zzc.zzb() == zzjh.MESSAGE) {
                    zzib zzibVarZzb = null;
                    for (Object obj2 : zzhmVar.values()) {
                        if (zzibVarZzb == null) {
                            zzibVarZzb = zzhy.zza().zzb(obj2.getClass());
                        }
                        if (!zzibVarZzb.zzk(obj2)) {
                            return false;
                        }
                    }
                }
            }
            i5++;
            i6 = i;
            i4 = i2;
        }
        return !this.zzh || ((zzgm) obj).zzb.zzj();
    }
}
