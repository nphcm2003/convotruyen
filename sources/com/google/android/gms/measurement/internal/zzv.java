package com.google.android.gms.measurement.internal;

import android.util.Log;
import androidx.collection.ArrayMap;
import com.google.android.gms.internal.measurement.zzlo;
import java.util.HashSet;
import java.util.Iterator;
import kotlinx.serialization.json.internal.JsonReaderKt;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@18.0.2 */
/* JADX INFO: loaded from: classes2.dex */
final class zzv extends zzw {
    final /* synthetic */ zzy zza;
    private final com.google.android.gms.internal.measurement.zzbw zzh;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    zzv(zzy zzyVar, String str, int i, com.google.android.gms.internal.measurement.zzbw zzbwVar) {
        super(str, i);
        this.zza = zzyVar;
        this.zzh = zzbwVar;
    }

    @Override // com.google.android.gms.measurement.internal.zzw
    final int zza() {
        return this.zzh.zzb();
    }

    @Override // com.google.android.gms.measurement.internal.zzw
    final boolean zzb() {
        return false;
    }

    @Override // com.google.android.gms.measurement.internal.zzw
    final boolean zzc() {
        return this.zzh.zzg();
    }

    /* JADX WARN: Code duplicated, block: B:101:0x02ec  */
    /* JADX WARN: Code duplicated, block: B:106:0x02fc  */
    /* JADX WARN: Code duplicated, block: B:108:0x0302  */
    /* JADX WARN: Code duplicated, block: B:109:0x0315  */
    /* JADX WARN: Code duplicated, block: B:111:0x031b  */
    /* JADX WARN: Code duplicated, block: B:113:0x0323  */
    /* JADX WARN: Code duplicated, block: B:116:0x032f  */
    /* JADX WARN: Code duplicated, block: B:122:0x0392 A[EDGE_INSN: B:122:0x0392->B:125:0x03ee BREAK  A[LOOP:0: B:41:0x0124->B:46:0x015a]] */
    /* JADX WARN: Code duplicated, block: B:123:0x03c0 A[EDGE_INSN: B:123:0x03c0->B:125:0x03ee BREAK  A[LOOP:0: B:41:0x0124->B:46:0x015a]] */
    /* JADX WARN: Code duplicated, block: B:158:0x0162 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:159:0x013a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:160:0x0202 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:161:0x0185 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:162:0x01a3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:163:0x018b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:164:0x01c1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:165:0x01d3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:166:0x01a9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:168:0x016f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:172:0x03ea A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:173:0x022f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:174:0x02a5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:175:0x025c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:176:0x03ee A[EDGE_INSN: B:176:0x03ee->B:125:0x03ee BREAK  A[LOOP:0: B:41:0x0124->B:46:0x015a], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:177:0x029f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:178:0x02af A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:179:0x03ee A[EDGE_INSN: B:179:0x03ee->B:125:0x03ee BREAK  A[LOOP:0: B:41:0x0124->B:46:0x015a], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:180:0x02f2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:181:0x0256 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:182:0x02f8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:183:0x02a9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:184:0x0390 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:185:0x0366 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:186:0x033b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:187:0x03ee A[EDGE_INSN: B:187:0x03ee->B:125:0x03ee BREAK  A[LOOP:0: B:41:0x0124->B:46:0x015a], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:188:0x0335 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:190:0x020a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:191:0x020a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:192:0x020a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:40:0x0117  */
    /* JADX WARN: Code duplicated, block: B:43:0x012a  */
    /* JADX WARN: Code duplicated, block: B:46:0x015a A[LOOP:0: B:41:0x0124->B:46:0x015a, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:50:0x0175  */
    /* JADX WARN: Code duplicated, block: B:56:0x0195  */
    /* JADX WARN: Code duplicated, block: B:57:0x019e  */
    /* JADX WARN: Code duplicated, block: B:63:0x01b3  */
    /* JADX WARN: Code duplicated, block: B:64:0x01bc  */
    /* JADX WARN: Code duplicated, block: B:68:0x01c7  */
    /* JADX WARN: Code duplicated, block: B:73:0x0210  */
    /* JADX WARN: Code duplicated, block: B:78:0x0224  */
    /* JADX WARN: Code duplicated, block: B:82:0x024e  */
    /* JADX WARN: Code duplicated, block: B:87:0x0287  */
    /* JADX WARN: Code duplicated, block: B:90:0x0299  */
    /* JADX WARN: Code duplicated, block: B:98:0x02da  */
    /* JADX WARN: Multi-variable type inference failed */
    final boolean zzd(Long l, Long l2, com.google.android.gms.internal.measurement.zzdb zzdbVar, long j, zzao zzaoVar, boolean z) {
        HashSet hashSet;
        Iterator<com.google.android.gms.internal.measurement.zzby> it;
        ArrayMap arrayMap;
        Iterator<com.google.android.gms.internal.measurement.zzdf> it2;
        Iterator<com.google.android.gms.internal.measurement.zzby> it3;
        com.google.android.gms.internal.measurement.zzby next;
        boolean z2;
        String strZzh;
        Object obj;
        Boolean boolZzg;
        Boolean boolZzh;
        String str;
        Boolean boolZzi;
        com.google.android.gms.internal.measurement.zzdf next2;
        Long lValueOf;
        Double dValueOf;
        com.google.android.gms.internal.measurement.zzby next3;
        zzlo.zzb();
        boolean zZzn = this.zza.zzx.zzc().zzn(this.zzb, zzdw.zzaa);
        long j2 = this.zzh.zzm() ? zzaoVar.zze : j;
        bool = null;
        bool = null;
        bool = null;
        bool = null;
        bool = null;
        bool = null;
        bool = null;
        bool = null;
        bool = null;
        bool = null;
        bool = null;
        Boolean bool = null;
        if (Log.isLoggable(this.zza.zzx.zzat().zzn(), 2)) {
            this.zza.zzx.zzat().zzk().zzd("Evaluating filter. audience, filter, event", Integer.valueOf(this.zzc), this.zzh.zza() ? Integer.valueOf(this.zzh.zzb()) : null, this.zza.zzx.zzm().zzc(this.zzh.zzc()));
            this.zza.zzx.zzat().zzk().zzb("Filter definition", this.zza.zza.zzn().zzi(this.zzh));
        }
        if (!this.zzh.zza() || this.zzh.zzb() > 256) {
            this.zza.zzx.zzat().zze().zzc("Invalid event filter ID. appId, id", zzei.zzl(this.zzb), String.valueOf(this.zzh.zza() ? Integer.valueOf(this.zzh.zzb()) : null));
            return false;
        }
        byte b = this.zzh.zzi() || this.zzh.zzj() || this.zzh.zzm();
        if (z && b != true) {
            this.zza.zzx.zzat().zzk().zzc("Event filter already evaluated true and it is not associated with an enhanced audience. audience ID, filter ID", Integer.valueOf(this.zzc), this.zzh.zza() ? Integer.valueOf(this.zzh.zzb()) : null);
            return true;
        }
        com.google.android.gms.internal.measurement.zzbw zzbwVar = this.zzh;
        String strZzd = zzdbVar.zzd();
        if (!zzbwVar.zzg()) {
            hashSet = new HashSet();
            it = zzbwVar.zzd().iterator();
            while (true) {
                if (it.hasNext()) {
                    arrayMap = new ArrayMap();
                    it2 = zzdbVar.zza().iterator();
                    while (true) {
                        if (it2.hasNext()) {
                            it3 = zzbwVar.zzd().iterator();
                            while (true) {
                                if (it3.hasNext()) {
                                    bool = true;
                                    break;
                                }
                                next = it3.next();
                                if (next.zze() || !next.zzf()) {
                                    z2 = false;
                                } else {
                                    z2 = true;
                                }
                                strZzh = next.zzh();
                                if (strZzh.isEmpty()) {
                                    obj = arrayMap.get(strZzh);
                                    if (obj instanceof Long) {
                                        if (obj instanceof Double) {
                                            if (obj instanceof String) {
                                                if (obj == null) {
                                                    this.zza.zzx.zzat().zze().zzc("Unknown param type. event, param", this.zza.zzx.zzm().zzc(strZzd), this.zza.zzx.zzm().zzd(strZzh));
                                                    break;
                                                }
                                                this.zza.zzx.zzat().zzk().zzc("Missing param for filter. event, param", this.zza.zzx.zzm().zzc(strZzd), this.zza.zzx.zzm().zzd(strZzh));
                                                bool = false;
                                                break;
                                            }
                                            if (next.zza()) {
                                                if (next.zzc()) {
                                                    this.zza.zzx.zzat().zze().zzc("No filter for String param. event, param", this.zza.zzx.zzm().zzc(strZzd), this.zza.zzx.zzm().zzd(strZzh));
                                                    break;
                                                }
                                                str = (String) obj;
                                                if (zzkf.zzl(str)) {
                                                    this.zza.zzx.zzat().zze().zzc("Invalid param value for number filter. event, param", this.zza.zzx.zzm().zzc(strZzd), this.zza.zzx.zzm().zzd(strZzh));
                                                    break;
                                                }
                                                boolZzi = zzi(str, next.zzd());
                                            } else {
                                                boolZzi = zzf((String) obj, next.zzb(), this.zza.zzx.zzat());
                                            }
                                            if (boolZzi != null) {
                                                break;
                                            }
                                            if (boolZzi.booleanValue() == z2) {
                                                bool = false;
                                                break;
                                            }
                                        } else {
                                            if (next.zzc()) {
                                                this.zza.zzx.zzat().zze().zzc("No number filter for double param. event, param", this.zza.zzx.zzm().zzc(strZzd), this.zza.zzx.zzm().zzd(strZzh));
                                                break;
                                            }
                                            boolZzh = zzh(((Double) obj).doubleValue(), next.zzd());
                                            if (boolZzh != null) {
                                                break;
                                            }
                                            if (boolZzh.booleanValue() == z2) {
                                                bool = false;
                                                break;
                                            }
                                        }
                                    } else {
                                        if (next.zzc()) {
                                            this.zza.zzx.zzat().zze().zzc("No number filter for long param. event, param", this.zza.zzx.zzm().zzc(strZzd), this.zza.zzx.zzm().zzd(strZzh));
                                            break;
                                        }
                                        boolZzg = zzg(((Long) obj).longValue(), next.zzd());
                                        if (boolZzg != null) {
                                            break;
                                        }
                                        if (boolZzg.booleanValue() == z2) {
                                            bool = false;
                                            break;
                                        }
                                    }
                                } else {
                                    this.zza.zzx.zzat().zze().zzb("Event has empty param name. event", this.zza.zzx.zzm().zzc(strZzd));
                                    break;
                                }
                            }
                        } else {
                            next2 = it2.next();
                            if (!hashSet.contains(next2.zzb())) {
                                if (next2.zze()) {
                                    if (next2.zzi()) {
                                        if (next2.zzc()) {
                                            this.zza.zzx.zzat().zze().zzc("Unknown value for param. event, param", this.zza.zzx.zzm().zzc(strZzd), this.zza.zzx.zzm().zzd(next2.zzb()));
                                            break;
                                        }
                                        arrayMap.put(next2.zzb(), next2.zzd());
                                    } else {
                                        String strZzb = next2.zzb();
                                        if (next2.zzi()) {
                                            dValueOf = Double.valueOf(next2.zzj());
                                        } else {
                                            dValueOf = null;
                                        }
                                        arrayMap.put(strZzb, dValueOf);
                                    }
                                } else {
                                    String strZzb2 = next2.zzb();
                                    if (next2.zze()) {
                                        lValueOf = Long.valueOf(next2.zzf());
                                    } else {
                                        lValueOf = null;
                                    }
                                    arrayMap.put(strZzb2, lValueOf);
                                }
                            }
                        }
                    }
                } else {
                    next3 = it.next();
                    if (next3.zzh().isEmpty()) {
                        this.zza.zzx.zzat().zze().zzb("null or empty param name in filter. event", this.zza.zzx.zzm().zzc(strZzd));
                        break;
                    }
                    hashSet.add(next3.zzh());
                }
            }
        } else {
            Boolean boolZzg2 = zzg(j2, zzbwVar.zzh());
            if (boolZzg2 != null) {
                if (boolZzg2.booleanValue()) {
                    hashSet = new HashSet();
                    it = zzbwVar.zzd().iterator();
                    while (true) {
                        if (it.hasNext()) {
                            arrayMap = new ArrayMap();
                            it2 = zzdbVar.zza().iterator();
                            while (true) {
                                if (it2.hasNext()) {
                                    it3 = zzbwVar.zzd().iterator();
                                    while (true) {
                                        if (it3.hasNext()) {
                                            bool = true;
                                            break;
                                        }
                                        next = it3.next();
                                        if (next.zze()) {
                                            z2 = false;
                                        } else {
                                            z2 = false;
                                        }
                                        strZzh = next.zzh();
                                        if (strZzh.isEmpty()) {
                                            obj = arrayMap.get(strZzh);
                                            if (obj instanceof Long) {
                                                if (obj instanceof Double) {
                                                    if (obj instanceof String) {
                                                        if (obj == null) {
                                                            this.zza.zzx.zzat().zze().zzc("Unknown param type. event, param", this.zza.zzx.zzm().zzc(strZzd), this.zza.zzx.zzm().zzd(strZzh));
                                                            break;
                                                        }
                                                        this.zza.zzx.zzat().zzk().zzc("Missing param for filter. event, param", this.zza.zzx.zzm().zzc(strZzd), this.zza.zzx.zzm().zzd(strZzh));
                                                        bool = false;
                                                        break;
                                                    }
                                                    if (next.zza()) {
                                                        if (next.zzc()) {
                                                            this.zza.zzx.zzat().zze().zzc("No filter for String param. event, param", this.zza.zzx.zzm().zzc(strZzd), this.zza.zzx.zzm().zzd(strZzh));
                                                            break;
                                                        }
                                                        str = (String) obj;
                                                        if (zzkf.zzl(str)) {
                                                            this.zza.zzx.zzat().zze().zzc("Invalid param value for number filter. event, param", this.zza.zzx.zzm().zzc(strZzd), this.zza.zzx.zzm().zzd(strZzh));
                                                            break;
                                                        }
                                                        boolZzi = zzi(str, next.zzd());
                                                    } else {
                                                        boolZzi = zzf((String) obj, next.zzb(), this.zza.zzx.zzat());
                                                    }
                                                    if (boolZzi != null) {
                                                        break;
                                                        break;
                                                    }
                                                    if (boolZzi.booleanValue() == z2) {
                                                        bool = false;
                                                        break;
                                                    }
                                                } else if (next.zzc()) {
                                                    boolZzh = zzh(((Double) obj).doubleValue(), next.zzd());
                                                    if (boolZzh != null) {
                                                        break;
                                                        break;
                                                    }
                                                    if (boolZzh.booleanValue() == z2) {
                                                        bool = false;
                                                        break;
                                                    }
                                                } else {
                                                    this.zza.zzx.zzat().zze().zzc("No number filter for double param. event, param", this.zza.zzx.zzm().zzc(strZzd), this.zza.zzx.zzm().zzd(strZzh));
                                                    break;
                                                }
                                            } else if (next.zzc()) {
                                                boolZzg = zzg(((Long) obj).longValue(), next.zzd());
                                                if (boolZzg != null) {
                                                    break;
                                                    break;
                                                }
                                                if (boolZzg.booleanValue() == z2) {
                                                    bool = false;
                                                    break;
                                                }
                                            } else {
                                                this.zza.zzx.zzat().zze().zzc("No number filter for long param. event, param", this.zza.zzx.zzm().zzc(strZzd), this.zza.zzx.zzm().zzd(strZzh));
                                                break;
                                            }
                                        } else {
                                            this.zza.zzx.zzat().zze().zzb("Event has empty param name. event", this.zza.zzx.zzm().zzc(strZzd));
                                            break;
                                        }
                                    }
                                } else {
                                    next2 = it2.next();
                                    if (!hashSet.contains(next2.zzb())) {
                                        if (next2.zze()) {
                                            if (next2.zzi()) {
                                                if (next2.zzc()) {
                                                    this.zza.zzx.zzat().zze().zzc("Unknown value for param. event, param", this.zza.zzx.zzm().zzc(strZzd), this.zza.zzx.zzm().zzd(next2.zzb()));
                                                    break;
                                                }
                                                arrayMap.put(next2.zzb(), next2.zzd());
                                            } else {
                                                String strZzb3 = next2.zzb();
                                                if (next2.zzi()) {
                                                    dValueOf = Double.valueOf(next2.zzj());
                                                } else {
                                                    dValueOf = null;
                                                }
                                                arrayMap.put(strZzb3, dValueOf);
                                            }
                                        } else {
                                            String strZzb4 = next2.zzb();
                                            if (next2.zze()) {
                                                lValueOf = Long.valueOf(next2.zzf());
                                            } else {
                                                lValueOf = null;
                                            }
                                            arrayMap.put(strZzb4, lValueOf);
                                        }
                                    }
                                }
                            }
                        } else {
                            next3 = it.next();
                            if (next3.zzh().isEmpty()) {
                                this.zza.zzx.zzat().zze().zzb("null or empty param name in filter. event", this.zza.zzx.zzm().zzc(strZzd));
                                break;
                            }
                            hashSet.add(next3.zzh());
                        }
                    }
                } else {
                    bool = false;
                }
            }
        }
        this.zza.zzx.zzat().zzk().zzb("Event filter result", bool == null ? JsonReaderKt.NULL : bool);
        if (bool == null) {
            return false;
        }
        this.zzd = true;
        if (!bool.booleanValue()) {
            return true;
        }
        this.zze = true;
        if (b != false && zzdbVar.zze()) {
            Long lValueOf2 = Long.valueOf(zzdbVar.zzf());
            if (this.zzh.zzj()) {
                if (zZzn && this.zzh.zzg()) {
                    lValueOf2 = l;
                }
                this.zzg = lValueOf2;
            } else {
                if (zZzn && this.zzh.zzg()) {
                    lValueOf2 = l2;
                }
                this.zzf = lValueOf2;
            }
        }
        return true;
    }
}
